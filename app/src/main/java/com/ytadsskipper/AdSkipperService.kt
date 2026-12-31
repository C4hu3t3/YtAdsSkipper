package com.ytadsskipper

import android.accessibilityservice.AccessibilityService
import android.os.SystemClock
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class AdSkipperService : AccessibilityService() {
    private lateinit var settings: Settings
    private var lastClickAt = 0L
    private var lastDumpAt = 0L

    override fun onServiceConnected() {
        settings = Settings(this)
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        // Both features are off: do not read the screen at all.
        if (AdAction.entries.none(settings::isEnabled)) return

        val now = SystemClock.elapsedRealtime()
        // The button stays on screen briefly after a click: do not click or count it twice.
        if (now - lastClickAt < CLICK_COOLDOWN_MS) return

        // All windows, not only the active one, to cover split screen.
        val roots = windows.mapNotNull { it.root }
            .filter { it.packageName?.toString() in TARGET_PACKAGES }

        if (BuildConfig.DEBUG && Log.isLoggable(TAG, Log.VERBOSE) &&
            now - lastDumpAt > DUMP_INTERVAL_MS
        ) {
            lastDumpAt = now
            roots.forEach { dump(it, 0) }
        }

        if (roots.any(::handle)) lastClickAt = now
    }

    override fun onInterrupt() = Unit

    /** Walks the visible tree and clicks the first enabled match. */
    private fun handle(node: AccessibilityNodeInfo): Boolean {
        if (!node.isVisibleToUser) return false
        val action = AdRules.match(node.viewIdResourceName, node.text, node.contentDescription)
        if (action != null && settings.isEnabled(action) && click(node)) {
            settings.increment(action)
            Log.d(TAG, "$action in ${node.packageName}")
            return true
        }
        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            if (handle(child)) return true
        }
        return false
    }

    /** The label is often inside the real button, so look a few parents up. */
    private fun click(node: AccessibilityNodeInfo): Boolean {
        var target: AccessibilityNodeInfo? = node
        repeat(MAX_PARENTS + 1) {
            val current = target ?: return false
            if (current.isClickable) {
                return current.isEnabled &&
                    current.performAction(AccessibilityNodeInfo.ACTION_CLICK)
            }
            target = current.parent
        }
        return false
    }

    /** Debug builds only. Enable with: adb shell setprop log.tag.YtAdsSkipper VERBOSE */
    private fun dump(node: AccessibilityNodeInfo, depth: Int) {
        if (!node.isVisibleToUser) return
        Log.v(
            TAG,
            "  ".repeat(depth) + "${node.className} id=${node.viewIdResourceName} " +
                "text=${node.text} desc=${node.contentDescription} clickable=${node.isClickable}",
        )
        for (i in 0 until node.childCount) node.getChild(i)?.let { dump(it, depth + 1) }
    }

    private companion object {
        const val TAG = "YtAdsSkipper"
        const val CLICK_COOLDOWN_MS = 1_000L
        const val DUMP_INTERVAL_MS = 2_000L
        const val MAX_PARENTS = 3
        val TARGET_PACKAGES = setOf(
            "com.google.android.youtube",
            "com.google.android.apps.youtube.music",
        )
    }
}

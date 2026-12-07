package com.hasuna.dl

import android.net.Uri
import com.hasuna.dl.core.VideoSource

object SourceConfig : VideoSource {
    override val displayName = "فيسبوك"
    private val paths = Regex("""^/(watch|reel|reels|videos|video\.php|share/(v|r|reel|p)/|[^/]+/videos/|story\.php|permalink\.php|photo).*""")
    override fun accepts(url: String): Boolean {
        val u = runCatching { Uri.parse(url) }.getOrNull() ?: return false
        val host = (u.host ?: return false).lowercase()
        if (host == "fb.watch") return (u.path ?: "").length > 1
        val ok = host == "facebook.com" || host.endsWith(".facebook.com")
        return ok && paths.matches(u.path ?: "")
    }
}

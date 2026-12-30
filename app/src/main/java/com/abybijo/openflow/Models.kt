package com.abybijo.openflow

import android.app.ActivityManager
import android.content.Context

/**
 * On-device Whisper model catalogue.
 *
 * Every file downloads directly from Hugging Face, public dataset
 * ggerganov/whisper.cpp, no login and no proxy:
 * https://huggingface.co/ggerganov/whisper.cpp/resolve/main/<file>
 * The ggml.ggerganov.com mirror hosts the same files as a fallback.
 * SHA-256 values are the Hugging Face LFS hashes for these exact
 * files (64 hex chars — the whisper.cpp table publishes SHA-1,
 * which must never be pinned here: the downloader verifies
 * SHA-256, and a SHA-1 pin fails every download). Every model is
 * pinned; nothing is bundled in the APK.
 *
 * Sizes are the published whisper.cpp table values (MiB, rounded).
 * Medium and Large are downloads, never bundled: Large is 3 GB of
 * weights and needs an 8 GB-class phone to load safely — see
 * [WhisperModel.minRamGiB].
 */
data class WhisperModel(
    val id: String,
    val name: String,
    val fileName: String,
    val sizeMb: Int,
    val blurb: String,
    val sha256: String? = null,
    /**
     * Total RAM this model needs to load and run safely, in GiB as
     * Android reports it (ActivityManager totalMem, which already
     * excludes kernel carveouts — a phone sold as "4 GB" reports
     * roughly 3.6 GiB, "6 GB" roughly 5.5 GiB, so the floors sit just
     * below each nominal tier).
     *
     * whisper.cpp reads the whole model file into RAM (weights), then
     * needs room for the KV cache and encoder buffers on top — about
     * half the weights again for a 30-second window — plus the app
     * itself and Android's own reservations. So a 1.5 GB Medium needs
     * a 6 GB-class phone, and a 3 GB Large needs an 8 GB-class phone:
     * on a smaller phone the model downloads fine and then the first
     * dictation dies in the native runtime with an out-of-memory kill.
     * The floors below are that arithmetic, checked against the
     * same tiering openWispr's DeviceFit uses (their ~1 GB Parakeet
     * + LLM pair needs a 5.4 GiB floor; their ~380 MB compact pair
     * needs 3.4 GiB).
     */
    val minRamGiB: Double = 1.8
) {
    val url: String
        get() = "https://huggingface.co/ggerganov/whisper.cpp/resolve/main/$fileName"
    val mirrorUrl: String
        get() = "https://ggml.ggerganov.com/$fileName"

    /** True when this phone can load and run this model. */
    fun fits(totalRamBytes: Long, lowRamDevice: Boolean): Boolean {
        if (totalRamBytes <= 0L) return true // Unreadable RAM: do not punish the phone for it.
        if (lowRamDevice && minRamGiB > 1.8) return false
        return totalRamBytes >= (minRamGiB * 1024L * 1024L * 1024L).toLong()
    }

    /** Plain-language reason shown when the model does not fit. */
    fun ramShortfall(totalRamBytes: Long): String {
        val needGb = minRamGiB.toInt().coerceAtLeast(2)
        val haveGb = if (totalRamBytes > 0L) "%.1f".format(totalRamBytes / (1024.0 * 1024.0 * 1024.0)) else "unknown"
        return "Needs a phone with at least $needGb GB RAM (this phone has $haveGb GB)."
    }
}

object ModelCatalog {
    /** Smallest download; the first model offered in Settings. */
    const val DEFAULT_MODEL_ID = "tiny-q5"

    val all: List<WhisperModel> = listOf(
        WhisperModel("tiny", "Tiny", "ggml-tiny.bin", 75, "Fastest, good for quick notes", "be07e048e1e599ad46341c8d2a135645097a538221678b7acdd1b1919c6e1b21", 1.8),
        WhisperModel("base", "Base", "ggml-base.bin", 142, "Fast, better for everyday dictation", "60ed5bc3dd14eea856493d334349b405782ddcaf0028d4b5df4088345fba2efe", 2.8),
        WhisperModel("small", "Small", "ggml-small.bin", 466, "Slower, best for long text and accents", "1be3a9b2063867b937e64e2ec7483364a79917e157fa98c5d94b5c1fffea987b", 3.4),
        WhisperModel("medium", "Medium", "ggml-medium.bin", 1537, "Much better accuracy, needs a 6 GB phone", "6c14d5adee5f86394037b4e4e8b59f1673b6cee10e3cf0b11bbdbee79c156208", 5.4),
        WhisperModel("large-turbo", "Large Turbo", "ggml-large-v3-turbo.bin", 1623, "Near-large accuracy, much faster, needs a 6 GB phone", "1fc70f774d38eb169993ac391eea357ef47c88757ef72ee5943879b7e8e2bc69", 5.4),
        WhisperModel("large", "Large", "ggml-large-v3.bin", 3094, "Best accuracy, 3 GB download, needs an 8 GB phone", "64d182b440b98d5203c4f9bd541544d84c605196c4f7b845dfa11fb23594d1e2", 7.4),
        WhisperModel("tiny-en", "Tiny.en", "ggml-tiny.en.bin", 75, "English only, fastest", "921e4cf8686fdd993dcd081a5da5b6c365bfde1162e72b08d75ac75289920b1f", 1.8),
        WhisperModel("base-en", "Base.en", "ggml-base.en.bin", 142, "English only, everyday dictation", "a03779c86df3323075f5e796cb2ce5029f00ec8869eee3fdfb897afe36c6d002", 2.8),
        WhisperModel("small-en", "Small.en", "ggml-small.en.bin", 466, "English only, best quality", "c6138d6d58ecc8322097e0f987c32f1be8bb0a18532a3f88f734d1bbf9c41e5d", 3.4),
        WhisperModel("medium-en", "Medium.en", "ggml-medium.en.bin", 1537, "English only, needs a 6 GB phone", "cc37e93478338ec7700281a7ac30a10128929eb8f427dda2e865faa8f6da4356", 5.4),
        WhisperModel("tiny-q5", "Tiny Q5_1", "ggml-tiny-q5_1.bin", 32, "Smallest download, good on older phones", "818710568da3ca15689e31a743197b520007872ff9576237bda97bd1b469c3d7", 1.8),
        WhisperModel("base-q5", "Base Q5_1", "ggml-base-q5_1.bin", 60, "Small download, balanced quality", "422f1ae452ade6f30a004d7e5c6a43195e4433bc370bf23fac9cc591f01a8898", 1.8),
        WhisperModel("small-q5", "Small Q5_1", "ggml-small-q5_1.bin", 190, "Best quality per megabyte", "ae85e4a935d7a567bd102fe55afc16bb595bdb618e11b2fc7591bc08120411bb", 2.8),
        WhisperModel("medium-q5", "Medium Q5_0", "ggml-medium-q5_0.bin", 514, "Medium quality, small download", "19fea4b380c3a618ec4723c3eef2eb785ffba0d0538cf43f8f235e7b3b34220f", 3.4)
    )

    fun byId(id: String): WhisperModel = all.firstOrNull { it.id == id } ?: all.first { it.id == DEFAULT_MODEL_ID }

    /**
     * Best model for this phone: the largest full (non-quantised,
     * multilingual) model that fits its RAM, in quality order. .en and
     * Q5_1 variants stay available to pick by hand; the recommendation
     * itself is always a full model. Null only when even Tiny does not
     * fit (unreadable RAM is treated as fitting, so this is near
     * impossible in practice).
     */
    fun recommend(totalRamBytes: Long, lowRamDevice: Boolean): WhisperModel? {
        val order = listOf("large", "large-turbo", "medium", "small", "base", "tiny")
        return order.firstNotNullOfOrNull { id ->
            all.first { it.id == id }.takeIf { it.fits(totalRamBytes, lowRamDevice) }
        }
    }
}

/** Total physical RAM as Android reports it, or 0 if it cannot be read. */
fun totalRamBytes(context: Context): Long {
    val am = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager ?: return 0L
    return runCatching {
        ActivityManager.MemoryInfo().also { am.getMemoryInfo(it) }.totalMem
    }.getOrDefault(0L)
}

/** Android's own "this device is memory-constrained" flag (Go edition / low-RAM builds). */
fun isLowRamDevice(context: Context): Boolean {
    val am = context.getSystemService(Context.ACTIVITY_SERVICE) as? ActivityManager ?: return false
    return runCatching { am.isLowRamDevice }.getOrDefault(false)
}

/** "4.0 GB" for the RAM line in onboarding and Settings. */
fun formatRamGb(totalRamBytes: Long): String =
    if (totalRamBytes > 0L) "%.1f GB".format(totalRamBytes / (1024.0 * 1024.0 * 1024.0)) else "unknown RAM"

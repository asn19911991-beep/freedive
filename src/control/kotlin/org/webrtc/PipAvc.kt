package org.webrtc

import android.media.MediaCodecList
import android.media.MediaFormat
import android.os.Build

// The SDK's MediaCodec adapter is package-private. Its factory skips software AVC.
internal fun pipEncoders(context: EglBase.Context): VideoEncoderFactory {
    val standard = DefaultVideoEncoderFactory(context, false, false)
    if (standard.supportedCodecs.any { it.name.equals("H264", true) }) return standard
    for (codec in MediaCodecList(MediaCodecList.REGULAR_CODECS).codecInfos) {
        val software = if (Build.VERSION.SDK_INT >= 29) codec.isSoftwareOnly
            else codec.name.startsWith("OMX.google.", true) || codec.name.startsWith("c2.android.", true)
        if (!codec.isEncoder || !software || MediaFormat.MIMETYPE_VIDEO_AVC !in codec.supportedTypes) continue
        val caps = codec.getCapabilitiesForType(MediaFormat.MIMETYPE_VIDEO_AVC)
        val color = MediaCodecUtils.selectColorFormat(MediaCodecUtils.ENCODER_COLOR_FORMATS, caps) ?: continue
        val baseline = H264Utils.DEFAULT_H264_BASELINE_PROFILE_CODEC
        return object : VideoEncoderFactory {
            override fun getSupportedCodecs() = arrayOf(baseline)
            override fun createEncoder(info: VideoCodecInfo): VideoEncoder? {
                if (info.name != baseline.name || !H264Utils.isSameH264Profile(baseline.params, info.params)) return null
                return HardwareVideoEncoder(MediaCodecWrapperFactoryImpl(), codec.name, VideoCodecMimeType.H264,
                    null, color, info.params, 10, 0, BaseBitrateAdjuster(), null)
            }
        }
    }
    return standard
}

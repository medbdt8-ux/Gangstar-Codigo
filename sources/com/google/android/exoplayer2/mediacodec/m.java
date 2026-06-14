package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f23119a = new m() { // from class: com.google.android.exoplayer2.mediacodec.l
        @Override // com.google.android.exoplayer2.mediacodec.m
        public final List getDecoderInfos(String str, boolean z10, boolean z11) {
            return MediaCodecUtil.getDecoderInfos(str, z10, z11);
        }
    };

    List<MediaCodecInfo> getDecoderInfos(String str, boolean z10, boolean z11) throws MediaCodecUtil.DecoderQueryException;
}

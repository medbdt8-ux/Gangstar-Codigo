package io.bidmachine.media3.exoplayer.mediacodec;

import io.bidmachine.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f60112a = new o() { // from class: io.bidmachine.media3.exoplayer.mediacodec.m
        @Override // io.bidmachine.media3.exoplayer.mediacodec.o
        public final List getDecoderInfos(String str, boolean z10, boolean z11) {
            return MediaCodecUtil.getDecoderInfos(str, z10, z11);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f60113b = new o() { // from class: io.bidmachine.media3.exoplayer.mediacodec.n
        @Override // io.bidmachine.media3.exoplayer.mediacodec.o
        public final List getDecoderInfos(String str, boolean z10, boolean z11) {
            return o.b(str, z10, z11);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ List b(String str, boolean z10, boolean z11) {
        return MediaCodecUtil.getDecoderInfosSortedBySoftwareOnly(f60112a.getDecoderInfos(str, z10, z11));
    }

    List<MediaCodecInfo> getDecoderInfos(String str, boolean z10, boolean z11) throws MediaCodecUtil.DecoderQueryException;
}

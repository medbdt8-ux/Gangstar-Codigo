package io.bidmachine.media3.common;

import android.util.Pair;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d0 f57897a = new a();

    class a implements d0 {

        /* JADX INFO: renamed from: io.bidmachine.media3.common.d0$a$a, reason: collision with other inner class name */
        class C0829a implements s {
            C0829a() {
            }

            @Override // io.bidmachine.media3.common.s
            public /* bridge */ /* synthetic */ float getAlphaScale() {
                return super.getAlphaScale();
            }

            @Override // io.bidmachine.media3.common.s
            public /* bridge */ /* synthetic */ Pair getBackgroundFrameAnchor() {
                return super.getBackgroundFrameAnchor();
            }

            @Override // io.bidmachine.media3.common.s
            public /* bridge */ /* synthetic */ float getHdrLuminanceMultiplier() {
                return super.getHdrLuminanceMultiplier();
            }

            @Override // io.bidmachine.media3.common.s
            public /* bridge */ /* synthetic */ Pair getOverlayFrameAnchor() {
                return super.getOverlayFrameAnchor();
            }

            @Override // io.bidmachine.media3.common.s
            public /* bridge */ /* synthetic */ float getRotationDegrees() {
                return super.getRotationDegrees();
            }

            @Override // io.bidmachine.media3.common.s
            public /* bridge */ /* synthetic */ Pair getScale() {
                return super.getScale();
            }
        }

        a() {
        }

        @Override // io.bidmachine.media3.common.d0
        public io.bidmachine.media3.common.util.x getOutputSize(List<io.bidmachine.media3.common.util.x> list) {
            return list.get(0);
        }

        @Override // io.bidmachine.media3.common.d0
        public s getOverlaySettings(int i10, long j10) {
            return new C0829a();
        }
    }

    io.bidmachine.media3.common.util.x getOutputSize(List<io.bidmachine.media3.common.util.x> list);

    s getOverlaySettings(int i10, long j10);
}

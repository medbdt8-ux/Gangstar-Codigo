package io.bidmachine.media3.common;

import android.view.SurfaceView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f57900a = new h() { // from class: io.bidmachine.media3.common.g
        @Override // io.bidmachine.media3.common.h
        public final SurfaceView getDebugPreviewSurfaceView(int i10, int i11) {
            return h.lambda$static$0(i10, i11);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ SurfaceView lambda$static$0(int i10, int i11) {
        return null;
    }

    @Nullable
    SurfaceView getDebugPreviewSurfaceView(int i10, int i11);
}

package io.bidmachine.media3.exoplayer;

import android.os.Handler;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface n4 {
    j4[] createRenderers(Handler handler, io.bidmachine.media3.exoplayer.video.f0 f0Var, io.bidmachine.media3.exoplayer.audio.o oVar, b8.h hVar, x7.b bVar);

    @Nullable
    default j4 createSecondaryRenderer(j4 j4Var, Handler handler, io.bidmachine.media3.exoplayer.video.f0 f0Var, io.bidmachine.media3.exoplayer.audio.o oVar, b8.h hVar, x7.b bVar) {
        return null;
    }
}

package io.bidmachine.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public class y implements f {
    protected y() {
    }

    @Override // io.bidmachine.media3.common.util.f
    public l createHandler(Looper looper, @Nullable Handler.Callback callback) {
        return new z(new Handler(looper, callback));
    }

    @Override // io.bidmachine.media3.common.util.f
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // io.bidmachine.media3.common.util.f
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // io.bidmachine.media3.common.util.f
    public long nanoTime() {
        return System.nanoTime();
    }

    @Override // io.bidmachine.media3.common.util.f
    public void onThreadBlocked() {
    }

    @Override // io.bidmachine.media3.common.util.f
    public long uptimeMillis() {
        return SystemClock.uptimeMillis();
    }
}

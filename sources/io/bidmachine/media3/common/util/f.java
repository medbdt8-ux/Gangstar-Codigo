package io.bidmachine.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public interface f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f58065a = new y();

    l createHandler(Looper looper, @Nullable Handler.Callback callback);

    long currentTimeMillis();

    long elapsedRealtime();

    long nanoTime();

    void onThreadBlocked();

    long uptimeMillis();
}

package io.odeeo.sdk;

import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.h f76653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f76654b;

    public a(@NotNull io.odeeo.internal.h1.h odeeoSDKParameters) {
        Intrinsics.checkNotNullParameter(odeeoSDKParameters, "odeeoSDKParameters");
        this.f76653a = odeeoSDKParameters;
    }

    @NotNull
    public final io.odeeo.internal.h1.h getOdeeoSDKParameters() {
        return this.f76653a;
    }

    public final long getPauseTime() {
        return this.f76654b;
    }

    public final boolean isPauseIntervalExpired() {
        int adPauseIntervalMs = this.f76653a.getConfigManager().getGlobalConfig().getAdPauseIntervalMs();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f76654b == 0) {
            this.f76654b = SystemClock.elapsedRealtime();
        }
        return jElapsedRealtime - this.f76654b > ((long) adPauseIntervalMs);
    }

    public final void recordPauseTime() {
        this.f76654b = SystemClock.elapsedRealtime();
    }

    public final void reset() {
        this.f76654b = 0L;
    }
}

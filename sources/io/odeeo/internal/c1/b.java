package io.odeeo.internal.c1;

import androidx.work.WorkRequest;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f70755b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f70756c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f70757a;

    public static final class a {
        public a() {
        }

        public final long getAdFrequencyMillis$odeeoSdk_release() {
            return b.f70756c;
        }

        public final void setAdFrequencyMillis$odeeoSdk_release(long j10) {
            b.f70756c = j10;
        }

        public /* synthetic */ a(l lVar) {
            this();
        }
    }

    public final long a() {
        return getCurrentTime() - this.f70757a;
    }

    public long getCurrentTime() {
        return System.currentTimeMillis();
    }

    public final int getPacingDelayInSeconds$odeeoSdk_release() {
        return (int) (Math.max((f70756c - WorkRequest.MIN_BACKOFF_MILLIS) - a(), 0L) / ((long) 1000));
    }

    public final long getPacingRemainingTime$odeeoSdk_release() {
        return f70756c - a();
    }

    public final long getStartPlayingTime$odeeoSdk_release() {
        return this.f70757a;
    }

    public final boolean isPacingTimeElapsed$odeeoSdk_release() {
        long jA = a();
        return jA < 0 || jA >= f70756c;
    }

    public final void setStartPlayingTime$odeeoSdk_release(long j10) {
        this.f70757a = j10;
    }

    public final void startCountingPacingTime$odeeoSdk_release() {
        this.f70757a = getCurrentTime();
    }
}

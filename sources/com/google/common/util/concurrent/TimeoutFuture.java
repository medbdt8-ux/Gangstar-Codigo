package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.FluentFuture;
import com.ironsource.C3411b4;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
final class TimeoutFuture extends FluentFuture.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k0 f28359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ScheduledFuture f28360j;

    private static final class TimeoutFutureException extends TimeoutException {
        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            setStackTrace(new StackTraceElement[0]);
            return this;
        }

        private TimeoutFutureException(String str) {
            super(str);
        }
    }

    private static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TimeoutFuture f28361a;

        b(TimeoutFuture timeoutFuture) {
            this.f28361a = timeoutFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            k0 k0Var;
            TimeoutFuture timeoutFuture = this.f28361a;
            if (timeoutFuture == null || (k0Var = timeoutFuture.f28359i) == null) {
                return;
            }
            this.f28361a = null;
            if (k0Var.isDone()) {
                timeoutFuture.setFuture(k0Var);
                return;
            }
            try {
                ScheduledFuture scheduledFuture = timeoutFuture.f28360j;
                timeoutFuture.f28360j = null;
                String str = "Timed out";
                if (scheduledFuture != null) {
                    try {
                        long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                        if (jAbs > 10) {
                            str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                        }
                    } catch (Throwable th) {
                        timeoutFuture.setException(new TimeoutFutureException(str));
                        throw th;
                    }
                }
                timeoutFuture.setException(new TimeoutFutureException(str + ": " + k0Var));
            } finally {
                k0Var.cancel(true);
            }
        }
    }

    private TimeoutFuture(k0 k0Var) {
        this.f28359i = (k0) Preconditions.checkNotNull(k0Var);
    }

    static k0 F(k0 k0Var, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        TimeoutFuture timeoutFuture = new TimeoutFuture(k0Var);
        b bVar = new b(timeoutFuture);
        timeoutFuture.f28360j = scheduledExecutorService.schedule(bVar, j10, timeUnit);
        k0Var.addListener(bVar, MoreExecutors.directExecutor());
        return timeoutFuture;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected void m() {
        x(this.f28359i);
        ScheduledFuture scheduledFuture = this.f28360j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.f28359i = null;
        this.f28360j = null;
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected String y() {
        k0 k0Var = this.f28359i;
        ScheduledFuture scheduledFuture = this.f28360j;
        if (k0Var == null) {
            return null;
        }
        String str = "inputFuture=[" + k0Var + C3411b4.j.f36702e;
        if (scheduledFuture == null) {
            return str;
        }
        long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
        if (delay <= 0) {
            return str;
        }
        return str + ", remaining delay=[" + delay + " ms]";
    }
}

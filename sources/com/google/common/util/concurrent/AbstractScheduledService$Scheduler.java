package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractScheduledService$Scheduler {

    class a extends AbstractScheduledService$Scheduler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f28169a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f28170b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TimeUnit f28171c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(long j10, long j11, TimeUnit timeUnit) {
            super(null);
            this.f28169a = j10;
            this.f28170b = j11;
            this.f28171c = timeUnit;
        }

        public d schedule(f fVar, ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
            return new e(scheduledExecutorService.scheduleWithFixedDelay(runnable, this.f28169a, this.f28170b, this.f28171c));
        }
    }

    class b extends AbstractScheduledService$Scheduler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f28172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f28173b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ TimeUnit f28174c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(long j10, long j11, TimeUnit timeUnit) {
            super(null);
            this.f28172a = j10;
            this.f28173b = j11;
            this.f28174c = timeUnit;
        }

        public d schedule(f fVar, ScheduledExecutorService scheduledExecutorService, Runnable runnable) {
            return new e(scheduledExecutorService.scheduleAtFixedRate(runnable, this.f28172a, this.f28173b, this.f28174c));
        }
    }

    /* synthetic */ AbstractScheduledService$Scheduler(c cVar) {
        this();
    }

    public static AbstractScheduledService$Scheduler newFixedDelaySchedule(long j10, long j11, TimeUnit timeUnit) {
        Preconditions.checkNotNull(timeUnit);
        Preconditions.checkArgument(j11 > 0, "delay must be > 0, found %s", j11);
        return new a(j10, j11, timeUnit);
    }

    public static AbstractScheduledService$Scheduler newFixedRateSchedule(long j10, long j11, TimeUnit timeUnit) {
        Preconditions.checkNotNull(timeUnit);
        Preconditions.checkArgument(j11 > 0, "period must be > 0, found %s", j11);
        return new b(j10, j11, timeUnit);
    }

    private AbstractScheduledService$Scheduler() {
    }
}

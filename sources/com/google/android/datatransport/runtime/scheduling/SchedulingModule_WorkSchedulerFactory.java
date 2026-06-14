package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import e2.r;

/* JADX INFO: loaded from: classes5.dex */
public final class SchedulingModule_WorkSchedulerFactory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gc.a f20898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gc.a f20899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gc.a f20900d;

    public SchedulingModule_WorkSchedulerFactory(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4) {
        this.f20897a = aVar;
        this.f20898b = aVar2;
        this.f20899c = aVar3;
        this.f20900d = aVar4;
    }

    public static SchedulingModule_WorkSchedulerFactory create(gc.a aVar, gc.a aVar2, gc.a aVar3, gc.a aVar4) {
        return new SchedulingModule_WorkSchedulerFactory(aVar, aVar2, aVar3, aVar4);
    }

    public static r workScheduler(Context context, f2.b bVar, SchedulerConfig schedulerConfig, h2.a aVar) {
        return (r) Preconditions.checkNotNullFromProvides(b.a(context, bVar, schedulerConfig, aVar));
    }

    @Override // b2.a, gc.a
    public r get() {
        return workScheduler((Context) this.f20897a.get(), (f2.b) this.f20898b.get(), (SchedulerConfig) this.f20899c.get(), (h2.a) this.f20900d.get());
    }
}

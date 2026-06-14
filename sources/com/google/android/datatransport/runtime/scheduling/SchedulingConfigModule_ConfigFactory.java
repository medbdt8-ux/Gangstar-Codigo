package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;

/* JADX INFO: loaded from: classes5.dex */
public final class SchedulingConfigModule_ConfigFactory implements b2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f20896a;

    public SchedulingConfigModule_ConfigFactory(gc.a aVar) {
        this.f20896a = aVar;
    }

    public static SchedulerConfig config(h2.a aVar) {
        return (SchedulerConfig) Preconditions.checkNotNullFromProvides(a.a(aVar));
    }

    public static SchedulingConfigModule_ConfigFactory create(gc.a aVar) {
        return new SchedulingConfigModule_ConfigFactory(aVar);
    }

    @Override // b2.a, gc.a
    public SchedulerConfig get() {
        return config((h2.a) this.f20896a.get());
    }
}

package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import androidx.annotation.RequiresApi;
import androidx.work.WorkRequest;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.b;
import com.google.auto.value.AutoValue;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@AutoValue
public abstract class SchedulerConfig {

    @AutoValue
    public static abstract class ConfigValue {

        public static abstract class a {
            public abstract ConfigValue build();

            public abstract a setDelta(long j10);

            public abstract a setFlags(Set<Flag> set);

            public abstract a setMaxAllowedDelay(long j10);
        }

        public static a builder() {
            return new b.C0297b().setFlags(Collections.emptySet());
        }

        abstract long a();

        abstract Set b();

        abstract long c();
    }

    public enum Flag {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private h2.a f20905a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f20906b = new HashMap();

        public a addConfig(Priority priority, ConfigValue configValue) {
            this.f20906b.put(priority, configValue);
            return this;
        }

        public SchedulerConfig build() {
            if (this.f20905a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f20906b.keySet().size() < Priority.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map map = this.f20906b;
            this.f20906b = new HashMap();
            return SchedulerConfig.b(this.f20905a, map);
        }

        public a setClock(h2.a aVar) {
            this.f20905a = aVar;
            return this;
        }
    }

    private long a(int i10, long j10) {
        return (long) (Math.pow(3.0d, i10 - 1) * j10 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j10 > 1 ? j10 : 2L) * ((long) r7))));
    }

    static SchedulerConfig b(h2.a aVar, Map map) {
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.a(aVar, map);
    }

    public static a builder() {
        return new a();
    }

    private static Set e(Object... objArr) {
        return Collections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    private void f(JobInfo.Builder builder, Set set) {
        if (set.contains(Flag.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(Flag.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(Flag.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public static SchedulerConfig getDefault(h2.a aVar) {
        return builder().addConfig(Priority.DEFAULT, ConfigValue.builder().setDelta(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS).setMaxAllowedDelay(SignalManager.TWENTY_FOUR_HOURS_MILLIS).build()).addConfig(Priority.HIGHEST, ConfigValue.builder().setDelta(1000L).setMaxAllowedDelay(SignalManager.TWENTY_FOUR_HOURS_MILLIS).build()).addConfig(Priority.VERY_LOW, ConfigValue.builder().setDelta(SignalManager.TWENTY_FOUR_HOURS_MILLIS).setMaxAllowedDelay(SignalManager.TWENTY_FOUR_HOURS_MILLIS).setFlags(e(Flag.DEVICE_IDLE)).build()).setClock(aVar).build();
    }

    abstract h2.a c();

    @RequiresApi(api = 21)
    public JobInfo.Builder configureJob(JobInfo.Builder builder, Priority priority, long j10, int i10) {
        builder.setMinimumLatency(getScheduleDelay(priority, j10, i10));
        f(builder, ((ConfigValue) d().get(priority)).b());
        return builder;
    }

    abstract Map d();

    public Set<Flag> getFlags(Priority priority) {
        return ((ConfigValue) d().get(priority)).b();
    }

    public long getScheduleDelay(Priority priority, long j10, int i10) {
        long time = j10 - c().getTime();
        ConfigValue configValue = (ConfigValue) d().get(priority);
        return Math.min(Math.max(a(i10, configValue.a()), time), configValue.c());
    }
}

package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
final class b extends SchedulerConfig.ConfigValue {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f20922a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20923b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f20924c;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.scheduling.jobscheduling.b$b, reason: collision with other inner class name */
    static final class C0297b extends SchedulerConfig.ConfigValue.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f20925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f20926b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set f20927c;

        C0297b() {
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.a
        public SchedulerConfig.ConfigValue build() {
            String str = "";
            if (this.f20925a == null) {
                str = " delta";
            }
            if (this.f20926b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f20927c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new b(this.f20925a.longValue(), this.f20926b.longValue(), this.f20927c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.a
        public SchedulerConfig.ConfigValue.a setDelta(long j10) {
            this.f20925a = Long.valueOf(j10);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.a
        public SchedulerConfig.ConfigValue.a setFlags(Set<SchedulerConfig.Flag> set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f20927c = set;
            return this;
        }

        @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue.a
        public SchedulerConfig.ConfigValue.a setMaxAllowedDelay(long j10) {
            this.f20926b = Long.valueOf(j10);
            return this;
        }
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    long a() {
        return this.f20922a;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    Set b() {
        return this.f20924c;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.ConfigValue
    long c() {
        return this.f20923b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SchedulerConfig.ConfigValue)) {
            return false;
        }
        SchedulerConfig.ConfigValue configValue = (SchedulerConfig.ConfigValue) obj;
        return this.f20922a == configValue.a() && this.f20923b == configValue.c() && this.f20924c.equals(configValue.b());
    }

    public int hashCode() {
        long j10 = this.f20922a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f20923b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f20924c.hashCode();
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f20922a + ", maxAllowedDelay=" + this.f20923b + ", flags=" + this.f20924c + "}";
    }

    private b(long j10, long j11, Set set) {
        this.f20922a = j10;
        this.f20923b = j11;
        this.f20924c = set;
    }
}

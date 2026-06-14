package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.backends.CreationContextFactory_Factory;
import com.google.android.datatransport.runtime.backends.MetadataBackendRegistry_Factory;
import com.google.android.datatransport.runtime.dagger.internal.DoubleCheck;
import com.google.android.datatransport.runtime.dagger.internal.InstanceFactory;
import com.google.android.datatransport.runtime.dagger.internal.Preconditions;
import com.google.android.datatransport.runtime.n;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler_Factory;
import com.google.android.datatransport.runtime.scheduling.SchedulingConfigModule_ConfigFactory;
import com.google.android.datatransport.runtime.scheduling.SchedulingModule_WorkSchedulerFactory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader_Factory;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_DbNameFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_PackageNameFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_SchemaVersionFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.EventStoreModule_StoreConfigFactory;
import com.google.android.datatransport.runtime.scheduling.persistence.SQLiteEventStore_Factory;
import com.google.android.datatransport.runtime.scheduling.persistence.SchemaManager_Factory;
import com.google.android.datatransport.runtime.time.TimeModule_EventClockFactory;
import com.google.android.datatransport.runtime.time.TimeModule_UptimeClockFactory;

/* JADX INFO: loaded from: classes5.dex */
final class DaggerTransportRuntimeComponent {

    private static final class b implements n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f20721a;

        private b() {
        }

        @Override // com.google.android.datatransport.runtime.n.a
        public n build() {
            Preconditions.checkBuilderRequirement(this.f20721a, Context.class);
            return new c(this.f20721a);
        }

        @Override // com.google.android.datatransport.runtime.n.a
        public b setApplicationContext(Context context) {
            this.f20721a = (Context) Preconditions.checkNotNull(context);
            return this;
        }
    }

    private static final class c extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f20722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private gc.a f20723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private gc.a f20724c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private gc.a f20725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private gc.a f20726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private gc.a f20727g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private gc.a f20728h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private gc.a f20729i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private gc.a f20730j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private gc.a f20731k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private gc.a f20732l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private gc.a f20733m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private gc.a f20734n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private gc.a f20735o;

        private void i(Context context) {
            this.f20723b = DoubleCheck.provider(ExecutionModule_ExecutorFactory.create());
            b2.a aVarCreate = InstanceFactory.create(context);
            this.f20724c = aVarCreate;
            CreationContextFactory_Factory creationContextFactory_FactoryCreate = CreationContextFactory_Factory.create(aVarCreate, TimeModule_EventClockFactory.create(), TimeModule_UptimeClockFactory.create());
            this.f20725e = creationContextFactory_FactoryCreate;
            this.f20726f = DoubleCheck.provider(MetadataBackendRegistry_Factory.create(this.f20724c, creationContextFactory_FactoryCreate));
            this.f20727g = SchemaManager_Factory.create(this.f20724c, EventStoreModule_DbNameFactory.create(), EventStoreModule_SchemaVersionFactory.create());
            this.f20728h = DoubleCheck.provider(EventStoreModule_PackageNameFactory.create(this.f20724c));
            this.f20729i = DoubleCheck.provider(SQLiteEventStore_Factory.create(TimeModule_EventClockFactory.create(), TimeModule_UptimeClockFactory.create(), EventStoreModule_StoreConfigFactory.create(), this.f20727g, this.f20728h));
            SchedulingConfigModule_ConfigFactory schedulingConfigModule_ConfigFactoryCreate = SchedulingConfigModule_ConfigFactory.create(TimeModule_EventClockFactory.create());
            this.f20730j = schedulingConfigModule_ConfigFactoryCreate;
            SchedulingModule_WorkSchedulerFactory schedulingModule_WorkSchedulerFactoryCreate = SchedulingModule_WorkSchedulerFactory.create(this.f20724c, this.f20729i, schedulingConfigModule_ConfigFactoryCreate, TimeModule_UptimeClockFactory.create());
            this.f20731k = schedulingModule_WorkSchedulerFactoryCreate;
            gc.a aVar = this.f20723b;
            gc.a aVar2 = this.f20726f;
            gc.a aVar3 = this.f20729i;
            this.f20732l = DefaultScheduler_Factory.create(aVar, aVar2, schedulingModule_WorkSchedulerFactoryCreate, aVar3, aVar3);
            gc.a aVar4 = this.f20724c;
            gc.a aVar5 = this.f20726f;
            gc.a aVar6 = this.f20729i;
            this.f20733m = Uploader_Factory.create(aVar4, aVar5, aVar6, this.f20731k, this.f20723b, aVar6, TimeModule_EventClockFactory.create(), TimeModule_UptimeClockFactory.create(), this.f20729i);
            gc.a aVar7 = this.f20723b;
            gc.a aVar8 = this.f20729i;
            this.f20734n = WorkInitializer_Factory.create(aVar7, aVar8, this.f20731k, aVar8);
            this.f20735o = DoubleCheck.provider(TransportRuntime_Factory.create(TimeModule_EventClockFactory.create(), TimeModule_UptimeClockFactory.create(), this.f20732l, this.f20733m, this.f20734n));
        }

        @Override // com.google.android.datatransport.runtime.n
        f2.b d() {
            return (f2.b) this.f20729i.get();
        }

        @Override // com.google.android.datatransport.runtime.n
        TransportRuntime h() {
            return (TransportRuntime) this.f20735o.get();
        }

        private c(Context context) {
            this.f20722a = this;
            i(context);
        }
    }

    public static n.a builder() {
        return new b();
    }
}

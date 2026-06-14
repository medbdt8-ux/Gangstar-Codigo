package com.moloco.sdk.internal.ilrd;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.Init;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ilrd.c;
import com.moloco.sdk.internal.ilrd.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f48122f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f48123g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f48124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IlrdEventsRepository f48125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.f f48126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f48127d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Job f48128e;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdService$subscribe$1", f = "IlrdService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48129a;

        public b(jc.c<? super b> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(s sVar, jc.c<? super m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return e.this.new b(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48129a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<com.moloco.sdk.internal.ilrd.c> listA = e.this.a();
            e eVar = e.this;
            for (com.moloco.sdk.internal.ilrd.c cVar : listA) {
                g gVar = (g) cVar.getState().getValue();
                if (gVar instanceof g.a) {
                    MolocoLogger.warn$default(MolocoLogger.INSTANCE, "IlrdService", "Failed to subscribe to " + cVar.a() + " ILRD: " + ((g.a) gVar).b(), null, false, 12, null);
                } else if (gVar instanceof g.c) {
                    eVar.a(cVar);
                } else if (!(gVar instanceof g.b)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            return m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.IlrdService$subscribeToProvider$2$1", f = "IlrdService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48132b;

        public c(jc.c<? super c> cVar) {
            super(2, cVar);
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(c.a aVar, jc.c<? super m> cVar) {
            return ((c) create(aVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            c cVar2 = e.this.new c(cVar);
            cVar2.f48132b = obj;
            return cVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48131a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            c.a aVar = (c.a) this.f48132b;
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdService", "Revenue event: " + aVar, null, false, 12, null);
            e.this.f48125b.b(aVar);
            return m.f77947a;
        }
    }

    public e(@NotNull s scope, @NotNull final Context context, @NotNull IlrdEventsRepository eventsRepository, @NotNull final List<? extends Init.SDKInitResponse.SupportedNetworks> supportedNetworksList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventsRepository, "eventsRepository");
        Intrinsics.checkNotNullParameter(supportedNetworksList, "supportedNetworksList");
        this.f48124a = scope;
        this.f48125b = eventsRepository;
        this.f48126c = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.ilrd.i
            @Override // oc.a
            public final Object invoke() {
                return e.a(supportedNetworksList, context, this);
            }
        });
        this.f48127d = Collections.synchronizedSet(new LinkedHashSet());
    }

    public final synchronized void c() {
        Job job = this.f48128e;
        if (job == null || !job.isActive()) {
            this.f48128e = BuildersKt__Builders_commonKt.launch$default(this.f48124a, null, null, new b(null), 3, null);
        }
    }

    @Nullable
    public final com.moloco.sdk.internal.services.bidtoken.providers.p b() {
        com.moloco.sdk.internal.services.bidtoken.providers.p pVarB;
        IlrdEventsRepository ilrdEventsRepository = this.f48125b;
        ilrdEventsRepository.i();
        com.moloco.sdk.internal.ilrd.a aVarE = ilrdEventsRepository.e();
        if (aVarE != null && (pVarB = f.b(aVarE)) != null) {
            return pVarB;
        }
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, "IlrdService", "provideDataForBidToken() Session is null", null, false, 12, null);
        return null;
    }

    public final List<com.moloco.sdk.internal.ilrd.c> a() {
        return (List) this.f48126c.getValue();
    }

    public static final List a(List list, Context context, e eVar) {
        ArrayList arrayList = new ArrayList();
        if (list.contains(Init.SDKInitResponse.SupportedNetworks.MAX)) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdService", "Adding AppLovin as ILRD provider", null, false, 12, null);
            arrayList.add(new com.moloco.sdk.internal.ilrd.provider.a(context, eVar.f48124a));
        }
        if (list.contains(Init.SDKInitResponse.SupportedNetworks.LEVEL_PLAY)) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "IlrdService", "Adding IronSource as ILRD provider", null, false, 12, null);
            arrayList.add(new com.moloco.sdk.internal.ilrd.provider.b(context, eVar.f48124a));
        }
        return b0.toList(arrayList);
    }

    public final void a(com.moloco.sdk.internal.ilrd.c cVar) {
        Object objB = cVar.b();
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objB);
        if (thM8234exceptionOrNullimpl != null) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "IlrdService", "Failed to subscribe to " + cVar.a() + " ILRD: " + thM8234exceptionOrNullimpl, null, false, 12, null);
        }
        if (Result.m8237isSuccessimpl(objB)) {
            this.f48127d.add(cVar);
            FlowKt.launchIn(FlowKt.onEach(cVar.c(), new c(null)), this.f48124a);
        }
    }
}

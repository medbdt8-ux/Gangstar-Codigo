package com.moloco.sdk.internal.ilrd.provider;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.protobuf.GeneratedMessageLite;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.moloco.sdk.IlrdRequest;
import com.moloco.sdk.internal.ilrd.c;
import com.moloco.sdk.internal.ilrd.g;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.g;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.flow.m;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class b implements com.moloco.sdk.internal.ilrd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f48162h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f48163i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f48164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f48165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.ilrd.model.a f48166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.f f48167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.f f48168e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f48169f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f48170g;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.provider.b$b, reason: collision with other inner class name */
    public static final class C0600b implements ImpressionDataListener {

        /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.provider.b$b$a */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.provider.IronsourceIlrd$createCallback$1$onImpressionSuccess$1", f = "IronsourceIlrd.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48172a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f48173b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ c.a.C0597a f48174c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, c.a.C0597a c0597a, jc.c<? super a> cVar) {
                super(2, cVar);
                this.f48173b = bVar;
                this.f48174c = c0597a;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new a(this.f48173b, this.f48174c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f48172a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    l lVar = this.f48173b.f48170g;
                    c.a.C0597a c0597a = this.f48174c;
                    this.f48172a = 1;
                    if (lVar.emit(c0597a, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return kotlin.m.f77947a;
            }
        }

        public C0600b() {
        }

        public void onImpressionSuccess(ImpressionData impressionData) {
            if (CoroutineScopeKt.isActive(b.this.f48165b) && impressionData != null) {
                BuildersKt__Builders_commonKt.launch$default(b.this.f48165b, null, null, new a(b.this, b.this.a(impressionData), null), 3, null);
            }
        }
    }

    public b(@NotNull Context context, @NotNull s scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f48164a = context;
        this.f48165b = scope;
        this.f48166c = com.moloco.sdk.internal.ilrd.model.a.f48145b;
        this.f48167d = g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.ilrd.provider.e
            @Override // oc.a
            public final Object invoke() {
                return b.d(this.f48177a);
            }
        });
        this.f48168e = g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.ilrd.provider.f
            @Override // oc.a
            public final Object invoke() {
                return b.c(this.f48178a);
            }
        });
        this.f48169f = StateFlowKt.MutableStateFlow(g.c.f48136a);
        this.f48170g = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    public static final q c(b bVar) {
        return FlowKt.asSharedFlow(bVar.f48170g);
    }

    public static final u d(b bVar) {
        return FlowKt.asStateFlow(bVar.f48169f);
    }

    private final Object e() {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            Class.forName("com.ironsource.mediationsdk.impressionData.ImpressionData");
            IronSource.addImpressionDataListener(d());
            objM8231constructorimpl = Result.m8231constructorimpl(kotlin.m.f77947a);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
        return thM8234exceptionOrNullimpl == null ? Result.m8231constructorimpl(kotlin.m.f77947a) : Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    @NotNull
    public u getState() {
        return (u) this.f48167d.getValue();
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    @NotNull
    public synchronized Object b() {
        Object objE;
        try {
            objE = e();
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objE);
            if (thM8234exceptionOrNullimpl != null) {
                this.f48169f.setValue(new g.a(thM8234exceptionOrNullimpl.toString()));
            }
            if (Result.m8237isSuccessimpl(objE)) {
                this.f48169f.setValue(g.b.f48135a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return objE;
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    @NotNull
    public q c() {
        return (q) this.f48168e.getValue();
    }

    public final C0600b d() {
        return new C0600b();
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    @NotNull
    public com.moloco.sdk.internal.ilrd.model.a a() {
        return this.f48166c;
    }

    public final c.a.C0597a a(ImpressionData impressionData) {
        IlrdRequest.LevelPlayImpression.a aVarNewBuilder = IlrdRequest.LevelPlayImpression.newBuilder();
        try {
            Result.a aVar = Result.f77513a;
            String auctionId = impressionData.getAuctionId();
            Result.m8231constructorimpl(auctionId != null ? aVarNewBuilder.setAuctionId(auctionId) : null);
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        try {
            String adFormat = impressionData.getAdFormat();
            Result.m8231constructorimpl(adFormat != null ? aVarNewBuilder.setAdFormat(adFormat) : null);
        } catch (Throwable th2) {
            Result.a aVar3 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th2));
        }
        try {
            String adNetwork = impressionData.getAdNetwork();
            Result.m8231constructorimpl(adNetwork != null ? aVarNewBuilder.setNetworkName(adNetwork) : null);
        } catch (Throwable th3) {
            Result.a aVar4 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th3));
        }
        try {
            String instanceName = impressionData.getInstanceName();
            Result.m8231constructorimpl(instanceName != null ? aVarNewBuilder.setInstanceName(instanceName) : null);
        } catch (Throwable th4) {
            Result.a aVar5 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th4));
        }
        try {
            String instanceId = impressionData.getInstanceId();
            Result.m8231constructorimpl(instanceId != null ? aVarNewBuilder.setInstanceId(instanceId) : null);
        } catch (Throwable th5) {
            Result.a aVar6 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th5));
        }
        try {
            String country = impressionData.getCountry();
            Result.m8231constructorimpl(country != null ? aVarNewBuilder.setCountryCode(country) : null);
        } catch (Throwable th6) {
            Result.a aVar7 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th6));
        }
        try {
            String placement = impressionData.getPlacement();
            Result.m8231constructorimpl(placement != null ? aVarNewBuilder.setPlacement(placement) : null);
        } catch (Throwable th7) {
            Result.a aVar8 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th7));
        }
        try {
            Double revenue = impressionData.getRevenue();
            Result.m8231constructorimpl(revenue != null ? aVarNewBuilder.setRevenue(revenue.doubleValue()) : null);
        } catch (Throwable th8) {
            Result.a aVar9 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th8));
        }
        try {
            String precision = impressionData.getPrecision();
            Result.m8231constructorimpl(precision != null ? aVarNewBuilder.setPrecision(precision) : null);
        } catch (Throwable th9) {
            Result.a aVar10 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th9));
        }
        try {
            String ab2 = impressionData.getAb();
            Result.m8231constructorimpl(ab2 != null ? aVarNewBuilder.setAb(ab2) : null);
        } catch (Throwable th10) {
            Result.a aVar11 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th10));
        }
        try {
            String segmentName = impressionData.getSegmentName();
            Result.m8231constructorimpl(segmentName != null ? aVarNewBuilder.setSegmentName(segmentName) : null);
        } catch (Throwable th11) {
            Result.a aVar12 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th11));
        }
        try {
            Double lifetimeRevenue = impressionData.getLifetimeRevenue();
            Result.m8231constructorimpl(lifetimeRevenue != null ? aVarNewBuilder.setLifetimeRevenue(lifetimeRevenue.doubleValue()) : null);
        } catch (Throwable th12) {
            Result.a aVar13 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th12));
        }
        try {
            String encryptedCPM = impressionData.getEncryptedCPM();
            Result.m8231constructorimpl(encryptedCPM != null ? aVarNewBuilder.setEncryptedCpm(encryptedCPM) : null);
        } catch (Throwable th13) {
            Result.a aVar14 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th13));
        }
        try {
            String creativeId = impressionData.getCreativeId();
            Result.m8231constructorimpl(creativeId != null ? aVarNewBuilder.setCreativeId(creativeId) : null);
        } catch (Throwable th14) {
            Result.a aVar15 = Result.f77513a;
            Result.m8231constructorimpl(ResultKt.createFailure(th14));
        }
        GeneratedMessageLite generatedMessageLiteBuild = aVarNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
        return new c.a.C0597a((IlrdRequest.LevelPlayImpression) generatedMessageLiteBuild);
    }
}

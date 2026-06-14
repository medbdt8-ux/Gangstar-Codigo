package com.moloco.sdk.internal.ilrd.provider;

import android.content.Context;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.google.protobuf.GeneratedMessageLite;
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
public final class a implements com.moloco.sdk.internal.ilrd.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0598a f48148h = new C0598a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f48149i = 8;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile AppLovinCommunicatorSubscriber f48150j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f48151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f48152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.ilrd.model.a f48153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.f f48154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.f f48155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f48156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f48157g;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.provider.a$a, reason: collision with other inner class name */
    public static final class C0598a {
        public /* synthetic */ C0598a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public C0598a() {
        }
    }

    public static final class b implements AppLovinCommunicatorSubscriber {

        /* JADX INFO: renamed from: com.moloco.sdk.internal.ilrd.provider.a$b$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.ilrd.provider.ApplovinIlrd$createCallback$1$onMessageReceived$1", f = "ApplovinIlrd.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0599a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48159a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a f48160b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ c.a.b f48161c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0599a(a aVar, c.a.b bVar, jc.c<? super C0599a> cVar) {
                super(2, cVar);
                this.f48160b = aVar;
                this.f48161c = bVar;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
                return ((C0599a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                return new C0599a(this.f48160b, this.f48161c, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f48159a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    l lVar = this.f48160b.f48157g;
                    c.a.b bVar = this.f48161c;
                    this.f48159a = 1;
                    if (lVar.emit(bVar, this) == coroutine_suspended) {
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

        public b() {
        }

        @Override // com.applovin.communicator.AppLovinCommunicatorEntity
        public String getCommunicatorId() {
            return "Moloco";
        }

        @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
        public void onMessageReceived(AppLovinCommunicatorMessage message) {
            Intrinsics.checkNotNullParameter(message, "message");
            if (CoroutineScopeKt.isActive(a.this.f48152b) && Intrinsics.areEqual("max_revenue_events", message.getTopic())) {
                Bundle messageData = message.getMessageData();
                Intrinsics.checkNotNullExpressionValue(messageData, "getMessageData(...)");
                BuildersKt__Builders_commonKt.launch$default(a.this.f48152b, null, null, new C0599a(a.this, a.this.a(messageData), null), 3, null);
            }
        }
    }

    public a(@NotNull Context context, @NotNull s scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f48151a = context;
        this.f48152b = scope;
        this.f48153c = com.moloco.sdk.internal.ilrd.model.a.f48144a;
        this.f48154d = g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.ilrd.provider.c
            @Override // oc.a
            public final Object invoke() {
                return a.d(this.f48175a);
            }
        });
        this.f48155e = g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.ilrd.provider.d
            @Override // oc.a
            public final Object invoke() {
                return a.c(this.f48176a);
            }
        });
        this.f48156f = StateFlowKt.MutableStateFlow(g.c.f48136a);
        this.f48157g = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    }

    public static final q c(a aVar) {
        return FlowKt.asSharedFlow(aVar.f48157g);
    }

    public static final u d(a aVar) {
        return FlowKt.asStateFlow(aVar.f48156f);
    }

    public final Object e() {
        Object objM8231constructorimpl;
        try {
            Result.a aVar = Result.f77513a;
            int i10 = AppLovinCommunicator.f6711g;
            int i11 = AppLovinCommunicatorMessage.f6716b;
            objM8231constructorimpl = Result.m8231constructorimpl(AppLovinCommunicator.getInstance(this.f48151a));
        } catch (Throwable th) {
            Result.a aVar2 = Result.f77513a;
            objM8231constructorimpl = Result.m8231constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objM8231constructorimpl);
        if (thM8234exceptionOrNullimpl != null) {
            return Result.m8231constructorimpl(ResultKt.createFailure(thM8234exceptionOrNullimpl));
        }
        b bVarD = d();
        f48150j = bVarD;
        ((AppLovinCommunicator) objM8231constructorimpl).subscribe(bVarD, "max_revenue_events");
        return Result.m8231constructorimpl(kotlin.m.f77947a);
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    @NotNull
    public u getState() {
        return (u) this.f48154d.getValue();
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    @NotNull
    public synchronized Object b() {
        Object objE;
        try {
            objE = e();
            Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(objE);
            if (thM8234exceptionOrNullimpl != null) {
                this.f48156f.setValue(new g.a(thM8234exceptionOrNullimpl.toString()));
            }
            if (Result.m8237isSuccessimpl(objE)) {
                this.f48156f.setValue(g.b.f48135a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return objE;
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    @NotNull
    public q c() {
        return (q) this.f48155e.getValue();
    }

    public final b d() {
        return new b();
    }

    @Override // com.moloco.sdk.internal.ilrd.c
    @NotNull
    public com.moloco.sdk.internal.ilrd.model.a a() {
        return this.f48153c;
    }

    public final c.a.b a(Bundle bundle) {
        double d10 = bundle.getDouble("revenue");
        String string = bundle.getString("country_code");
        String string2 = bundle.getString("network_name");
        String string3 = bundle.getString("max_ad_unit_id");
        String string4 = bundle.getString("third_party_ad_placement_id");
        String string5 = bundle.getString("ad_format");
        String string6 = bundle.getString("user_segment");
        String string7 = bundle.getString("id");
        IlrdRequest.MaxImpression.a aVarNewBuilder = IlrdRequest.MaxImpression.newBuilder();
        aVarNewBuilder.setRevenue(d10);
        if (string != null) {
            aVarNewBuilder.setCountryCode(string);
        }
        if (string2 != null) {
            aVarNewBuilder.setNetworkName(string2);
        }
        if (string3 != null) {
            aVarNewBuilder.setMaxAdUnitId(string3);
        }
        if (string4 != null) {
            aVarNewBuilder.setThirdPartyAdPlacementId(string4);
        }
        if (string5 != null) {
            aVarNewBuilder.setAdFormat(string5);
        }
        if (string6 != null) {
            aVarNewBuilder.setUserSegment(string6);
        }
        if (string7 != null) {
            aVarNewBuilder.setId(string7);
        }
        GeneratedMessageLite generatedMessageLiteBuild = aVarNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(generatedMessageLiteBuild, "build(...)");
        return new c.a.b((IlrdRequest.MaxImpression) generatedMessageLiteBuild);
    }
}

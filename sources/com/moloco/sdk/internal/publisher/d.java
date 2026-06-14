package com.moloco.sdk.internal.publisher;

import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdErrorKt;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.service_locator.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m;
import io.bidmachine.protobuf.predictor.Predictor;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
@VisibleForTesting
public final class d implements AdLoad {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f48531p = new a(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f48532q = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final oc.l f48533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oc.l f48535c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.moloco.sdk.internal.ortb.a f48536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k0 f48537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AdFormatType f48538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.o f48539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MetricsRecorder f48540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlinx.coroutines.s f48541j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f48542k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f48543l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.moloco.sdk.internal.ortb.model.e f48544m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.moloco.sdk.acm.g f48545n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Job f48546o;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$load$2", f = "AdLoad.kt", i = {}, l = {Predictor.GetBidMachineWinRateRequest.WINRATE_MODEL_NAME_FIELD_NUMBER}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48547a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AdLoad.Listener f48550d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f48551e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, AdLoad.Listener listener, long j10, jc.c<? super b> cVar) {
            super(2, cVar);
            this.f48549c = str;
            this.f48550d = listener;
            this.f48551e = j10;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return d.this.new b(this.f48549c, this.f48550d, this.f48551e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.internal.ortb.model.d dVarG;
            com.moloco.sdk.internal.ortb.model.d dVarG2;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48547a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                d dVar = d.this;
                String str = this.f48549c;
                this.f48547a = 1;
                obj = dVar.a(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str2 = (String) obj;
            if (str2 == null) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdLoadImpl", "Could not pre-process the bid response. Failing the load() call.", null, false, 12, null);
                AdLoad.Listener listener = this.f48550d;
                if (listener != null) {
                    listener.onAdLoadFailed(MolocoAdErrorKt.createAdErrorInfo(d.this.f48534b, MolocoAdError.ErrorType.AD_BID_PARSE_ERROR));
                }
                MetricsRecorder metricsRecorder = d.this.f48540i;
                com.moloco.sdk.acm.g gVarWithTag = d.this.f48545n.withTag(com.moloco.sdk.internal.client_metrics_data.d.f47936e.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
                com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
                String strC = dVar2.c();
                MolocoAdError.ErrorType errorType = MolocoAdError.ErrorType.AD_BID_PARSE_ERROR;
                com.moloco.sdk.acm.g gVarWithTag2 = gVarWithTag.withTag(strC, String.valueOf(errorType.getErrorCode()));
                com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.f47935c;
                String strC2 = dVar3.c();
                String strName = d.this.f48538g.name();
                Locale locale = Locale.ROOT;
                String lowerCase = strName.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                metricsRecorder.recordTimerEvent(gVarWithTag2.withTag(strC2, lowerCase));
                MetricsRecorder metricsRecorder2 = d.this.f48540i;
                com.moloco.sdk.acm.c cVarWithTag = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47917n.c()).withTag(dVar2.c(), String.valueOf(errorType.getErrorCode()));
                String strC3 = dVar3.c();
                String lowerCase2 = d.this.f48538g.name().toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                metricsRecorder2.recordCountEvent(cVarWithTag.withTag(strC3, lowerCase2));
                return kotlin.m.f77947a;
            }
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.info$default(molocoLogger, "AdLoad", "Processed the bidResponse, proceeding with the load() call.", null, false, 12, null);
            q0 q0VarA = C3837g.a(this.f48550d, d.this.f48545n, d.this.f48538g, d.this.f48540i);
            if (Intrinsics.areEqual(d.this.f48543l, str2)) {
                if (d.this.isLoaded()) {
                    com.moloco.sdk.internal.ortb.model.x xVarI = null;
                    MolocoAd molocoAdCreateAdInfo$default = MolocoAdKt.createAdInfo$default(d.this.f48534b, null, null, 6, null);
                    long j10 = this.f48551e;
                    d dVar4 = d.this;
                    com.moloco.sdk.internal.ortb.model.c cVarA = dVar4.a(dVar4.f48544m);
                    q0VarA.a(molocoAdCreateAdInfo$default, j10, (cVarA == null || (dVarG2 = cVarA.g()) == null) ? null : dVarG2.i());
                    d dVar5 = d.this;
                    com.moloco.sdk.internal.ortb.model.c cVarA2 = dVar5.a(dVar5.f48544m);
                    if (cVarA2 != null && (dVarG = cVarA2.g()) != null) {
                        xVarI = dVarG.i();
                    }
                    q0VarA.a(molocoAdCreateAdInfo$default, xVarI);
                    return kotlin.m.f77947a;
                }
                Job job = d.this.f48546o;
                if (job != null && job.isActive()) {
                    MolocoLogger.info$default(molocoLogger, "AdLoad", "Already loading ad " + d.this.f48538g + ' ' + d.this.f48534b + ". Returning", null, false, 12, null);
                    return kotlin.m.f77947a;
                }
            }
            d.this.a(str2, this.f48551e, q0VarA);
            return kotlin.m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdLoadImpl", f = "AdLoad.kt", i = {0}, l = {162}, m = "processBidResponse", n = {"bidResponseJson"}, s = {"L$0"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48553b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48555d;

        public c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48553b = obj;
            this.f48555d |= Integer.MIN_VALUE;
            return d.this.a((String) null, this);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1", f = "AdLoad.kt", i = {0}, l = {183}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    public static final class C0603d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48557b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f48559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f48560e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ q0 f48561f;

        /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d$a */
        public static final class a implements m.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d f48562a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ q0 f48563b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ com.moloco.sdk.internal.ortb.model.c f48564c;

            /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1$2$onLoad$1", f = "AdLoad.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0604a extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f48565a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ d f48566b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ q0 f48567c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ com.moloco.sdk.internal.ortb.model.c f48568d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0604a(d dVar, q0 q0Var, com.moloco.sdk.internal.ortb.model.c cVar, jc.c<? super C0604a> cVar2) {
                    super(2, cVar2);
                    this.f48566b = dVar;
                    this.f48567c = q0Var;
                    this.f48568d = cVar;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
                    return ((C0604a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    return new C0604a(this.f48566b, this.f48567c, this.f48568d, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    com.moloco.sdk.internal.ortb.model.d dVarG;
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f48565a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f48566b.f48542k = true;
                    q0 q0Var = this.f48567c;
                    MolocoAd molocoAdCreateAdInfo = MolocoAdKt.createAdInfo(this.f48566b.f48534b, Boxing.boxFloat(this.f48568d.i()), this.f48568d.e());
                    d dVar = this.f48566b;
                    com.moloco.sdk.internal.ortb.model.c cVarA = dVar.a(dVar.f48544m);
                    q0Var.a(molocoAdCreateAdInfo, (cVarA == null || (dVarG = cVarA.g()) == null) ? null : dVarG.i());
                    return kotlin.m.f77947a;
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d$a$b */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1$2$onLoadError$1", f = "AdLoad.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f48569a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ d f48570b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ q0 f48571c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c f48572d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(d dVar, q0 q0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c cVar, jc.c<? super b> cVar2) {
                    super(2, cVar2);
                    this.f48570b = dVar;
                    this.f48571c = q0Var;
                    this.f48572d = cVar;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
                    return ((b) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    return new b(this.f48570b, this.f48571c, this.f48572d, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    com.moloco.sdk.internal.ortb.model.d dVarG;
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f48569a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f48570b.f48542k = false;
                    q0 q0Var = this.f48571c;
                    com.moloco.sdk.internal.s sVarA = com.moloco.sdk.internal.t.a(this.f48570b.f48534b, MolocoAdError.ErrorType.AD_LOAD_FAILED, this.f48572d);
                    d dVar = this.f48570b;
                    com.moloco.sdk.internal.ortb.model.c cVarA = dVar.a(dVar.f48544m);
                    q0Var.a(sVarA, (cVarA == null || (dVarG = cVarA.g()) == null) ? null : dVarG.i());
                    return kotlin.m.f77947a;
                }
            }

            /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.d$d$a$c */
            @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdLoadImpl$startLoadJob$1$2$onLoadTimeout$1", f = "AdLoad.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            public static final class c extends SuspendLambda implements oc.p {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public int f48573a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ d f48574b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ q0 f48575c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a f48576d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(d dVar, q0 q0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a aVar, jc.c<? super c> cVar) {
                    super(2, cVar);
                    this.f48574b = dVar;
                    this.f48575c = q0Var;
                    this.f48576d = aVar;
                }

                @Override // oc.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
                    return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                    return new c(this.f48574b, this.f48575c, this.f48576d, cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    com.moloco.sdk.internal.ortb.model.d dVarG;
                    kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                    if (this.f48573a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this.f48574b.f48542k = false;
                    q0 q0Var = this.f48575c;
                    com.moloco.sdk.internal.s sVarA = com.moloco.sdk.internal.t.a(this.f48574b.f48534b, MolocoAdError.ErrorType.AD_LOAD_TIMEOUT_ERROR, this.f48576d);
                    d dVar = this.f48574b;
                    com.moloco.sdk.internal.ortb.model.c cVarA = dVar.a(dVar.f48544m);
                    q0Var.a(sVarA, (cVarA == null || (dVarG = cVarA.g()) == null) ? null : dVarG.i());
                    return kotlin.m.f77947a;
                }
            }

            public a(d dVar, q0 q0Var, com.moloco.sdk.internal.ortb.model.c cVar) {
                this.f48562a = dVar;
                this.f48563b = q0Var;
                this.f48564c = cVar;
            }

            @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m.a
            public void a() {
                BuildersKt__Builders_commonKt.launch$default(this.f48562a.f48541j, null, null, new C0604a(this.f48562a, this.f48563b, this.f48564c, null), 3, null);
            }

            @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m.a
            public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a timeoutError) {
                Intrinsics.checkNotNullParameter(timeoutError, "timeoutError");
                BuildersKt__Builders_commonKt.launch$default(this.f48562a.f48541j, null, null, new c(this.f48562a, this.f48563b, timeoutError, null), 3, null);
            }

            @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m.a
            public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalError) {
                Intrinsics.checkNotNullParameter(internalError, "internalError");
                BuildersKt__Builders_commonKt.launch$default(this.f48562a.f48541j, null, null, new b(this.f48562a, this.f48563b, internalError, null), 3, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0603d(String str, long j10, q0 q0Var, jc.c<? super C0603d> cVar) {
            super(2, cVar);
            this.f48559d = str;
            this.f48560e = j10;
            this.f48561f = q0Var;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((C0603d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            C0603d c0603d = d.this.new C0603d(this.f48559d, this.f48560e, this.f48561f, cVar);
            c0603d.f48557b = obj;
            return c0603d;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00f6  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 295
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.d.C0603d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public d(@NotNull kotlinx.coroutines.s scope, @NotNull oc.l timeout, @NotNull String adUnitId, @NotNull oc.l recreateXenossAdLoader, @NotNull com.moloco.sdk.internal.ortb.a parseBidResponse, @NotNull k0 adLoadPreprocessor, @NotNull AdFormatType adFormatType, @NotNull com.moloco.sdk.internal.services.o webViewChecker, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(recreateXenossAdLoader, "recreateXenossAdLoader");
        Intrinsics.checkNotNullParameter(parseBidResponse, "parseBidResponse");
        Intrinsics.checkNotNullParameter(adLoadPreprocessor, "adLoadPreprocessor");
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        Intrinsics.checkNotNullParameter(webViewChecker, "webViewChecker");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f48533a = timeout;
        this.f48534b = adUnitId;
        this.f48535c = recreateXenossAdLoader;
        this.f48536e = parseBidResponse;
        this.f48537f = adLoadPreprocessor;
        this.f48538g = adFormatType;
        this.f48539h = webViewChecker;
        this.f48540i = metricsRecorder;
        this.f48541j = CoroutineScopeKt.plus(scope, com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f48545n = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47951k.c());
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public boolean isLoaded() {
        return this.f48542k;
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public void load(@NotNull String bidResponseJson, @Nullable AdLoad.Listener listener) {
        Intrinsics.checkNotNullParameter(bidResponseJson, "bidResponseJson");
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(this.f48539h.a());
        if (thM8234exceptionOrNullimpl != null) {
            MolocoLogger.INSTANCE.error("AdLoad", "WebView Error: " + thM8234exceptionOrNullimpl.getMessage(), thM8234exceptionOrNullimpl, true);
            if (listener != null) {
                listener.onAdLoadFailed(MolocoAdErrorKt.createAdErrorInfo(this.f48534b, MolocoAdError.ErrorType.AD_LOAD_WEBVIEW_FAILED));
                return;
            }
            return;
        }
        long jA = a.h.f49611a.h().a();
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "AdLoadImpl", "load() called with bidResponseJson: " + bidResponseJson, false, 4, null);
        this.f48545n.startTimer();
        MetricsRecorder metricsRecorder = this.f48540i;
        com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47915l.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.f47935c.c();
        String lowerCase = this.f48538g.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        metricsRecorder.recordCountEvent(cVar.withTag(strC, lowerCase));
        BuildersKt__Builders_commonKt.launch$default(this.f48541j, null, null, new b(bidResponseJson, listener, jA, null), 3, null);
    }

    public final com.moloco.sdk.internal.ortb.model.c a(com.moloco.sdk.internal.ortb.model.e eVar) {
        List<com.moloco.sdk.internal.ortb.model.y> listB;
        com.moloco.sdk.internal.ortb.model.y yVar;
        List<com.moloco.sdk.internal.ortb.model.c> listB2;
        if (eVar == null || (listB = eVar.b()) == null || (yVar = listB.get(0)) == null || (listB2 = yVar.b()) == null) {
            return null;
        }
        return listB2.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r5, jc.c<? super java.lang.String> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.moloco.sdk.internal.publisher.d.c
            if (r0 == 0) goto L13
            r0 = r6
            com.moloco.sdk.internal.publisher.d$c r0 = (com.moloco.sdk.internal.publisher.d.c) r0
            int r1 = r0.f48555d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48555d = r1
            goto L18
        L13:
            com.moloco.sdk.internal.publisher.d$c r0 = new com.moloco.sdk.internal.publisher.d$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f48553b
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f48555d
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f48552a
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            com.moloco.sdk.internal.publisher.k0 r6 = r4.f48537f
            r0.f48552a = r5
            r0.f48555d = r3
            java.lang.Object r6 = r6.a(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L4a
            return r6
        L4a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.d.a(java.lang.String, jc.c):java.lang.Object");
    }

    public final void a(String str, long j10, q0 q0Var) {
        Job job = this.f48546o;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f48546o = BuildersKt__Builders_commonKt.launch$default(this.f48541j, null, null, new C0603d(str, j10, q0Var, null), 3, null);
    }
}

package com.moloco.sdk.internal.publisher;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.ortb.model.C3834a;
import com.moloco.sdk.internal.publisher.u;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.moloco.sdk.service_locator.a;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class u<T extends AdShowListener> implements FullscreenAd<T>, l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f48902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.w f48903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a f48904c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f48905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m f48906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 f48907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final oc.l f48908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m0 f48909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AdFormatType f48910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 f48911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final b0 f48912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MetricsRecorder f48913m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final kotlinx.coroutines.s f48914n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final com.moloco.sdk.acm.g f48915o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.moloco.sdk.acm.g f48916p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AdLoad f48917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t f48918r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C3834a f48919s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public oc.l f48920t;

    public /* synthetic */ class a extends FunctionReferenceImpl implements oc.l {
        public a(Object obj) {
            super(1, obj, b0.class, "calculateTimeout", "calculateTimeout-5sfh64U(J)J", 0);
        }

        public final long a(long j10) {
            return ((b0) this.receiver).a(j10);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Duration.m8696boximpl(a(((Number) obj).longValue()));
        }
    }

    public /* synthetic */ class b extends FunctionReferenceImpl implements oc.l {
        public b(Object obj) {
            super(1, obj, u.class, "recreateXenossAd", "recreateXenossAd(Lcom/moloco/sdk/internal/ortb/model/Bid;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/AdLoad;", 0);
        }

        @Override // oc.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m invoke(com.moloco.sdk.internal.ortb.model.c p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            return ((u) this.receiver).b(p02);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1", f = "FullscreenAdImpl.kt", i = {}, l = {267, 269}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l f48922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ r0 f48923c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ u<T> f48924d;

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1$1", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48925a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ boolean f48926b;

            public a(jc.c<? super a> cVar) {
                super(2, cVar);
            }

            public final Object a(boolean z10, jc.c<? super Boolean> cVar) {
                return ((a) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                a aVar = new a(cVar);
                aVar.f48926b = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Boolean) obj).booleanValue(), (jc.c) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f48925a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(this.f48926b);
            }
        }

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$listenToAdDisplayState$1$1$2", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends SuspendLambda implements oc.p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48927a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public /* synthetic */ boolean f48928b;

            public b(jc.c<? super b> cVar) {
                super(2, cVar);
            }

            public final Object a(boolean z10, jc.c<? super Boolean> cVar) {
                return ((b) create(Boolean.valueOf(z10), cVar)).invokeSuspend(kotlin.m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
                b bVar = new b(cVar);
                bVar.f48928b = ((Boolean) obj).booleanValue();
                return bVar;
            }

            @Override // oc.p
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Boolean) obj).booleanValue(), (jc.c) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f48927a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!this.f48928b);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar, r0 r0Var, u<? super T> uVar, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f48922b = lVar;
            this.f48923c = r0Var;
            this.f48924d = uVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new c(this.f48922b, this.f48923c, this.f48924d, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0060  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                int r1 = r6.f48921a
                r2 = 6
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L20
                if (r1 == r4) goto L1c
                if (r1 != r3) goto L14
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5c
            L14:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1c:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L37
            L20:
                kotlin.ResultKt.throwOnFailure(r7)
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l r7 = r6.f48922b
                kotlinx.coroutines.flow.u r7 = r7.l()
                com.moloco.sdk.internal.publisher.u$c$a r1 = new com.moloco.sdk.internal.publisher.u$c$a
                r1.<init>(r5)
                r6.f48921a = r4
                java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r7, r1, r6)
                if (r7 != r0) goto L37
                return r0
            L37:
                com.moloco.sdk.internal.publisher.r0 r7 = r6.f48923c
                if (r7 == 0) goto L48
                com.moloco.sdk.internal.publisher.u<T extends com.moloco.sdk.publisher.AdShowListener> r1 = r6.f48924d
                java.lang.String r1 = com.moloco.sdk.internal.publisher.u.d(r1)
                com.moloco.sdk.publisher.MolocoAd r1 = com.moloco.sdk.publisher.MolocoAdKt.createAdInfo$default(r1, r5, r5, r2, r5)
                r7.onAdShowSuccess(r1)
            L48:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l r7 = r6.f48922b
                kotlinx.coroutines.flow.u r7 = r7.l()
                com.moloco.sdk.internal.publisher.u$c$b r1 = new com.moloco.sdk.internal.publisher.u$c$b
                r1.<init>(r5)
                r6.f48921a = r3
                java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r7, r1, r6)
                if (r7 != r0) goto L5c
                return r0
            L5c:
                com.moloco.sdk.internal.publisher.r0 r7 = r6.f48923c
                if (r7 == 0) goto L6d
                com.moloco.sdk.internal.publisher.u<T extends com.moloco.sdk.publisher.AdShowListener> r0 = r6.f48924d
                java.lang.String r0 = com.moloco.sdk.internal.publisher.u.d(r0)
                com.moloco.sdk.publisher.MolocoAd r0 = com.moloco.sdk.publisher.MolocoAdKt.createAdInfo$default(r0, r5, r5, r2, r5)
                r7.onAdHidden(r0)
            L6d:
                kotlin.m r7 = kotlin.m.f77947a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.u.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$load$1", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48929a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ u<T> f48930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AdLoad.Listener f48932d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(u<? super T> uVar, String str, AdLoad.Listener listener, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f48930b = uVar;
            this.f48931c = str;
            this.f48932d = listener;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new d(this.f48930b, this.f48931c, this.f48932d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48929a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f48930b.f48917q.load(this.f48931c, this.f48932d);
            return kotlin.m.f77947a;
        }
    }

    public static final class f implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u f48935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ r0 f48936b;

        public f(u<? super T> uVar, r0 r0Var) {
            this.f48935a = uVar;
            this.f48936b = r0Var;
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
        public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalShowError) {
            Intrinsics.checkNotNullParameter(internalShowError, "internalShowError");
            u uVar = this.f48935a;
            uVar.c(com.moloco.sdk.internal.t.a(uVar.f48905e, MolocoAdError.ErrorType.AD_SHOW_ERROR, internalShowError));
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
        public void a() {
            r0 r0Var = this.f48936b;
            if (r0Var != null) {
                r0Var.onAdClicked(MolocoAdKt.createAdInfo$default(this.f48935a.f48905e, null, null, 6, null));
            }
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.FullscreenAdImpl$show$2", f = "FullscreenAdImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class g extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48937a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T f48938b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ u<T> f48939c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(T t10, u<? super T> uVar, jc.c<? super g> cVar) {
            super(2, cVar);
            this.f48938b = t10;
            this.f48939c = uVar;
        }

        public static final e0 b(u uVar) {
            return uVar.a();
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super kotlin.m> cVar) {
            return ((g) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new g(this.f48938b, this.f48939c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48937a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar = null;
            if (this.f48938b != null) {
                m0 m0Var = this.f48939c.f48909i;
                T t10 = this.f48938b;
                com.moloco.sdk.internal.services.w wVar = this.f48939c.f48903b;
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar = this.f48939c.f48904c;
                final u<T> uVar = this.f48939c;
                oc.a aVar2 = new oc.a() { // from class: com.moloco.sdk.internal.publisher.n0
                    @Override // oc.a
                    public final Object invoke() {
                        return u.g.a(uVar);
                    }
                };
                final u<T> uVar2 = this.f48939c;
                m0Var.a(new j(t10, wVar, aVar, aVar2, new oc.a() { // from class: com.moloco.sdk.internal.publisher.o0
                    @Override // oc.a
                    public final Object invoke() {
                        return u.g.b(uVar2);
                    }
                }, this.f48939c.f48910j, this.f48939c.f48913m));
            } else {
                this.f48939c.f48909i.a((r0) null);
            }
            r0 r0VarD = this.f48939c.f48909i.d();
            if (this.f48939c.f48909i.a() instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVarA = this.f48939c.f48909i.a();
                if (wVarA instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0) {
                    lVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0) wVarA;
                }
            } else {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVarA2 = this.f48939c.f48909i.a();
                if (wVarA2 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y) {
                    lVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y) wVarA2;
                }
            }
            if (lVar == null || !this.f48939c.isLoaded()) {
                if (r0VarD != null) {
                    r0VarD.a(com.moloco.sdk.internal.t.a(this.f48939c.f48905e, MolocoAdError.ErrorType.AD_SHOW_ERROR_NOT_LOADED, com.moloco.sdk.internal.o.f48204e));
                }
                return kotlin.m.f77947a;
            }
            if (((Boolean) lVar.l().getValue()).booleanValue()) {
                if (r0VarD != null) {
                    r0VarD.a(com.moloco.sdk.internal.t.a(this.f48939c.f48905e, MolocoAdError.ErrorType.AD_SHOW_ERROR_ALREADY_DISPLAYING, com.moloco.sdk.internal.o.f48205f));
                }
                return kotlin.m.f77947a;
            }
            this.f48939c.a(lVar, r0VarD);
            if (lVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0) {
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.e0) lVar).a(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.c0(), this.f48939c.b(r0VarD));
            } else if (lVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y) {
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.y) lVar).a(this.f48939c.f48918r, this.f48939c.a(r0VarD));
            }
            return kotlin.m.f77947a;
        }

        public static final com.moloco.sdk.internal.ortb.model.x a(u uVar) {
            return uVar.c();
        }
    }

    public u(@NotNull Context context, @NotNull com.moloco.sdk.internal.services.w appLifecycleTrackerService, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a customUserEventBuilderService, @NotNull String adUnitId, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m persistentHttpRequest, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 externalLinkHandler, @NotNull oc.l generateAggregatedOptions, @NotNull m0 adDataHolder, @NotNull AdFormatType adFormatType, @NotNull com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 watermark, @NotNull b0 adCreateLoadTimeoutManager, @NotNull MetricsRecorder metricsRecorder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appLifecycleTrackerService, "appLifecycleTrackerService");
        Intrinsics.checkNotNullParameter(customUserEventBuilderService, "customUserEventBuilderService");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(persistentHttpRequest, "persistentHttpRequest");
        Intrinsics.checkNotNullParameter(externalLinkHandler, "externalLinkHandler");
        Intrinsics.checkNotNullParameter(generateAggregatedOptions, "generateAggregatedOptions");
        Intrinsics.checkNotNullParameter(adDataHolder, "adDataHolder");
        Intrinsics.checkNotNullParameter(adFormatType, "adFormatType");
        Intrinsics.checkNotNullParameter(watermark, "watermark");
        Intrinsics.checkNotNullParameter(adCreateLoadTimeoutManager, "adCreateLoadTimeoutManager");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        this.f48902a = context;
        this.f48903b = appLifecycleTrackerService;
        this.f48904c = customUserEventBuilderService;
        this.f48905e = adUnitId;
        this.f48906f = persistentHttpRequest;
        this.f48907g = externalLinkHandler;
        this.f48908h = generateAggregatedOptions;
        this.f48909i = adDataHolder;
        this.f48910j = adFormatType;
        this.f48911k = watermark;
        this.f48912l = adCreateLoadTimeoutManager;
        this.f48913m = metricsRecorder;
        kotlinx.coroutines.s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
        this.f48914n = sVarCoroutineScope;
        com.moloco.sdk.acm.g gVarStartTimerEvent = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47958r.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.f47935c.c();
        String lowerCase = adFormatType.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.f48915o = gVarStartTimerEvent.withTag(strC, lowerCase);
        this.f48917q = C3836e.a(sVarCoroutineScope, new a(adCreateLoadTimeoutManager), adUnitId, new b(this), adFormatType, a.C0624a.f49576a.b(), metricsRecorder);
        this.f48918r = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t) generateAggregatedOptions.invoke(null);
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public void destroy() {
        CoroutineScopeKt.cancel$default(this.f48914n, null, 1, null);
        a(this, null, 1, null);
        this.f48920t = null;
    }

    @Override // com.moloco.sdk.internal.publisher.l0
    public long getCreateAdObjectStartTime() {
        return this.f48912l.getCreateAdObjectStartTime();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public boolean isLoaded() {
        return this.f48917q.isLoaded();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public void load(@NotNull String bidResponseJson, @Nullable AdLoad.Listener listener) {
        Intrinsics.checkNotNullParameter(bidResponseJson, "bidResponseJson");
        this.f48913m.recordTimerEvent(this.f48915o);
        this.f48916p = this.f48913m.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47957q.c());
        BuildersKt__Builders_commonKt.launch$default(this.f48914n, null, null, new d(this, bidResponseJson, listener, null), 3, null);
    }

    @Override // com.moloco.sdk.internal.publisher.l0
    public void setCreateAdObjectStartTime(long j10) {
        this.f48912l.setCreateAdObjectStartTime(j10);
    }

    @Override // com.moloco.sdk.publisher.FullscreenAd
    public void show(@Nullable T t10) {
        com.moloco.sdk.acm.g gVar = this.f48916p;
        if (gVar != null) {
            MetricsRecorder metricsRecorder = this.f48913m;
            String strC = com.moloco.sdk.internal.client_metrics_data.d.f47935c.c();
            String lowerCase = this.f48910j.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            metricsRecorder.recordTimerEvent(gVar.withTag(strC, lowerCase));
        }
        MetricsRecorder metricsRecorder2 = this.f48913m;
        com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.B.c());
        String strC2 = com.moloco.sdk.internal.client_metrics_data.d.f47935c.c();
        String lowerCase2 = this.f48910j.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        metricsRecorder2.recordCountEvent(cVar.withTag(strC2, lowerCase2));
        BuildersKt__Builders_commonKt.launch$default(this.f48914n, null, null, new g(t10, this, null), 3, null);
    }

    @Nullable
    public final com.moloco.sdk.internal.ortb.model.x c() {
        return this.f48909i.e();
    }

    @Nullable
    public final oc.l d() {
        return this.f48920t;
    }

    @Nullable
    public final Boolean e() {
        kotlinx.coroutines.flow.u uVarK;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVarA = this.f48909i.a();
        if (wVarA == null || (uVarK = wVarA.k()) == null) {
            return null;
        }
        return (Boolean) uVarK.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(com.moloco.sdk.internal.s sVar) {
        kotlinx.coroutines.flow.u uVarL;
        m0 m0Var = this.f48909i;
        Job jobB = m0Var.b();
        if (jobB != null) {
            Job.DefaultImpls.cancel$default(jobB, (CancellationException) null, 1, (Object) null);
        }
        m0Var.a((Job) null);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVarA = this.f48909i.a();
        boolean z10 = (wVarA == null || (uVarL = wVarA.l()) == null || !((Boolean) uVarL.getValue()).booleanValue()) ? false : true;
        m0 m0Var2 = this.f48909i;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVarA2 = m0Var2.a();
        if (wVarA2 != null) {
            wVarA2.destroy();
        }
        m0Var2.a((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w) null);
        m0 m0Var3 = this.f48909i;
        r0 r0VarD = m0Var3.d();
        m0Var3.a((r0) null);
        if (sVar != null && r0VarD != null) {
            r0VarD.a(sVar);
        }
        if (z10 && r0VarD != null) {
            r0VarD.onAdHidden(MolocoAdKt.createAdInfo$default(this.f48905e, null, null, 6, null));
        }
        this.f48909i.a((com.moloco.sdk.internal.ortb.model.x) null);
        this.f48909i.a((e0) null);
    }

    @Nullable
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i b() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVarA = this.f48909i.a();
        if (wVarA != null) {
            return wVarA.getCreativeType();
        }
        return null;
    }

    public final f b(r0 r0Var) {
        return new f(this, r0Var);
    }

    public static final class e implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ u f48933a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ r0 f48934b;

        public e(u<? super T> uVar, r0 r0Var) {
            this.f48933a = uVar;
            this.f48934b = r0Var;
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0
        public void a(boolean z10) {
            String strC;
            C3834a c3834a = this.f48933a.f48919s;
            if (c3834a != null) {
                u uVar = this.f48933a;
                if (c3834a.a() && ((!z10 || c3834a.e()) && (strC = c3834a.c()) != null)) {
                    uVar.f48906f.a(strC);
                }
            }
            oc.l lVarD = this.f48933a.d();
            if (lVarD != null) {
                lVarD.invoke(Boolean.valueOf(z10));
            }
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
        public void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c internalShowError) {
            Intrinsics.checkNotNullParameter(internalShowError, "internalShowError");
            u uVar = this.f48933a;
            uVar.c(com.moloco.sdk.internal.t.a(uVar.f48905e, MolocoAdError.ErrorType.AD_SHOW_ERROR, internalShowError));
        }

        @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.f0, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
        public void a() {
            r0 r0Var = this.f48934b;
            if (r0Var != null) {
                r0Var.onAdClicked(MolocoAdKt.createAdInfo$default(this.f48933a.f48905e, null, null, 6, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.m b(com.moloco.sdk.internal.ortb.model.c cVar) {
        com.moloco.sdk.internal.ortb.model.v vVarG;
        a(this, null, 1, null);
        com.moloco.sdk.internal.ortb.model.t tVarA = cVar.g().a();
        if (tVarA != null ? Intrinsics.areEqual(tVarA.a(), Boolean.TRUE) : false) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVarA = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n.a(this.f48902a, cVar.a(), new com.moloco.sdk.internal.services.t(this.f48907g, this.f48904c), this.f48911k, this.f48913m);
            m0 m0Var = this.f48909i;
            m0Var.a(wVarA);
            com.moloco.sdk.internal.ortb.model.d dVarG = cVar.g();
            m0Var.a(dVarG != null ? dVarG.i() : null);
            m0Var.a(cVar.c() != null ? new e0(cVar.c(), Float.valueOf(cVar.i())) : null);
            return wVarA;
        }
        oc.l lVar = this.f48908h;
        com.moloco.sdk.internal.ortb.model.d dVarG2 = cVar.g();
        this.f48918r = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.t) lVar.invoke(dVarG2 != null ? dVarG2.g() : null);
        com.moloco.sdk.internal.ortb.model.d dVarG3 = cVar.g();
        this.f48919s = (dVarG3 == null || (vVarG = dVarG3.g()) == null) ? null : vVarG.a();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.w wVarA2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n.a(this.f48902a, this.f48904c, null, cVar, this.f48907g, this.f48911k, 4, null);
        m0 m0Var2 = this.f48909i;
        m0Var2.a(wVarA2);
        com.moloco.sdk.internal.ortb.model.d dVarG4 = cVar.g();
        m0Var2.a(dVarG4 != null ? dVarG4.i() : null);
        m0Var2.a(cVar.c() != null ? new e0(cVar.c(), Float.valueOf(cVar.i())) : null);
        return wVarA2;
    }

    @Nullable
    public final e0 a() {
        return this.f48909i.c();
    }

    public static /* synthetic */ void a(u uVar, com.moloco.sdk.internal.s sVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            sVar = null;
        }
        uVar.c(sVar);
    }

    public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar, r0 r0Var) {
        m0 m0Var = this.f48909i;
        Job jobB = m0Var.b();
        if (jobB != null) {
            Job.DefaultImpls.cancel$default(jobB, (CancellationException) null, 1, (Object) null);
        }
        m0Var.a(BuildersKt__Builders_commonKt.launch$default(this.f48914n, null, null, new c(lVar, r0Var, this, null), 3, null));
    }

    public final void a(@Nullable oc.l lVar) {
        this.f48920t = lVar;
    }

    public final e a(r0 r0Var) {
        return new e(this, r0Var);
    }

    public /* synthetic */ u(Context context, com.moloco.sdk.internal.services.w wVar, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a aVar, String str, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.m mVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.l0 l0Var, oc.l lVar, m0 m0Var, AdFormatType adFormatType, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.h0 h0Var, b0 b0Var, MetricsRecorder metricsRecorder, int i10, kotlin.jvm.internal.l lVar2) {
        this(context, wVar, aVar, str, mVar, l0Var, lVar, (i10 & 128) != 0 ? new m0(null, null, null, null, null, 31, null) : m0Var, adFormatType, h0Var, b0Var, metricsRecorder);
    }
}

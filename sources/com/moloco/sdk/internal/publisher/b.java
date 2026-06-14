package com.moloco.sdk.internal.publisher;

import android.content.Context;
import android.view.ViewParent;
import androidx.compose.runtime.internal.StabilityInferred;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.explorestack.protobuf.openrtb.LossReason;
import com.facebook.login.LoginLogger;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.error.b;
import com.moloco.sdk.internal.i;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.publisher.RewardedInterstitialAd;
import com.moloco.sdk.service_locator.a;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f48440f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f48441g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.flow.u f48442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.moloco.sdk.internal.services.l f48443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.moloco.sdk.internal.publisher.c f48444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final oc.l f48445d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CoroutineContext f48446e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.b$b, reason: collision with other inner class name */
    public /* synthetic */ class C0602b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f48447a;

        static {
            int[] iArr = new int[Initialization.values().length];
            try {
                iArr[Initialization.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Initialization.FAILURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f48447a = iArr;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdCreator", f = "AdCreator.kt", i = {0, 0, 0}, l = {TTAdConstant.VIDEO_INFO_CODE}, m = "awaitAdFactoryWithTimeoutOrNull", n = {"createAdType", "metricsRecorder", "awaitTimer"}, s = {"L$0", "L$1", "L$2"})
    public static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48448a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48449b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48450c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f48451d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f48453f;

        public c(jc.c<? super c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48451d = obj;
            this.f48453f |= Integer.MIN_VALUE;
            return b.this.a(null, null, null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdCreator$awaitAdFactoryWithTimeoutOrNull$2", f = "AdCreator.kt", i = {}, l = {TTAdConstant.VIDEO_INFO_CODE}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48454a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ oc.l f48455b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(oc.l lVar, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f48455b = lVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super com.moloco.sdk.internal.g> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new d(this.f48455b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48454a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                oc.l lVar = this.f48455b;
                this.f48454a = 1;
                obj = lVar.invoke(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return obj;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdCreator$createBanner$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {67}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class e extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f48459d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48460e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f48462g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f48463h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f48464i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f48465j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(MetricsRecorder metricsRecorder, String str, String str2, String str3, jc.c<? super e> cVar) {
            super(2, cVar);
            this.f48462g = metricsRecorder;
            this.f48463h = str;
            this.f48464i = str2;
            this.f48465j = str3;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return b.this.new e(this.f48462g, this.f48463h, this.f48464i, this.f48465j, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            s sVar;
            com.moloco.sdk.acm.g gVar;
            String str;
            long j10;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48460e;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar2 = s.f48892a;
                long jInvoke = b.this.f48443b.invoke();
                String strA = b.this.a();
                com.moloco.sdk.acm.g gVarWithTag = this.f48462g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47949i.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar2.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + sVar2 + " ad with adUnitId: " + this.f48463h, null, false, 12, null);
                b bVar = b.this;
                oc.l lVar = bVar.f48445d;
                MetricsRecorder metricsRecorder = this.f48462g;
                this.f48456a = sVar2;
                this.f48457b = strA;
                this.f48458c = gVarWithTag;
                this.f48459d = jInvoke;
                this.f48460e = 1;
                objA = bVar.a(lVar, sVar2, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sVar = sVar2;
                gVar = gVarWithTag;
                str = strA;
                j10 = jInvoke;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f48459d;
                com.moloco.sdk.acm.g gVar2 = (com.moloco.sdk.acm.g) this.f48458c;
                String str2 = (String) this.f48457b;
                s sVar3 = (s) this.f48456a;
                ResultKt.throwOnFailure(obj);
                gVar = gVar2;
                str = str2;
                sVar = sVar3;
                objA = obj;
            }
            com.moloco.sdk.internal.g gVar3 = (com.moloco.sdk.internal.g) objA;
            if (gVar3 != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f49575a.a();
                com.moloco.sdk.internal.services.w wVarE = a.b.f49579a.e();
                String str3 = this.f48463h;
                a.h hVar = a.h.f49611a;
                long j11 = j10;
                ViewParent viewParentB = gVar3.b(contextA, wVarE, str3, hVar.j(), hVar.f(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.f48464i), new b0(AdFormatType.BANNER, com.moloco.sdk.internal.mediators.b.a(this.f48465j), null), hVar.i(), i.c.f48017c, this.f48462g);
                if (viewParentB != null) {
                    MetricsRecorder metricsRecorder2 = this.f48462g;
                    com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47914k.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                    metricsRecorder2.recordCountEvent(cVar.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar.name()).withTag("initial_sdk_init_state", str));
                    this.f48462g.recordTimerEvent(gVar.withTag(dVar.c(), "success"));
                    if (viewParentB instanceof l0) {
                        ((l0) viewParentB).setCreateAdObjectStartTime(j11);
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + sVar + " ad with adUnitId: " + this.f48463h, null, false, 12, null);
                    return new l0.b(viewParentB);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = b.this.a(this.f48463h, str, gVar, sVar, this.f48462g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + sVar + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new l0.a(adCreateErrorA);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdCreator$createBannerTablet$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class f extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48467b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48468c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f48469d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48470e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f48472g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f48473h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f48474i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f48475j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(MetricsRecorder metricsRecorder, String str, String str2, String str3, jc.c<? super f> cVar) {
            super(2, cVar);
            this.f48472g = metricsRecorder;
            this.f48473h = str;
            this.f48474i = str2;
            this.f48475j = str3;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
            return ((f) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return b.this.new f(this.f48472g, this.f48473h, this.f48474i, this.f48475j, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            s sVar;
            com.moloco.sdk.acm.g gVar;
            String str;
            long j10;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48470e;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar2 = s.f48893b;
                long jInvoke = b.this.f48443b.invoke();
                String strA = b.this.a();
                com.moloco.sdk.acm.g gVarWithTag = this.f48472g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47949i.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar2.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + sVar2 + " ad with adUnitId: " + this.f48473h, null, false, 12, null);
                b bVar = b.this;
                oc.l lVar = bVar.f48445d;
                MetricsRecorder metricsRecorder = this.f48472g;
                this.f48466a = sVar2;
                this.f48467b = strA;
                this.f48468c = gVarWithTag;
                this.f48469d = jInvoke;
                this.f48470e = 1;
                objA = bVar.a(lVar, sVar2, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sVar = sVar2;
                gVar = gVarWithTag;
                str = strA;
                j10 = jInvoke;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f48469d;
                com.moloco.sdk.acm.g gVar2 = (com.moloco.sdk.acm.g) this.f48468c;
                String str2 = (String) this.f48467b;
                s sVar3 = (s) this.f48466a;
                ResultKt.throwOnFailure(obj);
                gVar = gVar2;
                str = str2;
                sVar = sVar3;
                objA = obj;
            }
            com.moloco.sdk.internal.g gVar3 = (com.moloco.sdk.internal.g) objA;
            if (gVar3 != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f49575a.a();
                com.moloco.sdk.internal.services.w wVarE = a.b.f49579a.e();
                String str3 = this.f48473h;
                a.h hVar = a.h.f49611a;
                long j11 = j10;
                ViewParent viewParentC = gVar3.c(contextA, wVarE, str3, hVar.j(), hVar.f(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.f48474i), new b0(AdFormatType.BANNER, com.moloco.sdk.internal.mediators.b.a(this.f48475j), null), hVar.i(), i.d.f48018c, this.f48472g);
                if (viewParentC != null) {
                    MetricsRecorder metricsRecorder2 = this.f48472g;
                    com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47914k.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                    metricsRecorder2.recordCountEvent(cVar.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar.name()).withTag("initial_sdk_init_state", str));
                    this.f48472g.recordTimerEvent(gVar.withTag(dVar.c(), "success"));
                    if (viewParentC instanceof l0) {
                        ((l0) viewParentC).setCreateAdObjectStartTime(j11);
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + sVar + " ad with adUnitId: " + this.f48473h, null, false, 12, null);
                    return new l0.b(viewParentC);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = b.this.a(this.f48473h, str, gVar, sVar, this.f48472g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + sVar + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new l0.a(adCreateErrorA);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdCreator$createInterstitial$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {261}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class g extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48477b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48478c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f48479d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48480e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f48482g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f48483h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f48484i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f48485j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(MetricsRecorder metricsRecorder, String str, String str2, String str3, jc.c<? super g> cVar) {
            super(2, cVar);
            this.f48482g = metricsRecorder;
            this.f48483h = str;
            this.f48484i = str2;
            this.f48485j = str3;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
            return ((g) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return b.this.new g(this.f48482g, this.f48483h, this.f48484i, this.f48485j, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            s sVar;
            com.moloco.sdk.acm.g gVar;
            String str;
            long j10;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48480e;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar2 = s.f48897g;
                long jInvoke = b.this.f48443b.invoke();
                String strA = b.this.a();
                com.moloco.sdk.acm.g gVarWithTag = this.f48482g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47949i.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar2.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + sVar2 + " ad with adUnitId: " + this.f48483h, null, false, 12, null);
                b bVar = b.this;
                oc.l lVar = bVar.f48445d;
                MetricsRecorder metricsRecorder = this.f48482g;
                this.f48476a = sVar2;
                this.f48477b = strA;
                this.f48478c = gVarWithTag;
                this.f48479d = jInvoke;
                this.f48480e = 1;
                objA = bVar.a(lVar, sVar2, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sVar = sVar2;
                gVar = gVarWithTag;
                str = strA;
                j10 = jInvoke;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f48479d;
                com.moloco.sdk.acm.g gVar2 = (com.moloco.sdk.acm.g) this.f48478c;
                String str2 = (String) this.f48477b;
                s sVar3 = (s) this.f48476a;
                ResultKt.throwOnFailure(obj);
                gVar = gVar2;
                str = str2;
                sVar = sVar3;
                objA = obj;
            }
            com.moloco.sdk.internal.g gVar3 = (com.moloco.sdk.internal.g) objA;
            if (gVar3 != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f49575a.a();
                com.moloco.sdk.internal.services.w wVarE = a.b.f49579a.e();
                String str3 = this.f48483h;
                a.h hVar = a.h.f49611a;
                long j11 = j10;
                InterstitialAd interstitialAdA = gVar3.a(contextA, wVarE, str3, hVar.j(), hVar.f(), a.i.f49618a.c(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.f48484i), new b0(AdFormatType.INTERSTITIAL, com.moloco.sdk.internal.mediators.b.b(this.f48485j), null), this.f48482g);
                if (interstitialAdA != null) {
                    MetricsRecorder metricsRecorder2 = this.f48482g;
                    com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47914k.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                    metricsRecorder2.recordCountEvent(cVar.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar.name()).withTag("initial_sdk_init_state", str.toString()));
                    this.f48482g.recordTimerEvent(gVar.withTag(dVar.c(), "success"));
                    if (interstitialAdA instanceof l0) {
                        ((l0) interstitialAdA).setCreateAdObjectStartTime(j11);
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + sVar + " ad with adUnitId: " + this.f48483h, null, false, 12, null);
                    return new l0.b(interstitialAdA);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = b.this.a(this.f48483h, str, gVar, sVar, this.f48482g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + sVar + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new l0.a(adCreateErrorA);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdCreator$createMREC$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {167}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class h extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f48489d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48490e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f48492g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f48493h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f48494i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f48495j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(MetricsRecorder metricsRecorder, String str, String str2, String str3, jc.c<? super h> cVar) {
            super(2, cVar);
            this.f48492g = metricsRecorder;
            this.f48493h = str;
            this.f48494i = str2;
            this.f48495j = str3;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
            return ((h) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return b.this.new h(this.f48492g, this.f48493h, this.f48494i, this.f48495j, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            s sVar;
            com.moloco.sdk.acm.g gVar;
            String str;
            long j10;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48490e;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar2 = s.f48894c;
                long jA = b.this.f48443b.a();
                String strA = b.this.a();
                com.moloco.sdk.acm.g gVarWithTag = this.f48492g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47949i.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar2.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + sVar2 + " ad with adUnitId: " + this.f48493h, null, false, 12, null);
                b bVar = b.this;
                oc.l lVar = bVar.f48445d;
                MetricsRecorder metricsRecorder = this.f48492g;
                this.f48486a = sVar2;
                this.f48487b = strA;
                this.f48488c = gVarWithTag;
                this.f48489d = jA;
                this.f48490e = 1;
                objA = bVar.a(lVar, sVar2, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sVar = sVar2;
                gVar = gVarWithTag;
                str = strA;
                j10 = jA;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f48489d;
                com.moloco.sdk.acm.g gVar2 = (com.moloco.sdk.acm.g) this.f48488c;
                String str2 = (String) this.f48487b;
                s sVar3 = (s) this.f48486a;
                ResultKt.throwOnFailure(obj);
                gVar = gVar2;
                str = str2;
                sVar = sVar3;
                objA = obj;
            }
            com.moloco.sdk.internal.g gVar3 = (com.moloco.sdk.internal.g) objA;
            if (gVar3 != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f49575a.a();
                com.moloco.sdk.internal.services.w wVarE = a.b.f49579a.e();
                String str3 = this.f48493h;
                a.h hVar = a.h.f49611a;
                long j11 = j10;
                ViewParent viewParentA = gVar3.a(contextA, wVarE, str3, hVar.j(), hVar.f(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.f48494i), new b0(AdFormatType.MREC, com.moloco.sdk.internal.mediators.b.a(this.f48495j), null), hVar.i(), i.b.f48016c, this.f48492g);
                if (viewParentA != null) {
                    MetricsRecorder metricsRecorder2 = this.f48492g;
                    com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47914k.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                    metricsRecorder2.recordCountEvent(cVar.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar.name()).withTag("initial_sdk_init_state", str.toString()));
                    this.f48492g.recordTimerEvent(gVar.withTag(dVar.c(), "success"));
                    if (viewParentA instanceof l0) {
                        ((l0) viewParentA).setCreateAdObjectStartTime(j11);
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + sVar + " ad with adUnitId: " + this.f48493h, null, false, 12, null);
                    return new l0.b(viewParentA);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = b.this.a(this.f48493h, str, gVar, sVar, this.f48492g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + sVar + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new l0.a(adCreateErrorA);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdCreator$createNativeAd$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class i extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48498c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f48499d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48500e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f48502g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f48503h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f48504i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f48505j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(MetricsRecorder metricsRecorder, String str, String str2, String str3, jc.c<? super i> cVar) {
            super(2, cVar);
            this.f48502g = metricsRecorder;
            this.f48503h = str;
            this.f48504i = str2;
            this.f48505j = str3;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
            return ((i) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return b.this.new i(this.f48502g, this.f48503h, this.f48504i, this.f48505j, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            s sVar;
            com.moloco.sdk.acm.g gVar;
            String str;
            long j10;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48500e;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar2 = s.f48895e;
                long jA = b.this.f48443b.a();
                String strA = b.this.a();
                com.moloco.sdk.acm.g gVarWithTag = this.f48502g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47949i.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar2.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + sVar2 + " ad with adUnitId: " + this.f48503h, null, false, 12, null);
                b bVar = b.this;
                oc.l lVar = bVar.f48445d;
                MetricsRecorder metricsRecorder = this.f48502g;
                this.f48496a = sVar2;
                this.f48497b = strA;
                this.f48498c = gVarWithTag;
                this.f48499d = jA;
                this.f48500e = 1;
                objA = bVar.a(lVar, sVar2, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sVar = sVar2;
                gVar = gVarWithTag;
                str = strA;
                j10 = jA;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f48499d;
                com.moloco.sdk.acm.g gVar2 = (com.moloco.sdk.acm.g) this.f48498c;
                String str2 = (String) this.f48497b;
                s sVar3 = (s) this.f48496a;
                ResultKt.throwOnFailure(obj);
                gVar = gVar2;
                str = str2;
                sVar = sVar3;
                objA = obj;
            }
            com.moloco.sdk.internal.g gVar3 = (com.moloco.sdk.internal.g) objA;
            if (gVar3 != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f49575a.a();
                com.moloco.sdk.internal.services.w wVarE = a.b.f49579a.e();
                com.moloco.sdk.internal.services.d0 d0VarI = a.e.f49592a.i();
                String str3 = this.f48503h;
                a.h hVar = a.h.f49611a;
                long j11 = j10;
                NativeAd nativeAdA = gVar3.a(contextA, wVarE, d0VarI, str3, hVar.j(), hVar.f(), a.i.f49618a.c(), hVar.i(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.f48504i), new b0(AdFormatType.NATIVE, com.moloco.sdk.internal.mediators.b.c(this.f48505j), null), hVar.h(), this.f48502g);
                if (nativeAdA != null) {
                    MetricsRecorder metricsRecorder2 = this.f48502g;
                    com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47914k.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                    metricsRecorder2.recordCountEvent(cVar.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar.name()).withTag("initial_sdk_init_state", str.toString()));
                    this.f48502g.recordTimerEvent(gVar.withTag(dVar.c(), "success"));
                    if (nativeAdA instanceof l0) {
                        ((l0) nativeAdA).setCreateAdObjectStartTime(j11);
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + sVar + " ad with adUnitId: " + this.f48503h, null, false, 12, null);
                    return new l0.b(nativeAdA);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = b.this.a(this.f48503h, str, gVar, sVar, this.f48502g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + sVar + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new l0.a(adCreateErrorA);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.AdCreator$createRewardedInterstitial$2", f = "AdCreator.kt", i = {0, 0, 0, 0}, l = {308}, m = "invokeSuspend", n = {"adType", "isSdkInitialized", "createTimerEvent", "createAdTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
    public static final class j extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48507b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48508c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f48509d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48510e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ MetricsRecorder f48512g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ String f48513h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f48514i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ String f48515j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(MetricsRecorder metricsRecorder, String str, String str2, String str3, jc.c<? super j> cVar) {
            super(2, cVar);
            this.f48512g = metricsRecorder;
            this.f48513h = str;
            this.f48514i = str2;
            this.f48515j = str3;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super com.moloco.sdk.internal.l0> cVar) {
            return ((j) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return b.this.new j(this.f48512g, this.f48513h, this.f48514i, this.f48515j, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objA;
            s sVar;
            com.moloco.sdk.acm.g gVar;
            String str;
            long j10;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48510e;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                s sVar2 = s.f48898h;
                long jInvoke = b.this.f48443b.invoke();
                String strA = b.this.a();
                com.moloco.sdk.acm.g gVarWithTag = this.f48512g.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47949i.c()).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar2.name()).withTag("initial_sdk_init_state", strA);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Creating " + sVar2 + " ad with adUnitId: " + this.f48513h, null, false, 12, null);
                b bVar = b.this;
                oc.l lVar = bVar.f48445d;
                MetricsRecorder metricsRecorder = this.f48512g;
                this.f48506a = sVar2;
                this.f48507b = strA;
                this.f48508c = gVarWithTag;
                this.f48509d = jInvoke;
                this.f48510e = 1;
                objA = bVar.a(lVar, sVar2, metricsRecorder, this);
                if (objA == coroutine_suspended) {
                    return coroutine_suspended;
                }
                sVar = sVar2;
                gVar = gVarWithTag;
                str = strA;
                j10 = jInvoke;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j10 = this.f48509d;
                com.moloco.sdk.acm.g gVar2 = (com.moloco.sdk.acm.g) this.f48508c;
                String str2 = (String) this.f48507b;
                s sVar3 = (s) this.f48506a;
                ResultKt.throwOnFailure(obj);
                gVar = gVar2;
                str = str2;
                sVar = sVar3;
                objA = obj;
            }
            com.moloco.sdk.internal.g gVar3 = (com.moloco.sdk.internal.g) objA;
            if (gVar3 != null) {
                Context contextA = com.moloco.sdk.service_locator.a.f49575a.a();
                com.moloco.sdk.internal.services.w wVarE = a.b.f49579a.e();
                String str3 = this.f48513h;
                a.h hVar = a.h.f49611a;
                long j11 = j10;
                RewardedInterstitialAd rewardedInterstitialAdB = gVar3.b(contextA, wVarE, str3, hVar.j(), hVar.f(), a.i.f49618a.c(), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.A(this.f48514i), new b0(AdFormatType.REWARDED, com.moloco.sdk.internal.mediators.b.b(this.f48515j), null), this.f48512g);
                if (rewardedInterstitialAdB != null) {
                    MetricsRecorder metricsRecorder2 = this.f48512g;
                    com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47914k.c());
                    com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
                    metricsRecorder2.recordCountEvent(cVar.withTag(dVar.c(), "success").withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar.name()).withTag("initial_sdk_init_state", str));
                    this.f48512g.recordTimerEvent(gVar.withTag(dVar.c(), "success"));
                    if (rewardedInterstitialAdB instanceof l0) {
                        ((l0) rewardedInterstitialAdB).setCreateAdObjectStartTime(j11);
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "AdCreator", "Created " + sVar + " ad with adUnitId: " + this.f48513h, null, false, 12, null);
                    return new l0.b(rewardedInterstitialAdB);
                }
            }
            MolocoAdError.AdCreateError adCreateErrorA = b.this.a(this.f48513h, str, gVar, sVar, this.f48512g);
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "AdCreator", "Failed to create " + sVar + " with reason: " + adCreateErrorA, null, false, 12, null);
            return new l0.a(adCreateErrorA);
        }
    }

    public b(@NotNull kotlinx.coroutines.flow.u initializationState, @NotNull com.moloco.sdk.internal.services.l timeProviderService, @NotNull com.moloco.sdk.internal.publisher.c adCreatorConfiguration, @NotNull oc.l awaitAdFactory) {
        Intrinsics.checkNotNullParameter(initializationState, "initializationState");
        Intrinsics.checkNotNullParameter(timeProviderService, "timeProviderService");
        Intrinsics.checkNotNullParameter(adCreatorConfiguration, "adCreatorConfiguration");
        Intrinsics.checkNotNullParameter(awaitAdFactory, "awaitAdFactory");
        this.f48442a = initializationState;
        this.f48443b = timeProviderService;
        this.f48444c = adCreatorConfiguration;
        this.f48445d = awaitAdFactory;
        this.f48446e = com.moloco.sdk.internal.scheduling.b.a().getDefault();
    }

    @Nullable
    public final Object d(@NotNull String str, @NotNull String str2, @NotNull MetricsRecorder metricsRecorder, @Nullable String str3, @NotNull jc.c<? super com.moloco.sdk.internal.l0> cVar) {
        return BuildersKt.withContext(this.f48446e, new h(metricsRecorder, str2, str3, str, null), cVar);
    }

    @Nullable
    public final Object e(@NotNull String str, @NotNull String str2, @NotNull MetricsRecorder metricsRecorder, @Nullable String str3, @NotNull jc.c<? super com.moloco.sdk.internal.l0> cVar) {
        return BuildersKt.withContext(this.f48446e, new i(metricsRecorder, str2, str3, str, null), cVar);
    }

    @Nullable
    public final Object f(@NotNull String str, @NotNull String str2, @NotNull MetricsRecorder metricsRecorder, @Nullable String str3, @NotNull jc.c<? super com.moloco.sdk.internal.l0> cVar) {
        return BuildersKt.withContext(this.f48446e, new j(metricsRecorder, str2, str3, str, null), cVar);
    }

    public static /* synthetic */ Object d(b bVar, String str, String str2, MetricsRecorder metricsRecorder, String str3, jc.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return bVar.d(str, str2, metricsRecorder, str3, cVar);
    }

    public static /* synthetic */ Object e(b bVar, String str, String str2, MetricsRecorder metricsRecorder, String str3, jc.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return bVar.e(str, str2, metricsRecorder, str3, cVar);
    }

    public static /* synthetic */ Object f(b bVar, String str, String str2, MetricsRecorder metricsRecorder, String str3, jc.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return bVar.f(str, str2, metricsRecorder, str3, cVar);
    }

    @Nullable
    public final Object b(@NotNull String str, @NotNull String str2, @NotNull MetricsRecorder metricsRecorder, @Nullable String str3, @NotNull jc.c<? super com.moloco.sdk.internal.l0> cVar) {
        return BuildersKt.withContext(this.f48446e, new f(metricsRecorder, str2, str3, str, null), cVar);
    }

    @Nullable
    public final Object c(@NotNull String str, @NotNull String str2, @NotNull MetricsRecorder metricsRecorder, @Nullable String str3, @NotNull jc.c<? super com.moloco.sdk.internal.l0> cVar) {
        return BuildersKt.withContext(this.f48446e, new g(metricsRecorder, str2, str3, str, null), cVar);
    }

    public static /* synthetic */ Object b(b bVar, String str, String str2, MetricsRecorder metricsRecorder, String str3, jc.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return bVar.b(str, str2, metricsRecorder, str3, cVar);
    }

    public static /* synthetic */ Object c(b bVar, String str, String str2, MetricsRecorder metricsRecorder, String str3, jc.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return bVar.c(str, str2, metricsRecorder, str3, cVar);
    }

    @Nullable
    public final Object a(@NotNull String str, @NotNull String str2, @NotNull MetricsRecorder metricsRecorder, @Nullable String str3, @NotNull jc.c<? super com.moloco.sdk.internal.l0> cVar) {
        return BuildersKt.withContext(this.f48446e, new e(metricsRecorder, str2, str3, str, null), cVar);
    }

    public static /* synthetic */ Object a(b bVar, String str, String str2, MetricsRecorder metricsRecorder, String str3, jc.c cVar, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        return bVar.a(str, str2, metricsRecorder, str3, (jc.c<? super com.moloco.sdk.internal.l0>) cVar);
    }

    public final MolocoAdError.AdCreateError a(String str, String str2, com.moloco.sdk.acm.g gVar, s sVar, MetricsRecorder metricsRecorder) {
        com.moloco.sdk.acm.c cVar = new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47914k.c());
        com.moloco.sdk.internal.client_metrics_data.d dVar = com.moloco.sdk.internal.client_metrics_data.d.f47936e;
        com.moloco.sdk.acm.c cVarWithTag = cVar.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE).withTag("initial_sdk_init_state", str2).withTag(com.moloco.sdk.internal.client_metrics_data.d.f47935c.c(), sVar.name());
        Initialization initialization = (Initialization) this.f48442a.getValue();
        int i10 = initialization == null ? -1 : C0602b.f48447a[initialization.ordinal()];
        if (i10 == -1) {
            com.moloco.sdk.internal.error.b bVarF = a.b.f49579a.f();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("CREATE_");
            String upperCase = sVar.name().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            sb2.append(upperCase);
            sb2.append("_AD_FAILED_SDK_INIT_NOT_COMPLETED");
            b.a.a(bVarF, sb2.toString(), null, 2, null);
            com.moloco.sdk.acm.g gVarWithTag = gVar.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar2 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
            metricsRecorder.recordTimerEvent(gVarWithTag.withTag(dVar2.c(), "sdk_init_not_completed"));
            metricsRecorder.recordCountEvent(cVarWithTag.withTag(dVar2.c(), "sdk_init_not_completed"));
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AdCreator", "Cannot retrieve AdFactory as SDK init was not called or not completed", null, false, 12, null);
            return MolocoAdError.AdCreateError.SDK_INIT_WAS_NOT_COMPLETED;
        }
        if (i10 == 1) {
            b.a.a(a.b.f49579a.f(), "UNABLE_TO_CREATE_AD", null, 2, null);
            com.moloco.sdk.acm.g gVarWithTag2 = gVar.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar3 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
            metricsRecorder.recordTimerEvent(gVarWithTag2.withTag(dVar3.c(), "unable_to_create_ad"));
            metricsRecorder.recordCountEvent(cVarWithTag.withTag(dVar3.c(), "unable_to_create_ad"));
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AdCreator", "Could not find the adUnitId that was requested for load: " + str, null, false, 12, null);
            return MolocoAdError.AdCreateError.UNABLE_TO_CREATE_AD;
        }
        if (i10 == 2) {
            com.moloco.sdk.internal.error.b bVarF2 = a.b.f49579a.f();
            StringBuilder sb3 = new StringBuilder();
            sb3.append("CREATE_");
            String upperCase2 = sVar.name().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            sb3.append(upperCase2);
            sb3.append("_AD_FAILED_SDK_INIT_FAILED");
            b.a.a(bVarF2, sb3.toString(), null, 2, null);
            com.moloco.sdk.acm.g gVarWithTag3 = gVar.withTag(dVar.c(), LoginLogger.EVENT_EXTRAS_FAILURE);
            com.moloco.sdk.internal.client_metrics_data.d dVar4 = com.moloco.sdk.internal.client_metrics_data.d.f47934b;
            metricsRecorder.recordTimerEvent(gVarWithTag3.withTag(dVar4.c(), "sdk_init_failed"));
            metricsRecorder.recordCountEvent(cVarWithTag.withTag(dVar4.c(), "sdk_init_failed"));
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "AdCreator", "Cannot create AdFactory as SDK init was failure", null, false, 12, null);
            return MolocoAdError.AdCreateError.SDK_INIT_FAILED;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    @android.annotation.SuppressLint({"RestrictedApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(oc.l r19, com.moloco.sdk.internal.publisher.s r20, com.moloco.sdk.acm.recorder.MetricsRecorder r21, jc.c<? super com.moloco.sdk.internal.g> r22) {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.b.a(oc.l, com.moloco.sdk.internal.publisher.s, com.moloco.sdk.acm.recorder.MetricsRecorder, jc.c):java.lang.Object");
    }

    public final String a() {
        String strName;
        Initialization initialization = (Initialization) this.f48442a.getValue();
        if (initialization != null && (strName = initialization.name()) != null) {
            String lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                return lowerCase;
            }
        }
        return "not_invoked_or_in_progress";
    }
}

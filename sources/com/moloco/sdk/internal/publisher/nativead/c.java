package com.moloco.sdk.internal.publisher.nativead;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.ortb.model.x;
import com.moloco.sdk.internal.publisher.b0;
import com.moloco.sdk.internal.publisher.nativead.model.a;
import com.moloco.sdk.internal.publisher.o;
import com.moloco.sdk.internal.publisher.q0;
import com.moloco.sdk.internal.s;
import com.moloco.sdk.internal.services.l;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.MolocoAdKt;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.predictor.Predictor;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.BuildersKt;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f48693k = new a(null);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f48694l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f48695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f48697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moloco.sdk.internal.publisher.nativead.parser.a f48698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b0 f48699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MetricsRecorder f48700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f48701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AdFormatType f48702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.moloco.sdk.acm.g f48703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.moloco.sdk.internal.scheduling.a f48704j;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        public a() {
        }
    }

    @StabilityInferred(parameters = 0)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.moloco.sdk.internal.ortb.model.c f48705a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final com.moloco.sdk.internal.publisher.nativead.model.a f48706b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final com.moloco.sdk.internal.publisher.nativead.model.d f48707c;

        public b(@NotNull com.moloco.sdk.internal.ortb.model.c bid, @NotNull com.moloco.sdk.internal.publisher.nativead.model.a ortbResponse, @NotNull com.moloco.sdk.internal.publisher.nativead.model.d preparedAssets) {
            Intrinsics.checkNotNullParameter(bid, "bid");
            Intrinsics.checkNotNullParameter(ortbResponse, "ortbResponse");
            Intrinsics.checkNotNullParameter(preparedAssets, "preparedAssets");
            this.f48705a = bid;
            this.f48706b = ortbResponse;
            this.f48707c = preparedAssets;
        }

        @NotNull
        public final com.moloco.sdk.internal.ortb.model.c a() {
            return this.f48705a;
        }

        @NotNull
        public final com.moloco.sdk.internal.publisher.nativead.model.a b() {
            return this.f48706b;
        }

        @NotNull
        public final com.moloco.sdk.internal.publisher.nativead.model.d c() {
            return this.f48707c;
        }

        @NotNull
        public final com.moloco.sdk.internal.ortb.model.c d() {
            return this.f48705a;
        }

        @NotNull
        public final com.moloco.sdk.internal.publisher.nativead.model.a e() {
            return this.f48706b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f48705a, bVar.f48705a) && Intrinsics.areEqual(this.f48706b, bVar.f48706b) && Intrinsics.areEqual(this.f48707c, bVar.f48707c);
        }

        @NotNull
        public final com.moloco.sdk.internal.publisher.nativead.model.d f() {
            return this.f48707c;
        }

        public int hashCode() {
            return (((this.f48705a.hashCode() * 31) + this.f48706b.hashCode()) * 31) + this.f48707c.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoadedNativeAd(bid=" + this.f48705a + ", ortbResponse=" + this.f48706b + ", preparedAssets=" + this.f48707c + ')';
        }

        @NotNull
        public final b a(@NotNull com.moloco.sdk.internal.ortb.model.c bid, @NotNull com.moloco.sdk.internal.publisher.nativead.model.a ortbResponse, @NotNull com.moloco.sdk.internal.publisher.nativead.model.d preparedAssets) {
            Intrinsics.checkNotNullParameter(bid, "bid");
            Intrinsics.checkNotNullParameter(ortbResponse, "ortbResponse");
            Intrinsics.checkNotNullParameter(preparedAssets, "preparedAssets");
            return new b(bid, ortbResponse, preparedAssets);
        }

        public static /* synthetic */ b a(b bVar, com.moloco.sdk.internal.ortb.model.c cVar, com.moloco.sdk.internal.publisher.nativead.model.a aVar, com.moloco.sdk.internal.publisher.nativead.model.d dVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                cVar = bVar.f48705a;
            }
            if ((i10 & 2) != 0) {
                aVar = bVar.f48706b;
            }
            if ((i10 & 4) != 0) {
                dVar = bVar.f48707c;
            }
            return bVar.a(cVar, aVar, dVar);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.nativead.c$c, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0, 0, 0}, l = {239}, m = "fetchAssets-8Mi8wO0", n = {"this", "adType", "nativeAdPrepareTime"}, s = {"L$0", "L$1", "L$2"})
    public static final class C0607c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f48711d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f48713f;

        public C0607c(jc.c<? super C0607c> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48711d = obj;
            this.f48713f |= Integer.MIN_VALUE;
            return c.this.a((com.moloco.sdk.internal.publisher.nativead.model.a) null, 0L, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$fireAdLoadFailedEventOnUiThread$2", f = "NativeAdLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q0 f48715b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ s f48716c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ x f48717d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(q0 q0Var, s sVar, x xVar, jc.c<? super d> cVar) {
            super(2, cVar);
            this.f48715b = q0Var;
            this.f48716c = sVar;
            this.f48717d = xVar;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super m> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return new d(this.f48715b, this.f48716c, this.f48717d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f48714a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f48715b.a(this.f48716c, this.f48717d);
            return m.f77947a;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0, 0, 0, 1, 2}, l = {189, 202, 209}, m = "handleAssetsFetching-yxL6bBk", n = {"this", "sdkEvents", "adLoadTracker", "timeoutError", "error"}, s = {"L$0", "L$1", "L$2", "L$0", "L$0"})
    public static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48720c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f48721d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f48723f;

        public e(jc.c<? super e> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48721d = obj;
            this.f48723f |= Integer.MIN_VALUE;
            Object objA = c.this.a((x) null, (com.moloco.sdk.internal.publisher.nativead.model.a) null, (q0) null, 0L, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$handleAssetsFetching$result$1", f = "NativeAdLoader.kt", i = {}, l = {FacebookRequestErrorClassification.EC_INVALID_TOKEN}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48724a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.internal.publisher.nativead.model.a f48726c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ long f48727d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(com.moloco.sdk.internal.publisher.nativead.model.a aVar, long j10, jc.c<? super f> cVar) {
            super(2, cVar);
            this.f48726c = aVar;
            this.f48727d = j10;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super l0> cVar) {
            return ((f) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return c.this.new f(this.f48726c, this.f48727d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f48724a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                c cVar = c.this;
                com.moloco.sdk.internal.publisher.nativead.model.a aVar = this.f48726c;
                long j10 = this.f48727d;
                this.f48724a = 1;
                obj = cVar.a(aVar, j10, this);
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

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0, 0, 0, 1}, l = {143, 159}, m = "handleBidParsing-BWLJW6A", n = {"this", "acmLoadTimerEvent", "adLoadTracker", "it"}, s = {"L$0", "L$1", "L$2", "L$0"})
    public static final class g extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f48731d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f48733f;

        public g(jc.c<? super g> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48731d = obj;
            this.f48733f |= Integer.MIN_VALUE;
            Object objA = c.this.a((String) null, (com.moloco.sdk.acm.g) null, (q0) null, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {0}, l = {175}, m = "handleOrtbParsing-BWLJW6A", n = {"result"}, s = {"L$0"})
    public static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f48734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48736c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48738e;

        public h(jc.c<? super h> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48736c = obj;
            this.f48738e |= Integer.MIN_VALUE;
            Object objA = c.this.a((String) null, (x) null, (q0) null, this);
            return objA == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objA : Result.m8230boximpl(objA);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {}, l = {Predictor.GetBidMachineWinRateRequest.WINRATE_MODEL_NAME_FIELD_NUMBER}, m = "load-BWLJW6A", n = {}, s = {})
    public static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f48739a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48741c;

        public i(jc.c<? super i> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48739a = obj;
            this.f48741c |= Integer.MIN_VALUE;
            Object objB = c.this.b(null, null, null, this);
            return objB == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objB : Result.m8230boximpl(objB);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$load$2", f = "NativeAdLoader.kt", i = {0, 1, 1, 2, 2, 3, 3}, l = {111, Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, 126, Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE}, m = "invokeSuspend", n = {"adLoadStartTimeMs", "bid", "adLoadStartTimeMs", "bid", "adLoadStartTimeMs", "bid", "ortbResponse"}, s = {"J$0", "L$0", "J$0", "L$0", "J$0", "L$0", "L$1"})
    public static final class j extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f48742a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f48743b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f48744c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48745d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.moloco.sdk.acm.g f48747f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f48748g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ q0 f48749h;

        @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader$load$2$1", f = "NativeAdLoader.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48750a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ q0 f48751b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ c f48752c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final /* synthetic */ com.moloco.sdk.internal.ortb.model.c f48753d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final /* synthetic */ long f48754e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(q0 q0Var, c cVar, com.moloco.sdk.internal.ortb.model.c cVar2, long j10, jc.c<? super a> cVar3) {
                super(2, cVar3);
                this.f48751b = q0Var;
                this.f48752c = cVar;
                this.f48753d = cVar2;
                this.f48754e = j10;
            }

            @Override // oc.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super m> cVar) {
                return ((a) create(sVar, cVar)).invokeSuspend(m.f77947a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final jc.c<m> create(Object obj, jc.c<?> cVar) {
                return new a(this.f48751b, this.f48752c, this.f48753d, this.f48754e, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                if (this.f48750a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f48751b.a(MolocoAdKt.createAdInfo(this.f48752c.f48696b, Boxing.boxFloat(this.f48753d.i()), this.f48753d.e()), this.f48754e, this.f48753d.g().i());
                return m.f77947a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(com.moloco.sdk.acm.g gVar, String str, q0 q0Var, jc.c<? super j> cVar) {
            super(2, cVar);
            this.f48747f = gVar;
            this.f48748g = str;
            this.f48749h = q0Var;
        }

        @Override // oc.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.s sVar, jc.c<? super Result<b>> cVar) {
            return ((j) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<m> create(Object obj, jc.c<?> cVar) {
            return c.this.new j(this.f48747f, this.f48748g, this.f48749h, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0116 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0117  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0149  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0159  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0166  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 384
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.c.j.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", i = {}, l = {286}, m = "prepareAssets-8Mi8wO0", n = {}, s = {})
    public static final class k extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f48755a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48757c;

        public k(jc.c<? super k> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f48755a = obj;
            this.f48757c |= Integer.MIN_VALUE;
            return c.this.a((List<? extends a.AbstractC0608a>) null, 0L, this);
        }
    }

    public c(@NotNull Context context, @NotNull String adUnitId, @NotNull o bidLoader, @NotNull com.moloco.sdk.internal.publisher.nativead.parser.a ortbResponseParser, @NotNull b0 createLoadTimeoutManager, @NotNull MetricsRecorder metricsRecorder, @NotNull l timeProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(bidLoader, "bidLoader");
        Intrinsics.checkNotNullParameter(ortbResponseParser, "ortbResponseParser");
        Intrinsics.checkNotNullParameter(createLoadTimeoutManager, "createLoadTimeoutManager");
        Intrinsics.checkNotNullParameter(metricsRecorder, "metricsRecorder");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.f48695a = context;
        this.f48696b = adUnitId;
        this.f48697c = bidLoader;
        this.f48698d = ortbResponseParser;
        this.f48699e = createLoadTimeoutManager;
        this.f48700f = metricsRecorder;
        this.f48701g = timeProvider;
        AdFormatType adFormatType = AdFormatType.NATIVE;
        this.f48702h = adFormatType;
        com.moloco.sdk.acm.g gVarStartTimerEvent = metricsRecorder.startTimerEvent(com.moloco.sdk.internal.client_metrics_data.e.f47958r.c());
        String strC = com.moloco.sdk.internal.client_metrics_data.d.f47935c.c();
        String lowerCase = adFormatType.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.f48703i = gVarStartTimerEvent.withTag(strC, lowerCase);
        this.f48704j = com.moloco.sdk.internal.scheduling.b.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(@org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.NotNull com.moloco.sdk.acm.g r12, @org.jetbrains.annotations.NotNull com.moloco.sdk.internal.publisher.q0 r13, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.Result<com.moloco.sdk.internal.publisher.nativead.c.b>> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.moloco.sdk.internal.publisher.nativead.c.i
            if (r0 == 0) goto L13
            r0 = r14
            com.moloco.sdk.internal.publisher.nativead.c$i r0 = (com.moloco.sdk.internal.publisher.nativead.c.i) r0
            int r1 = r0.f48741c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48741c = r1
            goto L18
        L13:
            com.moloco.sdk.internal.publisher.nativead.c$i r0 = new com.moloco.sdk.internal.publisher.nativead.c$i
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f48739a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f48741c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r14)
            goto L4e
        L29:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L31:
            kotlin.ResultKt.throwOnFailure(r14)
            com.moloco.sdk.internal.scheduling.a r14 = r10.f48704j
            kotlin.coroutines.CoroutineContext r14 = r14.getDefault()
            com.moloco.sdk.internal.publisher.nativead.c$j r2 = new com.moloco.sdk.internal.publisher.nativead.c$j
            r9 = 0
            r4 = r2
            r5 = r10
            r6 = r12
            r7 = r11
            r8 = r13
            r4.<init>(r6, r7, r8, r9)
            r0.f48741c = r3
            java.lang.Object r14 = kotlinx.coroutines.BuildersKt.withContext(r14, r2, r0)
            if (r14 != r1) goto L4e
            return r1
        L4e:
            kotlin.Result r14 = (kotlin.Result) r14
            java.lang.Object r11 = r14.m8239unboximpl()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.c.b(java.lang.String, com.moloco.sdk.acm.g, com.moloco.sdk.internal.publisher.q0, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r12, com.moloco.sdk.acm.g r13, com.moloco.sdk.internal.publisher.q0 r14, jc.c<? super kotlin.Result<com.moloco.sdk.internal.ortb.model.c>> r15) {
        /*
            Method dump skipped, instruction units count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.c.a(java.lang.String, com.moloco.sdk.acm.g, com.moloco.sdk.internal.publisher.q0, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r12, com.moloco.sdk.internal.ortb.model.x r13, com.moloco.sdk.internal.publisher.q0 r14, jc.c<? super kotlin.Result<com.moloco.sdk.internal.publisher.nativead.model.a>> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof com.moloco.sdk.internal.publisher.nativead.c.h
            if (r0 == 0) goto L13
            r0 = r15
            com.moloco.sdk.internal.publisher.nativead.c$h r0 = (com.moloco.sdk.internal.publisher.nativead.c.h) r0
            int r1 = r0.f48738e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48738e = r1
            goto L18
        L13:
            com.moloco.sdk.internal.publisher.nativead.c$h r0 = new com.moloco.sdk.internal.publisher.nativead.c$h
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.f48736c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f48738e
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r12 = r0.f48734a
            kotlin.ResultKt.throwOnFailure(r15)
            goto L66
        L2b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L33:
            kotlin.ResultKt.throwOnFailure(r15)
            com.moloco.sdk.internal.publisher.nativead.parser.a r15 = r11.f48698d
            java.lang.Object r12 = r15.a(r12)
            java.lang.Throwable r7 = kotlin.Result.m8234exceptionOrNullimpl(r12)
            if (r7 == 0) goto L66
            com.moloco.sdk.internal.MolocoLogger r4 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r9 = 8
            r10 = 0
            java.lang.String r5 = "NativeAdLoader"
            java.lang.String r6 = "handleOrtbParsing"
            r8 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r4, r5, r6, r7, r8, r9, r10)
            java.lang.String r15 = r11.f48696b
            com.moloco.sdk.publisher.MolocoAdError$ErrorType r2 = com.moloco.sdk.publisher.MolocoAdError.ErrorType.AD_LOAD_FAILED
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f r4 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.f.f49994a
            com.moloco.sdk.internal.s r15 = com.moloco.sdk.internal.t.a(r15, r2, r4)
            r0.f48734a = r12
            r0.f48735b = r12
            r0.f48738e = r3
            java.lang.Object r13 = r11.a(r14, r15, r13, r0)
            if (r13 != r1) goto L66
            return r1
        L66:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.c.a(java.lang.String, com.moloco.sdk.internal.ortb.model.x, com.moloco.sdk.internal.publisher.q0, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    @androidx.annotation.VisibleForTesting
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(@org.jetbrains.annotations.Nullable com.moloco.sdk.internal.ortb.model.x r21, @org.jetbrains.annotations.NotNull com.moloco.sdk.internal.publisher.nativead.model.a r22, @org.jetbrains.annotations.NotNull com.moloco.sdk.internal.publisher.q0 r23, long r24, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.Result<com.moloco.sdk.internal.publisher.nativead.model.d>> r26) {
        /*
            Method dump skipped, instruction units count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.c.a(com.moloco.sdk.internal.ortb.model.x, com.moloco.sdk.internal.publisher.nativead.model.a, com.moloco.sdk.internal.publisher.q0, long, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.moloco.sdk.internal.publisher.nativead.model.a r16, long r17, jc.c<? super com.moloco.sdk.internal.l0> r19) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.c.a(com.moloco.sdk.internal.publisher.nativead.model.a, long, jc.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.List<? extends com.moloco.sdk.internal.publisher.nativead.model.a.AbstractC0608a> r8, long r9, jc.c<? super com.moloco.sdk.internal.l0> r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.moloco.sdk.internal.publisher.nativead.c.k
            if (r0 == 0) goto L13
            r0 = r11
            com.moloco.sdk.internal.publisher.nativead.c$k r0 = (com.moloco.sdk.internal.publisher.nativead.c.k) r0
            int r1 = r0.f48757c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f48757c = r1
            goto L18
        L13:
            com.moloco.sdk.internal.publisher.nativead.c$k r0 = new com.moloco.sdk.internal.publisher.nativead.c$k
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f48755a
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f48757c
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r11)
            goto L3f
        L29:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            android.content.Context r11 = r7.f48695a
            r0.f48757c = r3
            java.lang.Object r11 = com.moloco.sdk.internal.publisher.nativead.parser.c.a(r11, r8, r9, r0)
            if (r11 != r1) goto L3f
            return r1
        L3f:
            com.moloco.sdk.internal.l0 r11 = (com.moloco.sdk.internal.l0) r11
            boolean r8 = r11 instanceof com.moloco.sdk.internal.l0.b
            if (r8 == 0) goto L51
            com.moloco.sdk.internal.l0$b r8 = new com.moloco.sdk.internal.l0$b
            com.moloco.sdk.internal.l0$b r11 = (com.moloco.sdk.internal.l0.b) r11
            java.lang.Object r9 = r11.a()
            r8.<init>(r9)
            goto L74
        L51:
            boolean r8 = r11 instanceof com.moloco.sdk.internal.l0.a
            if (r8 == 0) goto L75
            com.moloco.sdk.internal.MolocoLogger r0 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            com.moloco.sdk.internal.l0$a r11 = (com.moloco.sdk.internal.l0.a) r11
            java.lang.Object r8 = r11.a()
            r3 = r8
            java.lang.Throwable r3 = (java.lang.Throwable) r3
            r5 = 8
            r6 = 0
            java.lang.String r1 = "NativeAdLoader"
            java.lang.String r2 = "NativeAd prepareAssets failed"
            r4 = 0
            com.moloco.sdk.internal.MolocoLogger.error$default(r0, r1, r2, r3, r4, r5, r6)
            com.moloco.sdk.internal.l0$a r8 = new com.moloco.sdk.internal.l0$a
            java.lang.Object r9 = r11.a()
            r8.<init>(r9)
        L74:
            return r8
        L75:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.nativead.c.a(java.util.List, long, jc.c):java.lang.Object");
    }

    public final Object a(q0 q0Var, s sVar, x xVar, jc.c<? super m> cVar) {
        Object objWithContext = BuildersKt.withContext(this.f48704j.getMain(), new d(q0Var, sVar, xVar, null), cVar);
        return objWithContext == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWithContext : m.f77947a;
    }
}

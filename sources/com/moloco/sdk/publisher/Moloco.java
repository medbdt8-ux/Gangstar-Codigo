package com.moloco.sdk.publisher;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import androidx.compose.runtime.internal.StabilityInferred;
import com.ironsource.N6;
import com.moloco.sdk.BuildConfig;
import com.moloco.sdk.Init;
import com.moloco.sdk.acm.AndroidClientMetrics;
import com.moloco.sdk.acm.InitConfig;
import com.moloco.sdk.acm.UpdateConfig;
import com.moloco.sdk.acm.recorder.MetricsRecorder;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.l0;
import com.moloco.sdk.internal.publisher.v;
import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.publisher.MolocoAdError;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import com.moloco.sdk.service_locator.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class Moloco {

    @Nullable
    private static Job initJob;

    @Nullable
    private static MolocoInitParams initParams;

    @NotNull
    public static final Moloco INSTANCE = new Moloco();

    @NotNull
    private static final Map<String, List<MolocoInitializationListener>> pendingInitByMediator = new LinkedHashMap();

    @NotNull
    private static final Set<String> _failedMediations = new LinkedHashSet();

    @NotNull
    private static final kotlin.f initializationHandler$delegate = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.publisher.c
        @Override // oc.a
        public final Object invoke() {
            return Moloco.initializationHandler_delegate$lambda$7();
        }
    });

    @NotNull
    private static final kotlin.f bidTokenHandler$delegate = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.publisher.d
        @Override // oc.a
        public final Object invoke() {
            return Moloco.bidTokenHandler_delegate$lambda$8();
        }
    });

    @NotNull
    private static final kotlin.f adCreator$delegate = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.publisher.e
        @Override // oc.a
        public final Object invoke() {
            return Moloco.adCreator_delegate$lambda$9();
        }
    });

    @NotNull
    private static final kotlin.f scope$delegate = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.publisher.f
        @Override // oc.a
        public final Object invoke() {
            return Moloco.scope_delegate$lambda$10();
        }
    });
    public static final int $stable = 8;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Init.SDKInitResponse.SupportedNetworks.values().length];
            try {
                iArr[Init.SDKInitResponse.SupportedNetworks.LEVEL_PLAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createBanner$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.publisher.Moloco$createBanner$1", f = "Moloco.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements p {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ p $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MediationInfo mediationInfo, String str, String str2, p pVar, jc.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new AnonymousClass1(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MetricsRecorder metricsRecorderCreate = MetricsRecorder.Companion.create(this.$mediationInfo.getName());
                com.moloco.sdk.internal.publisher.b adCreator = Moloco.INSTANCE.getAdCreator();
                String name = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = adCreator.a(name, str, metricsRecorderCreate, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            l0 l0Var = (l0) obj;
            if (l0Var instanceof l0.b) {
                pair = TuplesKt.to(((l0.b) l0Var).a(), null);
            } else {
                if (!(l0Var instanceof l0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = TuplesKt.to(null, ((l0.a) l0Var).a());
            }
            Banner banner = (Banner) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Banner for adUnitId: ");
            sb2.append(this.$adUnitId);
            sb2.append(" has error: ");
            sb2.append(banner == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb2.toString(), null, false, 12, null);
            this.$callback.invoke(banner, adCreateError);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createBannerTablet$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.publisher.Moloco$createBannerTablet$1", f = "Moloco.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
    public static final class C38391 extends SuspendLambda implements p {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ p $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38391(MediationInfo mediationInfo, String str, String str2, p pVar, jc.c<? super C38391> cVar) {
            super(2, cVar);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new C38391(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MetricsRecorder metricsRecorderCreate = MetricsRecorder.Companion.create(this.$mediationInfo.getName());
                com.moloco.sdk.internal.publisher.b adCreator = Moloco.INSTANCE.getAdCreator();
                String name = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = adCreator.b(name, str, metricsRecorderCreate, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            l0 l0Var = (l0) obj;
            if (l0Var instanceof l0.b) {
                pair = TuplesKt.to(((l0.b) l0Var).a(), null);
            } else {
                if (!(l0Var instanceof l0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = TuplesKt.to(null, ((l0.a) l0Var).a());
            }
            Banner banner = (Banner) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Banner for adUnitId: ");
            sb2.append(this.$adUnitId);
            sb2.append(" has error: ");
            sb2.append(banner == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb2.toString(), null, false, 12, null);
            this.$callback.invoke(banner, adCreateError);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((C38391) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createInterstitial$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.publisher.Moloco$createInterstitial$1", f = "Moloco.kt", i = {}, l = {372}, m = "invokeSuspend", n = {}, s = {})
    public static final class C38401 extends SuspendLambda implements p {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ p $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38401(MediationInfo mediationInfo, String str, String str2, p pVar, jc.c<? super C38401> cVar) {
            super(2, cVar);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new C38401(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MetricsRecorder metricsRecorderCreate = MetricsRecorder.Companion.create(this.$mediationInfo.getName());
                com.moloco.sdk.internal.publisher.b adCreator = Moloco.INSTANCE.getAdCreator();
                String name = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = adCreator.c(name, str, metricsRecorderCreate, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            l0 l0Var = (l0) obj;
            if (l0Var instanceof l0.b) {
                pair = TuplesKt.to(((l0.b) l0Var).a(), null);
            } else {
                if (!(l0Var instanceof l0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = TuplesKt.to(null, ((l0.a) l0Var).a());
            }
            InterstitialAd interstitialAd = (InterstitialAd) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Interstitial for adUnitId: ");
            sb2.append(this.$adUnitId);
            sb2.append(" has error: ");
            sb2.append(interstitialAd == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb2.toString(), null, false, 12, null);
            this.$callback.invoke(interstitialAd, adCreateError);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((C38401) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createMREC$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.publisher.Moloco$createMREC$1", f = "Moloco.kt", i = {}, l = {311}, m = "invokeSuspend", n = {}, s = {})
    public static final class C38411 extends SuspendLambda implements p {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ p $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38411(MediationInfo mediationInfo, String str, String str2, p pVar, jc.c<? super C38411> cVar) {
            super(2, cVar);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new C38411(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MetricsRecorder metricsRecorderCreate = MetricsRecorder.Companion.create(this.$mediationInfo.getName());
                com.moloco.sdk.internal.publisher.b adCreator = Moloco.INSTANCE.getAdCreator();
                String name = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = adCreator.d(name, str, metricsRecorderCreate, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            l0 l0Var = (l0) obj;
            if (l0Var instanceof l0.b) {
                pair = TuplesKt.to(((l0.b) l0Var).a(), null);
            } else {
                if (!(l0Var instanceof l0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = TuplesKt.to(null, ((l0.a) l0Var).a());
            }
            Banner banner = (Banner) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("MREC for adUnitId: ");
            sb2.append(this.$adUnitId);
            sb2.append(" has error: ");
            sb2.append(banner == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb2.toString(), null, false, 12, null);
            this.$callback.invoke(banner, adCreateError);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((C38411) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createNativeAd$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.publisher.Moloco$createNativeAd$1", f = "Moloco.kt", i = {}, l = {343}, m = "invokeSuspend", n = {}, s = {})
    public static final class C38421 extends SuspendLambda implements p {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ p $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38421(MediationInfo mediationInfo, String str, String str2, p pVar, jc.c<? super C38421> cVar) {
            super(2, cVar);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new C38421(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MetricsRecorder metricsRecorderCreate = MetricsRecorder.Companion.create(this.$mediationInfo.getName());
                com.moloco.sdk.internal.publisher.b adCreator = Moloco.INSTANCE.getAdCreator();
                String name = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = adCreator.e(name, str, metricsRecorderCreate, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            l0 l0Var = (l0) obj;
            if (l0Var instanceof l0.b) {
                pair = TuplesKt.to(((l0.b) l0Var).a(), null);
            } else {
                if (!(l0Var instanceof l0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = TuplesKt.to(null, ((l0.a) l0Var).a());
            }
            NativeAd nativeAd = (NativeAd) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Native Ad for adUnitId: ");
            sb2.append(this.$adUnitId);
            sb2.append(" has error: ");
            sb2.append(nativeAd == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb2.toString(), null, false, 12, null);
            this.$callback.invoke(nativeAd, adCreateError);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((C38421) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$createRewardedInterstitial$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.publisher.Moloco$createRewardedInterstitial$1", f = "Moloco.kt", i = {}, l = {402}, m = "invokeSuspend", n = {}, s = {})
    public static final class C38431 extends SuspendLambda implements p {
        final /* synthetic */ String $adUnitId;
        final /* synthetic */ p $callback;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ String $watermarkString;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38431(MediationInfo mediationInfo, String str, String str2, p pVar, jc.c<? super C38431> cVar) {
            super(2, cVar);
            this.$mediationInfo = mediationInfo;
            this.$adUnitId = str;
            this.$watermarkString = str2;
            this.$callback = pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new C38431(this.$mediationInfo, this.$adUnitId, this.$watermarkString, this.$callback, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MetricsRecorder metricsRecorderCreate = MetricsRecorder.Companion.create(this.$mediationInfo.getName());
                com.moloco.sdk.internal.publisher.b adCreator = Moloco.INSTANCE.getAdCreator();
                String name = this.$mediationInfo.getName();
                String str = this.$adUnitId;
                String str2 = this.$watermarkString;
                this.label = 1;
                obj = adCreator.f(name, str, metricsRecorderCreate, str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            l0 l0Var = (l0) obj;
            if (l0Var instanceof l0.b) {
                pair = TuplesKt.to(((l0.b) l0Var).a(), null);
            } else {
                if (!(l0Var instanceof l0.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                pair = TuplesKt.to(null, ((l0.a) l0Var).a());
            }
            RewardedInterstitialAd rewardedInterstitialAd = (RewardedInterstitialAd) pair.component1();
            MolocoAdError.AdCreateError adCreateError = (MolocoAdError.AdCreateError) pair.component2();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Rewarded for adUnitId: ");
            sb2.append(this.$adUnitId);
            sb2.append(" has error: ");
            sb2.append(rewardedInterstitialAd == null);
            MolocoLogger.info$default(molocoLogger, "Moloco", sb2.toString(), null, false, 12, null);
            this.$callback.invoke(rewardedInterstitialAd, adCreateError);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((C38431) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$getBidToken$1, reason: invalid class name and case insensitive filesystem */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.publisher.Moloco$getBidToken$1", f = "Moloco.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
    public static final class C38441 extends SuspendLambda implements p {
        final /* synthetic */ MolocoBidTokenListener $listener;
        final /* synthetic */ MediationInfo $mediationInfo;
        final /* synthetic */ MetricsRecorder $metricsRecorder;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C38441(MetricsRecorder metricsRecorder, MediationInfo mediationInfo, MolocoBidTokenListener molocoBidTokenListener, jc.c<? super C38441> cVar) {
            super(2, cVar);
            this.$metricsRecorder = metricsRecorder;
            this.$mediationInfo = mediationInfo;
            this.$listener = molocoBidTokenListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new C38441(this.$metricsRecorder, this.$mediationInfo, this.$listener, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "Handling bid token request", null, false, 12, null);
                com.moloco.sdk.internal.services.bidtoken.o bidTokenHandler = Moloco.INSTANCE.getBidTokenHandler();
                MetricsRecorder metricsRecorder = this.$metricsRecorder;
                MediationInfo mediationInfo = this.$mediationInfo;
                MolocoBidTokenListener molocoBidTokenListener = this.$listener;
                this.label = 1;
                if (bidTokenHandler.a(metricsRecorder, mediationInfo, molocoBidTokenListener, this) == coroutine_suspended) {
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

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((C38441) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.publisher.Moloco$initialize$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "com.moloco.sdk.publisher.Moloco$initialize$2", f = "Moloco.kt", i = {}, l = {149, 151, 174}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements p {
        final /* synthetic */ MolocoInitParams $initParam;
        final /* synthetic */ MolocoInitializationListener $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MolocoInitParams molocoInitParams, MolocoInitializationListener molocoInitializationListener, jc.c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.$initParam = molocoInitParams;
            this.$listener = molocoInitializationListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            return new AnonymousClass2(this.$initParam, this.$listener, cVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0106  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0136 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 464
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.publisher.Moloco.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass2) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    private Moloco() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.moloco.sdk.internal.publisher.b adCreator_delegate$lambda$9() {
        return new com.moloco.sdk.internal.publisher.b(INSTANCE.getInitializationHandler().d(), a.h.f49611a.h(), new com.moloco.sdk.internal.publisher.c(null, 0L, 3, null), new Moloco$adCreator$2$1(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.moloco.sdk.internal.services.bidtoken.i bidTokenHandler_delegate$lambda$8() {
        return new com.moloco.sdk.internal.services.bidtoken.i(com.moloco.sdk.internal.services.bidtoken.n.a(), INSTANCE.getInitializationHandler(), a.h.f49611a.h());
    }

    public static final void createBanner(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String str, @NotNull p callback) {
        Intrinsics.checkNotNullParameter(mediationInfo, "mediationInfo");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating banner async for adUnitId: " + adUnitId, null, false, 12, null);
        BuildersKt__Builders_commonKt.launch$default(INSTANCE.getScope(), null, null, new AnonymousClass1(mediationInfo, adUnitId, str, callback, null), 3, null);
    }

    public static /* synthetic */ void createBanner$default(MediationInfo mediationInfo, String str, String str2, p pVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        createBanner(mediationInfo, str, str2, pVar);
    }

    public static final void createBannerTablet(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String str, @NotNull p callback) {
        Intrinsics.checkNotNullParameter(mediationInfo, "mediationInfo");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating banner tablet async for adUnitId: " + adUnitId, null, false, 12, null);
        BuildersKt__Builders_commonKt.launch$default(INSTANCE.getScope(), null, null, new C38391(mediationInfo, adUnitId, str, callback, null), 3, null);
    }

    public static /* synthetic */ void createBannerTablet$default(MediationInfo mediationInfo, String str, String str2, p pVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        createBannerTablet(mediationInfo, str, str2, pVar);
    }

    public static final void createInterstitial(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String str, @NotNull p callback) {
        Intrinsics.checkNotNullParameter(mediationInfo, "mediationInfo");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating interstitial ad for mediation async for adUnitId: " + adUnitId, null, false, 12, null);
        BuildersKt__Builders_commonKt.launch$default(INSTANCE.getScope(), null, null, new C38401(mediationInfo, adUnitId, str, callback, null), 3, null);
    }

    public static /* synthetic */ void createInterstitial$default(MediationInfo mediationInfo, String str, String str2, p pVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        createInterstitial(mediationInfo, str, str2, pVar);
    }

    public static final void createMREC(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String str, @NotNull p callback) {
        Intrinsics.checkNotNullParameter(mediationInfo, "mediationInfo");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating banner MREC async for adUnitId: " + adUnitId, null, false, 12, null);
        BuildersKt__Builders_commonKt.launch$default(INSTANCE.getScope(), null, null, new C38411(mediationInfo, adUnitId, str, callback, null), 3, null);
    }

    public static /* synthetic */ void createMREC$default(MediationInfo mediationInfo, String str, String str2, p pVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        createMREC(mediationInfo, str, str2, pVar);
    }

    public static final void createNativeAd(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String str, @NotNull p callback) {
        Intrinsics.checkNotNullParameter(mediationInfo, "mediationInfo");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating native ad for mediation async for adUnitId: " + adUnitId, null, false, 12, null);
        BuildersKt__Builders_commonKt.launch$default(INSTANCE.getScope(), null, null, new C38421(mediationInfo, adUnitId, str, callback, null), 3, null);
    }

    public static /* synthetic */ void createNativeAd$default(MediationInfo mediationInfo, String str, String str2, p pVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        createNativeAd(mediationInfo, str, str2, pVar);
    }

    public static final void createRewardedInterstitial(@NotNull MediationInfo mediationInfo, @NotNull String adUnitId, @Nullable String str, @NotNull p callback) {
        Intrinsics.checkNotNullParameter(mediationInfo, "mediationInfo");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Creating rewarded ad for mediation async for adUnitId: " + adUnitId, null, false, 12, null);
        BuildersKt__Builders_commonKt.launch$default(INSTANCE.getScope(), null, null, new C38431(mediationInfo, adUnitId, str, callback, null), 3, null);
    }

    public static /* synthetic */ void createRewardedInterstitial$default(MediationInfo mediationInfo, String str, String str2, p pVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        createRewardedInterstitial(mediationInfo, str, str2, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.moloco.sdk.internal.publisher.b getAdCreator() {
        return (com.moloco.sdk.internal.publisher.b) adCreator$delegate.getValue();
    }

    public static final void getBidToken(@NotNull MediationInfo mediationInfo, @NotNull Context context, @NotNull MolocoBidTokenListener listener) {
        Intrinsics.checkNotNullParameter(mediationInfo, "mediationInfo");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        com.moloco.sdk.internal.android_context.b.a(context);
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "[Thread id: " + Thread.currentThread().getId() + ", name: " + Thread.currentThread().getName() + "] Fetching bid token", null, false, 12, null);
        BuildersKt__Builders_commonKt.launch$default(com.moloco.sdk.internal.scheduling.e.f49001a.b(), null, null, new C38441(MetricsRecorder.Companion.create(mediationInfo.getName()), mediationInfo, listener, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.moloco.sdk.internal.services.bidtoken.o getBidTokenHandler() {
        return (com.moloco.sdk.internal.services.bidtoken.o) bidTokenHandler$delegate.getValue();
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getInitJob$annotations() {
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getInitParams$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final v getInitializationHandler() {
        return (v) initializationHandler$delegate.getValue();
    }

    @VisibleForTesting(otherwise = 2)
    public static /* synthetic */ void getPendingInitByMediator$moloco_sdk_release$annotations() {
    }

    private final s getScope() {
        return (s) scope$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v initializationHandler_delegate$lambda$7() {
        return new v(a.h.f49611a.h());
    }

    public static final void initialize(@NotNull MolocoInitParams initParam) {
        Intrinsics.checkNotNullParameter(initParam, "initParam");
        initialize$default(initParam, null, 2, null);
    }

    public static /* synthetic */ void initialize$default(MolocoInitParams molocoInitParams, MolocoInitializationListener molocoInitializationListener, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            molocoInitializationListener = null;
        }
        initialize(molocoInitParams, molocoInitializationListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeAndroidClientMetrics(MolocoInitParams molocoInitParams) {
        if (!getInitializationHandler().c()) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "Moloco", "ACM cannot be initialized as Moloco SDK cannot be initialized", null, false, 12, null);
            return;
        }
        com.moloco.sdk.internal.configs.a aVarC = com.moloco.sdk.internal.configs.b.c();
        AndroidClientMetrics androidClientMetrics = AndroidClientMetrics.f47664a;
        String appKey = molocoInitParams.getAppKey();
        String strD = aVarC.d();
        Context appContext = molocoInitParams.getAppContext();
        long jC = aVarC.c();
        Pair pair = TuplesKt.to("AppKey", molocoInitParams.getAppKey());
        a.e eVar = a.e.f49592a;
        AndroidClientMetrics.initialize$default(androidClientMetrics, new InitConfig(appKey, strD, appContext, jC, o0.mapOf(pair, TuplesKt.to("AppBundle", eVar.h().invoke().b()), TuplesKt.to("AppVersion", eVar.h().invoke().c()), TuplesKt.to("SdkVersion", BuildConfig.SDK_VERSION_NAME), TuplesKt.to("OS", eVar.l().invoke().w()), TuplesKt.to(N6.G, eVar.l().invoke().x()))), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initializeILRD() {
        Init.SDKInitResponse sDKInitResponseE = getInitializationHandler().e();
        if (sDKInitResponseE == null) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "Moloco", "ILRD cannot be initialized as Moloco SDK is not initialized", null, false, 12, null);
            return;
        }
        Throwable thM8234exceptionOrNullimpl = Result.m8234exceptionOrNullimpl(a.b.f49579a.g().b(sDKInitResponseE));
        if (thM8234exceptionOrNullimpl != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "ILRD initialization failed. " + thM8234exceptionOrNullimpl.getMessage(), null, false, 12, null);
        }
    }

    public static final boolean isInitialized() {
        return INSTANCE.getInitializationHandler().d().getValue() == Initialization.SUCCESS;
    }

    public static /* synthetic */ void isInitialized$annotations() {
    }

    private final void logMolocoInfo(MolocoInitParams molocoInitParams) {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "Moloco", "=====================================", null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "Moloco SDK initializing", null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "SDK Version: 4.2.1", null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "Mediation: " + molocoInitParams.getMediationInfo().getName(), null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "isInitialized: " + isInitialized(), null, false, 12, null);
        MolocoLogger.info$default(molocoLogger, "Moloco", "=====================================", null, false, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processInitConfigs(Init.SDKInitResponse sDKInitResponse) {
        if (sDKInitResponse.hasEventCollectionConfig()) {
            Init.SDKInitResponse.EventCollectionConfig eventCollectionConfig = sDKInitResponse.getEventCollectionConfig();
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            MolocoLogger.debug$default(molocoLogger, "Moloco", "Init response has eventCollectionConfig", false, 4, null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "eventCollectionConfig:", false, 4, null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "eventCollectionEnabled: " + eventCollectionConfig.getEventCollectionEnabled(), false, 4, null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "mrefCollectionEnabled: " + eventCollectionConfig.getMrefCollectionEnabled(), false, 4, null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "appFgUrl: " + eventCollectionConfig.getAppForegroundTrackingUrl(), false, 4, null);
            MolocoLogger.debug$default(molocoLogger, "Moloco", "appBgUrl: " + eventCollectionConfig.getAppBackgroundTrackingUrl(), false, 4, null);
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.b bVarC = a.k.f49627a.c();
            boolean eventCollectionEnabled = eventCollectionConfig.getEventCollectionEnabled();
            boolean mrefCollectionEnabled = eventCollectionConfig.getMrefCollectionEnabled();
            String appForegroundTrackingUrl = eventCollectionConfig.getAppForegroundTrackingUrl();
            Intrinsics.checkNotNullExpressionValue(appForegroundTrackingUrl, "getAppForegroundTrackingUrl(...)");
            String appBackgroundTrackingUrl = eventCollectionConfig.getAppBackgroundTrackingUrl();
            Intrinsics.checkNotNullExpressionValue(appBackgroundTrackingUrl, "getAppBackgroundTrackingUrl(...)");
            bVarC.a(eventCollectionEnabled, mrefCollectionEnabled, appForegroundTrackingUrl, appBackgroundTrackingUrl);
            if (eventCollectionConfig.getEventCollectionEnabled()) {
                a.b.f49579a.e().a();
            }
        } else {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "Moloco", "Init response does not have eventCollectionConfig", false, 4, null);
        }
        a.c.f49586a.b().a(sDKInitResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s scope_delegate$lambda$10() {
        return CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getMain());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean shouldInitializeILRD(String str) {
        Init.SDKInitResponse.ILRDConfig ilrdConfig;
        List<Init.SDKInitResponse.SupportedNetworks> supportedNetworksList;
        Init.SDKInitResponse sDKInitResponseE = getInitializationHandler().e();
        if (sDKInitResponseE == null || (ilrdConfig = sDKInitResponseE.getIlrdConfig()) == null || (supportedNetworksList = ilrdConfig.getSupportedNetworksList()) == null) {
            return false;
        }
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(supportedNetworksList, 10));
        for (Init.SDKInitResponse.SupportedNetworks supportedNetworks : supportedNetworksList) {
            String lowerCase = ((supportedNetworks == null ? -1 : WhenMappings.$EnumSwitchMapping$0[supportedNetworks.ordinal()]) == 1 ? "LevelPlay" : supportedNetworks.name()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return arrayList.contains(lowerCase2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object updateAndroidClientMetricsOnInitSuccess(jc.c<? super kotlin.m> cVar) {
        Object objUpdateConfig = AndroidClientMetrics.f47664a.updateConfig(new UpdateConfig(((com.moloco.sdk.internal.configs.a) a.c.f49586a.b().a(com.moloco.sdk.internal.configs.a.class, com.moloco.sdk.internal.configs.b.c())).d(), Boxing.boxLong(r0.c())), cVar);
        return objUpdateConfig == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objUpdateConfig : kotlin.m.f77947a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @androidx.annotation.VisibleForTesting(otherwise = 5)
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object clearState$moloco_sdk_release(@org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r13) {
        /*
            r12 = this;
            boolean r0 = r13 instanceof com.moloco.sdk.publisher.Moloco$clearState$1
            if (r0 == 0) goto L13
            r0 = r13
            com.moloco.sdk.publisher.Moloco$clearState$1 r0 = (com.moloco.sdk.publisher.Moloco$clearState$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.moloco.sdk.publisher.Moloco$clearState$1 r0 = new com.moloco.sdk.publisher.Moloco$clearState$1
            r0.<init>(r12, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r13)
            goto L74
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L35:
            java.lang.Object r2 = r0.L$0
            com.moloco.sdk.publisher.Moloco r2 = (com.moloco.sdk.publisher.Moloco) r2
            kotlin.ResultKt.throwOnFailure(r13)
            goto L5e
        L3d:
            kotlin.ResultKt.throwOnFailure(r13)
            com.moloco.sdk.internal.MolocoLogger r6 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            r10 = 4
            r11 = 0
            java.lang.String r7 = "Moloco"
            java.lang.String r8 = "clearState() unit testing function called"
            r9 = 0
            com.moloco.sdk.internal.MolocoLogger.debug$default(r6, r7, r8, r9, r10, r11)
            com.moloco.sdk.publisher.Moloco.initParams = r5
            kotlinx.coroutines.Job r13 = com.moloco.sdk.publisher.Moloco.initJob
            if (r13 == 0) goto L5d
            r0.L$0 = r12
            r0.label = r4
            java.lang.Object r13 = kotlinx.coroutines.JobKt.cancelAndJoin(r13, r0)
            if (r13 != r1) goto L5d
            return r1
        L5d:
            r2 = r12
        L5e:
            com.moloco.sdk.publisher.Moloco.initJob = r5
            java.util.Map<java.lang.String, java.util.List<com.moloco.sdk.publisher.MolocoInitializationListener>> r13 = com.moloco.sdk.publisher.Moloco.pendingInitByMediator
            r13.clear()
            com.moloco.sdk.internal.publisher.v r13 = r2.getInitializationHandler()
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r13 = r13.b(r0)
            if (r13 != r1) goto L74
            return r1
        L74:
            kotlin.m r13 = kotlin.m.f77947a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.publisher.Moloco.clearState$moloco_sdk_release(jc.c):java.lang.Object");
    }

    @Nullable
    public final String getAppKey$moloco_sdk_release() {
        MolocoInitParams molocoInitParams = initParams;
        if (molocoInitParams != null) {
            return molocoInitParams.getAppKey();
        }
        return null;
    }

    @NotNull
    public final Set<String> getFailedMediations$moloco_sdk_release() {
        return b0.toSet(_failedMediations);
    }

    @Nullable
    public final Job getInitJob() {
        return initJob;
    }

    @Nullable
    public final MolocoInitParams getInitParams() {
        return initParams;
    }

    @NotNull
    public final Map<String, List<MolocoInitializationListener>> getPendingInitByMediator$moloco_sdk_release() {
        return pendingInitByMediator;
    }

    public final void setInitJob(@Nullable Job job) {
        initJob = job;
    }

    public final void setInitParams(@Nullable MolocoInitParams molocoInitParams) {
        initParams = molocoInitParams;
    }

    public static final synchronized void initialize(@NotNull MolocoInitParams initParam, @Nullable MolocoInitializationListener molocoInitializationListener) {
        try {
            Intrinsics.checkNotNullParameter(initParam, "initParam");
            Moloco moloco = INSTANCE;
            moloco.logMolocoInfo(initParam);
            if (initParam.getAppKey().length() == 0) {
                throw new IllegalArgumentException("Moloco SDK initialized with empty appKey");
            }
            if (isInitialized()) {
                if (Intrinsics.areEqual(initParam.getAppKey(), moloco.getAppKey$moloco_sdk_release())) {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "Already initialized. Returning and notifying listener", null, false, 12, null);
                    if (moloco.shouldInitializeILRD(initParam.getMediationInfo().getName())) {
                        moloco.initializeILRD();
                    }
                    if (molocoInitializationListener != null) {
                        w.a(molocoInitializationListener, v.f48940f.a());
                    }
                } else {
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "Already initialized but with different appKey. Returning error and notifying listener", null, false, 12, null);
                    _failedMediations.add(initParam.getMediationInfo().getName());
                    MetricsRecorder.Companion.create(initParam.getMediationInfo().getName()).recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47913j.c()));
                    if (molocoInitializationListener != null) {
                        w.a(molocoInitializationListener, v.f48940f.a("Moloco SDK failed to initialize due to unexpected app key"));
                    }
                }
                return;
            }
            synchronized (moloco) {
                try {
                    Job job = initJob;
                    if (job == null || !job.isActive()) {
                        kotlin.m mVar = kotlin.m.f77947a;
                        initParams = initParam;
                        com.moloco.sdk.internal.android_context.b.a(initParam.getAppContext());
                        initJob = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(com.moloco.sdk.internal.scheduling.b.a().getIo()), null, null, new AnonymousClass2(initParam, molocoInitializationListener, null), 3, null);
                        return;
                    }
                    String appKey = initParam.getAppKey();
                    MolocoInitParams molocoInitParams = initParams;
                    if (!Intrinsics.areEqual(appKey, molocoInitParams != null ? molocoInitParams.getAppKey() : null)) {
                        MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "Init Job active with different appKey. Notifying listener and avoiding init", null, false, 12, null);
                        _failedMediations.add(initParam.getMediationInfo().getName());
                        MetricsRecorder.Companion.create(initParam.getMediationInfo().getName()).recordCountEvent(new com.moloco.sdk.acm.c(com.moloco.sdk.internal.client_metrics_data.b.f47913j.c()));
                        if (molocoInitializationListener != null) {
                            w.a(molocoInitializationListener, v.f48940f.a("Moloco SDK failed to initialize due to unexpected app key during existing initialization"));
                        }
                        return;
                    }
                    MolocoLogger.info$default(MolocoLogger.INSTANCE, "Moloco", "Init Job active with same appKey. Queuing listener and returning for mediator: " + initParam.getMediationInfo().getName(), null, false, 12, null);
                    String name = initParam.getMediationInfo().getName();
                    Map<String, List<MolocoInitializationListener>> map = pendingInitByMediator;
                    List<MolocoInitializationListener> arrayList = map.get(name);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        map.put(name, arrayList);
                    }
                    List<MolocoInitializationListener> list = arrayList;
                    if (molocoInitializationListener != null) {
                        list.add(molocoInitializationListener);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}

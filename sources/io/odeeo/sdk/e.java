package io.odeeo.sdk;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.C4089r;
import io.odeeo.sdk.e;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e {
    public static final /* synthetic */ KProperty<Object>[] B = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(e.class, "isApplicationInBackground", "isApplicationInBackground$odeeoSdk_release()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(e.class, "isPauseWhenReady", "isPauseWhenReady$odeeoSdk_release()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(e.class, "wasAudioFocusLossTransient", "getWasAudioFocusLossTransient$odeeoSdk_release()Z", 0)), Reflection.mutableProperty1(new MutablePropertyReference1Impl(e.class, "isAudibilityCurrentlyEnforced", "isAudibilityCurrentlyEnforced$odeeoSdk_release()Z", 0))};

    @Nullable
    public Job A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.f1.c f76717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c1.f f76718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C4089r f76719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final n f76720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.c2.e f76721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.v1.b f76722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f76723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f76724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final oc.a f76725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.h1.h f76726j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public final oc.a f76727k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public Handler f76728l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public Integer f76729m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f76730n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.k2.a f76731o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.k2.a f76732p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.k2.a f76733q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.k2.a f76734r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.s f76735s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    public final Observer<io.odeeo.internal.f1.g> f76736t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f76737u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    public final Observer<C4089r.d> f76738v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    public final Observer<Integer> f76739w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f76740x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    public final Observer<C4089r.b> f76741y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f76742z;

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AudioAd$1", f = "AudioAd.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76743a;

        /* JADX INFO: renamed from: io.odeeo.sdk.e$a$a, reason: collision with other inner class name */
        public static final class C1058a<T> implements kotlinx.coroutines.flow.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ e f76745a;

            public C1058a(e eVar) {
                this.f76745a = eVar;
            }

            public static final void a(e this$0, io.odeeo.internal.c1.a it) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "$it");
                this$0.handleLifecycleState$odeeoSdk_release(it);
            }

            @Override // kotlinx.coroutines.flow.f
            public /* bridge */ /* synthetic */ Object emit(Object obj, jc.c cVar) {
                return emit((io.odeeo.internal.c1.a) obj, (jc.c<? super kotlin.m>) cVar);
            }

            @Nullable
            public final Object emit(@NotNull final io.odeeo.internal.c1.a aVar, @NotNull jc.c<? super kotlin.m> cVar) {
                if (Intrinsics.areEqual(Thread.currentThread(), Looper.getMainLooper().getThread())) {
                    this.f76745a.handleLifecycleState$odeeoSdk_release(aVar);
                } else {
                    Handler handler = new Handler(Looper.getMainLooper());
                    final e eVar = this.f76745a;
                    handler.post(new Runnable() { // from class: io.odeeo.sdk.m0
                        @Override // java.lang.Runnable
                        public final void run() {
                            e.a.C1058a.a(eVar, aVar);
                        }
                    });
                }
                return kotlin.m.f77947a;
            }
        }

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return e.this.new a(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76743a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.e eVarDrop = FlowKt.drop(e.this.getViewModel$odeeoSdk_release().getLifecycleState(), 1);
                C1058a c1058a = new C1058a(e.this);
                this.f76743a = 1;
                if (eVarDrop.collect(c1058a, this) == coroutine_suspended) {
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
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f76746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f76747b;

        static {
            int[] iArr = new int[io.odeeo.internal.f1.f.values().length];
            iArr[io.odeeo.internal.f1.f.Ready.ordinal()] = 1;
            f76746a = iArr;
            int[] iArr2 = new int[io.odeeo.internal.c1.a.values().length];
            iArr2[io.odeeo.internal.c1.a.OnPaused.ordinal()] = 1;
            iArr2[io.odeeo.internal.c1.a.OnResumed.ordinal()] = 2;
            f76747b = iArr2;
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AudioAd$startTimer$1", f = "AudioAd.kt", i = {}, l = {396}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f76749b;

        public c(jc.c<? super c> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            c cVar2 = e.this.new c(cVar);
            cVar2.f76749b = obj;
            return cVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76748a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.s sVar = (kotlinx.coroutines.s) this.f76749b;
                e eVar = e.this;
                this.f76748a = 1;
                if (eVar.a(sVar, this) == coroutine_suspended) {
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
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((c) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AudioAd", f = "AudioAd.kt", i = {0, 0, 0, 1, 1, 1}, l = {403, 412}, m = "startTimerInternal", n = {"this", "$this$startTimerInternal", "lastPostedValue", "this", "$this$startTimerInternal", "lastPostedValue"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f76751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f76752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Object f76753c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f76754d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f76756f;

        public d(jc.c<? super d> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f76754d = obj;
            this.f76756f |= Integer.MIN_VALUE;
            return e.this.a((kotlinx.coroutines.s) null, this);
        }
    }

    /* JADX INFO: renamed from: io.odeeo.sdk.e$e, reason: collision with other inner class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.AudioAd$startTimerInternal$total$1", f = "AudioAd.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C1059e extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76757a;

        public C1059e(jc.c<? super C1059e> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return e.this.new C1059e(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f76757a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxDouble(((double) (e.this.getPlayer$odeeoSdk_release().getCurrentPosition() / e.this.getPlayer$odeeoSdk_release().getDuration())) * 100.0d);
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super Double> cVar) {
            return ((C1059e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public e(@NotNull io.odeeo.internal.f1.c player, @NotNull io.odeeo.internal.c1.f viewModel, @NotNull C4089r odeeoAudioManager, @Nullable n nVar, @NotNull io.odeeo.internal.c2.e eventTrackingManager, @NotNull io.odeeo.internal.v1.b adRequestType, boolean z10, int i10, @NotNull oc.a checkIsCovered, @NotNull io.odeeo.internal.h1.h odeeoSDKParameters, @NotNull oc.a isSuspended) {
        C4089r.b value;
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(odeeoAudioManager, "odeeoAudioManager");
        Intrinsics.checkNotNullParameter(eventTrackingManager, "eventTrackingManager");
        Intrinsics.checkNotNullParameter(adRequestType, "adRequestType");
        Intrinsics.checkNotNullParameter(checkIsCovered, "checkIsCovered");
        Intrinsics.checkNotNullParameter(odeeoSDKParameters, "odeeoSDKParameters");
        Intrinsics.checkNotNullParameter(isSuspended, "isSuspended");
        this.f76717a = player;
        this.f76718b = viewModel;
        this.f76719c = odeeoAudioManager;
        this.f76720d = nVar;
        this.f76721e = eventTrackingManager;
        this.f76722f = adRequestType;
        this.f76723g = z10;
        this.f76724h = i10;
        this.f76725i = checkIsCovered;
        this.f76726j = odeeoSDKParameters;
        this.f76727k = isSuspended;
        this.f76728l = new Handler(Looper.getMainLooper());
        this.f76731o = new io.odeeo.internal.k2.a(false);
        this.f76732p = new io.odeeo.internal.k2.a(false);
        this.f76733q = new io.odeeo.internal.k2.a(false);
        this.f76734r = new io.odeeo.internal.k2.a(false);
        kotlinx.coroutines.s sVarCoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release()));
        this.f76735s = sVarCoroutineScope;
        this.f76736t = new Observer() { // from class: io.odeeo.sdk.i0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                e.a(this.f76786a, (io.odeeo.internal.f1.g) obj);
            }
        };
        Observer<C4089r.d> observer = new Observer() { // from class: io.odeeo.sdk.j0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                e.a(this.f76789a, (C4089r.d) obj);
            }
        };
        this.f76738v = observer;
        Observer<Integer> observer2 = new Observer() { // from class: io.odeeo.sdk.k0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                e.a(this.f76790a, (Integer) obj);
            }
        };
        this.f76739w = observer2;
        Observer<C4089r.b> observer3 = new Observer() { // from class: io.odeeo.sdk.l0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                e.a(this.f76794a, (C4089r.b) obj);
            }
        };
        this.f76741y = observer3;
        BuildersKt__Builders_commonKt.launch$default(sVarCoroutineScope, null, null, new a(null), 3, null);
        LifecycleOwner lifecycleOwner = viewModel.getLifecycleOwner().get();
        if (lifecycleOwner != null) {
            getViewModel$odeeoSdk_release().getPlayerState().observe(lifecycleOwner, getPlayerStateDataObserver$odeeoSdk_release());
            this.f76737u = getOdeeoAudioManager$odeeoSdk_release().getVolumeChangeEvents$odeeoSdk_release().getValue() != null;
            getOdeeoAudioManager$odeeoSdk_release().getVolumeChangeEvents$odeeoSdk_release().observe(lifecycleOwner, observer);
            getOdeeoAudioManager$odeeoSdk_release().getFocusChangeEvents$odeeoSdk_release().observe(lifecycleOwner, observer2);
            boolean z11 = getOdeeoAudioManager$odeeoSdk_release().getHeadphoneEvents$odeeoSdk_release().getValue() != null;
            this.f76740x = z11;
            if (z11 && !odeeoSDKParameters.getSessionManager().getWasHeadphonesConnectedInCurrentSession() && (value = getOdeeoAudioManager$odeeoSdk_release().getHeadphoneEvents$odeeoSdk_release().getValue()) != null && value.isConnected()) {
                onHeadphoneEvent$odeeoSdk_release(value);
            }
            getOdeeoAudioManager$odeeoSdk_release().getHeadphoneEvents$odeeoSdk_release().observe(lifecycleOwner, observer3);
        }
        if (adRequestType.isPlainAd()) {
            odeeoAudioManager.setMuteEnabled(false);
        }
    }

    public static final void a(e this$0, io.odeeo.internal.f1.g gVar) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (b.f76746a[gVar.getState().ordinal()] != 1 || this$0.isPauseWhenReady$odeeoSdk_release()) {
            return;
        }
        this$0.c();
    }

    public static /* synthetic */ void checkIsVolumeReachedMinimum$odeeoSdk_release$default(e eVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = eVar.getDeviceVolumePercent();
        }
        eVar.checkIsVolumeReachedMinimum$odeeoSdk_release(f10);
    }

    public static /* synthetic */ boolean isResumeAllowForPlayer$odeeoSdk_release$default(e eVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = eVar.f76719c.isAudioFocused$odeeoSdk_release();
        }
        return eVar.isResumeAllowForPlayer$odeeoSdk_release(z10);
    }

    public static /* synthetic */ boolean isVolumeLowerThanMinimum$odeeoSdk_release$default(e eVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = eVar.getDeviceVolumePercent();
        }
        return eVar.isVolumeLowerThanMinimum$odeeoSdk_release(f10);
    }

    public static /* synthetic */ void rememberVolumeLevel$odeeoSdk_release$default(e eVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        eVar.rememberVolumeLevel$odeeoSdk_release(i10);
    }

    public final void abandonAudioFocus() {
        this.f76719c.abandonAudioFocus$odeeoSdk_release();
    }

    public final void attachPlayerEventListener$odeeoSdk_release() {
        this.f76717a.attachPlayerEventListener();
    }

    public final void b() {
        setApplicationInBackground$odeeoSdk_release(false);
        startTimer$odeeoSdk_release();
        requestAudioFocusIfNotMuted$odeeoSdk_release();
        boolean zIsResumeAllowedFor = AdPlaybackStateManager.INSTANCE.isResumeAllowedFor(this.f76722f);
        Boolean boolValueOf = isRewardedAd$odeeoSdk_release() ? Boolean.valueOf(isVolumeLowerThanMinimum$odeeoSdk_release$default(this, 0.0f, 1, null)) : null;
        boolean zBooleanValue = boolValueOf == null ? false : boolValueOf.booleanValue();
        boolean z10 = !isVolumeLowerThanMinimum$odeeoSdk_release(((this.f76729m != null ? r4.intValue() : 0) * 100) / this.f76719c.getStreamMaxVolume());
        if (zBooleanValue) {
            this.f76717a.attachPlayerEventListener();
            checkEdgeCasesForLowLevelPopUp$odeeoSdk_release(z10);
            return;
        }
        this.f76717a.refreshPlayerState();
        if (this.f76717a.isPlaying() || !zIsResumeAllowedFor) {
            return;
        }
        if (this.f76719c.isAudioFocused$odeeoSdk_release() || isMuteEnabled()) {
            this.f76717a.play(isApplicationInBackground$odeeoSdk_release());
            checkIsVolumeReachedMinimum$odeeoSdk_release(getDeviceVolumePercent());
        }
    }

    public final void c() {
        requestAudioFocusIfNotMuted$odeeoSdk_release();
        this.f76717a.play(isApplicationInBackground$odeeoSdk_release());
        showLowVolumePopupOrSetVolumeAutomatically$odeeoSdk_release();
        startTimer$odeeoSdk_release();
    }

    public final void cancelActiveJob$odeeoSdk_release() {
        Job job = this.A;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.A = null;
    }

    public final void checkEdgeCasesForLowLevelPopUp$odeeoSdk_release(boolean z10) {
        if (this.f76742z) {
            return;
        }
        if (z10) {
            checkIsVolumeReachedMinimum$odeeoSdk_release(getDeviceVolumePercent());
        } else {
            showLowVolumePopupOrSetVolumeAutomatically$odeeoSdk_release();
        }
    }

    public final void checkIsVolumeReachedMinimum$odeeoSdk_release(float f10) {
        this.f76718b.getVolumeCheckState().setValue(Boolean.valueOf(isVolumeLowerThanMinimum$odeeoSdk_release(f10)));
    }

    @NotNull
    public final kotlinx.coroutines.s createNewTimerCoroutineScope$odeeoSdk_release(@NotNull Job job) {
        Intrinsics.checkNotNullParameter(job, "job");
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault().plus(job));
    }

    public final void destroy() {
        CoroutineScopeKt.cancel$default(this.f76735s, null, 1, null);
    }

    public final void enforceVolumeIfNeeded$odeeoSdk_release() {
        if (this.f76719c.getAudioManagerStreamVolume$odeeoSdk_release() == 0 && !this.f76722f.isRewardedAd() && this.f76723g) {
            setVolumeToPercentLevel(this.f76724h);
            setAudibilityCurrentlyEnforced$odeeoSdk_release(true);
            a(p.f76815l);
        }
    }

    @NotNull
    public final oc.a getCheckIsCovered$odeeoSdk_release() {
        return this.f76725i;
    }

    @Nullable
    public final Job getCoroutineJob$odeeoSdk_release() {
        return this.A;
    }

    public final float getDeviceVolumePercent() {
        return io.odeeo.internal.k2.j.roundTwo(C4089r.getDeviceVolumePercent$default(this.f76719c, 0, 1, null));
    }

    @NotNull
    public final Handler getHandler$odeeoSdk_release() {
        return this.f76728l;
    }

    @NotNull
    public final C4089r getOdeeoAudioManager$odeeoSdk_release() {
        return this.f76719c;
    }

    @NotNull
    public final io.odeeo.internal.f1.c getPlayer$odeeoSdk_release() {
        return this.f76717a;
    }

    @NotNull
    public final Observer<io.odeeo.internal.f1.g> getPlayerStateDataObserver$odeeoSdk_release() {
        return this.f76736t;
    }

    @Nullable
    public final Integer getRememberedVolumeLevel$odeeoSdk_release() {
        return this.f76729m;
    }

    @NotNull
    public final io.odeeo.internal.c1.f getViewModel$odeeoSdk_release() {
        return this.f76718b;
    }

    public final boolean getWasAudioFocusLossTransient$odeeoSdk_release() {
        return this.f76733q.getValue(this, B[2]);
    }

    public final boolean getWasMinimumVolumeSetPriorToPlay$odeeoSdk_release() {
        return this.f76730n;
    }

    public final void handleLifecycleState$odeeoSdk_release(@Nullable io.odeeo.internal.c1.a aVar) {
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("lifecycleActivityStateObserver ", aVar));
        int i10 = aVar == null ? -1 : b.f76747b[aVar.ordinal()];
        if (i10 == 1) {
            a();
        } else {
            if (i10 != 2) {
                return;
            }
            b();
        }
    }

    public final boolean isApplicationInBackground$odeeoSdk_release() {
        return this.f76731o.getValue(this, B[0]);
    }

    public final boolean isAudibilityCurrentlyEnforced$odeeoSdk_release() {
        return this.f76734r.getValue(this, B[3]);
    }

    public final boolean isAudioFocused$odeeoSdk_release() {
        return this.f76719c.isAudioFocused$odeeoSdk_release();
    }

    public final boolean isMuteEnabled() {
        return this.f76719c.isMuteEnabled();
    }

    public final boolean isPauseWhenReady$odeeoSdk_release() {
        return this.f76732p.getValue(this, B[1]);
    }

    public final boolean isPlaying() {
        return !((Boolean) this.f76727k.invoke()).booleanValue() && this.f76717a.isPlaying();
    }

    public final boolean isPopupShown$odeeoSdk_release() {
        return this.f76742z;
    }

    public final boolean isResumeAllowForPlayer$odeeoSdk_release(boolean z10) {
        if ((isRewardedAd$odeeoSdk_release() && isVolumeLowerThanMinimum$odeeoSdk_release$default(this, 0.0f, 1, null)) || ((Boolean) this.f76725i.invoke()).booleanValue() || this.f76717a.isPlaying() || isApplicationInBackground$odeeoSdk_release()) {
            return false;
        }
        return z10 || isMuteEnabled();
    }

    public final boolean isRewardedAd$odeeoSdk_release() {
        return this.f76718b.getVolumeCheckState().hasActiveObservers();
    }

    public final boolean isStartedPlaying$odeeoSdk_release() {
        return this.f76717a.getCurrentPosition() > 0;
    }

    @NotNull
    public final oc.a isSuspended() {
        return this.f76727k;
    }

    public final boolean isVolumeLowerThanMinimum$odeeoSdk_release(float f10) {
        return f10 < ((float) this.f76726j.getConfigManager().getGlobalConfig().getRewardMinVolumeLevel());
    }

    public final void muteEnabled(boolean z10) {
        if (z10) {
            this.f76719c.abandonAudioFocus$odeeoSdk_release();
        } else if (!z10) {
            this.f76719c.requestAudioFocus$odeeoSdk_release();
        }
        this.f76719c.setMuteEnabled(z10);
        refreshVolume$odeeoSdk_release();
    }

    public final void onAudioFocusChange$odeeoSdk_release(final int i10) {
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onAudioFocusChange focusChange: ", Integer.valueOf(i10)));
        this.f76728l.post(new Runnable() { // from class: io.odeeo.sdk.h0
            @Override // java.lang.Runnable
            public final void run() {
                e.a(i10, this);
            }
        });
    }

    public final void onAudioVolumeChanged$odeeoSdk_release(@NotNull C4089r.d volumeChangeEvent) {
        Intrinsics.checkNotNullParameter(volumeChangeEvent, "volumeChangeEvent");
        checkIsVolumeReachedMinimum$odeeoSdk_release(getDeviceVolumePercent());
        if (volumeChangeEvent.isVolumeChangedByUser()) {
            a(p.f76814k);
            rememberVolumeLevel$odeeoSdk_release$default(this, 0, 1, null);
            if (isPlaying()) {
                this.f76726j.getSessionManager().setWasMinimumVolumeLevelSetByUserInCurrentSession(false);
            }
        }
    }

    public final void onHeadphoneEvent$odeeoSdk_release(@NotNull C4089r.b headphoneEvent) {
        Intrinsics.checkNotNullParameter(headphoneEvent, "headphoneEvent");
        io.odeeo.internal.w1.b.f76269a.d("onHeadphoneEvent " + headphoneEvent + " this: " + this);
        if (headphoneEvent instanceof C4089r.b.a) {
            if (!headphoneEvent.isConnected()) {
                a(p.E);
                return;
            } else {
                a(p.G);
                this.f76726j.getSessionManager().setWasHeadphonesConnectedInCurrentSession(true);
                return;
            }
        }
        if (headphoneEvent instanceof C4089r.b.C1060b) {
            if (!headphoneEvent.isConnected()) {
                a(p.F);
            } else {
                a(p.H);
                this.f76726j.getSessionManager().setWasHeadphonesConnectedInCurrentSession(true);
            }
        }
    }

    public final void pausePlayer$odeeoSdk_release() {
        this.f76717a.pause(isApplicationInBackground$odeeoSdk_release());
    }

    public final void play() {
        if (this.f76722f.isPlainAd() || !this.f76730n) {
            rememberVolumeLevel$odeeoSdk_release$default(this, 0, 1, null);
            this.f76730n = false;
        }
        enforceVolumeIfNeeded$odeeoSdk_release();
        this.f76717a.prepare(this.f76718b.getAdInfo().getMediaFileSpeed$odeeoSdk_release());
    }

    public final void refreshVolume$odeeoSdk_release() {
        if (this.f76719c.isMuteEnabled()) {
            this.f76717a.setVolume(0.0f);
        } else {
            this.f76717a.setVolume(1.0f);
        }
    }

    public final void rememberVolumeLevel$odeeoSdk_release(int i10) {
        this.f76729m = Integer.valueOf(Math.max(i10, this.f76719c.getAudioManagerStreamVolume$odeeoSdk_release()));
    }

    public final boolean requestAudioFocusIfNotMuted$odeeoSdk_release() {
        return (!isMuteEnabled() || this.f76722f.isRewardedAd()) && this.f76719c.requestAudioFocus$odeeoSdk_release() == 1;
    }

    public final void restoreVolumeLevelIfNeeded$odeeoSdk_release() {
        Integer num;
        if ((this.f76722f.isRewardedAd() || isAudibilityCurrentlyEnforced$odeeoSdk_release()) && (num = this.f76729m) != null) {
            int iIntValue = num.intValue();
            if (this.f76719c.getAudioManagerStreamVolume$odeeoSdk_release() != iIntValue) {
                this.f76719c.setVolumeToRawLevel(iIntValue);
                setAudibilityCurrentlyEnforced$odeeoSdk_release(false);
                a(p.f76815l);
            }
            this.f76719c.setLastLogicChangedVolume$odeeoSdk_release(iIntValue);
        }
    }

    public final boolean resumePlayer$odeeoSdk_release() {
        if (isResumeAllowForPlayer$odeeoSdk_release(requestAudioFocusIfNotMuted$odeeoSdk_release()) && AdPlaybackStateManager.INSTANCE.isResumeAllowedFor(this.f76722f)) {
            this.f76717a.play(isApplicationInBackground$odeeoSdk_release());
            return true;
        }
        io.odeeo.internal.w1.b.f76269a.d("resumePlayer return false");
        return false;
    }

    public final void setApplicationInBackground$odeeoSdk_release(boolean z10) {
        this.f76731o.setValue(this, B[0], z10);
    }

    public final void setAudibilityCurrentlyEnforced$odeeoSdk_release(boolean z10) {
        this.f76734r.setValue(this, B[3], z10);
    }

    public final void setAudioFocused$odeeoSdk_release(boolean z10) {
        this.f76719c.setAudioFocused$odeeoSdk_release(z10);
    }

    public final void setCoroutineJob$odeeoSdk_release(@Nullable Job job) {
        this.A = job;
    }

    public final void setHandler$odeeoSdk_release(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.f76728l = handler;
    }

    public final void setMinimRewardVolumeLevel() {
        this.f76726j.getSessionManager().setWasMinimumVolumeLevelSetByUserInCurrentSession(true);
        setVolumeToPercentLevel(this.f76726j.getConfigManager().getGlobalConfig().getRewardMinVolumeLevel());
        a(p.f76815l);
    }

    public final void setMinimumVolumeIfRestoreZero$odeeoSdk_release() {
        if (this.f76719c.getAudioManagerStreamVolume$odeeoSdk_release() == 0 && this.f76729m == null) {
            this.f76719c.setVolumeToPercentLevel(this.f76726j.getConfigManager().getGlobalConfig().getRewardMinVolumeLevel());
            a(p.f76815l);
        }
    }

    public final void setPauseWhenReady$odeeoSdk_release(boolean z10) {
        this.f76732p.setValue(this, B[1], z10);
    }

    public final void setPausedWhenReady$odeeoSdk_release(boolean z10) {
        setPauseWhenReady$odeeoSdk_release(z10);
    }

    public final void setPopupShown$odeeoSdk_release(boolean z10) {
        this.f76742z = z10;
    }

    public final void setRememberedVolumeLevel$odeeoSdk_release(@Nullable Integer num) {
        this.f76729m = num;
    }

    public final boolean setRewardedVolumeIfNeeded$odeeoSdk_release() {
        if (getDeviceVolumePercent() >= this.f76726j.getConfigManager().getGlobalConfig().getRewardMinVolumeLevel() || !isRewardedAd$odeeoSdk_release() || isStartedPlaying$odeeoSdk_release() || !this.f76726j.getSessionManager().getWasMinimumVolumeLevelSetByUserInCurrentSession()) {
            return false;
        }
        rememberVolumeLevel$odeeoSdk_release$default(this, 0, 1, null);
        this.f76719c.setVolumeToPercentLevel(this.f76726j.getConfigManager().getGlobalConfig().getRewardMinVolumeLevel());
        this.f76730n = true;
        a(p.f76815l);
        return true;
    }

    public final void setVolumeToPercentLevel(int i10) {
        this.f76719c.setVolumeToPercentLevel(i10);
    }

    public final void setWasAudioFocusLossTransient$odeeoSdk_release(boolean z10) {
        this.f76733q.setValue(this, B[2], z10);
    }

    public final void setWasMinimumVolumeSetPriorToPlay$odeeoSdk_release(boolean z10) {
        this.f76730n = z10;
    }

    public final void showLowVolumePopupOrSetVolumeAutomatically$odeeoSdk_release() {
        if (isVolumeLowerThanMinimum$odeeoSdk_release(getDeviceVolumePercent()) && isRewardedAd$odeeoSdk_release()) {
            io.odeeo.internal.w1.b.f76269a.d("showLowVolumePopupOrSetVolumeAutomatically showPopup");
            this.f76718b.getVolumeCheckState().setValue(Boolean.TRUE);
        }
    }

    public final void startTimer$odeeoSdk_release() {
        cancelActiveJob$odeeoSdk_release();
        CompletableJob completableJobJob$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.A = completableJobJob$default;
        BuildersKt__Builders_commonKt.launch$default(createNewTimerCoroutineScope$odeeoSdk_release(completableJobJob$default), null, null, new c(null), 3, null);
    }

    public final void stopAndRelease() {
        if (this.f76718b.getLifecycleOwner().get() != null) {
            getViewModel$odeeoSdk_release().getPlayerState().removeObserver(getPlayerStateDataObserver$odeeoSdk_release());
            getOdeeoAudioManager$odeeoSdk_release().getVolumeChangeEvents$odeeoSdk_release().removeObserver(this.f76738v);
            getOdeeoAudioManager$odeeoSdk_release().getFocusChangeEvents$odeeoSdk_release().removeObserver(this.f76739w);
            getOdeeoAudioManager$odeeoSdk_release().getHeadphoneEvents$odeeoSdk_release().removeObserver(this.f76741y);
        }
        this.f76717a.stop();
        this.f76717a.release();
        this.f76719c.abandonAudioFocus$odeeoSdk_release();
        destroy();
    }

    public final void stopTimer$odeeoSdk_release() {
        cancelActiveJob$odeeoSdk_release();
    }

    public static final void a(e this$0, C4089r.d volumeChangeEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.f76737u) {
            this$0.f76737u = false;
        } else {
            if (((Boolean) this$0.f76727k.invoke()).booleanValue()) {
                return;
            }
            Intrinsics.checkNotNullExpressionValue(volumeChangeEvent, "volumeChangeEvent");
            this$0.onAudioVolumeChanged$odeeoSdk_release(volumeChangeEvent);
        }
    }

    public static final void a(e this$0, Integer focusState) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullExpressionValue(focusState, "focusState");
        this$0.onAudioFocusChange$odeeoSdk_release(focusState.intValue());
    }

    public static final void a(e this$0, C4089r.b headphoneEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.f76740x) {
            this$0.f76740x = false;
        } else {
            Intrinsics.checkNotNullExpressionValue(headphoneEvent, "headphoneEvent");
            this$0.onHeadphoneEvent$odeeoSdk_release(headphoneEvent);
        }
    }

    public static final void a(int i10, e this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i10 == -2) {
            this$0.a(p.f76810g);
            n nVar = this$0.f76720d;
            if (nVar != null) {
                nVar.onPause(AdUnit.StateChangeReason.AudioSessionInterruption);
            }
            this$0.pausePlayer$odeeoSdk_release();
            this$0.setWasAudioFocusLossTransient$odeeoSdk_release(true);
            return;
        }
        if (i10 == 1 && isResumeAllowForPlayer$odeeoSdk_release$default(this$0, false, 1, null)) {
            if (this$0.getWasAudioFocusLossTransient$odeeoSdk_release()) {
                this$0.a(p.f76811h);
                n nVar2 = this$0.f76720d;
                if (nVar2 != null) {
                    nVar2.onResume(AdUnit.StateChangeReason.AudioSessionInterruptionEnd);
                }
                this$0.setWasAudioFocusLossTransient$odeeoSdk_release(false);
            }
            if (((Boolean) this$0.f76727k.invoke()).booleanValue()) {
                return;
            }
            this$0.resumePlayer$odeeoSdk_release();
        }
    }

    public final void a() {
        setApplicationInBackground$odeeoSdk_release(true);
        stopTimer$odeeoSdk_release();
        pausePlayer$odeeoSdk_release();
        this.f76719c.abandonAudioFocus$odeeoSdk_release();
    }

    /* JADX WARN: Path cross not found for [B:26:0x0087, B:28:0x008d], limit reached: 34 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ae -> B:13:0x0038). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlinx.coroutines.s r11, jc.c<? super kotlin.m> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof io.odeeo.sdk.e.d
            if (r0 == 0) goto L13
            r0 = r12
            io.odeeo.sdk.e$d r0 = (io.odeeo.sdk.e.d) r0
            int r1 = r0.f76756f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f76756f = r1
            goto L18
        L13:
            io.odeeo.sdk.e$d r0 = new io.odeeo.sdk.e$d
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f76754d
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.f76756f
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L54
            if (r2 == r5) goto L44
            if (r2 != r4) goto L3c
            java.lang.Object r11 = r0.f76753c
            java.lang.Integer r11 = (java.lang.Integer) r11
            java.lang.Object r2 = r0.f76752b
            kotlinx.coroutines.s r2 = (kotlinx.coroutines.s) r2
            java.lang.Object r6 = r0.f76751a
            io.odeeo.sdk.e r6 = (io.odeeo.sdk.e) r6
            kotlin.ResultKt.throwOnFailure(r12)
        L38:
            r12 = r11
            r11 = r2
            r2 = r6
            goto L59
        L3c:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L44:
            java.lang.Object r11 = r0.f76753c
            java.lang.Integer r11 = (java.lang.Integer) r11
            java.lang.Object r2 = r0.f76752b
            kotlinx.coroutines.s r2 = (kotlinx.coroutines.s) r2
            java.lang.Object r6 = r0.f76751a
            io.odeeo.sdk.e r6 = (io.odeeo.sdk.e) r6
            kotlin.ResultKt.throwOnFailure(r12)
            goto L7e
        L54:
            kotlin.ResultKt.throwOnFailure(r12)
            r2 = r10
            r12 = r3
        L59:
            boolean r6 = kotlinx.coroutines.CoroutineScopeKt.isActive(r11)
            if (r6 == 0) goto Lb1
            io.odeeo.sdk.OdeeoSDK r6 = io.odeeo.sdk.OdeeoSDK.INSTANCE
            kotlinx.coroutines.r0 r6 = r6.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release()
            io.odeeo.sdk.e$e r7 = new io.odeeo.sdk.e$e
            r7.<init>(r3)
            r0.f76751a = r2
            r0.f76752b = r11
            r0.f76753c = r12
            r0.f76756f = r5
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r7, r0)
            if (r6 != r1) goto L79
            return r1
        L79:
            r9 = r2
            r2 = r11
            r11 = r12
            r12 = r6
            r6 = r9
        L7e:
            java.lang.Number r12 = (java.lang.Number) r12
            double r7 = r12.doubleValue()
            int r12 = (int) r7
            if (r11 == 0) goto L8d
            int r7 = r11.intValue()
            if (r7 == r12) goto La0
        L8d:
            io.odeeo.internal.c1.f r11 = r6.getViewModel$odeeoSdk_release()
            androidx.lifecycle.MutableLiveData r11 = r11.getTimerTick()
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r12)
            r11.postValue(r7)
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r12)
        La0:
            r0.f76751a = r6
            r0.f76752b = r2
            r0.f76753c = r11
            r0.f76756f = r4
            r7 = 50
            java.lang.Object r12 = kotlinx.coroutines.DelayKt.delay(r7, r0)
            if (r12 != r1) goto L38
            return r1
        Lb1:
            kotlin.m r11 = kotlin.m.f77947a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.e.a(kotlinx.coroutines.s, jc.c):java.lang.Object");
    }

    public final void a(p pVar) {
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("sendTrackingEvent ", pVar));
        io.odeeo.internal.c2.e.sendInternalTrackingEvent$default(this.f76721e, new io.odeeo.internal.c2.b(this.f76718b.getInternalEventUrl(), new io.odeeo.internal.c2.c(pVar.eventId(), this.f76718b.getAdInfo().getTrackingEventPayload$odeeoSdk_release(), Integer.valueOf(pVar.getCode()), null, null, null, Float.valueOf(getDeviceVolumePercent()), null, null, 0L, io.odeeo.internal.c2.d.f70787a.map(pVar, isAudibilityCurrentlyEnforced$odeeoSdk_release(), this.f76722f.isRewardedAd()), null, null, 7096, null)), null, 2, null);
    }
}

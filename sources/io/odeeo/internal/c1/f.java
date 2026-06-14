package io.odeeo.internal.c1;

import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import io.odeeo.internal.k2.n;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.AdUnitBase;
import io.odeeo.sdk.OdeeoSDK;
import io.odeeo.sdk.advertisement.data.AdInfo;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final WeakReference<LifecycleOwner> f70768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final AdInfo f70769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Resources f70770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.e f70771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final MutableLiveData<io.odeeo.internal.f1.g> f70772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final LiveData<io.odeeo.internal.f1.g> f70773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final MutableLiveData<Integer> f70774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final MutableLiveData<Boolean> f70775h;

    public static final class a implements kotlinx.coroutines.flow.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.flow.e f70776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ f f70777b;

        /* JADX INFO: renamed from: io.odeeo.internal.c1.f$a$a, reason: collision with other inner class name */
        public static final class C0946a<T> implements kotlinx.coroutines.flow.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ kotlinx.coroutines.flow.f f70778a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ f f70779b;

            /* JADX INFO: renamed from: io.odeeo.internal.c1.f$a$a$a, reason: collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.advertisement.OdeeoViewModel$special$$inlined$map$1$2", f = "OdeeoViewModel.kt", i = {}, l = {224}, m = "emit", n = {}, s = {})
            public static final class C0947a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f70780a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f70781b;

                public C0947a(jc.c cVar) {
                    super(cVar);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.f70780a = obj;
                    this.f70781b |= Integer.MIN_VALUE;
                    return C0946a.this.emit(null, this);
                }
            }

            public C0946a(kotlinx.coroutines.flow.f fVar, f fVar2) {
                this.f70778a = fVar;
                this.f70779b = fVar2;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.f
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, @org.jetbrains.annotations.NotNull jc.c r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof io.odeeo.internal.c1.f.a.C0946a.C0947a
                    if (r0 == 0) goto L13
                    r0 = r6
                    io.odeeo.internal.c1.f$a$a$a r0 = (io.odeeo.internal.c1.f.a.C0946a.C0947a) r0
                    int r1 = r0.f70781b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f70781b = r1
                    goto L18
                L13:
                    io.odeeo.internal.c1.f$a$a$a r0 = new io.odeeo.internal.c1.f$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f70780a
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
                    int r2 = r0.f70781b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.throwOnFailure(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.throwOnFailure(r6)
                    kotlinx.coroutines.flow.f r6 = r4.f70778a
                    java.lang.Boolean r5 = (java.lang.Boolean) r5
                    boolean r5 = r5.booleanValue()
                    io.odeeo.internal.c1.f r2 = r4.f70779b
                    io.odeeo.internal.c1.a r5 = r2.handleStates$odeeoSdk_release(r5)
                    r0.f70781b = r3
                    java.lang.Object r5 = r6.emit(r5, r0)
                    if (r5 != r1) goto L4b
                    return r1
                L4b:
                    kotlin.m r5 = kotlin.m.f77947a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.c1.f.a.C0946a.emit(java.lang.Object, jc.c):java.lang.Object");
            }
        }

        public a(kotlinx.coroutines.flow.e eVar, f fVar) {
            this.f70776a = eVar;
            this.f70777b = fVar;
        }

        @Override // kotlinx.coroutines.flow.e
        @Nullable
        public Object collect(@NotNull kotlinx.coroutines.flow.f fVar, @NotNull jc.c cVar) {
            Object objCollect = this.f70776a.collect(new C0946a(fVar, this.f70777b), cVar);
            return objCollect == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCollect : m.f77947a;
        }
    }

    public f(@NotNull WeakReference<LifecycleOwner> lifecycleOwner, @NotNull AdInfo adInfo, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f70768a = lifecycleOwner;
        this.f70769b = adInfo;
        this.f70770c = resources;
        this.f70771d = FlowKt.distinctUntilChanged(new a(OdeeoSDK.INSTANCE.isPausedFlow$odeeoSdk_release(), this));
        MutableLiveData<io.odeeo.internal.f1.g> mutableLiveData = new MutableLiveData<>();
        this.f70772e = mutableLiveData;
        this.f70773f = n.distinctUntilChanged(mutableLiveData);
        this.f70774g = new MutableLiveData<>();
        this.f70775h = new MutableLiveData<>();
    }

    @NotNull
    public final AdInfo getAdInfo() {
        return this.f70769b;
    }

    @NotNull
    public final List<String> getExternalEventUrl(@NotNull AdUnitBase.TrackEvent trackEvent) {
        Intrinsics.checkNotNullParameter(trackEvent, "trackEvent");
        return this.f70769b.getEvent$odeeoSdk_release(trackEvent);
    }

    @NotNull
    public final String getInternalEventUrl() {
        return OdeeoSDK.INSTANCE.getOdeeoSDKCore$odeeoSdk_release().getPoParameters$odeeoSdk_release().getConfigManager().getGlobalConfig().getTrackingEventApi();
    }

    @NotNull
    public final WeakReference<LifecycleOwner> getLifecycleOwner() {
        return this.f70768a;
    }

    @NotNull
    public final kotlinx.coroutines.flow.e getLifecycleState() {
        return this.f70771d;
    }

    @NotNull
    public final io.odeeo.internal.c1.a getNewStateValue(@Nullable io.odeeo.internal.c1.a aVar, @Nullable io.odeeo.internal.c1.a aVar2) {
        return aVar2 == io.odeeo.internal.c1.a.OnResumed ? aVar == null ? io.odeeo.internal.c1.a.OnPaused : aVar : io.odeeo.internal.c1.a.OnPaused;
    }

    @NotNull
    public final LiveData<io.odeeo.internal.f1.g> getPlayerState() {
        return this.f70773f;
    }

    @NotNull
    public final Resources getResources() {
        return this.f70770c;
    }

    public final int getTimeToRewardInSeconds(@NotNull AdUnit.RewardType rewardType) {
        Intrinsics.checkNotNullParameter(rewardType, "rewardType");
        return OdeeoSDK.INSTANCE.getOdeeoSDKCore$odeeoSdk_release().getPoParameters$odeeoSdk_release().getConfigManager().getRewardLevelTimeMS(rewardType) / 1000;
    }

    @NotNull
    public final MutableLiveData<Integer> getTimerTick() {
        return this.f70774g;
    }

    @NotNull
    public final MutableLiveData<Boolean> getVolumeCheckState() {
        return this.f70775h;
    }

    @NotNull
    public final MutableLiveData<io.odeeo.internal.f1.g> get_playerState() {
        return this.f70772e;
    }

    @NotNull
    public final io.odeeo.internal.c1.a handleStates$odeeoSdk_release(boolean z10) {
        return z10 ? io.odeeo.internal.c1.a.OnPaused : io.odeeo.internal.c1.a.OnResumed;
    }
}

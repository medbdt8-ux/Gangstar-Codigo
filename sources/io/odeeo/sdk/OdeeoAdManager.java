package io.odeeo.sdk;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.annotation.GuardedBy;
import androidx.webkit.ProxyConfig;
import io.odeeo.sdk.AdPosition;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.common.SdkInitializationListener;
import io.odeeo.sdk.displaybanner.listener.DisplayListener;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class OdeeoAdManager {

    @NotNull
    public static final OdeeoAdManager INSTANCE = new OdeeoAdManager();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("adUnitsLock")
    @NotNull
    public static final Map<String, AdUnit> f76636a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Object f76637b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("bannerAdLock")
    @NotNull
    public static final Set<String> f76638c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @GuardedBy("bannerAdLock")
    @NotNull
    public static final Map<String, io.odeeo.internal.l1.k> f76639d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Object f76640e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public static kotlinx.coroutines.s f76641f = CoroutineScopeKt.CoroutineScope(OdeeoSDK.INSTANCE.getODEEO_MAIN_THREAD_DISPATCHER$odeeoSdk_release().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public static final kotlin.f f76642g = kotlin.g.lazy(b.f76647a);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public static final c f76643h;

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.OdeeoAdManager$destroyAdUnit$1", f = "OdeeoAdManager.kt", i = {0}, l = {327}, m = "invokeSuspend", n = {"unit"}, s = {"L$0"})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f76644a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f76645b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f76646c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, jc.c<? super a> cVar) {
            super(2, cVar);
            this.f76646c = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new a(this.f76646c, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            AdUnit adUnit;
            AdUnit adUnit2;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76645b;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Object obj2 = OdeeoAdManager.f76637b;
                String str = this.f76646c;
                synchronized (obj2) {
                    adUnit = (AdUnit) OdeeoAdManager.f76636a.get(str);
                }
                if (adUnit == null) {
                    Object obj3 = OdeeoAdManager.f76640e;
                    String str2 = this.f76646c;
                    synchronized (obj3) {
                        io.odeeo.internal.l1.k kVar = (io.odeeo.internal.l1.k) OdeeoAdManager.f76639d.get(str2);
                        if (kVar == null) {
                            kotlin.m mVar = kotlin.m.f77947a;
                            io.odeeo.internal.w1.b.f76269a.w("destroyAdUnit failed, " + OdeeoAdManager.INSTANCE.a(this.f76646c) + " has not been created.");
                            return kotlin.m.f77947a;
                        }
                        io.odeeo.internal.w1.b.f76269a.i("Destroying ad unit for " + OdeeoAdManager.INSTANCE.a(str2) + '.');
                        kVar.destroyAd();
                        OdeeoAdManager.f76639d.remove(str2);
                        OdeeoAdManager.f76638c.remove(str2);
                        return kotlin.m.f77947a;
                    }
                }
                adUnit.flagForDestruction$odeeoSdk_release();
                if (adUnit.isPlaying$odeeoSdk_release()) {
                    adUnit.removeAd$odeeoSdk_release();
                    Job removeAdJob$odeeoSdk_release = adUnit.getRemoveAdJob$odeeoSdk_release();
                    if (removeAdJob$odeeoSdk_release != null) {
                        this.f76644a = adUnit;
                        this.f76645b = 1;
                        if (removeAdJob$odeeoSdk_release.join(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                adUnit2 = adUnit;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                adUnit2 = (AdUnit) this.f76644a;
                ResultKt.throwOnFailure(obj);
            }
            adUnit2.release$odeeoSdk_release();
            Object obj4 = OdeeoAdManager.f76637b;
            String str3 = this.f76646c;
            synchronized (obj4) {
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public static final class b extends Lambda implements oc.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f76647a = new b();

        public b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        public final io.odeeo.internal.l1.t invoke() {
            return OdeeoSDK.INSTANCE.getOdeeoSDKCore$odeeoSdk_release().getAppComponent$odeeoSdk_release().getDisplayBannerFactory();
        }
    }

    public static final class c implements SdkInitializationListener {
        @Override // io.odeeo.sdk.common.SdkInitializationListener
        public void onInitializationFailed(int i10, @NotNull String errorMessage) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        }

        @Override // io.odeeo.sdk.common.SdkInitializationListener
        public void onInitializationSucceed() {
            OdeeoAdManager.INSTANCE.a();
        }
    }

    static {
        c cVar = new c();
        f76643h = cVar;
        OdeeoSDK.addOnInitializationListener(cVar);
    }

    public static final void createAudioBannerAd(@NotNull Activity activity, @NotNull String placementID) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        INSTANCE.a(activity, io.odeeo.internal.v1.b.AudioBannerAd, placementID);
    }

    public static final void createAudioIconAd(@NotNull Activity activity, @NotNull String placementID) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        INSTANCE.a(activity, io.odeeo.internal.v1.b.AudioIconAd, placementID);
    }

    @NotNull
    public static final View createDisplayBannerAd(@NotNull Activity activity, @NotNull String placementID) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76640e) {
            try {
                boolean zIsInitialized = io.odeeo.internal.g1.a.f72168a.isInitialized();
                Map<String, io.odeeo.internal.l1.k> map = f76639d;
                io.odeeo.internal.l1.k kVar = map.get(placementID);
                if (kVar != null) {
                    if (kVar.getActivity() == activity) {
                        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
                        bVar.w(Intrinsics.stringPlus("createDisplayBannerView() called when view already created - current state: ", kVar.getState()));
                        bVar.i("Returning existing DisplayBanner view for " + INSTANCE.a(placementID) + '.');
                        return kVar.getExistingDisplayBannerView();
                    }
                    kVar.removeAd();
                    map.remove(placementID);
                }
                if (zIsInitialized) {
                    io.odeeo.internal.w1.b.f76269a.i(Intrinsics.stringPlus("Creating display banner view for placement: ", INSTANCE.a(placementID)));
                } else {
                    u odeeoSDKCore$odeeoSdk_release = OdeeoSDK.INSTANCE.getOdeeoSDKCore$odeeoSdk_release();
                    Context applicationContext = activity.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "activity.applicationContext");
                    u.initDi$odeeoSdk_release$default(odeeoSDKCore$odeeoSdk_release, applicationContext, null, 2, null);
                    io.odeeo.internal.w1.b.f76269a.w("Created new DisplayBannerAdUnit for placementID " + INSTANCE.a(placementID) + " on hold, waiting for a successful init");
                }
                OdeeoAdManager odeeoAdManager = INSTANCE;
                io.odeeo.internal.l1.k kVarCreate = odeeoAdManager.b().create(activity, odeeoAdManager.b(placementID));
                map.put(placementID, kVarCreate);
                if (zIsInitialized) {
                    io.odeeo.internal.w1.b.f76269a.d("Created new DisplayBannerAdUnit for " + odeeoAdManager.a(placementID) + '.');
                }
                return kVarCreate.createDisplayBannerView();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void createRewardedAudioBannerAd(@NotNull Activity activity, @NotNull String placementID) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        INSTANCE.a(activity, io.odeeo.internal.v1.b.RewardedAudioBannerAd, placementID);
    }

    public static final void createRewardedAudioIconAd(@NotNull Activity activity, @NotNull String placementID) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        INSTANCE.a(activity, io.odeeo.internal.v1.b.RewardedAudioIconAd, placementID);
    }

    public static final void destroyAdUnit(@NotNull String placementID) {
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        BuildersKt__Builders_commonKt.launch$default(f76641f, null, null, new a(placementID, null), 3, null);
    }

    public static final boolean isAdAvailable(@NotNull String placementID) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit != null) {
            return adUnit.isAdAvailable();
        }
        synchronized (f76640e) {
            try {
                io.odeeo.internal.l1.k kVar = f76639d.get(placementID);
                if (kVar == null) {
                    kotlin.m mVar = kotlin.m.f77947a;
                    io.odeeo.internal.w1.b.f76269a.w("IsAdAvailable failed, " + INSTANCE.a(placementID) + " has not been created.");
                    return false;
                }
                boolean zIsAdAvailable = kVar.isAdAvailable();
                if (zIsAdAvailable) {
                    io.odeeo.internal.w1.b.f76269a.i("Ad is available for " + INSTANCE.a(placementID) + '.');
                } else {
                    io.odeeo.internal.w1.b.f76269a.w("Ad is not available for " + INSTANCE.a(placementID) + '.');
                }
                return zIsAdAvailable;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final boolean isAdCached(@NotNull String placementID) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        if (!isPlacementExist(placementID)) {
            io.odeeo.internal.w1.b.f76269a.w("IsAdCached failed, placement doesn't exist");
            return false;
        }
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            return false;
        }
        return adUnit.isAdCached();
    }

    public static final boolean isAdPlaying(@NotNull String placementID) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        if (!isPlacementExist(placementID)) {
            io.odeeo.internal.w1.b.f76269a.w("IsAdPlaying failed, placement doesn't exist");
            return false;
        }
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            return false;
        }
        return adUnit.isPlaying$odeeoSdk_release();
    }

    public static final boolean isAnyAdPlaying() {
        synchronized (f76637b) {
            Iterator<Map.Entry<String, AdUnit>> it = f76636a.entrySet().iterator();
            while (it.hasNext()) {
                if (it.next().getValue().isStartedPlaying$odeeoSdk_release()) {
                    return true;
                }
            }
            kotlin.m mVar = kotlin.m.f77947a;
            return false;
        }
    }

    public static final boolean isPlacementExist(@NotNull String placementID) {
        boolean zContainsKey;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76637b) {
            if (f76636a.containsKey(placementID)) {
                return true;
            }
            kotlin.m mVar = kotlin.m.f77947a;
            synchronized (f76640e) {
                zContainsKey = f76639d.containsKey(placementID);
            }
            return zContainsKey;
        }
    }

    public static final void loadAd(@NotNull String placementID) {
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76640e) {
            io.odeeo.internal.l1.k kVar = f76639d.get(placementID);
            if (kVar == null) {
                io.odeeo.internal.w1.b.f76269a.w("loadAd failed, " + INSTANCE.a(placementID) + " has not been created.");
                return;
            }
            if (!io.odeeo.internal.g1.a.f72168a.isInitialized()) {
                Set<String> set = f76638c;
                if (set.contains(placementID)) {
                    io.odeeo.internal.w1.b.f76269a.w("Another loadAd is triggered and waiting for a response.");
                    kVar.triggerMultipleLoadAdCallsDuringHoldError();
                    return;
                } else {
                    io.odeeo.internal.w1.b.f76269a.w("SDK is not initialized. Ad unit creation and Ad load will be done automatically after a successful initialization.");
                    set.add(placementID);
                    return;
                }
            }
            io.odeeo.internal.w1.b.f76269a.i("Loading ad for " + INSTANCE.a(placementID) + '.');
            kVar.loadAd();
            kotlin.m mVar = kotlin.m.f77947a;
        }
    }

    public static final void removeAd(@NotNull String placementID) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit != null) {
            adUnit.removeAd$odeeoSdk_release();
            return;
        }
        synchronized (f76640e) {
            io.odeeo.internal.l1.k kVar = f76639d.get(placementID);
            if (kVar != null) {
                io.odeeo.internal.w1.b.f76269a.i("Removing ad for " + INSTANCE.a(placementID) + '.');
                kVar.removeAd();
                return;
            }
            io.odeeo.internal.w1.b.f76269a.w("removeAd failed, " + INSTANCE.a(placementID) + " has not been created.");
            kotlin.m mVar = kotlin.m.f77947a;
        }
    }

    public static final void resumeAd(@NotNull String placementID) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("ResumeAd failed, placement doesn't exist");
        } else {
            adUnit.resumeAd();
        }
    }

    public static final void setAdapterInformation(@NotNull String placementID, @NotNull String mediationName, @NotNull String mediationVersion, @NotNull String adapterVersion) {
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(mediationName, "mediationName");
        Intrinsics.checkNotNullParameter(mediationVersion, "mediationVersion");
        Intrinsics.checkNotNullParameter(adapterVersion, "adapterVersion");
        io.odeeo.internal.b1.a aVar = new io.odeeo.internal.b1.a(mediationName, mediationVersion, adapterVersion);
        synchronized (f76640e) {
            io.odeeo.internal.l1.k kVar = f76639d.get(placementID);
            if (kVar == null) {
                io.odeeo.internal.w1.b.f76269a.w("setAdapterInformation failed, " + INSTANCE.a(placementID) + " has not been created.");
                kotlin.m mVar = kotlin.m.f77947a;
                return;
            }
            kVar.setAdapterInformation(aVar);
            io.odeeo.internal.w1.b.f76269a.i("Adapter information set for " + INSTANCE.a(placementID) + ": " + aVar);
        }
    }

    public static final void setAudioListener(@NotNull String placementID, @Nullable AdListener adListener) {
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76637b) {
            try {
                AdUnit adUnit = f76636a.get(placementID);
                if (adUnit != null) {
                    adUnit.setAudioAdListener$odeeoSdk_release(adListener);
                    io.odeeo.internal.w1.b.f76269a.i("Audio listener set for " + placementID + '.');
                } else {
                    io.odeeo.internal.w1.b.f76269a.w("setAudioListener failed, " + placementID + " has not been created.");
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void setAudioOnlyAnimationColor(@NotNull String placementID, @NotNull String hexColor) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(hexColor, "hexColor");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SetAudioOnlyAnimation failed, placement doesn't exist");
        } else {
            adUnit.getVisualizationManager$odeeoSdk_release().setAudioOnlyAnimationColor(hexColor);
        }
    }

    public static final void setAudioOnlyBackgroundColor(@NotNull String placementID, @NotNull String hexColor) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(hexColor, "hexColor");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SetAudioOnlyBackground failed, placement doesn't exist");
        } else {
            adUnit.getVisualizationManager$odeeoSdk_release().setAudioOnlyBackgroundColor(hexColor);
        }
    }

    public static final void setBannerPosition(@NotNull String placementID, @NotNull AdPosition.BannerPosition position) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(position, "position");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SetBannerPosition failed, placement doesn't exist");
        } else {
            adUnit.setBannerPosition$odeeoSdk_release(position);
        }
    }

    public static final void setCustomTag(@NotNull String placementID, @NotNull String tag) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(tag, "tag");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit != null) {
            adUnit.setCustomTag$odeeoSdk_release(tag);
            return;
        }
        synchronized (f76640e) {
            io.odeeo.internal.l1.k kVar = f76639d.get(placementID);
            if (kVar == null) {
                io.odeeo.internal.w1.b.f76269a.w("setCustomTag failed, " + INSTANCE.a(placementID) + " has not been created.");
                kotlin.m mVar = kotlin.m.f77947a;
                return;
            }
            io.odeeo.internal.w1.b.f76269a.i("Setting custom tag for " + INSTANCE.a(placementID) + ": " + tag);
            kVar.setCustomTag(tag);
        }
    }

    public static final void setDisplayListener(@NotNull String placementID, @Nullable DisplayListener displayListener) {
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76640e) {
            try {
                io.odeeo.internal.l1.k kVar = f76639d.get(placementID);
                if (kVar != null) {
                    kVar.setListener(displayListener);
                    io.odeeo.internal.w1.b.f76269a.i("Display listener set for " + INSTANCE.a(placementID) + '.');
                } else {
                    io.odeeo.internal.w1.b.f76269a.w("setDisplayListener failed, " + INSTANCE.a(placementID) + " has not been created.");
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static final void setIconActionButtonPosition(@NotNull String placementID, @NotNull AdUnit.ActionButtonPosition position) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(position, "position");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SetIconActionButtonPosition failed, placement doesn't exist");
        } else {
            adUnit.setIconActionButtonPosition$odeeoSdk_release(position);
        }
    }

    public static final void setIconPosition(@NotNull String placementID, @NotNull AdPosition.IconPosition iconPosition, int i10, int i11) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SetIconPosition failed, placement doesn't exist");
        } else {
            adUnit.setIconPosition$odeeoSdk_release(iconPosition, i10, i11);
        }
    }

    public static final void setIconSize(@NotNull String placementID, int i10) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SetIconSize failed, placement doesn't exist");
        } else {
            adUnit.setIconSize$odeeoSdk_release(i10);
        }
    }

    public static final void setProgressBarColor(@NotNull String placementID, @NotNull String hexColor) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(hexColor, "hexColor");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SetProgressBar failed, placement doesn't exist");
        } else {
            adUnit.getVisualizationManager$odeeoSdk_release().setProgressBarColor(hexColor);
        }
    }

    public static final void setRewardedPopupBannerPosition(@NotNull String placementID, @NotNull AdPosition.BannerPosition bannerPosition) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(bannerPosition, "bannerPosition");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SetRewardedPopupBannerPosition failed, placement doesn't exist");
        } else {
            adUnit.setRewardedPopupBannerPosition$odeeoSdk_release(bannerPosition);
        }
    }

    public static final void setRewardedPopupIconPosition(@NotNull String placementID, @NotNull AdPosition.IconPosition iconPosition, int i10, int i11) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(iconPosition, "iconPosition");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SetRewardedPopupIconPosition failed, placement doesn't exist");
        } else {
            adUnit.setRewardedPopupIconPosition$odeeoSdk_release(iconPosition, i10, i11);
        }
    }

    public static final void setRewardedPopupType(@NotNull String placementID, @NotNull AdUnit.PopUpType type) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        Intrinsics.checkNotNullParameter(type, "type");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SetRewardedPopupType failed, placement doesn't exist");
        } else {
            adUnit.setRewardedPopUpType$odeeoSdk_release(type);
        }
    }

    public static final void showAd(@NotNull String placementID) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit != null) {
            adUnit.showAd$odeeoSdk_release();
            return;
        }
        synchronized (f76640e) {
            io.odeeo.internal.l1.k kVar = f76639d.get(placementID);
            if (kVar != null) {
                io.odeeo.internal.w1.b.f76269a.i("Showing ad for " + INSTANCE.a(placementID) + '.');
                kVar.showAd();
                return;
            }
            io.odeeo.internal.w1.b.f76269a.w("showAd failed, " + INSTANCE.a(placementID) + " has not been created.");
            kotlin.m mVar = kotlin.m.f77947a;
        }
    }

    public static final void suspendAd(@NotNull String placementID) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("SuspendAd failed, placement doesn't exist");
        } else {
            adUnit.suspendAd();
        }
    }

    public static final void trackAdShowBlocked(@NotNull String placementID) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("TrackAdShowBlocked failed, placement doesn't exist");
        } else {
            adUnit.trackAdShowBlocked();
        }
    }

    public static final void trackRewardedOffer(@NotNull String placementID) {
        AdUnit adUnit;
        Intrinsics.checkNotNullParameter(placementID, "placementID");
        synchronized (f76637b) {
            adUnit = f76636a.get(placementID);
        }
        if (adUnit == null) {
            io.odeeo.internal.w1.b.f76269a.w("TrackRewardedOffer failed, placement doesn't exist");
        } else {
            adUnit.trackRewardedOffer$odeeoSdk_release();
        }
    }

    public final void a(Activity activity, io.odeeo.internal.v1.b bVar, String str) {
        Map<String, AdUnit> map;
        AdUnit adUnit;
        Object obj = f76637b;
        synchronized (obj) {
            map = f76636a;
            adUnit = map.get(str);
        }
        if (adUnit != null) {
            if (adUnit.getActivityRef$odeeoSdk_release().get() == activity) {
                return;
            }
            adUnit.release$odeeoSdk_release();
            map.remove(str);
        }
        synchronized (obj) {
            map.put(str, new AdUnit(activity, bVar, str));
            kotlin.m mVar = kotlin.m.f77947a;
        }
    }

    public final io.odeeo.internal.l1.t b() {
        return (io.odeeo.internal.l1.t) f76642g.getValue();
    }

    public final String b(String str) {
        return kotlin.text.j.contains$default((CharSequence) str, (CharSequence) ProxyConfig.MATCH_ALL_SCHEMES, false, 2, (Object) null) ? (String) kotlin.collections.b0.first(kotlin.text.j.split$default((CharSequence) str, new String[]{ProxyConfig.MATCH_ALL_SCHEMES}, false, 0, 6, (Object) null)) : str;
    }

    public final String a(String str) {
        if (kotlin.text.j.contains$default((CharSequence) str, (CharSequence) ProxyConfig.MATCH_ALL_SCHEMES, false, 2, (Object) null)) {
            List listSplit$default = kotlin.text.j.split$default((CharSequence) str, new String[]{ProxyConfig.MATCH_ALL_SCHEMES}, false, 0, 6, (Object) null);
            return "placementID: " + ((String) listSplit$default.get(0)) + ", instance(" + ((String) listSplit$default.get(1)) + ')';
        }
        return Intrinsics.stringPlus("placementID: ", str);
    }

    public final void a() {
        synchronized (f76640e) {
            try {
                for (String str : kotlin.collections.b0.toSet(f76638c)) {
                    io.odeeo.internal.l1.k kVar = f76639d.get(str);
                    if (kVar != null) {
                        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Created new DisplayBannerAdUnit for ");
                        OdeeoAdManager odeeoAdManager = INSTANCE;
                        sb2.append(odeeoAdManager.a(str));
                        sb2.append('.');
                        bVar.d(sb2.toString());
                        bVar.i("Loading ad for " + odeeoAdManager.a(str) + '.');
                        kVar.loadAd();
                        f76638c.remove(str);
                    }
                }
                kotlin.m mVar = kotlin.m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

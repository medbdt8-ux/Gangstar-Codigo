package io.odeeo.sdk;

import android.content.Context;
import com.ironsource.C3411b4;
import io.odeeo.internal.a2.d;
import io.odeeo.internal.k1.a;
import io.odeeo.internal.k2.i;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.common.SdkInitializationListener;
import io.odeeo.sdk.consent.ConsentType;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.StateFlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.s f76879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public io.odeeo.internal.k1.a f76880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public io.odeeo.internal.h1.h f76881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.m f76882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final kotlinx.coroutines.flow.e f76883e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set<AdUnit> f76884f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Set<SdkInitializationListener> f76885g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final SdkInitializationListener f76886h;

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.OdeeoSDKCore$checkIfLimitAdTrackingChanged$1", f = "OdeeoSDKCore.kt", i = {0}, l = {407}, m = "invokeSuspend", n = {C3411b4.j.M}, s = {"L$0"})
    public static final class a extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f76887a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f76888b;

        public a(jc.c<? super a> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return u.this.new a(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Boolean bool;
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76888b;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                WeakReference<Context> appContext$odeeoSdk_release = u.this.getPoParameters$odeeoSdk_release().getPersonalInfo().getAppContext$odeeoSdk_release();
                Context context = appContext$odeeoSdk_release == null ? null : appContext$odeeoSdk_release.get();
                Intrinsics.checkNotNull(context);
                Intrinsics.checkNotNullExpressionValue(context, "poParameters.personalInfo.appContext?.get()!!");
                io.odeeo.internal.a2.a idFromStorage = io.odeeo.internal.a2.e.f70338d.readIdFromStorage(context);
                Boolean boolBoxBoolean = idFromStorage == null ? null : Boxing.boxBoolean(idFromStorage.isDoNotTrack());
                io.odeeo.internal.a2.d dVar = io.odeeo.internal.a2.d.f70333a;
                this.f76887a = boolBoxBoolean;
                this.f76888b = 1;
                obj = dVar.fetchAdvertisingInfoSync(context, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bool = boolBoxBoolean;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bool = (Boolean) this.f76887a;
                ResultKt.throwOnFailure(obj);
            }
            d.a aVar = (d.a) obj;
            if (!Intrinsics.areEqual(aVar != null ? Boxing.boxBoolean(aVar.getLimitAdTracking()) : null, bool) && OdeeoSDK.isInitialized()) {
                u.this.getPoParameters$odeeoSdk_release().getPersonalInfo().getConsentDataManager$odeeoSdk_release().callUpdateGeneralConsentEndpointAsync();
            }
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((a) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public static final class b implements SdkInitializationListener {
        public b() {
        }

        @Override // io.odeeo.sdk.common.SdkInitializationListener
        public void onInitializationFailed(int i10, @NotNull String errorMessage) {
            List list;
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            io.odeeo.internal.g1.a.f72168a.unlockInit();
            io.odeeo.internal.w1.b.f76269a.w("Initialization Failed: " + i10 + " - " + errorMessage);
            Set initializationListeners = u.this.f76885g;
            Intrinsics.checkNotNullExpressionValue(initializationListeners, "initializationListeners");
            u uVar = u.this;
            synchronized (initializationListeners) {
                Set initializationListeners2 = uVar.f76885g;
                Intrinsics.checkNotNullExpressionValue(initializationListeners2, "initializationListeners");
                list = kotlin.collections.b0.toList(initializationListeners2);
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((SdkInitializationListener) it.next()).onInitializationFailed(i10, errorMessage);
                } catch (Exception e10) {
                    io.odeeo.internal.w1.b.f76269a.w(e10, "Error notifying initialization listener");
                }
            }
        }

        @Override // io.odeeo.sdk.common.SdkInitializationListener
        public void onInitializationSucceed() {
            List list;
            List list2;
            io.odeeo.internal.w1.b.f76269a.i("Initialization Succeeds");
            io.odeeo.internal.g1.a aVar = io.odeeo.internal.g1.a.f72168a;
            aVar.unlockInit();
            aVar.initialize();
            Set initializationListeners = u.this.f76885g;
            Intrinsics.checkNotNullExpressionValue(initializationListeners, "initializationListeners");
            u uVar = u.this;
            synchronized (initializationListeners) {
                Set initializationListeners2 = uVar.f76885g;
                Intrinsics.checkNotNullExpressionValue(initializationListeners2, "initializationListeners");
                list = kotlin.collections.b0.toList(initializationListeners2);
                uVar.f76885g.clear();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                try {
                    ((SdkInitializationListener) it.next()).onInitializationSucceed();
                    new io.odeeo.internal.c.b(kotlin.m.f77947a);
                } catch (Throwable th) {
                    new io.odeeo.internal.c.a(th);
                }
            }
            Set<AdUnit> adUnitsSet = u.this.getAdUnitsSet$odeeoSdk_release();
            Intrinsics.checkNotNullExpressionValue(adUnitsSet, "adUnitsSet");
            u uVar2 = u.this;
            synchronized (adUnitsSet) {
                Set<AdUnit> adUnitsSet2 = uVar2.getAdUnitsSet$odeeoSdk_release();
                Intrinsics.checkNotNullExpressionValue(adUnitsSet2, "adUnitsSet");
                list2 = kotlin.collections.b0.toList(adUnitsSet2);
            }
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ((AdUnit) it2.next()).loadAd(AdUnit.RequestType.STANDARD);
            }
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.OdeeoSDKCore$initialize$1", f = "OdeeoSDKCore.kt", i = {}, l = {112}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76891a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f76893c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f76894d;

        public static final class a extends Lambda implements oc.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ u f76895a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ Context f76896b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ String f76897c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(u uVar, Context context, String str) {
                super(0);
                this.f76895a = uVar;
                this.f76896b = context;
                this.f76897c = str;
            }

            @Override // oc.a
            public /* bridge */ /* synthetic */ Object invoke() {
                m8229invoke();
                return kotlin.m.f77947a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m8229invoke() {
                this.f76895a.initialize(this.f76896b, this.f76897c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context, String str, jc.c<? super c> cVar) {
            super(2, cVar);
            this.f76893c = context;
            this.f76894d = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return u.this.new c(this.f76893c, this.f76894d, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76891a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.odeeo.internal.g1.a aVar = io.odeeo.internal.g1.a.f72168a;
                if (aVar.isInitializedOrLock()) {
                    io.odeeo.internal.w1.b.f76269a.i("SDK Already Initialized");
                    return kotlin.m.f77947a;
                }
                u.this.b();
                u.this.initDi$odeeoSdk_release(this.f76893c, this.f76894d);
                if (io.odeeo.internal.k2.r.f72921a.isNetworkConnected(this.f76893c)) {
                    aVar.lockInit();
                    u uVar = u.this;
                    Context context = this.f76893c;
                    this.f76891a = 1;
                    if (uVar.a(context, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
                    bVar.w("Connectivity error");
                    bVar.d("Network is not available - retrying initialization after network is available");
                    u.this.getAppComponent$odeeoSdk_release().getAvailabilityCallback().registerNetworkCallback(new a(u.this, this.f76893c, this.f76894d));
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

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.OdeeoSDKCore", f = "OdeeoSDKCore.kt", i = {0, 1, 2}, l = {151, 154, 157}, m = "initializeInternal", n = {"this", "this", "this"}, s = {"L$0", "L$0", "L$0"})
    public static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f76898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f76899b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f76901d;

        public d(jc.c<? super d> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f76899b = obj;
            this.f76901d |= Integer.MIN_VALUE;
            return u.this.a(null, this);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.OdeeoSDKCore$initializeInternal$2", f = "OdeeoSDKCore.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Context f76903b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context, jc.c<? super e> cVar) {
            super(2, cVar);
            this.f76903b = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new e(this.f76903b, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            if (this.f76902a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            io.odeeo.internal.k2.o.f72891a.prefetchNetworkLocation(this.f76903b);
            return kotlin.m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.s sVar, @Nullable jc.c<? super kotlin.m> cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.OdeeoSDKCore$onResume$1", f = "OdeeoSDKCore.kt", i = {}, l = {397}, m = "invokeSuspend", n = {}, s = {})
    public static final class f extends SuspendLambda implements oc.p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f76904a;

        public f(jc.c<? super f> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<kotlin.m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return u.this.new f(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f76904a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                io.odeeo.internal.e1.d sessionManager = u.this.getPoParameters$odeeoSdk_release().getSessionManager();
                this.f76904a = 1;
                if (sessionManager.resume(this) == coroutine_suspended) {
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
            return ((f) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    public u(@NotNull kotlinx.coroutines.s scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f76879a = scope;
        kotlinx.coroutines.flow.m mVarMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.f76882d = mVarMutableStateFlow;
        this.f76883e = mVarMutableStateFlow;
        this.f76884f = Collections.synchronizedSet(new HashSet());
        this.f76885g = Collections.synchronizedSet(new HashSet());
        this.f76886h = new b();
    }

    public static /* synthetic */ void initDi$odeeoSdk_release$default(u uVar, Context context, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        uVar.initDi$odeeoSdk_release(context, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.content.Context r14, jc.c<? super kotlin.m> r15) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.sdk.u.a(android.content.Context, jc.c):java.lang.Object");
    }

    public final void addAdUnit(@NotNull AdUnit ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        this.f76884f.add(ad2);
    }

    public final void addCustomAttribute(@Nullable String str, @Nullable String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return;
        }
        io.odeeo.internal.h1.e.f72412a.add(str, str2);
    }

    public final void addOnInitializationListener(@Nullable SdkInitializationListener sdkInitializationListener) {
        Set<SdkInitializationListener> initializationListeners = this.f76885g;
        Intrinsics.checkNotNullExpressionValue(initializationListeners, "initializationListeners");
        synchronized (initializationListeners) {
            if (sdkInitializationListener == null) {
                io.odeeo.internal.w1.b.f76269a.w("addOnInitializationListener: listener is null");
            } else {
                this.f76885g.add(sdkInitializationListener);
            }
        }
    }

    public final void b() {
        if (this.f76880b != null) {
            getAppComponent$odeeoSdk_release().getOdeeoSDKParameters().getVolumeChangeNotifier().unregister();
        }
    }

    public final void clearCustomAttributes() {
        io.odeeo.internal.h1.e.f72412a.clear();
    }

    public final void clearForceRegulationType() {
        if (!isParamsInitialized$odeeoSdk_release()) {
            io.odeeo.internal.j1.d.f72699a.clearForceRegulationType();
            return;
        }
        boolean z10 = getPoParameters$odeeoSdk_release().getPersonalInfo().getConsentDataManager$odeeoSdk_release().getForceRegulationType$odeeoSdk_release() != null;
        getPoParameters$odeeoSdk_release().getPersonalInfo().clearForceRegulationType$odeeoSdk_release();
        if (OdeeoSDK.isInitialized() && z10) {
            getPoParameters$odeeoSdk_release().getPersonalInfo().getConsentDataManager$odeeoSdk_release().callUpdateGeneralConsentEndpointAsync();
        }
    }

    public final void forceRegulationType(@Nullable ConsentType consentType) {
        if (consentType == null) {
            io.odeeo.internal.w1.b.f76269a.w("forceRegulationType: regulationType is null or undefined");
            return;
        }
        if (!isParamsInitialized$odeeoSdk_release()) {
            io.odeeo.internal.j1.d.f72699a.forceRegulationType(consentType);
            return;
        }
        io.odeeo.internal.j2.a personalInfo = getPoParameters$odeeoSdk_release().getPersonalInfo();
        boolean z10 = personalInfo.getConsentDataManager$odeeoSdk_release().getForceRegulationType$odeeoSdk_release() != consentType;
        personalInfo.forceRegulationType$odeeoSdk_release(consentType);
        if (OdeeoSDK.isInitialized() && z10) {
            personalInfo.getConsentDataManager$odeeoSdk_release().callUpdateGeneralConsentEndpointAsync();
        }
    }

    public final Set<AdUnit> getAdUnitsSet$odeeoSdk_release() {
        return this.f76884f;
    }

    @NotNull
    public final io.odeeo.internal.k1.a getAppComponent$odeeoSdk_release() {
        io.odeeo.internal.k1.a aVar = this.f76880b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appComponent");
        return null;
    }

    @NotNull
    public final List<Map.Entry<String, String>> getCustomAttributes() {
        return io.odeeo.internal.h1.e.f72412a.getAllAttributes();
    }

    public final float getDeviceVolumeLevel() {
        if (isParamsInitialized$odeeoSdk_release()) {
            return getAppComponent$odeeoSdk_release().getClientMetadata().getDeviceVolumeLevel();
        }
        io.odeeo.internal.w1.b.f76269a.w("Unable to detect Device Volume Level. Sent -1. Please make sure OdeeoSDK is initialized.");
        return -1.0f;
    }

    @NotNull
    public final SdkInitializationListener getInitializationListener$odeeoSdk_release() {
        return this.f76886h;
    }

    @NotNull
    public final io.odeeo.internal.h1.h getPoParameters$odeeoSdk_release() {
        io.odeeo.internal.h1.h hVar = this.f76881c;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("poParameters");
        return null;
    }

    @NotNull
    public final String getPublisherUserID() {
        return isParamsInitialized$odeeoSdk_release() ? getPoParameters$odeeoSdk_release().getPersonalInfo().getPublisherUserID$odeeoSdk_release() : io.odeeo.internal.j1.d.f72699a.getPublisherUserID();
    }

    @NotNull
    public final kotlinx.coroutines.s getScope() {
        return this.f76879a;
    }

    public final void initDi$odeeoSdk_release(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isParamsInitialized$odeeoSdk_release()) {
            setAppComponent$odeeoSdk_release(provideAppComponent$odeeoSdk_release(context));
            setPoParameters$odeeoSdk_release(getAppComponent$odeeoSdk_release().getOdeeoSDKParameters());
            getPoParameters$odeeoSdk_release().getPersonalInfo().getConsentDataManager$odeeoSdk_release().updateValuesFromIamTcf$odeeoSdk_release();
            io.odeeo.internal.j1.d.f72699a.processDefaultValues(getPoParameters$odeeoSdk_release().getPersonalInfo());
        }
        if (str != null) {
            getAppComponent$odeeoSdk_release().getAppKeyHolder().setAppKey(str);
        }
    }

    public final void initialize(@NotNull Context context, @NotNull String appKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        BuildersKt__Builders_commonKt.launch$default(this.f76879a, null, null, new c(context, appKey, null), 3, null);
    }

    public final boolean isParamsInitialized$odeeoSdk_release() {
        return this.f76881c != null;
    }

    @NotNull
    public final kotlinx.coroutines.flow.e isPausedFlow() {
        return this.f76883e;
    }

    public final boolean isSdkCurrenlyPaused() {
        return ((Boolean) this.f76882d.getValue()).booleanValue();
    }

    public final void onPause() {
        io.odeeo.internal.w1.b bVar = io.odeeo.internal.w1.b.f76269a;
        bVar.i(C3411b4.i.f36681t0);
        if (!OdeeoSDK.isInitialized()) {
            bVar.d("SDK is not initialized - return");
        } else {
            this.f76882d.setValue(Boolean.TRUE);
            getPoParameters$odeeoSdk_release().getSessionManager().pause();
        }
    }

    public final void onResume() {
        io.odeeo.internal.w1.b.f76269a.i(C3411b4.i.f36683u0);
        if (OdeeoSDK.isInitialized()) {
            this.f76882d.setValue(Boolean.FALSE);
            a();
            BuildersKt__Builders_commonKt.launch$default(this.f76879a, null, null, new f(null), 3, null);
        }
    }

    @NotNull
    public final io.odeeo.internal.k1.a provideAppComponent$odeeoSdk_release(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        a.InterfaceC0981a interfaceC0981aBuilder = io.odeeo.internal.k1.j.builder();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        a.InterfaceC0981a interfaceC0981aContext = interfaceC0981aBuilder.context(applicationContext);
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        return interfaceC0981aContext.bundleId(packageName).build();
    }

    public final void removeAdUnit(@NotNull AdUnit ad2) {
        Intrinsics.checkNotNullParameter(ad2, "ad");
        this.f76884f.remove(ad2);
    }

    public final void removeCustomAttribute(@Nullable String str) {
        if (str == null) {
            return;
        }
        io.odeeo.internal.h1.e.f72412a.removeByKey(str);
    }

    public final void removeOnInitializationListener(@Nullable SdkInitializationListener sdkInitializationListener) {
        Set<SdkInitializationListener> initializationListeners = this.f76885g;
        Intrinsics.checkNotNullExpressionValue(initializationListeners, "initializationListeners");
        synchronized (initializationListeners) {
            if (sdkInitializationListener == null) {
                io.odeeo.internal.w1.b.f76269a.w("removeOnInitializationListener: listener is null");
                return;
            }
            if (!this.f76885g.remove(sdkInitializationListener)) {
                io.odeeo.internal.w1.b.f76269a.w("removeOnInitializationListener: listener was not found in the list");
            }
            kotlin.m mVar = kotlin.m.f77947a;
        }
    }

    public final void resetAllAdUnitsRequestTypeToStandard() {
        Set<AdUnit> adUnitsSet = this.f76884f;
        Intrinsics.checkNotNullExpressionValue(adUnitsSet, "adUnitsSet");
        Iterator it = kotlin.collections.b0.toList(adUnitsSet).iterator();
        while (it.hasNext()) {
            ((AdUnit) it.next()).resetCurrentRetryRequestType$odeeoSdk_release();
        }
    }

    public final void setAppComponent$odeeoSdk_release(@NotNull io.odeeo.internal.k1.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.f76880b = aVar;
    }

    public final void setDoNotSell(boolean z10) {
        if (!isParamsInitialized$odeeoSdk_release()) {
            io.odeeo.internal.j1.d.f72699a.setDoNotSell(z10, null);
            return;
        }
        boolean z11 = (Intrinsics.areEqual(getPoParameters$odeeoSdk_release().getPersonalInfo().getConsentDataManager$odeeoSdk_release().getCcpaConsent$odeeoSdk_release(), Boolean.valueOf(z10 ^ true)) && getPoParameters$odeeoSdk_release().getPersonalInfo().getPrivacyStr$odeeoSdk_release() == null) ? false : true;
        getPoParameters$odeeoSdk_release().getPersonalInfo().setDoNotSell$odeeoSdk_release(z10, null);
        if (OdeeoSDK.isInitialized() && z11) {
            getPoParameters$odeeoSdk_release().getPersonalInfo().getConsentDataManager$odeeoSdk_release().callUpdateGeneralConsentEndpointAsync();
        }
    }

    public final void setDoNotSellPrivacyString(@NotNull String privacyString) {
        Intrinsics.checkNotNullParameter(privacyString, "privacyString");
        if (!isParamsInitialized$odeeoSdk_release()) {
            io.odeeo.internal.j1.d.f72699a.setPrivacyStr(privacyString);
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(getPoParameters$odeeoSdk_release().getPersonalInfo().getPrivacyStr$odeeoSdk_release(), privacyString);
        getPoParameters$odeeoSdk_release().getPersonalInfo().setPrivacyStr$odeeoSdk_release(privacyString);
        if (!OdeeoSDK.isInitialized() || zAreEqual) {
            return;
        }
        getPoParameters$odeeoSdk_release().getPersonalInfo().getConsentDataManager$odeeoSdk_release().callUpdateGeneralConsentEndpointAsync();
    }

    public final void setExtendedUserId(@Nullable String str, @Nullable String str2) {
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            io.odeeo.internal.w1.b.f76269a.w("ExtendedUserId key or value is empty or null");
        } else {
            io.odeeo.internal.h1.g.f72418a.add(str, str2);
        }
    }

    public final void setIsChildDirected(boolean z10) {
        if (!isParamsInitialized$odeeoSdk_release()) {
            io.odeeo.internal.j1.d.f72699a.setChildDirected(z10);
            return;
        }
        io.odeeo.internal.j2.a personalInfo = getPoParameters$odeeoSdk_release().getPersonalInfo();
        boolean z11 = personalInfo.isChildDirected$odeeoSdk_release() != z10;
        personalInfo.setChildDirected$odeeoSdk_release(z10);
        if (OdeeoSDK.isInitialized() && z11) {
            personalInfo.getConsentDataManager$odeeoSdk_release().callUpdateGeneralConsentEndpointAsync();
        }
    }

    public final void setPoParameters$odeeoSdk_release(@NotNull io.odeeo.internal.h1.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "<set-?>");
        this.f76881c = hVar;
    }

    public final void setPublisherUserID(@Nullable String str) {
        io.odeeo.internal.w1.b.f76269a.i(Intrinsics.stringPlus("setPublisherUserID: ", str));
        if (str != null) {
            if (isParamsInitialized$odeeoSdk_release()) {
                getPoParameters$odeeoSdk_release().getPersonalInfo().setPublisherUserID$odeeoSdk_release(str);
            } else {
                io.odeeo.internal.j1.d.f72699a.setPublisherUserID(str);
            }
        }
    }

    @NotNull
    public final List<Map.Entry<String, String>> getCustomAttributes(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return io.odeeo.internal.h1.e.f72412a.getAllByKey(key);
    }

    public final void setDoNotSell(boolean z10, @Nullable String str) {
        if (isParamsInitialized$odeeoSdk_release()) {
            boolean z11 = (Intrinsics.areEqual(getPoParameters$odeeoSdk_release().getPersonalInfo().getConsentDataManager$odeeoSdk_release().getCcpaConsent$odeeoSdk_release(), Boolean.valueOf(z10 ^ true)) && Intrinsics.areEqual(getPoParameters$odeeoSdk_release().getPersonalInfo().getPrivacyStr$odeeoSdk_release(), str)) ? false : true;
            getPoParameters$odeeoSdk_release().getPersonalInfo().setDoNotSell$odeeoSdk_release(z10, str);
            if (OdeeoSDK.isInitialized() && z11) {
                getPoParameters$odeeoSdk_release().getPersonalInfo().getConsentDataManager$odeeoSdk_release().callUpdateGeneralConsentEndpointAsync();
                return;
            }
            return;
        }
        io.odeeo.internal.j1.d.f72699a.setDoNotSell(z10, str);
    }

    public final void a(Throwable th) {
        if (th instanceof i.a) {
            SdkInitializationListener sdkInitializationListener = this.f76886h;
            Integer code = ((i.a) th).getCode();
            int iIntValue = code != null ? code.intValue() : 8003;
            String message = th.getMessage();
            if (message == null) {
                message = "Unknown Error";
            }
            sdkInitializationListener.onInitializationFailed(iIntValue, message);
            return;
        }
        this.f76886h.onInitializationFailed(8003, "General Error");
    }

    public final void a() {
        BuildersKt__Builders_commonKt.launch$default(this.f76879a, null, null, new a(null), 3, null);
    }
}

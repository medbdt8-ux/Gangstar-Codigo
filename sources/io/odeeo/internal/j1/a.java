package io.odeeo.internal.j1;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import com.kpadplayer.sdk.consent.ConsentUtil;
import com.tapjoy.TapjoyConstants;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.vungle.ads.internal.protos.Sdk;
import io.odeeo.internal.k2.v;
import io.odeeo.internal.x1.h;
import io.odeeo.internal.x1.n;
import io.odeeo.sdk.OdeeoSDK;
import io.odeeo.sdk.consent.ConsentStringSource;
import io.odeeo.sdk.consent.ConsentType;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.text.j;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.s;
import oc.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final C0977a f72657u = new C0977a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f72658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.g2.a f72659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.g2.c f72660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.n2.a<n> f72661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.y1.a f72662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final h f72663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final SharedPreferences f72664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public String f72665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public ConsentStringSource f72666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public String f72667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    public ConsentStringSource f72668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    public Boolean f72669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public Boolean f72670m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    public ConsentStringSource f72671n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public io.odeeo.internal.j1.e f72672o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public ConsentType f72673p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public s f72674q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    public Job f72675r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f72676s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f72677t;

    /* JADX INFO: renamed from: io.odeeo.internal.j1.a$a, reason: collision with other inner class name */
    public static final class C0977a {
        public C0977a() {
        }

        public /* synthetic */ C0977a(l lVar) {
            this();
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.consent.ConsentDataManager", f = "ConsentDataManager.kt", i = {0, 0, 1, 1, 2, 2}, l = {143, 146, 159}, m = "callUpdateGeneralConsentEndpoint", n = {"this", "retryManager", "this", "retryManager", "this", "retryManager"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f72678a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Object f72679b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f72680c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f72682e;

        public b(jc.c<? super b> cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f72680c = obj;
            this.f72682e |= Integer.MIN_VALUE;
            return a.this.callUpdateGeneralConsentEndpoint(null, this);
        }
    }

    public static final class c extends Lambda implements oc.a {

        /* JADX INFO: renamed from: io.odeeo.internal.j1.a$c$a, reason: collision with other inner class name */
        @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.consent.ConsentDataManager$callUpdateGeneralConsentEndpoint$2$1", f = "ConsentDataManager.kt", i = {}, l = {Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0978a extends SuspendLambda implements p {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f72684a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ a f72685b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0978a(a aVar, jc.c<? super C0978a> cVar) {
                super(2, cVar);
                this.f72685b = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
                return new C0978a(this.f72685b, cVar);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                int i10 = this.f72684a;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    a aVar = this.f72685b;
                    n nVar = aVar.getRetryManagerProvider().get();
                    Intrinsics.checkNotNullExpressionValue(nVar, "retryManagerProvider.get()");
                    this.f72684a = 1;
                    if (aVar.callUpdateGeneralConsentEndpoint(nVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return m.f77947a;
            }

            @Override // oc.p
            @Nullable
            public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
                return ((C0978a) create(sVar, cVar)).invokeSuspend(m.f77947a);
            }
        }

        public c() {
            super(0);
        }

        @Override // oc.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m8192invoke();
            return m.f77947a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m8192invoke() {
            BuildersKt__Builders_commonKt.launch$default(a.this.getScope$odeeoSdk_release(), null, null, new C0978a(a.this, null), 3, null);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.consent.ConsentDataManager$callUpdateGeneralConsentEndpointAsync$1", f = "ConsentDataManager.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class d extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f72686a;

        public d(jc.c<? super d> cVar) {
            super(2, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return a.this.new d(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f72686a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                a aVar = a.this;
                this.f72686a = 1;
                if (a.callUpdateGeneralConsentEndpoint$default(aVar, null, this, 1, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((d) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    @kotlin.coroutines.jvm.internal.c(c = "io.odeeo.sdk.consent.ConsentDataManager$onSharedPreferenceChanged$1", f = "ConsentDataManager.kt", i = {}, l = {Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public static final class e extends SuspendLambda implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f72688a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f72689b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ a f72690c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SharedPreferences f72691d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f72692e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, a aVar, SharedPreferences sharedPreferences, Ref$BooleanRef ref$BooleanRef, jc.c<? super e> cVar) {
            super(2, cVar);
            this.f72689b = str;
            this.f72690c = aVar;
            this.f72691d = sharedPreferences;
            this.f72692e = ref$BooleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final jc.c<m> create(@Nullable Object obj, @NotNull jc.c<?> cVar) {
            return new e(this.f72689b, this.f72690c, this.f72691d, this.f72692e, cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            int i10 = this.f72688a;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                String str = this.f72689b;
                int iHashCode = str.hashCode();
                if (iHashCode != 83641339) {
                    if (iHashCode != 743443760) {
                        if (iHashCode == 1218895378 && str.equals(AndroidTcfDataSource.TCF_TCSTRING_KEY)) {
                            if (this.f72690c.getGdprConsentStrSource$odeeoSdk_release() == ConsentStringSource.Function) {
                                return m.f77947a;
                            }
                            this.f72690c.setGdprConsentStr$odeeoSdk_release(this.f72691d.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, null));
                            this.f72690c.setGdprConsentStrSource$odeeoSdk_release(ConsentStringSource.Device);
                            this.f72692e.element = true;
                        }
                    } else if (str.equals("IABUSPrivacy_String")) {
                        if (this.f72690c.getPrivacyStrSource$odeeoSdk_release() == ConsentStringSource.Function) {
                            return m.f77947a;
                        }
                        this.f72690c.setPrivacyStr$odeeoSdk_release(this.f72691d.getString("IABUSPrivacy_String", null));
                        a aVar = this.f72690c;
                        ConsentStringSource consentStringSource = ConsentStringSource.Device;
                        aVar.setPrivacyStrSource$odeeoSdk_release(consentStringSource);
                        a aVar2 = this.f72690c;
                        String privacyStr$odeeoSdk_release = aVar2.getPrivacyStr$odeeoSdk_release();
                        aVar2.setCcpaConsent$odeeoSdk_release(privacyStr$odeeoSdk_release == null ? null : Boxing.boxBoolean(j.startsWith$default(privacyStr$odeeoSdk_release, "1YN", false, 2, (Object) null)));
                        if (this.f72690c.getCcpaConsent$odeeoSdk_release() != null) {
                            this.f72690c.setCcpaConsentSource$odeeoSdk_release(consentStringSource);
                        }
                        this.f72692e.element = true;
                    }
                } else if (str.equals(ConsentUtil.IABTCF_gdprApplies)) {
                    this.f72690c.setGdprApplied$odeeoSdk_release(this.f72691d.getInt(ConsentUtil.IABTCF_gdprApplies, 0) == 1);
                    this.f72692e.element = true;
                }
                if (OdeeoSDK.isInitialized() && this.f72692e.element) {
                    a aVar3 = this.f72690c;
                    this.f72688a = 1;
                    if (a.callUpdateGeneralConsentEndpoint$default(aVar3, null, this, 1, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return m.f77947a;
        }

        @Override // oc.p
        @Nullable
        public final Object invoke(@NotNull s sVar, @Nullable jc.c<? super m> cVar) {
            return ((e) create(sVar, cVar)).invokeSuspend(m.f77947a);
        }
    }

    public a(@NotNull Context context, @NotNull io.odeeo.internal.g2.a generateConsentRequestUseCase, @NotNull io.odeeo.internal.g2.c updateGeneralConsentUseCase, @NotNull io.odeeo.internal.n2.a<n> retryManagerProvider, @NotNull io.odeeo.internal.y1.a avalilabilityCallback, @NotNull h networkManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(generateConsentRequestUseCase, "generateConsentRequestUseCase");
        Intrinsics.checkNotNullParameter(updateGeneralConsentUseCase, "updateGeneralConsentUseCase");
        Intrinsics.checkNotNullParameter(retryManagerProvider, "retryManagerProvider");
        Intrinsics.checkNotNullParameter(avalilabilityCallback, "avalilabilityCallback");
        Intrinsics.checkNotNullParameter(networkManager, "networkManager");
        this.f72658a = context;
        this.f72659b = generateConsentRequestUseCase;
        this.f72660c = updateGeneralConsentUseCase;
        this.f72661d = retryManagerProvider;
        this.f72662e = avalilabilityCallback;
        this.f72663f = networkManager;
        SharedPreferences defaultSharedPreferences = v.f72923a.getDefaultSharedPreferences(context);
        this.f72664g = defaultSharedPreferences;
        ConsentStringSource consentStringSource = ConsentStringSource.None;
        this.f72666i = consentStringSource;
        this.f72668k = consentStringSource;
        this.f72671n = consentStringSource;
        this.f72674q = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        if (defaultSharedPreferences == null) {
            return;
        }
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(this);
    }

    public static /* synthetic */ Object callUpdateGeneralConsentEndpoint$default(a aVar, n nVar, jc.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            n nVar2 = aVar.getRetryManagerProvider().get();
            Intrinsics.checkNotNullExpressionValue(nVar2, "fun callUpdateGeneralCon…     } while (true)\n    }");
            nVar = nVar2;
        }
        return aVar.callUpdateGeneralConsentEndpoint(nVar, cVar);
    }

    public static /* synthetic */ void setDoNotSell$odeeoSdk_release$default(a aVar, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        aVar.setDoNotSell$odeeoSdk_release(z10, str);
    }

    public static /* synthetic */ void setGdprConsent$odeeoSdk_release$default(a aVar, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        aVar.setGdprConsent$odeeoSdk_release(z10, str);
    }

    public static /* synthetic */ void setGdprConsentString$odeeoSdk_release$default(a aVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        aVar.setGdprConsentString$odeeoSdk_release(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0142 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0139 -> B:53:0x013a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0143 -> B:19:0x006c). Please report as a decompilation issue!!! */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object callUpdateGeneralConsentEndpoint(@org.jetbrains.annotations.NotNull io.odeeo.internal.x1.n r17, @org.jetbrains.annotations.NotNull jc.c<? super io.odeeo.internal.c.c<kotlin.m, ? extends java.lang.Throwable>> r18) {
        /*
            Method dump skipped, instruction units count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.odeeo.internal.j1.a.callUpdateGeneralConsentEndpoint(io.odeeo.internal.x1.n, jc.c):java.lang.Object");
    }

    public final void callUpdateGeneralConsentEndpointAsync() {
        Job job;
        Job job2 = this.f72675r;
        if (job2 != null && job2.isActive() && (job = this.f72675r) != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.f72675r = BuildersKt__Builders_commonKt.launch$default(this.f72674q, null, null, new d(null), 3, null);
    }

    public final void clearForceRegulationType() {
        this.f72673p = null;
    }

    public final void forceRegulationType(@NotNull ConsentType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f72673p = type;
    }

    @NotNull
    public final io.odeeo.internal.y1.a getAvalilabilityCallback() {
        return this.f72662e;
    }

    @Nullable
    public final Boolean getCcpaConsent$odeeoSdk_release() {
        return this.f72670m;
    }

    @NotNull
    public final ConsentStringSource getCcpaConsentSource$odeeoSdk_release() {
        return this.f72671n;
    }

    @NotNull
    public final Context getContext() {
        return this.f72658a;
    }

    @Nullable
    public final ConsentType getForceRegulationType$odeeoSdk_release() {
        return this.f72673p;
    }

    @Nullable
    public final Job getGcUpdateJob$odeeoSdk_release() {
        return this.f72675r;
    }

    @Nullable
    public final Boolean getGdprConsent$odeeoSdk_release() {
        return this.f72669l;
    }

    @Nullable
    public final String getGdprConsentStr$odeeoSdk_release() {
        return this.f72665h;
    }

    @NotNull
    public final ConsentStringSource getGdprConsentStrSource$odeeoSdk_release() {
        return this.f72666i;
    }

    @Nullable
    public final String getGdprConsentString$odeeoSdk_release() {
        return this.f72665h;
    }

    @Nullable
    public final io.odeeo.internal.j1.e getGeneralConsentData$odeeoSdk_release() {
        return this.f72672o;
    }

    @NotNull
    public final io.odeeo.internal.g2.a getGenerateConsentRequestUseCase() {
        return this.f72659b;
    }

    @NotNull
    public final f getIabTcfMetadata$odeeoSdk_release() {
        SharedPreferences sharedPreferences = this.f72664g;
        Integer numValueOf = null;
        Integer numValueOf2 = (sharedPreferences != null && sharedPreferences.contains("IABTCF_CmpSdkID")) ? Integer.valueOf(this.f72664g.getInt("IABTCF_CmpSdkID", 0)) : null;
        SharedPreferences sharedPreferences2 = this.f72664g;
        Integer numValueOf3 = (sharedPreferences2 != null && sharedPreferences2.contains("IABTCF_CmpSdkVersion")) ? Integer.valueOf(this.f72664g.getInt("IABTCF_CmpSdkVersion", 0)) : null;
        SharedPreferences sharedPreferences3 = this.f72664g;
        Integer numValueOf4 = (sharedPreferences3 != null && sharedPreferences3.contains("IABTCF_PolicyVersion")) ? Integer.valueOf(this.f72664g.getInt("IABTCF_PolicyVersion", 0)) : null;
        SharedPreferences sharedPreferences4 = this.f72664g;
        if (sharedPreferences4 != null && sharedPreferences4.contains(ConsentUtil.IABTCF_gdprApplies)) {
            numValueOf = Integer.valueOf(this.f72664g.getInt(ConsentUtil.IABTCF_gdprApplies, 0));
        }
        return new f(numValueOf2, numValueOf3, numValueOf4, numValueOf);
    }

    @NotNull
    public final h getNetworkManager() {
        return this.f72663f;
    }

    @Nullable
    public final String getPrivacyStr$odeeoSdk_release() {
        return this.f72667j;
    }

    @NotNull
    public final ConsentStringSource getPrivacyStrSource$odeeoSdk_release() {
        return this.f72668k;
    }

    @Nullable
    public final String getPrivacyString$odeeoSdk_release() {
        return this.f72667j;
    }

    @Nullable
    public final ConsentType getRegulationType$odeeoSdk_release() {
        ConsentType consentType = this.f72673p;
        if (consentType != null) {
            return consentType;
        }
        io.odeeo.internal.j1.e eVar = this.f72672o;
        String regulationType = eVar == null ? null : eVar.getRegulationType();
        if (regulationType != null) {
            String lowerCase = regulationType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (Intrinsics.areEqual(lowerCase, TapjoyConstants.PREF_SUBJECT_TO_GDPR)) {
                return ConsentType.Gdpr;
            }
            if (Intrinsics.areEqual(lowerCase, "ccpa")) {
                return ConsentType.Ccpa;
            }
        }
        if (this.f72676s) {
            return ConsentType.Gdpr;
        }
        if (this.f72677t) {
            return ConsentType.Ccpa;
        }
        return null;
    }

    @NotNull
    public final io.odeeo.internal.n2.a<n> getRetryManagerProvider() {
        return this.f72661d;
    }

    @NotNull
    public final s getScope$odeeoSdk_release() {
        return this.f72674q;
    }

    @NotNull
    public final io.odeeo.internal.g2.c getUpdateGeneralConsentUseCase() {
        return this.f72660c;
    }

    public final boolean hasAdidPermission(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                return kotlin.collections.n.contains(strArr, "com.google.android.gms.permission.AD_ID");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    public final boolean isCanCollectPersonalInfo$odeeoSdk_release() {
        Boolean bool;
        if (getRegulationType$odeeoSdk_release() == ConsentType.Ccpa && this.f72671n == ConsentStringSource.Function && (bool = this.f72670m) != null) {
            return bool.booleanValue();
        }
        io.odeeo.internal.j1.e eVar = this.f72672o;
        if (eVar == null) {
            return false;
        }
        return eVar.getGeneralConsent();
    }

    public final boolean isCcpaApplied$odeeoSdk_release() {
        return this.f72677t;
    }

    public final boolean isGdprApplied$odeeoSdk_release() {
        return this.f72676s;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(@NotNull SharedPreferences sharedPreferences, @NotNull String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(key, "key");
        io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("onSharedPreferenceChanged: ", key));
        if (kotlin.collections.n.contains(new String[]{ConsentUtil.IABTCF_gdprApplies, AndroidTcfDataSource.TCF_TCSTRING_KEY, "IABUSPrivacy_String"}, key)) {
            BuildersKt__Builders_commonKt.launch$default(this.f72674q, null, null, new e(key, this, sharedPreferences, new Ref$BooleanRef(), null), 3, null);
        }
    }

    public final void setCcpaApplied$odeeoSdk_release(boolean z10) {
        if (z10) {
            setGdprApplied$odeeoSdk_release(false);
        }
        this.f72677t = z10;
    }

    public final void setCcpaConsent$odeeoSdk_release(@Nullable Boolean bool) {
        this.f72670m = bool;
    }

    public final void setCcpaConsentSource$odeeoSdk_release(@NotNull ConsentStringSource consentStringSource) {
        Intrinsics.checkNotNullParameter(consentStringSource, "<set-?>");
        this.f72671n = consentStringSource;
    }

    public final void setDoNotSell$odeeoSdk_release(boolean z10, @Nullable String str) {
        this.f72670m = Boolean.valueOf(!z10);
        this.f72671n = ConsentStringSource.Function;
        setDoNotSell$odeeoSdk_release(str);
    }

    public final void setForceRegulationType$odeeoSdk_release(@Nullable ConsentType consentType) {
        this.f72673p = consentType;
    }

    public final void setGcUpdateJob$odeeoSdk_release(@Nullable Job job) {
        this.f72675r = job;
    }

    public final void setGdprApplied$odeeoSdk_release(boolean z10) {
        if (z10) {
            setCcpaApplied$odeeoSdk_release(false);
        }
        this.f72676s = z10;
    }

    public final void setGdprConsent$odeeoSdk_release(@Nullable Boolean bool) {
        this.f72669l = bool;
    }

    public final void setGdprConsentStr$odeeoSdk_release(@Nullable String str) {
        this.f72665h = str;
    }

    public final void setGdprConsentStrSource$odeeoSdk_release(@NotNull ConsentStringSource consentStringSource) {
        Intrinsics.checkNotNullParameter(consentStringSource, "<set-?>");
        this.f72666i = consentStringSource;
    }

    public final void setGdprConsentString$odeeoSdk_release(@Nullable String str) {
        if (str != null) {
            this.f72665h = str;
            this.f72666i = ConsentStringSource.Function;
        }
    }

    public final void setGeneralConsentData$odeeoSdk_release(@Nullable io.odeeo.internal.j1.e eVar) {
        this.f72672o = eVar;
    }

    public final void setPrivacyStr$odeeoSdk_release(@Nullable String str) {
        this.f72667j = str;
    }

    public final void setPrivacyStrSource$odeeoSdk_release(@NotNull ConsentStringSource consentStringSource) {
        Intrinsics.checkNotNullParameter(consentStringSource, "<set-?>");
        this.f72668k = consentStringSource;
    }

    public final void setScope$odeeoSdk_release(@NotNull s sVar) {
        Intrinsics.checkNotNullParameter(sVar, "<set-?>");
        this.f72674q = sVar;
    }

    public final void updateValuesFromIamTcf$odeeoSdk_release() {
        SharedPreferences sharedPreferences;
        ConsentStringSource consentStringSource = this.f72666i;
        ConsentStringSource consentStringSource2 = ConsentStringSource.None;
        if (consentStringSource == consentStringSource2 && (sharedPreferences = this.f72664g) != null && sharedPreferences.contains(AndroidTcfDataSource.TCF_TCSTRING_KEY)) {
            this.f72665h = this.f72664g.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, null);
            this.f72666i = ConsentStringSource.Device;
        }
        SharedPreferences sharedPreferences2 = this.f72664g;
        if (sharedPreferences2 != null && sharedPreferences2.contains(ConsentUtil.IABTCF_gdprApplies)) {
            setGdprApplied$odeeoSdk_release(this.f72664g.getInt(ConsentUtil.IABTCF_gdprApplies, 0) == 1);
        }
        SharedPreferences sharedPreferences3 = this.f72664g;
        if (sharedPreferences3 != null && sharedPreferences3.contains("IABUSPrivacy_String") && this.f72668k == consentStringSource2) {
            String string = this.f72664g.getString("IABUSPrivacy_String", null);
            this.f72667j = string;
            ConsentStringSource consentStringSource3 = ConsentStringSource.Device;
            this.f72668k = consentStringSource3;
            Boolean boolValueOf = string != null ? Boolean.valueOf(j.startsWith$default(string, "1YN", false, 2, (Object) null)) : null;
            this.f72670m = boolValueOf;
            if (boolValueOf != null) {
                this.f72671n = consentStringSource3;
            }
        }
    }

    public static /* synthetic */ void setDoNotSell$odeeoSdk_release$default(a aVar, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        aVar.setDoNotSell$odeeoSdk_release(str);
    }

    public final void setGdprConsent$odeeoSdk_release(boolean z10, @Nullable String str) {
        this.f72669l = Boolean.valueOf(z10);
        setGdprConsentString$odeeoSdk_release(str);
    }

    public final void setDoNotSell$odeeoSdk_release(@Nullable String str) {
        if (str != null) {
            this.f72667j = str;
            this.f72668k = ConsentStringSource.Function;
        }
        if (this.f72670m == null) {
            Boolean boolValueOf = str != null ? Boolean.valueOf(j.startsWith$default(str, "1YN", false, 2, (Object) null)) : null;
            this.f72670m = boolValueOf;
            if (boolValueOf != null) {
                this.f72671n = ConsentStringSource.Function;
            }
        }
    }
}

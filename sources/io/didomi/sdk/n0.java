package io.didomi.sdk;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.gson.Gson;
import io.didomi.sdk.events.ErrorType;
import io.didomi.sdk.models.DeviceStorageDisclosures;
import io.didomi.sdk.models.InternalVendor;
import io.didomi.sdk.q8;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class n0 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final a f66863u = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final hd f66864a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final g1 f66865b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f66866c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final String f66867d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final String f66868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final String f66869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final String f66870g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final String f66871h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f66872i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f66873j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final Gson f66874k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private String f66875l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private String f66876m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private Boolean f66877n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66878o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f66879p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private qd f66880q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private d8 f66881r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private n f66882s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private final kotlin.f f66883t;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    static final class b extends Lambda implements oc.a {
        b() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Regulation invoke() {
            return o.f(n0.this.b());
        }
    }

    static final class c extends Lambda implements oc.a {
        c() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(n0.this.b().e().i() && n0.this.f66865b.h());
        }
    }

    public n0(@NotNull hd remoteFilesHelper, @NotNull g1 contextHelper, @NotNull m9 localPropertiesRepository, @NotNull DidomiInitializeParameters parameters) {
        Intrinsics.checkNotNullParameter(remoteFilesHelper, "remoteFilesHelper");
        Intrinsics.checkNotNullParameter(contextHelper, "contextHelper");
        Intrinsics.checkNotNullParameter(localPropertiesRepository, "localPropertiesRepository");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.f66864a = remoteFilesHelper;
        this.f66865b = contextHelper;
        String str = parameters.apiKey;
        this.f66866c = str;
        this.f66874k = new Gson();
        this.f66878o = kotlin.g.lazy(new b());
        this.f66883t = kotlin.g.lazy(new c());
        if (contextHelper.g()) {
            if (parameters.localConfigurationPath != null || parameters.remoteConfigurationUrl != null || parameters.disableDidomiRemoteConfig) {
                Log.w$default("TV device detected: Only remote console configuration is allowed", null, 2, null);
            }
            this.f66875l = null;
            this.f66876m = null;
            this.f66877n = Boolean.FALSE;
        } else {
            String str2 = parameters.localConfigurationPath;
            this.f66875l = str2 == null ? "didomi_config.json" : str2;
            this.f66876m = parameters.remoteConfigurationUrl;
            this.f66877n = Boolean.valueOf(parameters.disableDidomiRemoteConfig);
        }
        this.f66867d = parameters.providerId;
        String str3 = contextHelper.g() ? parameters.tvNoticeId : parameters.noticeId;
        this.f66868e = str3;
        String str4 = parameters.countryCode;
        this.f66869f = str4;
        String str5 = str4 != null ? parameters.regionCode : null;
        this.f66870g = str5;
        String strB = localPropertiesRepository.b();
        String strJoinToString$default = kotlin.collections.b0.joinToString$default(kotlin.collections.b0.listOfNotNull((Object[]) new String[]{str, str3, strB == null ? "1.0.0" : strB, str4, str5, localPropertiesRepository.a()}), "_", null, null, 0, null, null, 62, null);
        r rVar = r.f77944a;
        String str6 = String.format("didomi_config_cache_%s.json", Arrays.copyOf(new Object[]{strJoinToString$default}, 1));
        Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
        this.f66871h = str6;
    }

    private final n k() {
        gd gdVar;
        n nVar = this.f66882s;
        if (nVar != null) {
            a(nVar);
            return nVar;
        }
        this.f66879p = false;
        String str = this.f66876m;
        if (str != null) {
            gdVar = new gd(str, true, this.f66871h, 3600, this.f66875l, false, 0L, false, 224, null);
        } else if (Intrinsics.areEqual(this.f66877n, Boolean.FALSE)) {
            this.f66879p = true;
            gdVar = new gd(this.f66865b.a(this.f66866c, this.f66868e, this.f66869f, this.f66870g), true, this.f66871h, 3600, this.f66875l, false, 0L, false, 224, null);
        } else {
            Log.e$default("The parameter `disableDidomiRemoteConfig` is deprecated, in the future it will be mandatory to create your notice from the console (see https://developers.didomi.io/cmp/mobile-sdk/android/setup#from-the-console-recommended for more information).", null, 2, null);
            gdVar = new gd(null, false, this.f66871h, 3600, this.f66875l, false, 0L, false, 224, null);
        }
        String strB = this.f66864a.b(gdVar);
        if (strB == null) {
            strB = "";
        }
        b(strB);
        n nVar2 = (n) this.f66874k.fromJson(f(), n.class);
        Intrinsics.checkNotNull(nVar2);
        a(nVar2);
        return nVar2;
    }

    private final d8 l() {
        d8 d8VarA = this.f66881r;
        if (d8VarA == null) {
            c(m());
            d8VarA = a(g());
        }
        e8.a(d8VarA, i());
        return d8VarA;
    }

    private final String m() throws w8 {
        String str;
        boolean zH = b().a().n().d().h();
        int iJ = b().a().n().d().j() * 1000;
        String strA = this.f66865b.a(3);
        String str2 = "didomi_iab_config_v3";
        if (zH) {
            str = null;
        } else {
            str = "didomi_iab_config_v3.json";
        }
        String strB = this.f66864a.b(new gd(strA, true, str2, 604800, str, false, iJ, iJ == 0 && zH));
        if (strB != null) {
            return strB;
        }
        Log.e$default("Unable to download the IAB vendors list", null, 2, null);
        throw new w8("Unable to download the IAB vendors list", ErrorType.CONFIG_FILE_ERROR, null, 4, null);
    }

    public final void b(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f66872i = str;
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f66873j = str;
    }

    @Nullable
    public final q8.a d() {
        return b().c().a();
    }

    @NotNull
    public final d8 e() throws w8 {
        d8 d8Var = this.f66881r;
        if (d8Var != null) {
            return d8Var;
        }
        throw new w8("Configuration was not loaded", ErrorType.NULL_PROPERTY, null, 4, null);
    }

    @NotNull
    public final String f() {
        String str = this.f66872i;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rawAppConfig");
        return null;
    }

    @NotNull
    public final String g() {
        String str = this.f66873j;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rawIabConfig");
        return null;
    }

    @NotNull
    public final Regulation h() {
        return (Regulation) this.f66878o.getValue();
    }

    @NotNull
    public final qd i() throws w8 {
        qd qdVar = this.f66880q;
        if (qdVar != null) {
            return qdVar;
        }
        throw new w8("Configuration was not loaded", ErrorType.NULL_PROPERTY, null, 4, null);
    }

    public final boolean j() {
        return ((Boolean) this.f66883t.getValue()).booleanValue();
    }

    private final sd c(Context context) {
        return (sd) this.f66874k.fromJson(h1.a(context, "didomi_master_config.json"), sd.class);
    }

    @NotNull
    public final String a() {
        return this.f66866c;
    }

    @NotNull
    public final n b() throws w8 {
        n nVar = this.f66882s;
        if (nVar != null) {
            return nVar;
        }
        throw new w8("Configuration was not loaded", ErrorType.NULL_PROPERTY, null, 4, null);
    }

    private final qd b(Context context) {
        qd qdVar = this.f66880q;
        return qdVar == null ? c(context) : qdVar;
    }

    @VisibleForTesting
    public final void a(@Nullable n nVar, @Nullable qd qdVar, @Nullable d8 d8Var, @Nullable String str, @Nullable String str2) {
        if (qdVar != null) {
            this.f66880q = qdVar;
        }
        if (nVar != null) {
            this.f66882s = nVar;
        }
        if (str != null) {
            b(str);
        }
        if (d8Var != null) {
            this.f66881r = d8Var;
        }
        if (str2 != null) {
            c(str2);
        }
    }

    @Nullable
    public final String c() {
        return b().a().f();
    }

    public final void a(@NotNull Context context) throws w8 {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            this.f66882s = k();
            this.f66880q = b(context);
            this.f66881r = l();
        } catch (Exception e10) {
            Log.e("Unable to load the configuration for the Didomi SDK", e10);
            throw new w8("Unable to load the configuration for the Didomi SDK", ErrorType.CONFIG_FILE_ERROR, e10);
        }
    }

    private final d8 a(String str) {
        Object objFromJson = this.f66874k.fromJson(str, (Class<Object>) f8.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (d8) objFromJson;
    }

    private final void a(n nVar) {
        nVar.a().n().d().a(this.f66879p);
    }

    public final void a(@NotNull InternalVendor vendor) {
        DeviceStorageDisclosures deviceStorageDisclosures;
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        String deviceStorageDisclosureUrl = vendor.getDeviceStorageDisclosureUrl();
        if (deviceStorageDisclosureUrl == null) {
            return;
        }
        DeviceStorageDisclosures deviceStorageDisclosures2 = null;
        try {
            deviceStorageDisclosures = (DeviceStorageDisclosures) this.f66874k.fromJson(this.f66864a.b(new gd(deviceStorageDisclosureUrl, true, null, 0, null, false, 0L, false, 224, null)), DeviceStorageDisclosures.class);
        } catch (Exception e10) {
            Log.e$default("Error while loading vendor device storage disclosures : " + e10, null, 2, null);
            deviceStorageDisclosures = null;
        }
        if (deviceStorageDisclosures != null && deviceStorageDisclosures.isValid()) {
            deviceStorageDisclosures2 = deviceStorageDisclosures;
        }
        y8.a(vendor, deviceStorageDisclosures2);
    }
}

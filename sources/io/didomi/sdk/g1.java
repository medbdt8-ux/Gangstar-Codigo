package io.didomi.sdk;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Context f65812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final m9 f65813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final kotlin.f f65814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f65815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final String f65816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final String f65817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final String f65818g;

    static final class a extends Lambda implements oc.a {
        a() {
            super(0);
        }

        @Override // oc.a
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final qa invoke() {
            UiModeManager uiModeManager = (UiModeManager) g1.this.f65812a.getSystemService("uimode");
            return new ra(uiModeManager != null && uiModeManager.getCurrentModeType() == 4).a();
        }
    }

    public g1(@NotNull Context context, @NotNull DidomiInitializeParameters parameters, @NotNull m9 localPropertiesRepository) throws Exception {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(localPropertiesRepository, "localPropertiesRepository");
        this.f65812a = context;
        this.f65813b = localPropertiesRepository;
        this.f65814c = kotlin.g.lazy(new a());
        this.f65815d = "https://mobile-2361.api.privacy-center.org/";
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        this.f65816e = packageName;
        this.f65817f = "https://sdk.privacy-center.org/";
        this.f65818g = "2.36.1";
        if (g() && !parameters.androidTvEnabled) {
            throw new Exception("TV device detected, but androidTvEnabled parameter is false");
        }
    }

    private qa c() {
        return (qa) this.f65814c.getValue();
    }

    @NotNull
    public String b() {
        return this.f65816e;
    }

    @NotNull
    public String d() {
        return c().a();
    }

    @NotNull
    public String e() {
        return this.f65817f;
    }

    @NotNull
    public String f() {
        return this.f65818g;
    }

    public final boolean g() {
        return Intrinsics.areEqual(c().a(), "sdk-ctv");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    @android.annotation.SuppressLint({"WebViewApiAvailability"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean h() {
        /*
            r11 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 26
            r2 = 0
            r3 = 0
            if (r0 < r1) goto L11
            android.content.pm.PackageInfo r0 = androidx.webkit.internal.e.a()
            if (r0 == 0) goto L28
            java.lang.String r0 = r0.versionName
            goto L2e
        L11:
            android.content.Context r0 = r11.f65812a     // Catch: java.lang.Exception -> L20
            android.content.pm.PackageManager r0 = r0.getPackageManager()     // Catch: java.lang.Exception -> L20
            if (r0 == 0) goto L22
            java.lang.String r1 = "com.google.android.webview"
            android.content.pm.PackageInfo r0 = r0.getPackageInfo(r1, r2)     // Catch: java.lang.Exception -> L20
            goto L23
        L20:
            r0 = move-exception
            goto L2a
        L22:
            r0 = r3
        L23:
            if (r0 == 0) goto L28
            java.lang.String r0 = r0.versionName     // Catch: java.lang.Exception -> L20
            goto L2e
        L28:
            r0 = r3
            goto L2e
        L2a:
            r0.printStackTrace()
            goto L28
        L2e:
            r1 = -1
            if (r0 == 0) goto L58
            boolean r4 = kotlin.text.j.isBlank(r0)
            if (r4 != 0) goto L39
            r5 = r0
            goto L3a
        L39:
            r5 = r3
        L3a:
            if (r5 == 0) goto L58
            java.lang.String r0 = "."
            java.lang.String[] r6 = new java.lang.String[]{r0}
            r9 = 6
            r10 = 0
            r7 = 0
            r8 = 0
            java.util.List r0 = kotlin.text.j.split$default(r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto L58
            java.lang.Object r0 = r0.get(r2)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L58
            int r1 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L58
        L58:
            r0 = 61
            if (r1 < r0) goto L5d
            r2 = 1
        L5d:
            if (r2 != 0) goto L79
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "Web SDK is not supported by the WebView on this device (version "
            r0.append(r4)
            r0.append(r1)
            java.lang.String r1 = ")"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 2
            io.didomi.sdk.Log.w$default(r0, r3, r1, r3)
        L79:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.didomi.sdk.g1.h():boolean");
    }

    @NotNull
    public String a() {
        return this.f65815d;
    }

    @NotNull
    public String a(int i10) {
        return e() + "tcf/v" + i10 + "/vendor-list.json";
    }

    @NotNull
    public String a(int i10, @NotNull String languageCode) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        return e() + "tcf/v" + i10 + "/purposes-" + languageCode + ".json";
    }

    @NotNull
    public String a(@NotNull String apiKey, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        String str4;
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        StringBuilder sb2 = new StringBuilder(e() + apiKey + "/didomi_config.json?platform=" + c().getName() + "&os=android&version=2.36.1&opts=minTCFVersion:2.3&");
        if (str != null && !kotlin.text.j.isBlank(str)) {
            str4 = "target_type=notice&target=" + str;
        } else {
            str4 = "target=" + b();
        }
        sb2.append(str4);
        String strB = this.f65813b.b();
        if (strB == null) {
            strB = "1.0.0";
        }
        sb2.append("&config_version=" + strB);
        if (str2 != null) {
            Log.i$default("Forcing user country code: " + str2, null, 2, null);
            sb2.append("&country=" + str2);
        }
        if (str3 != null) {
            Log.i$default("Forcing user region code: " + str3, null, 2, null);
            sb2.append("&region=" + str3);
        }
        String strA = this.f65813b.a();
        if (strA != null) {
            sb2.append("&regulation=" + strA);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @SuppressLint({"DiscouragedApi"})
    public int a(@Nullable String str) {
        Resources resources = this.f65812a.getResources();
        if (str == null) {
            str = "";
        }
        return resources.getIdentifier(str, "drawable", this.f65812a.getPackageName());
    }
}

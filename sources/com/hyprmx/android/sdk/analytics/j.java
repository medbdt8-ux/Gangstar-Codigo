package com.hyprmx.android.sdk.analytics;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Insets;
import android.os.Build;
import android.provider.Settings;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.autofill.HintConstants;
import androidx.core.content.ContextCompat;
import com.facebook.internal.AnalyticsEvents;
import com.hyprmx.android.sdk.core.c0;
import com.hyprmx.android.sdk.core.n0;
import com.hyprmx.android.sdk.core.o0;
import com.hyprmx.android.sdk.powersavemode.DefaultPowerSaveModeListener;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.m;
import com.hyprmx.android.sdk.utility.n;
import com.hyprmx.android.sdk.utility.r;
import com.hyprmx.android.sdk.utility.z;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.s;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class j implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f31481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.hyprmx.android.sdk.core.js.a f31482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.hyprmx.android.sdk.powersavemode.d f31483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f31484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f31485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile String f31486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f31487g;

    public j(Context context, com.hyprmx.android.sdk.core.js.a jsEngine, com.hyprmx.android.sdk.powersavemode.d powerSaveModeListener, r connectionInfo, n gaidController, s scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsEngine, "jsEngine");
        Intrinsics.checkNotNullParameter(powerSaveModeListener, "powerSaveModeListener");
        Intrinsics.checkNotNullParameter(connectionInfo, "connectionInfo");
        Intrinsics.checkNotNullParameter(gaidController, "gaidController");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f31481a = context;
        this.f31482b = jsEngine;
        this.f31483c = powerSaveModeListener;
        this.f31484d = connectionInfo;
        this.f31485e = gaidController;
        ((com.hyprmx.android.sdk.core.js.c) jsEngine).a("HYPRRequestParamListener", this);
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final boolean getAdIdOptedOut() {
        return this.f31487g;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getAndroidId() {
        String string = Settings.Secure.getString(this.f31481a.getContentResolver(), "android_id");
        return string == null ? "" : string;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getBundleID() {
        String packageName = this.f31481a.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        return packageName;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getBundleVersion() {
        try {
            String str = (Build.VERSION.SDK_INT >= 33 ? this.f31481a.getPackageManager().getPackageInfo(this.f31481a.getPackageName(), PackageManager.PackageInfoFlags.of(0L)) : this.f31481a.getPackageManager().getPackageInfo(this.f31481a.getPackageName(), 1)).versionName;
            return str == null ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN : str;
        } catch (RuntimeException unused) {
            return AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
        }
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getCarriers() throws JSONException {
        String strSubstring;
        String strSubstring2;
        Object systemService = this.f31481a.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        JSONObject jSONObject = new JSONObject();
        if (telephonyManager.getSimState() == 5) {
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            String networkOperator = telephonyManager.getNetworkOperator();
            if (TextUtils.isEmpty(networkOperator)) {
                strSubstring = null;
                strSubstring2 = null;
            } else {
                Intrinsics.checkNotNullExpressionValue(networkOperator, "networkOperator");
                strSubstring = networkOperator.substring(0, 3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                strSubstring2 = networkOperator.substring(3);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("carrier_name", networkOperatorName);
            jSONObject2.put("mobile_country_code", strSubstring);
            jSONObject2.put("mobile_network_code", strSubstring2);
            jSONObject.put("0", jSONObject2);
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "carriers.toString()");
        return string;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final boolean getClearTextPermitted() {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted();
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getConnectionType() {
        return ((com.hyprmx.android.sdk.utility.e) this.f31484d).a();
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final int getDeviceHeight() {
        Object systemService = this.f31481a.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT < 30) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        }
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "windowManager.currentWindowMetrics");
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "windowMetrics.windowInse…Insets.Type.systemBars())");
        currentWindowMetrics.getBounds().width();
        int unused = insetsIgnoringVisibility.left;
        return (currentWindowMetrics.getBounds().height() - insetsIgnoringVisibility.top) - insetsIgnoringVisibility.bottom;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final int getDeviceWidth() {
        Object systemService = this.f31481a.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        if (Build.VERSION.SDK_INT < 30) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.widthPixels;
        }
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "windowManager.currentWindowMetrics");
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "windowMetrics.windowInse…Insets.Type.systemBars())");
        return (currentWindowMetrics.getBounds().width() - insetsIgnoringVisibility.left) - insetsIgnoringVisibility.right;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getGAID() {
        return this.f31486f;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final boolean getIsAgeRestrictedUser() {
        return n0.f31712a.f31659f;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final boolean getIsLowPowerEnabled() {
        return ((DefaultPowerSaveModeListener) this.f31483c).f32150g;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getMaxFrameSize() throws JSONException {
        DisplayMetrics displayMetrics = this.f31481a.getResources().getDisplayMetrics();
        int iFloor = (int) Math.floor(z.b(displayMetrics.widthPixels, this.f31481a));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", iFloor);
        jSONObject.put("height", (int) Math.floor(z.b(displayMetrics.heightPixels, this.f31481a)));
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "obj.toString()");
        return string;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getMediationParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        c0 c0Var = n0.f31712a;
        o0 o0Var = c0Var.f31657d;
        if (o0Var.f31720b != null || o0Var.f31721c != null || o0Var.f31722d != null) {
            JSONObject jSONObject2 = new JSONObject();
            String str = c0Var.f31657d.f31720b;
            if (str != null) {
                jSONObject2.put("name", str);
            }
            String str2 = c0Var.f31657d.f31721c;
            if (str2 != null) {
                jSONObject2.put("sdk_version", str2);
            }
            String str3 = c0Var.f31657d.f31722d;
            if (str3 != null) {
                jSONObject2.put("adapter_version", str3);
            }
            jSONObject.put("mediator", jSONObject2);
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        return string;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getMraidSupportsString() {
        return "{\"sms\":true,\"storePicture\":true,\"inlineVideo\":true,\"calendar\":true,\"tel\":true}";
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getPermissions() {
        JSONArray jSONArray;
        try {
            Context context = this.f31481a;
            Intrinsics.checkNotNullParameter(context, "context");
            ArrayList arrayList = new ArrayList();
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr != null) {
                b0.addAll(arrayList, strArr);
            }
            jSONArray = new JSONArray((Collection) arrayList);
        } catch (PackageManager.NameNotFoundException unused) {
            HyprMXLog.d("Unable to get list of permissions from Android Manifest");
            jSONArray = new JSONArray();
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "try {\n      JSONArray(ge…NArray()\n    }.toString()");
        return string;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getPersistentID() {
        return this.f31486f;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final float getPxRatio() {
        return this.f31481a.getResources().getDisplayMetrics().density;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getScreenSize() {
        return getMaxFrameSize();
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final float getTargetSDKVersion() {
        return this.f31481a.getApplicationContext().getApplicationInfo().targetSdkVersion;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getUnityParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String str = n0.f31712a.f31657d.f31719a;
        if (str != null) {
            jSONObject.put("unity_version", str);
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        return string;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getUserExtra(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) n0.f31712a.f31664k.get(key);
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getUserExtras() {
        String string = new JSONObject(kotlin.collections.o0.toMap(n0.f31712a.f31664k)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "JSONObject(hyprmxDelegat…xtras.toMap()).toString()");
        return string;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final String getUserPermissions() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            for (int i10 : g.b(3)) {
                jSONObject.put(h.b(i10), f.a(ContextCompat.checkSelfPermission(this.f31481a, h.a(i10)) == 0 ? 1 : 2));
            }
        } catch (PackageManager.NameNotFoundException unused) {
            HyprMXLog.d("Unable to get list of permissions from Android Manifest");
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "userPermissions.toString()");
        return string;
    }

    @Override // com.hyprmx.android.sdk.analytics.e, com.hyprmx.android.sdk.analytics.k
    public final boolean isTestModeEnabled() {
        return n0.f31712a.f31660g;
    }

    public /* synthetic */ j(Context context, com.hyprmx.android.sdk.core.js.a aVar, com.hyprmx.android.sdk.powersavemode.d dVar, r rVar, s sVar) {
        this(context, aVar, dVar, rVar, m.f32267a, sVar);
    }
}

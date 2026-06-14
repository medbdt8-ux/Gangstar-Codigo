package com.moloco.sdk.internal.services;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import com.moloco.sdk.R$bool;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class i implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f49349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.f f49350b;

    public i(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f49349a = context;
        this.f49350b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.internal.services.y
            @Override // oc.a
            public final Object invoke() {
                return Boolean.valueOf(i.a(this.f49493a));
            }
        });
    }

    public static final boolean a(i iVar) {
        return iVar.f49349a.getResources().getBoolean(R$bool.f47614a);
    }

    @Override // com.moloco.sdk.internal.services.j0
    @NotNull
    public x b() {
        String networkOperatorName;
        String str = Build.MANUFACTURER;
        String str2 = str == null ? "" : str;
        String str3 = Build.MODEL;
        String str4 = str3 == null ? "" : str3;
        String str5 = Build.HARDWARE;
        String str6 = str5 == null ? "" : str5;
        boolean zE = e();
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
        int i10 = Build.VERSION.SDK_INT;
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        TelephonyManager telephonyManager = (TelephonyManager) ContextCompat.getSystemService(this.f49349a, TelephonyManager.class);
        if (telephonyManager == null || (networkOperatorName = telephonyManager.getNetworkOperatorName()) == null) {
            networkOperatorName = "";
        }
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        String str7 = str5 == null ? "" : str5;
        String str8 = Build.BRAND;
        return new x(str2, str4, str6, zE, "android", RELEASE, i10, language, networkOperatorName, f10, jCurrentTimeMillis, str7, str8 == null ? "" : str8);
    }

    @Override // com.moloco.sdk.internal.services.j0
    @NotNull
    public String c() {
        String language = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
        return language;
    }

    @Override // com.moloco.sdk.internal.services.j0
    @Nullable
    public String d() {
        Object systemService = this.f49349a.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodSubtype currentInputMethodSubtype = ((InputMethodManager) systemService).getCurrentInputMethodSubtype();
        if (currentInputMethodSubtype != null) {
            return currentInputMethodSubtype.getLocale();
        }
        return null;
    }

    public final boolean e() {
        return ((Boolean) this.f49350b.getValue()).booleanValue();
    }

    @Override // com.moloco.sdk.internal.services.j0
    @NotNull
    public x invoke() {
        return b();
    }

    @Override // com.moloco.sdk.internal.services.j0
    @Nullable
    public Boolean a() {
        try {
            Object systemService = this.f49349a.getSystemService("sensor");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            return Boolean.valueOf(((SensorManager) systemService).getDefaultSensor(4) != null);
        } catch (Exception unused) {
            return null;
        }
    }
}

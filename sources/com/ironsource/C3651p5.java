package com.ironsource;

import com.ironsource.A7;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.p5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3651p5 implements A7, A7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private JSONObject f38664a = new JSONObject();

    private final JSONObject i() {
        JSONObject jSONObjectOptJSONObject = this.f38664a.optJSONObject(C3668q5.f38707a);
        return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
    }

    @Override // com.ironsource.A7.a
    public void a(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = this.f38664a;
        }
        this.f38664a = jSONObject;
        IronLog.INTERNAL.verbose("setEpConfig: " + jSONObject);
    }

    @Override // com.ironsource.InterfaceC3684r5
    public long b() {
        String strOptString = i().optString(C3701s5.f38931c);
        Intrinsics.checkNotNullExpressionValue(strOptString, "traits.optString(LPM_BN_…FRESH_ANIMATION_DURATION)");
        Long longOrNull = kotlin.text.j.toLongOrNull(strOptString);
        if (longOrNull != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }

    @Override // com.ironsource.InterfaceC3684r5
    public boolean c() {
        return i().optBoolean(C3701s5.f38934f, true);
    }

    @Override // com.ironsource.A7
    @NotNull
    public JSONObject config() {
        return this.f38664a;
    }

    @Override // com.ironsource.InterfaceC3684r5
    public long d() {
        String strOptString = i().optString(C3701s5.f38932d);
        Intrinsics.checkNotNullExpressionValue(strOptString, "traits.optString(LPM_DEL…_TIME_AFTER_INIT_PROCESS)");
        Long longOrNull = kotlin.text.j.toLongOrNull(strOptString);
        if (longOrNull != null) {
            return longOrNull.longValue();
        }
        return 2000L;
    }

    @Override // com.ironsource.InterfaceC3684r5
    public boolean e() {
        return i().optBoolean(C3701s5.f38935g, false);
    }

    @Override // com.ironsource.InterfaceC3684r5
    public boolean f() {
        String strOptString = i().optString(C3701s5.f38929a);
        Intrinsics.checkNotNullExpressionValue(strOptString, "traits.optString(IS_EP_CONFIG_ENABLED)");
        String lowerCase = strOptString.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return Intrinsics.areEqual(lowerCase, "true");
    }

    @Override // com.ironsource.InterfaceC3684r5
    public int g() {
        String strOptString = i().optString(C3701s5.f38930b);
        Intrinsics.checkNotNullExpressionValue(strOptString, "traits.optString(ISN_CTRL_INIT_DELAY)");
        Integer intOrNull = kotlin.text.j.toIntOrNull(strOptString);
        if (intOrNull != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    @Override // com.ironsource.InterfaceC3684r5
    public boolean h() {
        return i().optBoolean(C3701s5.f38936h, false);
    }

    @Override // com.ironsource.InterfaceC3684r5
    public boolean a() {
        return i().optBoolean(C3701s5.f38933e, true);
    }
}

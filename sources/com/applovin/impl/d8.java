package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class d8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f7208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f7210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f7212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f7213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f7214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f7215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f7216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f7217j;

    public d8(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        kVar.O();
        if (com.applovin.impl.sdk.o.a()) {
            kVar.O().d("VideoButtonProperties", "Updating video button properties with JSON = " + JsonUtils.maybeConvertToIndentedString(jSONObject));
        }
        this.f7208a = JsonUtils.getInt(jSONObject, "width", 64);
        this.f7209b = JsonUtils.getInt(jSONObject, "height", 7);
        this.f7210c = JsonUtils.getInt(jSONObject, "margin", 20);
        this.f7211d = JsonUtils.getInt(jSONObject, "gravity", 85);
        this.f7212e = JsonUtils.getBoolean(jSONObject, "tap_to_fade", Boolean.FALSE).booleanValue();
        this.f7213f = JsonUtils.getInt(jSONObject, "tap_to_fade_duration_milliseconds", 500);
        this.f7214g = JsonUtils.getInt(jSONObject, "fade_in_duration_milliseconds", 500);
        this.f7215h = JsonUtils.getInt(jSONObject, "fade_out_duration_milliseconds", 500);
        this.f7216i = JsonUtils.getFloat(jSONObject, "fade_in_delay_seconds", 1.0f);
        this.f7217j = JsonUtils.getFloat(jSONObject, "fade_out_delay_seconds", 6.0f);
    }

    public float a() {
        return this.f7216i;
    }

    public long b() {
        return this.f7214g;
    }

    public float c() {
        return this.f7217j;
    }

    public long d() {
        return this.f7215h;
    }

    public int e() {
        return this.f7211d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        d8 d8Var = (d8) obj;
        return this.f7208a == d8Var.f7208a && this.f7209b == d8Var.f7209b && this.f7210c == d8Var.f7210c && this.f7211d == d8Var.f7211d && this.f7212e == d8Var.f7212e && this.f7213f == d8Var.f7213f && this.f7214g == d8Var.f7214g && this.f7215h == d8Var.f7215h && Float.compare(d8Var.f7216i, this.f7216i) == 0 && Float.compare(d8Var.f7217j, this.f7217j) == 0;
    }

    public int f() {
        return this.f7209b;
    }

    public int g() {
        return this.f7210c;
    }

    public long h() {
        return this.f7213f;
    }

    public int hashCode() {
        int i10 = ((((((((((((((this.f7208a * 31) + this.f7209b) * 31) + this.f7210c) * 31) + this.f7211d) * 31) + (this.f7212e ? 1 : 0)) * 31) + this.f7213f) * 31) + this.f7214g) * 31) + this.f7215h) * 31;
        float f10 = this.f7216i;
        int iFloatToIntBits = (i10 + (f10 != 0.0f ? Float.floatToIntBits(f10) : 0)) * 31;
        float f11 = this.f7217j;
        return iFloatToIntBits + (f11 != 0.0f ? Float.floatToIntBits(f11) : 0);
    }

    public int i() {
        return this.f7208a;
    }

    public boolean j() {
        return this.f7212e;
    }

    public String toString() {
        return "VideoButtonProperties{widthPercentOfScreen=" + this.f7208a + ", heightPercentOfScreen=" + this.f7209b + ", margin=" + this.f7210c + ", gravity=" + this.f7211d + ", tapToFade=" + this.f7212e + ", tapToFadeDurationMillis=" + this.f7213f + ", fadeInDurationMillis=" + this.f7214g + ", fadeOutDurationMillis=" + this.f7215h + ", fadeInDelay=" + this.f7216i + ", fadeOutDelay=" + this.f7217j + '}';
    }
}

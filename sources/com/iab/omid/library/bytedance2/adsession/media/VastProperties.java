package com.iab.omid.library.bytedance2.adsession.media;

import com.iab.omid.library.bytedance2.utils.d;
import com.iab.omid.library.bytedance2.utils.g;
import com.ironsource.C3411b4;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f32789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f32790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f32791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Position f32792d;

    private VastProperties(boolean z10, Float f10, boolean z11, Position position) {
        this.f32789a = z10;
        this.f32790b = f10;
        this.f32791c = z11;
        this.f32792d = position;
    }

    public static VastProperties createVastPropertiesForNonSkippableMedia(boolean z10, Position position) {
        g.a(position, "Position is null");
        return new VastProperties(false, null, z10, position);
    }

    public static VastProperties createVastPropertiesForSkippableMedia(float f10, boolean z10, Position position) {
        g.a(position, "Position is null");
        return new VastProperties(true, Float.valueOf(f10), z10, position);
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.f32789a);
            if (this.f32789a) {
                jSONObject.put("skipOffset", this.f32790b);
            }
            jSONObject.put("autoPlay", this.f32791c);
            jSONObject.put(C3411b4.i.L, this.f32792d);
        } catch (JSONException e10) {
            d.a("VastProperties: JSON error", e10);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f32792d;
    }

    public Float getSkipOffset() {
        return this.f32790b;
    }

    public boolean isAutoPlay() {
        return this.f32791c;
    }

    public boolean isSkippable() {
        return this.f32789a;
    }
}

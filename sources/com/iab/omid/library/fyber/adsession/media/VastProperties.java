package com.iab.omid.library.fyber.adsession.media;

import com.iab.omid.library.fyber.utils.d;
import com.iab.omid.library.fyber.utils.g;
import com.ironsource.C3411b4;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f32919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f32920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f32921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Position f32922d;

    private VastProperties(boolean z10, Float f10, boolean z11, Position position) {
        this.f32919a = z10;
        this.f32920b = f10;
        this.f32921c = z11;
        this.f32922d = position;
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
            jSONObject.put("skippable", this.f32919a);
            if (this.f32919a) {
                jSONObject.put("skipOffset", this.f32920b);
            }
            jSONObject.put("autoPlay", this.f32921c);
            jSONObject.put(C3411b4.i.L, this.f32922d);
        } catch (JSONException e10) {
            d.a("VastProperties: JSON error", e10);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f32922d;
    }

    public Float getSkipOffset() {
        return this.f32920b;
    }

    public boolean isAutoPlay() {
        return this.f32921c;
    }

    public boolean isSkippable() {
        return this.f32919a;
    }
}

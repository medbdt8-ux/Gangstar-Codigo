package com.iab.omid.library.appodeal.adsession.media;

import com.iab.omid.library.appodeal.utils.d;
import com.iab.omid.library.appodeal.utils.g;
import com.ironsource.C3411b4;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f32518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f32519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f32520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Position f32521d;

    private VastProperties(boolean z10, Float f10, boolean z11, Position position) {
        this.f32518a = z10;
        this.f32519b = f10;
        this.f32520c = z11;
        this.f32521d = position;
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
            jSONObject.put("skippable", this.f32518a);
            if (this.f32518a) {
                jSONObject.put("skipOffset", this.f32519b);
            }
            jSONObject.put("autoPlay", this.f32520c);
            jSONObject.put(C3411b4.i.L, this.f32521d);
        } catch (JSONException e10) {
            d.a("VastProperties: JSON error", e10);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f32521d;
    }

    public Float getSkipOffset() {
        return this.f32519b;
    }

    public boolean isAutoPlay() {
        return this.f32520c;
    }

    public boolean isSkippable() {
        return this.f32518a;
    }
}

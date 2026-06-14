package com.iab.omid.library.unity3d.adsession.media;

import com.iab.omid.library.unity3d.utils.d;
import com.iab.omid.library.unity3d.utils.g;
import com.ironsource.C3411b4;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f33856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Position f33858d;

    private VastProperties(boolean z10, Float f10, boolean z11, Position position) {
        this.f33855a = z10;
        this.f33856b = f10;
        this.f33857c = z11;
        this.f33858d = position;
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
            jSONObject.put("skippable", this.f33855a);
            if (this.f33855a) {
                jSONObject.put("skipOffset", this.f33856b);
            }
            jSONObject.put("autoPlay", this.f33857c);
            jSONObject.put(C3411b4.i.L, this.f33858d);
        } catch (JSONException e10) {
            d.a("VastProperties: JSON error", e10);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f33858d;
    }

    public Float getSkipOffset() {
        return this.f33856b;
    }

    public boolean isAutoPlay() {
        return this.f33857c;
    }

    public boolean isSkippable() {
        return this.f33855a;
    }
}

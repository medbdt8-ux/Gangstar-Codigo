package com.iab.omid.library.odeeoio.adsession.media;

import com.iab.omid.library.odeeoio.utils.d;
import com.iab.omid.library.odeeoio.utils.g;
import com.ironsource.C3411b4;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class VastProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Float f33720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f33721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Position f33722d;

    private VastProperties(boolean z10, Float f10, boolean z11, Position position) {
        this.f33719a = z10;
        this.f33720b = f10;
        this.f33721c = z11;
        this.f33722d = position;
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
            jSONObject.put("skippable", this.f33719a);
            if (this.f33719a) {
                jSONObject.put("skipOffset", this.f33720b);
            }
            jSONObject.put("autoPlay", this.f33721c);
            jSONObject.put(C3411b4.i.L, this.f33722d);
        } catch (JSONException e10) {
            d.a("VastProperties: JSON error", e10);
        }
        return jSONObject;
    }

    public Position getPosition() {
        return this.f33722d;
    }

    public Float getSkipOffset() {
        return this.f33720b;
    }

    public boolean isAutoPlay() {
        return this.f33721c;
    }

    public boolean isSkippable() {
        return this.f33719a;
    }
}

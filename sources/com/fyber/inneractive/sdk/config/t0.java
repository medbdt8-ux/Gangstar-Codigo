package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.TapAction;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.util.b1;
import com.fyber.inneractive.sdk.util.c1;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Boolean f15423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f15424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f15425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f15426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Orientation f15427e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f15428f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f15429g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Skip f15430h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TapAction f15431i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public UnitDisplayType f15432j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List f15433k;

    public t0() {
        Boolean bool = Boolean.TRUE;
        this.f15423a = bool;
        this.f15424b = 5000;
        this.f15425c = 0;
        this.f15426d = bool;
        this.f15428f = 0;
        this.f15429g = 2048;
        this.f15430h = Skip.fromValue(0);
        this.f15433k = new ArrayList();
    }

    @Override // com.fyber.inneractive.sdk.util.b1
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        c1.a(jSONObject, "autoPlay", this.f15423a);
        c1.a(jSONObject, "maxBitrate", this.f15424b);
        c1.a(jSONObject, "minBitrate", this.f15425c);
        c1.a(jSONObject, "muted", this.f15426d);
        c1.a(jSONObject, "orientation", this.f15427e);
        c1.a(jSONObject, "padding", this.f15428f);
        c1.a(jSONObject, "pivotBitrate", this.f15429g);
        c1.a(jSONObject, "skip", this.f15430h);
        c1.a(jSONObject, "tapAction", this.f15431i);
        c1.a(jSONObject, "unitDisplayType", this.f15432j);
        JSONArray jSONArray = new JSONArray();
        List<Integer> list = this.f15433k;
        if (list != null) {
            for (Integer num : list) {
                if (num != null) {
                    jSONArray.put(num);
                }
            }
        }
        c1.a(jSONObject, "filterApi", jSONArray);
        return jSONObject;
    }
}

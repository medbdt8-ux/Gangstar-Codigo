package com.applovin.impl;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class k8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f7721c;

    public k8(JSONObject jSONObject) {
        this.f7719a = JsonUtils.getString(jSONObject, "user_type", TtmlNode.COMBINE_ALL);
        this.f7720b = JsonUtils.getString(jSONObject, "device_type", TtmlNode.COMBINE_ALL);
        this.f7721c = JsonUtils.getStringList(jSONObject, "segments", null);
    }

    public String a() {
        return this.f7719a;
    }

    public String b() {
        return this.f7720b;
    }

    public List c() {
        return this.f7721c;
    }
}

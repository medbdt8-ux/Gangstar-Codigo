package com.applovin.impl;

import androidx.media3.common.MimeTypes;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s7 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List f8947f = Arrays.asList("video/mp4", "video/webm", "video/3gpp", MimeTypes.VIDEO_MATROSKA);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f8948a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JSONObject f8950c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JSONObject f8951d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List f8949b = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f8952e = System.currentTimeMillis();

    public s7(JSONObject jSONObject, JSONObject jSONObject2, com.applovin.impl.sdk.k kVar) {
        this.f8948a = kVar;
        this.f8950c = jSONObject;
        this.f8951d = jSONObject2;
    }

    public List a() {
        return this.f8949b;
    }

    public JSONObject b() {
        return this.f8950c;
    }

    public long c() {
        return this.f8952e;
    }

    public int d() {
        return this.f8949b.size();
    }

    public JSONObject e() {
        return this.f8951d;
    }

    public List f() {
        List<String> listExplode = CollectionUtils.explode(JsonUtils.getString(this.f8950c, "vast_preferred_video_types", null));
        return !listExplode.isEmpty() ? listExplode : f8947f;
    }

    public int g() {
        return n7.c(JsonUtils.getInt(this.f8950c, "video_completion_percent", -1));
    }
}

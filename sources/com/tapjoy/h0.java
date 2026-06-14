package com.tapjoy;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f53221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f53222b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f53223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f53224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f53225e;

    public h0(JSONObject jSONObject) {
        this.f53221a = jSONObject.optDouble("width", 0.0d);
        this.f53222b = jSONObject.optDouble("height", 0.0d);
        this.f53223c = jSONObject.optDouble("left", 0.0d);
        this.f53224d = jSONObject.optDouble(ViewHierarchyConstants.DIMENSION_TOP_KEY, 0.0d);
        this.f53225e = (float) jSONObject.optDouble("cornerRadius", 0.0d);
    }
}

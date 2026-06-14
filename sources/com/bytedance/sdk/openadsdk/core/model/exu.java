package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import com.singular.sdk.internal.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class exu {
    private int lnr;
    private String qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private String f12957ud;

    public int lnr() {
        return this.lnr;
    }

    @Nullable
    public JSONObject mml() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, this.qdl);
            jSONObject.put("ft", this.lnr);
            jSONObject.put("fu", this.f12957ud);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public String qdl() {
        return this.qdl;
    }

    public String ud() {
        return this.f12957ud;
    }

    public void qdl(String str) {
        this.qdl = str;
    }

    public void ud(String str) {
        this.f12957ud = str;
    }

    public void qdl(int i10) {
        this.lnr = i10;
    }
}

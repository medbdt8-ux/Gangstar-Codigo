package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class yt {
    private qdl qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private qdl f13012ud;

    public yt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_playable");
        if (jSONObjectOptJSONObject != null) {
            this.qdl = new qdl(jSONObjectOptJSONObject.optJSONObject("components"));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("popup");
        if (jSONObjectOptJSONObject2 != null) {
            this.f13012ud = new qdl(jSONObjectOptJSONObject2.optJSONObject("components"));
        }
    }

    public static qdl lnr(ljh ljhVar) {
        yt ytVarXv;
        if (ljhVar == null || (ytVarXv = ljhVar.xv()) == null) {
            return null;
        }
        return ytVarXv.qdl;
    }

    public static boolean qdl(ljh ljhVar) {
        return qdl(ljhVar, false);
    }

    public static qdl ud(ljh ljhVar) {
        yt ytVarXv;
        if (ljhVar == null || (ytVarXv = ljhVar.xv()) == null) {
            return null;
        }
        return ytVarXv.f13012ud;
    }

    public static class qdl {
        C0231qdl qdl;

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        C0231qdl f13013ud;

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.yt$qdl$qdl, reason: collision with other inner class name */
        public static class C0231qdl {
            String qdl;

            public C0231qdl(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                this.qdl = jSONObject.optString("entry");
            }

            public boolean qdl() {
                return !TextUtils.isEmpty(this.qdl);
            }
        }

        public qdl(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            if (jSONObject.has("vertical")) {
                this.qdl = new C0231qdl(jSONObject.optJSONObject("vertical"));
            }
            if (jSONObject.has("horizontal")) {
                this.f13013ud = new C0231qdl(jSONObject.optJSONObject("horizontal"));
            }
        }

        public boolean qdl() {
            C0231qdl c0231qdl = this.f13013ud;
            if (c0231qdl != null && c0231qdl.qdl()) {
                return true;
            }
            C0231qdl c0231qdl2 = this.qdl;
            return c0231qdl2 != null && c0231qdl2.qdl();
        }

        public String qdl(boolean z10) {
            if (z10) {
                C0231qdl c0231qdl = this.qdl;
                if (c0231qdl != null) {
                    return c0231qdl.qdl;
                }
                return "";
            }
            C0231qdl c0231qdl2 = this.f13013ud;
            if (c0231qdl2 != null) {
                return c0231qdl2.qdl;
            }
            return "";
        }
    }

    public static boolean qdl(ljh ljhVar, boolean z10) {
        yt ytVarXv;
        if (ljhVar == null || (ytVarXv = ljhVar.xv()) == null) {
            return false;
        }
        if (z10) {
            qdl qdlVar = ytVarXv.f13012ud;
            return qdlVar != null && qdlVar.qdl();
        }
        qdl qdlVar2 = ytVarXv.qdl;
        return qdlVar2 != null && qdlVar2.qdl();
    }
}

package com.bytedance.sdk.openadsdk.aaj.ud;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {
    private List<C0211qdl> lnr;
    private String qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private List<C0211qdl> f12438ud;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.aaj.ud.qdl$qdl, reason: collision with other inner class name */
    public static class C0211qdl {
        private int lnr;
        private String qdl;

        /* JADX INFO: renamed from: ud, reason: collision with root package name */
        private String f12439ud;

        public boolean equals(Object obj) {
            String str;
            if (!(obj instanceof C0211qdl)) {
                return super.equals(obj);
            }
            String str2 = this.qdl;
            if (str2 != null) {
                C0211qdl c0211qdl = (C0211qdl) obj;
                if (str2.equals(c0211qdl.qdl) && (str = this.f12439ud) != null && str.equals(c0211qdl.f12439ud)) {
                    return true;
                }
            }
            return false;
        }

        public static C0211qdl qdl(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0211qdl c0211qdl = new C0211qdl();
            c0211qdl.qdl = jSONObject.optString("url");
            c0211qdl.f12439ud = jSONObject.optString("md5");
            c0211qdl.lnr = jSONObject.optInt("type");
            return c0211qdl;
        }

        public String qdl() {
            return this.qdl;
        }
    }

    public List<C0211qdl> lnr() {
        return this.lnr;
    }

    public void qdl(String str) {
        this.qdl = str;
    }

    public void ud(List<C0211qdl> list) {
        this.lnr = list;
    }

    public void qdl(List<C0211qdl> list) {
        this.f12438ud = list;
    }

    public List<C0211qdl> ud() {
        return this.f12438ud;
    }

    public static qdl ud(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            qdl qdlVar = new qdl();
            qdlVar.qdl(jSONObject.optString("version"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
                    C0211qdl c0211qdlQdl = C0211qdl.qdl(jSONArrayOptJSONArray.optJSONObject(i10));
                    if (c0211qdlQdl != null) {
                        if (c0211qdlQdl.lnr != 1) {
                            if (c0211qdlQdl.lnr == 2 && arrayList2.size() < 10) {
                                arrayList2.add(c0211qdlQdl);
                            }
                        } else {
                            arrayList.add(c0211qdlQdl);
                        }
                    }
                }
            }
            qdlVar.qdl(arrayList);
            qdlVar.ud(arrayList2);
            return qdlVar;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String qdl() {
        return this.qdl;
    }
}

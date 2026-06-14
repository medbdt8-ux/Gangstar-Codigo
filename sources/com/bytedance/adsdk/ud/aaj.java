package com.bytedance.adsdk.ud;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class aaj {
    private final Map<String, String> qdl;

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private boolean f11636ud;

    public String qdl(String str) {
        return str;
    }

    public final String ud(String str, String str2) {
        if (this.f11636ud && this.qdl.containsKey(str2)) {
            return this.qdl.get(str2);
        }
        String strQdl = qdl(str, str2);
        if (this.f11636ud) {
            this.qdl.put(str2, strQdl);
        }
        return strQdl;
    }

    public String qdl(String str, String str2) {
        return qdl(str2);
    }
}

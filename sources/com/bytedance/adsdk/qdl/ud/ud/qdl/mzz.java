package com.bytedance.adsdk.qdl.ud.ud.qdl;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class mzz extends yt {
    public mzz() {
        super(com.bytedance.adsdk.qdl.ud.mml.lnr.GT_EQ);
    }

    @Override // com.bytedance.adsdk.qdl.ud.ud.qdl
    public Object qdl(Map<String, JSONObject> map) {
        Object objQdl;
        if (this.qdl.qdl(map) == null || (objQdl = this.f11635ud.qdl(map)) == null) {
            return null;
        }
        return Boolean.valueOf(!((Boolean) com.bytedance.adsdk.qdl.ud.mzz.qdl.mml.qdl(r0, (Number) objQdl)).booleanValue());
    }
}

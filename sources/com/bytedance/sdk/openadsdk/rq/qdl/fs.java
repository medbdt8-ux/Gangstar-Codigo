package com.bytedance.sdk.openadsdk.rq.qdl;

import com.bytedance.sdk.openadsdk.core.hkc;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class fs extends com.bytedance.sdk.component.qdl.jl<JSONObject, JSONObject> {
    private static final HashSet<String> qdl = new HashSet<>(Arrays.asList("popupShow", "popupDismiss", "changeCountdownStatus", "getCurrentCountdownStatus", "popupRenderDidFinish"));

    /* JADX INFO: renamed from: ud, reason: collision with root package name */
    private final hkc f13413ud;

    public fs(hkc hkcVar) {
        this.f13413ud = hkcVar;
    }

    public static void qdl(com.bytedance.sdk.component.qdl.bjy bjyVar, hkc hkcVar) {
        bjyVar.qdl(qdl, new fs(hkcVar));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.bytedance.sdk.component.qdl.mml
    public JSONObject qdl(String str, JSONObject jSONObject, com.bytedance.sdk.component.qdl.mzz mzzVar) throws Exception {
        str.hashCode();
        switch (str) {
            case "popupDismiss":
                this.f13413ud.jtx();
                return null;
            case "popupShow":
                this.f13413ud.bjy();
                return null;
            case "getCurrentCountdownStatus":
                return this.f13413ud.yt();
            case "popupRenderDidFinish":
                this.f13413ud.jl();
                return null;
            case "changeCountdownStatus":
                this.f13413ud.rq(jSONObject);
                return null;
            default:
                return null;
        }
    }
}

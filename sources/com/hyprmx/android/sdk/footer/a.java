package com.hyprmx.android.sdk.footer;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static b a(JSONObject jSONObject) throws JSONException {
        f fVar;
        f fVar2;
        f fVar3;
        if (jSONObject == null) {
            return b.f31780g;
        }
        f fVar4 = null;
        if (jSONObject.has("images")) {
            JSONArray jSONArray = jSONObject.getJSONArray("images");
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(0);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("image") : null;
            if (jSONObjectOptJSONObject2 != null) {
                String string = jSONObjectOptJSONObject2.getString("portrait_url");
                Intrinsics.checkNotNullExpressionValue(string, "imageJSON.getString(FIELD_PORTRAITURL)");
                int iOptInt = jSONObjectOptJSONObject2.optInt("height", 15);
                int iOptInt2 = jSONObjectOptJSONObject2.optInt("width", 15);
                String strOptString = jSONObjectOptJSONObject2.optString("link");
                Intrinsics.checkNotNullExpressionValue(strOptString, "imageJSON.optString(FIELD_LINKURL)");
                fVar3 = new f(string, iOptInt, iOptInt2, strOptString);
            } else {
                fVar3 = null;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONArray.optJSONObject(1);
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optJSONObject("image") : null;
            if (jSONObjectOptJSONObject4 != null) {
                String string2 = jSONObjectOptJSONObject4.getString("portrait_url");
                Intrinsics.checkNotNullExpressionValue(string2, "imageJSON.getString(FIELD_PORTRAITURL)");
                int iOptInt3 = jSONObjectOptJSONObject4.optInt("height", 15);
                int iOptInt4 = jSONObjectOptJSONObject4.optInt("width", 15);
                String strOptString2 = jSONObjectOptJSONObject4.optString("link");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "imageJSON.optString(FIELD_LINKURL)");
                fVar4 = new f(string2, iOptInt3, iOptInt4, strOptString2);
            }
            fVar2 = fVar4;
            fVar = fVar3;
        } else {
            fVar = null;
            fVar2 = null;
        }
        return new b(jSONObject.optString("text"), jSONObject.optString("background_color"), jSONObject.optInt("min_height", 51), fVar, fVar2, false, 32);
    }
}

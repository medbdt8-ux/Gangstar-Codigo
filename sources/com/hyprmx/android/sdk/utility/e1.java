package com.hyprmx.android.sdk.utility;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public abstract class e1 {
    public static final r0 a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("decision");
            String strA = m0.a(jSONObject, "url");
            if (string != null) {
                int iHashCode = string.hashCode();
                if (iHashCode != -143967231) {
                    if (iHashCode != -73272186) {
                        if (iHashCode == 100390493) {
                            string.equals("NAVIGATION_ALLOWED");
                        } else if (iHashCode == 990295713 && string.equals("NAVIGATION_BLOCKED")) {
                            return o0.f32270b;
                        }
                    } else if (string.equals("NAVIGATION_REDIRECTED") && strA != null) {
                        return new q0(strA);
                    }
                } else if (string.equals("OPEN_OUTSIDE_APPLICATION")) {
                    return p0.f32273b;
                }
            }
            return n0.f32268b;
        } catch (JSONException unused) {
            return n0.f32268b;
        }
    }
}

package com.bykv.vk.openvk.qdl.qdl.ud;

import com.ironsource.C3695s;
import o0.b;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class qdl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f11584a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f11585b = 10;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f11586c = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f11587d = 10;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f11588e = 10;

    public static int lnr() {
        return f11586c;
    }

    public static int mml() {
        return f11587d;
    }

    public static int mzz() {
        return f11588e;
    }

    public static void qdl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            f11585b = jSONObject.optInt("splash", 10);
            f11586c = jSONObject.optInt(C3695s.f38891j, 10);
            f11587d = jSONObject.optInt("brand", 10);
            int iOptInt = jSONObject.optInt("other", 10);
            f11588e = iOptInt;
            if (f11585b < 0) {
                f11585b = 10;
            }
            if (f11586c < 0) {
                f11586c = 10;
            }
            if (f11587d < 0) {
                f11587d = 10;
            }
            if (iOptInt < 0) {
                f11588e = 10;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public static int ud() {
        return f11585b;
    }

    public static void qdl(b bVar) {
        f11584a = bVar;
    }

    public static void qdl() {
        b bVar = f11584a;
        if (bVar != null) {
            bVar.mml();
        }
    }
}

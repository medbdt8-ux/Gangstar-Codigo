package com.bytedance.adsdk.qdl.ud.mml;

import com.ironsource.C3411b4;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public enum mml implements mzz {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET(C3411b4.j.f36700d),
    RIGHT_BRACKET(C3411b4.j.f36702e),
    COMMA(",");

    private static final Map<String, mml> mo;

    /* JADX INFO: renamed from: wd, reason: collision with root package name */
    private final String f11625wd;

    static {
        HashMap map = new HashMap(128);
        mo = map;
        for (mml mmlVar : map.values()) {
            mo.put(mmlVar.qdl(), mmlVar);
        }
    }

    mml(String str) {
        this.f11625wd = str;
    }

    public static boolean qdl(mzz mzzVar) {
        return mzzVar instanceof mml;
    }

    public String qdl() {
        return this.f11625wd;
    }
}

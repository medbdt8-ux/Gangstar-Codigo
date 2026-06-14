package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.i.Cif;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public final class ic {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Cif f2439;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f2440;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Context f2441;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private ik f2442;

    public ic(Context context, String str, String str2) {
        this.f2441 = context.getApplicationContext();
        this.f2440 = str2;
        this.f2442 = new ik(this.f2441, str);
        this.f2439 = new Cif(ib.f2438, this.f2441.getPackageName(), ij.m7088(this.f2441), this.f2440);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7045(String str, String str2) {
        try {
            this.f2442.m7094(str, this.f2439.m7064(str2));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final int m7046(String str) {
        try {
            return this.f2442.m7092(str);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final HashMap<String, String> m7047(String str, int i10) {
        try {
            HashMap<String, String> mapM7096 = this.f2442.m7096(str, i10);
            HashMap<String, String> map = new HashMap<>();
            for (String str2 : mapM7096.keySet()) {
                String str3 = mapM7096.get(str2);
                if (str3 != null && !TextUtils.isEmpty(str3)) {
                    try {
                        map.put(str2, this.f2439.m7065(str3));
                    } catch (Cif.a unused) {
                    }
                }
            }
            return map;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m7048(String str) {
        try {
            this.f2442.m7095(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final String m7049(String str) {
        try {
            String strM7093 = this.f2442.m7093(str);
            if (strM7093 == null || TextUtils.isEmpty(strM7093)) {
                return strM7093;
            }
            try {
                return this.f2439.m7065(strM7093);
            } catch (Cif.a unused) {
                return "";
            }
        } catch (Throwable unused2) {
            return null;
        }
    }
}

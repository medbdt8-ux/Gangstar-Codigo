package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class fv extends fo {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f2105 = 0;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f2106 = 2312527645278815043L;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2107 = 1;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private List<eb> f2108;

    public fv(List<eb> list) {
        this.f2108 = list;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6792(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (f.f2026) {
            try {
                f.f2028 = i10;
                char[] cArr2 = new char[cArr.length];
                f.f2027 = 0;
                while (true) {
                    int i11 = f.f2027;
                    if (i11 < cArr.length) {
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2106);
                        f.f2027++;
                    } else {
                        str2 = new String(cArr2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public final String toString() {
        int i10 = f2107 + 91;
        f2105 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
        if (this.f2108 == null) {
            return m6792("䌵ꩩ醧\uf882\ue654", TextUtils.indexOf("", "", 0) + 59723).intern();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6792("䌵⡣閳ʠ", 27457 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern());
        sb2.append(TextUtils.join(m6792("䍯꿎", 60589 - View.resolveSize(0, 0)).intern(), this.f2108));
        sb2.append(m6792("䍸", 52937 - View.getDefaultSize(0, 0)).intern());
        String string = sb2.toString();
        int i11 = f2107 + 35;
        f2105 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 31 / 0;
        }
        return string;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fo
    /* JADX INFO: renamed from: ﻐ */
    public final dq mo6772(ds dsVar, cq cqVar) {
        Iterator<eb> it = this.f2108.iterator();
        while (true) {
            en enVarM6703 = null;
            if (!it.hasNext()) {
                return new dq(null);
            }
            int i10 = f2107 + 89;
            f2105 = i10 % 128;
            if (i10 % 2 != 0) {
                boolean z10 = it.next() instanceof en;
                throw null;
            }
            eb next = it.next();
            if (!(!(next instanceof en))) {
                f2107 = (f2105 + 27) % 128;
                enVarM6703 = (en) next;
            } else if (next instanceof dw) {
                enVarM6703 = ((dw) next).m6703();
            }
            if (enVarM6703 != null) {
                dsVar.m6687(Arrays.asList(enVarM6703.m6756()));
            }
            next.mo6701(dsVar, cqVar);
        }
    }
}

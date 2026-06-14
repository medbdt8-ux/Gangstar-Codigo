package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class fk extends fo {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2051 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2052 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char f2053 = 31187;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char f2054 = 17157;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char f2055 = 10383;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f2056 = 47770;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private fo[] f2057;

    public fk(List<fo> list) {
        fo[] foVarArr = new fo[list.size()];
        this.f2057 = foVarArr;
        list.toArray(foVarArr);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6773(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f2054)) ^ ((c11 >>> 5) + f2053)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f2056) ^ ((c12 + i12) ^ ((c12 << 4) + f2055))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    public final boolean equals(Object obj) {
        int i10 = f2051;
        int i11 = i10 + 111;
        f2052 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            f2052 = (i10 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
            if (fk.class == obj.getClass()) {
                fo[] foVarArr = this.f2057;
                fo[] foVarArr2 = ((fk) obj).f2057;
                if (foVarArr != null) {
                    return foVarArr.equals(foVarArr2);
                }
                if (foVarArr2 == null) {
                    f2052 = (f2051 + 79) % 128;
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10 = f2051;
        int i11 = i10 + 93;
        f2052 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        fo[] foVarArr = this.f2057;
        if (foVarArr != null) {
            return foVarArr.hashCode();
        }
        int i12 = i10 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE;
        f2052 = i12 % 128;
        if (i12 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6773("ⴶ䌎", (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1).intern());
        fo[] foVarArr = this.f2057;
        f2051 = (f2052 + 17) % 128;
        for (fo foVar : foVarArr) {
            f2052 = (f2051 + 55) % 128;
            sb2.append(m6773("覨̧覨̧", Process.getGidForName("") + 5).intern());
            sb2.append(foVar.toString());
            sb2.append(m6773("巅槨", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1).intern());
        }
        sb2.append(m6773("蟙\ue4b6", 1 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
        String string = sb2.toString();
        f2052 = (f2051 + 65) % 128;
        return string;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.fo
    /* JADX INFO: renamed from: ﻐ */
    public final dq mo6772(ds dsVar, cq cqVar) {
        dq dqVar = new dq(null);
        ds dsVar2 = new ds(dsVar);
        fo[] foVarArr = this.f2057;
        int length = foVarArr.length;
        f2052 = (f2051 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        int i10 = 0;
        while (i10 < length) {
            dqVar = foVarArr[i10].mo6772(dsVar2, cqVar);
            if (!dqVar.m6633()) {
                f2052 = (f2051 + 83) % 128;
                if (!dqVar.m6630() && !dqVar.m6627()) {
                    i10++;
                    f2052 = (f2051 + 51) % 128;
                }
            }
            f2051 = (f2052 + 93) % 128;
            break;
        }
        return dqVar;
    }
}

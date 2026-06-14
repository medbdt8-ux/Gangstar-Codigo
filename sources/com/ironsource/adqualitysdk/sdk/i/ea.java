package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class ea extends eb {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1916 = 118;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f1917 = 0;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1918 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private eb[] f1919;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f1920;

    public ea(String str, List<eb> list, dm dmVar) {
        super(dmVar);
        this.f1920 = dy.m6705(str);
        eb[] ebVarArr = new eb[list.size()];
        this.f1919 = ebVarArr;
        list.toArray(ebVarArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            f1917 = (f1918 + 17) % 128;
            return true;
        }
        if (obj != null) {
            int i10 = f1917 + 71;
            f1918 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
            if (getClass() == obj.getClass()) {
                ea eaVar = (ea) obj;
                if (this.f1920.equals(eaVar.f1920)) {
                    return Arrays.equals(this.f1919, eaVar.f1919);
                }
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode;
        int i10 = (f1918 + 75) % 128;
        f1917 = i10;
        String str = this.f1920;
        int i11 = 0;
        if (str != null) {
            int i12 = i10 + 93;
            f1918 = i12 % 128;
            if (i12 % 2 == 0) {
                iHashCode = str.hashCode();
                int i13 = 51 / 0;
            } else {
                iHashCode = str.hashCode();
            }
            i11 = iHashCode;
        }
        return (i11 * 31) + Arrays.hashCode(this.f1919);
    }

    public String toString() {
        f1917 = (f1918 + 13) % 128;
        String strMo6726 = mo6726(this.f1919);
        f1917 = (f1918 + 11) % 128;
        return strMo6726;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    final String m6725() {
        int i10 = f1918;
        String str = this.f1920;
        int i11 = i10 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1917 = i11 % 128;
        if (i11 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    final List<Object> m6727(ds dsVar, cq cqVar) {
        ArrayList arrayList = new ArrayList();
        for (eb ebVar : this.f1919) {
            f1918 = (f1917 + 69) % 128;
            arrayList.add(ebVar.m6731(dsVar, cqVar).m6629());
        }
        f1917 = (f1918 + 33) % 128;
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final eb[] m6728() {
        int i10 = f1917;
        int i11 = i10 + 13;
        f1918 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        eb[] ebVarArr = this.f1919;
        int i12 = i10 + 15;
        f1918 = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 54 / 0;
        }
        return ebVarArr;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    String mo6726(Object[] objArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1920);
        sb2.append(m6724("\u0000", -TextUtils.lastIndexOf("", '0'), true, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 1, (ViewConfiguration.getJumpTapTimeout() >> 16) + 158).intern());
        sb2.append(eb.m6730(objArr));
        sb2.append(m6724("\u0000", 1 - (Process.myTid() >> 22), true, 1 - KeyEvent.normalizeMetaState(0), TextUtils.getOffsetAfter("", 0) + 159).intern());
        String string = sb2.toString();
        int i10 = f1918 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE;
        f1917 = i10 % 128;
        if (i10 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public dq mo6701(ds dsVar, cq cqVar) {
        f1917 = (f1918 + 53) % 128;
        List<Object> listM6727 = m6727(dsVar, cqVar);
        if (m6725().equals(m6724("\u0004\u0001￼", Gravity.getAbsoluteGravity(0, 0) + 3, true, 2 - (ViewConfiguration.getJumpTapTimeout() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE).intern())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6724("\u000b\n\u0004\uffe7", ImageFormat.getBitsPerPixel(0) + 5, false, 5 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 190 - TextUtils.indexOf("", "", 0)).intern());
            sb2.append(cqVar.m6274());
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(listM6727.get(0));
            k.m7411(string, sb3.toString());
            return new dq(null);
        }
        try {
            return new dq(((du) dsVar.m6686(m6725())).m6699(dsVar, cqVar, listM6727));
        } catch (Exception unused) {
            if (cqVar.m6279().m6899(m6725()) != null) {
                return cqVar.m6279().m6899(m6725()).m6699(dsVar, cqVar, listM6727).m6628(false);
            }
            dc dcVarM6270 = cqVar.m6270();
            String strM6725 = m6725();
            cqVar.m6271();
            dq dqVar = new dq(dcVarM6270.mo6177(cqVar, strM6725, listM6727, dsVar));
            int i10 = f1918 + 105;
            f1917 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 27 / 0;
            }
            return dqVar;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static String m6724(String str, int i10, boolean z10, int i11, int i12) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (b.f640) {
            try {
                char[] cArr2 = new char[i10];
                b.f641 = 0;
                while (true) {
                    int i13 = b.f641;
                    if (i13 >= i10) {
                        break;
                    }
                    b.f643 = cArr[i13];
                    cArr2[b.f641] = (char) (b.f643 + i12);
                    int i14 = b.f641;
                    cArr2[i14] = (char) (cArr2[i14] - f1916);
                    b.f641 = i14 + 1;
                }
                if (i11 > 0) {
                    b.f642 = i11;
                    char[] cArr3 = new char[i10];
                    System.arraycopy(cArr2, 0, cArr3, 0, i10);
                    int i15 = b.f642;
                    System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                    int i16 = b.f642;
                    System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                }
                if (z10) {
                    char[] cArr4 = new char[i10];
                    b.f641 = 0;
                    while (true) {
                        int i17 = b.f641;
                        if (i17 >= i10) {
                            break;
                        }
                        cArr4[i17] = cArr2[(i10 - i17) - 1];
                        b.f641 = i17 + 1;
                    }
                    cArr2 = cArr4;
                }
                str2 = new String(cArr2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}

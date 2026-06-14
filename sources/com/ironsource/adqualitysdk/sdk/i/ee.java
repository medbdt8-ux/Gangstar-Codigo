package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class ee extends ea {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f1941 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static boolean f1942 = true;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1943 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1944 = 157;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f1945 = {272, 274, 269, 258, 271, 226, 268, 189, 277, 256, 273, 262, 267, 260, 266, 261, 257, 203, 197, 198, 217, 219};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static boolean f1946 = true;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private eb[] f1947;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private eb f1948;

    public ee(eb ebVar, String str, List<eb> list, List<eb> list2, dm dmVar) {
        super(str, list2, dmVar);
        this.f1948 = ebVar;
        if (list != null) {
            eb[] ebVarArr = new eb[list.size()];
            this.f1947 = ebVarArr;
            list.toArray(ebVarArr);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static List<Class> m6738(eb[] ebVarArr, ds dsVar, cq cqVar) {
        ArrayList arrayList = new ArrayList();
        int length = ebVarArr.length;
        int i10 = 0;
        while (i10 < length) {
            f1941 = (f1943 + 41) % 128;
            arrayList.add((Class) ebVarArr[i10].m6731(dsVar, cqVar).m6629());
            i10++;
            f1941 = (f1943 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        }
        return arrayList;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ea
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            int i10 = f1941 + 41;
            f1943 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
            if (ee.class != obj.getClass() || !super.equals(obj)) {
                return false;
            }
            ee eeVar = (ee) obj;
            eb ebVar = this.f1948;
            if (ebVar == null ? eeVar.f1948 != null : !ebVar.equals(eeVar.f1948)) {
                return false;
            }
            eb[] ebVarArr = this.f1947;
            if (ebVarArr == null) {
                return eeVar.f1947 == null;
            }
            int i11 = f1941 + 75;
            f1943 = i11 % 128;
            int i12 = i11 % 2;
            eb[] ebVarArr2 = eeVar.f1947;
            if (i12 != 0) {
                return ebVarArr.equals(ebVarArr2);
            }
            int i13 = 27 / 0;
            return ebVarArr.equals(ebVarArr2);
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ea
    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = super.hashCode() * 31;
        eb ebVar = this.f1948;
        int iHashCode3 = 0;
        if (ebVar != null) {
            int i10 = f1943 + 43;
            f1941 = i10 % 128;
            if (i10 % 2 != 0) {
                ebVar.hashCode();
                throw null;
            }
            iHashCode = ebVar.hashCode();
        } else {
            iHashCode = 0;
        }
        int i11 = (iHashCode2 + iHashCode) * 31;
        eb[] ebVarArr = this.f1947;
        if (ebVarArr != null) {
            f1941 = (f1943 + 47) % 128;
            iHashCode3 = ebVarArr.hashCode();
        }
        return i11 + iHashCode3;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ea
    public final String toString() {
        f1943 = (f1941 + 25) % 128;
        String strMo6726 = mo6726(m6728());
        int i10 = f1943 + 93;
        f1941 = i10 % 128;
        if (i10 % 2 == 0) {
            return strMo6726;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ea
    /* JADX INFO: renamed from: ﻐ */
    final String mo6726(Object[] objArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f1948);
        sb2.append(m6736(null, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 126, null, "\u0092").intern());
        sb2.append(m6725());
        sb2.append(m6737());
        sb2.append(m6736(null, 126 - Process.getGidForName(""), null, "\u0093").intern());
        sb2.append(eb.m6730(objArr));
        sb2.append(m6736(null, 126 - TextUtils.indexOf((CharSequence) "", '0'), null, "\u0094").intern());
        String string = sb2.toString();
        f1941 = (f1943 + 69) % 128;
        return string;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.ea, com.ironsource.adqualitysdk.sdk.i.eb
    /* JADX INFO: renamed from: ﾒ */
    public final dq mo6701(ds dsVar, cq cqVar) {
        Method methodM7464;
        List<Object> listM6727 = m6727(dsVar, cqVar);
        eb ebVar = this.f1948;
        if ((ebVar instanceof en) && ((en) ebVar).m6756().equals(m6736(null, View.MeasureSpec.getMode(0) + 127, null, "\u0085\u0084\u0083\u0082\u0081").intern())) {
            return cqVar.m6279().m6901().m6899(m6725()).m6699(dsVar, cqVar, listM6727).m6628(false);
        }
        Object objM6629 = this.f1948.m6731(dsVar, cqVar).m6629();
        if (objM6629 instanceof ck) {
            return new dq(((ck) objM6629).mo5407(m6725(), listM6727, cqVar.m6271()));
        }
        if (objM6629 instanceof cl) {
            String strM6725 = m6725();
            cqVar.m6271();
            return new dq(((cl) objM6629).mo6177(cqVar, strM6725, listM6727, dsVar));
        }
        if (objM6629 instanceof cq) {
            synchronized (objM6629) {
                try {
                    cq cqVar2 = (cq) objM6629;
                    du duVarM6281 = cqVar2.m6281(m6725());
                    if (duVarM6281 != null) {
                        return duVarM6281.m6699(cqVar2.m6272(), cqVar2, listM6727).m6628(false);
                    }
                    String strM6274 = cqVar.m6274();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(m6736(null, 127 - (Process.myPid() >> 22), null, "\u0088\u0091\u0087\u0090\u008b\u0084\u008f\u0088\u008e\u008d\u008c\u008b\u0082\u008a\u0084\u0089\u0084\u0088\u0085\u0087\u0085\u0085\u0086").intern());
                    sb2.append(m6725());
                    co.m6212(strM6274, sb2.toString(), new NoSuchMethodException());
                } finally {
                }
            }
        }
        try {
            eb[] ebVarArr = this.f1947;
            if (ebVarArr != null) {
                methodM7464 = kd.m7451(objM6629, m6725(), m6738(ebVarArr, dsVar, cqVar));
            } else {
                methodM7464 = kd.m7464(objM6629, m6725(), listM6727);
            }
            if (methodM7464 != null) {
                return new dq(methodM7464.invoke(objM6629, listM6727.toArray()));
            }
            listM6727.add(0, objM6629);
            dc dcVarM6270 = cqVar.m6270();
            String strM67252 = m6725();
            cqVar.m6271();
            return new dq(dcVarM6270.mo6177(cqVar, strM67252, listM6727, dsVar));
        } catch (IllegalAccessException e10) {
            String strM62742 = cqVar.m6274();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(m6736(null, TextUtils.lastIndexOf("", '0', 0) + 128, null, "\u0088\u0091\u0087\u0090\u008b\u0084\u008f\u0088\u008e\u008d\u008c\u008b\u0082\u008a\u0084\u0089\u0084\u0088\u0085\u0087\u0085\u0085\u0086").intern());
            sb3.append(this);
            co.m6212(strM62742, sb3.toString(), e10);
            return null;
        } catch (IllegalArgumentException e11) {
            String strM62743 = cqVar.m6274();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(m6736(null, ExpandableListView.getPackedPositionType(0L) + 127, null, "\u0088\u0091\u0087\u0090\u008b\u0084\u008f\u0088\u008e\u008d\u008c\u008b\u0082\u008a\u0084\u0089\u0084\u0088\u0085\u0087\u0085\u0085\u0086").intern());
            sb4.append(this);
            co.m6212(strM62743, sb4.toString(), e11);
            return null;
        } catch (Exception e12) {
            throw new RuntimeException(e12);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6736(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (m.f2969) {
            try {
                char[] cArr2 = f1945;
                int i11 = f1944;
                if (f1942) {
                    int length = bArr.length;
                    m.f2968 = length;
                    char[] cArr3 = new char[length];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i12 = m.f2970;
                        int i13 = m.f2968 - 1;
                        int i14 = m.f2970;
                        cArr3[i12] = (char) (cArr2[bArr[i13 - i14] + i10] - i11);
                        m.f2970 = i14 + 1;
                    }
                    return new String(cArr3);
                }
                if (f1946) {
                    int length2 = cArr.length;
                    m.f2968 = length2;
                    char[] cArr4 = new char[length2];
                    m.f2970 = 0;
                    while (m.f2970 < m.f2968) {
                        int i15 = m.f2970;
                        int i16 = m.f2968 - 1;
                        int i17 = m.f2970;
                        cArr4[i15] = (char) (cArr2[cArr[i16 - i17] - i10] - i11);
                        m.f2970 = i17 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                m.f2968 = length3;
                char[] cArr5 = new char[length3];
                m.f2970 = 0;
                while (m.f2970 < m.f2968) {
                    int i18 = m.f2970;
                    int i19 = m.f2968 - 1;
                    int i20 = m.f2970;
                    cArr5[i18] = (char) (cArr2[iArr[i19 - i20] - i10] - i11);
                    m.f2970 = i20 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String m6737() {
        if (this.f1947 == null) {
            int i10 = f1943 + 43;
            f1941 = i10 % 128;
            if (i10 % 2 == 0) {
                return "";
            }
            throw null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6736(null, 126 - TextUtils.lastIndexOf("", '0'), null, "\u0095").intern());
        sb2.append(eb.m6730(this.f1947));
        sb2.append(m6736(null, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, null, "\u0096").intern());
        String string = sb2.toString();
        f1941 = (f1943 + 51) % 128;
        return string;
    }
}

package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class dd extends cy {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f1679 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1680 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1681 = 20;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f1682 = -1954091468;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f1683 = 1014544390;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static short[] f1684;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static byte[] f1685 = {66, 83, 74, 60, 73, 66, 76, -101, 5, 62, 80, 61, 88, 65, -106, 2, 66, 78, 62, 92, 69, 60, 88, -116, -9, 76, 70, 73, 118, 0};

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final Object m6457(cq cqVar, List<Object> list, ds dsVar) {
        int i10 = f1680 + 75;
        f1679 = i10 % 128;
        if (i10 % 2 == 0) {
            t.m7587(m6462(cqVar, list, dsVar), m6456(list));
            return null;
        }
        t.m7587(m6462(cqVar, list, dsVar), m6456(list));
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final Object m6458(cq cqVar, List<Object> list, ds dsVar) {
        f1679 = (f1680 + 37) % 128;
        t.m7586(m6462(cqVar, list, dsVar));
        f1679 = (f1680 + 63) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Object m6459(cq cqVar, List<Object> list, ds dsVar) {
        int i10 = f1680 + 103;
        f1679 = i10 % 128;
        if (i10 % 2 == 0) {
            t.m7584(m6462(cqVar, list, dsVar));
            return null;
        }
        t.m7584(m6462(cqVar, list, dsVar));
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Object m6460(cq cqVar, List<Object> list, ds dsVar) {
        int i10 = f1680 + 31;
        f1679 = i10 % 128;
        if (i10 % 2 == 0) {
            t.m7578(m6462(cqVar, list, dsVar), m6456(list));
            return null;
        }
        t.m7578(m6462(cqVar, list, dsVar), m6456(list));
        int i11 = 96 / 0;
        return null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Object m6461(cq cqVar, List<Object> list, ds dsVar) {
        f1680 = (f1679 + 91) % 128;
        t.m7582(m6462(cqVar, list, dsVar));
        f1680 = (f1679 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final it m6462(final cq cqVar, List<Object> list, final ds dsVar) {
        final List<Object> listM6433;
        try {
            if (cy.m6434(list, 0, it.class)) {
                int i10 = f1680 + 37;
                f1679 = i10 % 128;
                return (it) (i10 % 2 != 0 ? cy.m6435(list, 1, it.class) : cy.m6435(list, 0, it.class));
            }
            final du duVar = (du) cy.m6435(list, 0, du.class);
            if (list.size() > 2) {
                f1679 = (f1680 + 85) % 128;
                listM6433 = cy.m6433(list, 2);
            } else {
                listM6433 = cy.m6433(list, 1);
            }
            it itVar = new it() { // from class: com.ironsource.adqualitysdk.sdk.i.dd.1
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    listM6433.add(0, this);
                    duVar.m6699(dsVar, cqVar, listM6433);
                    listM6433.remove(0);
                }
            };
            int i11 = f1679 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
            f1680 = i11 % 128;
            if (i11 % 2 != 0) {
                return itVar;
            }
            throw null;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6455((ViewConfiguration.getTouchSlop() >> 8) + 1954091468, (short) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) - 73), (-1014544321) - KeyEvent.keyCodeFromString(""), (byte) View.MeasureSpec.getMode(0), TextUtils.lastIndexOf("", '0') + 11).intern(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Object m6463(cq cqVar, List<Object> list, ds dsVar) {
        f1679 = (f1680 + 37) % 128;
        t.m7577(m6462(cqVar, list, dsVar));
        int i10 = f1679 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1680 = i10 % 128;
        if (i10 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6455(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f1681;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f1685;
                    if (bArr != null) {
                        i14 = (byte) (bArr[f1682 + i10] + i13);
                    } else {
                        i14 = (short) (f1684[f1682 + i10] + i13);
                    }
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f1682 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f1683);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f1685;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f1684;
                            int i17 = o.f2975;
                            o.f2975 = i17 - 1;
                            o.f2976 = (char) (o.f2978 + (((short) (sArr[i17] + s10)) ^ o.f2977));
                        }
                        sb2.append(o.f2976);
                        o.f2978 = o.f2976;
                        o.f2974++;
                    }
                }
                string = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long m6456(List<Object> list) {
        long jIntValue;
        if (list.size() > 1 && cy.m6434(list, 1, Integer.class)) {
            f1680 = (f1679 + 37) % 128;
            jIntValue = ((Integer) cy.m6435(list, 1, Integer.class)).intValue();
        } else if (list.size() > 2) {
            int i10 = f1680 + 97;
            f1679 = i10 % 128;
            int i11 = i10 % 2;
            jIntValue = ((Integer) cy.m6435(list, 2, Integer.class)).intValue();
            f1680 = (f1679 + 19) % 128;
        } else {
            jIntValue = 0;
        }
        int i12 = f1680 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1679 = i12 % 128;
        if (i12 % 2 == 0) {
            return jIntValue;
        }
        throw null;
    }
}

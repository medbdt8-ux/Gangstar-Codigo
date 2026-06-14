package com.ironsource.adqualitysdk.sdk.i;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public final class dq {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1811 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1813 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private boolean f1815;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private Object f1816;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f1817;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private boolean f1818;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f1814 = {'\"'};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static long f1812 = 4852497320861986541L;

    public dq(Object obj) {
        this.f1816 = obj;
    }

    public final String toString() {
        f1813 = (f1811 + 85) % 128;
        if (!(this.f1816 instanceof String)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f1816);
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(m6624(ViewConfiguration.getScrollDefaultDelay() >> 16, (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))).intern());
        sb3.append(this.f1816);
        sb3.append(m6624((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1, (char) (ViewConfiguration.getTapTimeout() >> 16), 1 - View.MeasureSpec.getMode(0)).intern());
        String string = sb3.toString();
        int i10 = f1811 + 1;
        f1813 = i10 % 128;
        if (i10 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final dq m6625() {
        int i10 = f1813;
        int i11 = i10 + 17;
        f1811 = i11 % 128;
        this.f1815 = i11 % 2 == 0;
        f1811 = (i10 + 97) % 128;
        return this;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final dq m6626() {
        int i10 = f1813;
        int i11 = i10 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f1811 = i11 % 128;
        this.f1818 = i11 % 2 == 0;
        int i12 = i10 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE;
        f1811 = i12 % 128;
        if (i12 % 2 == 0) {
            return this;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final boolean m6627() {
        boolean z10;
        int i10 = f1811;
        int i11 = i10 + 53;
        f1813 = i11 % 128;
        if (i11 % 2 == 0) {
            z10 = this.f1815;
            int i12 = 37 / 0;
        } else {
            z10 = this.f1815;
        }
        f1813 = (i10 + 87) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Object m6629() {
        int i10 = f1811;
        Object obj = this.f1816;
        f1813 = (i10 + 7) % 128;
        return obj;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final boolean m6630() {
        int i10 = f1811;
        int i11 = i10 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f1813 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
        boolean z10 = this.f1818;
        f1813 = (i10 + 83) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m6631() {
        Object obj = this.f1816;
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof Integer) {
            f1813 = (f1811 + 73) % 128;
            return ((Integer) obj).intValue() != 0;
        }
        if (obj instanceof Long) {
            f1813 = (f1811 + 37) % 128;
            if (((Long) obj).longValue() == 0) {
                return false;
            }
            f1813 = (f1811 + 23) % 128;
            return true;
        }
        if (!(obj instanceof Double)) {
            return ((obj instanceof String) && TextUtils.isEmpty((String) obj)) ? false : true;
        }
        if (((Double) obj).doubleValue() != 0.0d) {
            return true;
        }
        f1811 = (f1813 + 43) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Number m6632() {
        Object obj = this.f1816;
        if (obj instanceof Integer) {
            int i10 = f1811 + 45;
            f1813 = i10 % 128;
            if (i10 % 2 != 0) {
                return (Integer) obj;
            }
            throw null;
        }
        if (obj instanceof Long) {
            f1811 = (f1813 + 19) % 128;
            return (Long) obj;
        }
        if (!(obj instanceof Double)) {
            f1811 = (f1813 + 29) % 128;
            return null;
        }
        int i11 = f1813 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1811 = i11 % 128;
        if (i11 % 2 == 0) {
            return (Double) obj;
        }
        int i12 = 18 / 0;
        return (Double) obj;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final boolean m6633() {
        int i10 = f1813;
        boolean z10 = this.f1817;
        int i11 = i10 + 93;
        f1811 = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 19 / 0;
        }
        return z10;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6624(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1814[i10 + i12]) ^ (((long) i12) * f1812)) ^ ((long) c10));
                        d.f1647 = i12 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final dq m6628(boolean z10) {
        int i10 = f1811;
        this.f1817 = z10;
        int i11 = i10 + 67;
        f1813 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 59 / 0;
        }
        return this;
    }
}

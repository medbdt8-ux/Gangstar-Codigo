package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ej extends eb {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f1970 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static char[] f1971 = {50752, 56016};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static long f1972 = -4184361248323093198L;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f1973;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private eb f1974;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private eb f1975;

    ej(eb ebVar, eb ebVar2, dm dmVar) {
        super(dmVar);
        this.f1975 = ebVar;
        this.f1974 = ebVar2;
    }

    public boolean equals(Object obj) {
        int i10 = (f1973 + 99) % 128;
        f1970 = i10;
        if (this == obj) {
            int i11 = i10 + 109;
            f1973 = i11 % 128;
            return i11 % 2 == 0;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ej ejVar = (ej) obj;
            eb ebVar = this.f1975;
            if (ebVar == null ? ejVar.f1975 != null : !ebVar.equals(ejVar.f1975)) {
                return false;
            }
            eb ebVar2 = this.f1974;
            if (ebVar2 != null) {
                int i12 = f1973 + 15;
                f1970 = i12 % 128;
                int i13 = i12 % 2;
                eb ebVar3 = ejVar.f1974;
                if (i13 != 0) {
                    return ebVar2.equals(ebVar3);
                }
                ebVar2.equals(ebVar3);
                throw null;
            }
            if (ejVar.f1974 == null) {
                int i14 = f1973 + 5;
                f1970 = i14 % 128;
                return i14 % 2 != 0;
            }
            f1970 = (f1973 + 111) % 128;
        }
        return false;
    }

    public int hashCode() {
        f1970 = (f1973 + 69) % 128;
        eb ebVar = this.f1975;
        int iHashCode = 0;
        int iHashCode2 = (ebVar != null ? ebVar.hashCode() : 0) * 31;
        eb ebVar2 = this.f1974;
        if (ebVar2 != null) {
            int i10 = f1970 + 39;
            f1973 = i10 % 128;
            if (i10 % 2 != 0) {
                ebVar2.hashCode();
                throw null;
            }
            iHashCode = ebVar2.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6749().toString());
        sb2.append(m6747(TextUtils.indexOf("", "", 0, 0), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 50714), -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))).intern());
        sb2.append(m6748().toString());
        sb2.append(m6747(KeyEvent.keyCodeFromString("") + 1, (char) (Color.rgb(0, 0, 0) + 16833165), (-16777215) - Color.rgb(0, 0, 0)).intern());
        String string = sb2.toString();
        f1973 = (f1970 + 41) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    final eb m6748() {
        int i10 = f1973;
        eb ebVar = this.f1974;
        int i11 = i10 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE;
        f1970 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 59 / 0;
        }
        return ebVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final eb m6749() {
        int i10 = f1970;
        eb ebVar = this.f1975;
        int i11 = i10 + 23;
        f1973 = i11 % 128;
        if (i11 % 2 == 0) {
            return ebVar;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m6747(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1971[i10 + i12]) ^ (((long) i12) * f1972)) ^ ((long) c10));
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
}

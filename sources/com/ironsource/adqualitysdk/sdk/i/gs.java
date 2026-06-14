package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.ogury.ad.OguryReward;
import io.presage.Presage;

/* JADX INFO: loaded from: classes7.dex */
public final class gs extends gl {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2222 = 1;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2223 = 0;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static short[] f2224 = null;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static byte[] f2225 = {-31, -100, -92, -116, -84, -111, -64, -64, 103, -100, -92, -116, -84, -111, -96, -32, 93, -92, -44, 104, 94, 111, 89};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2226 = 1596109638;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int f2227 = 49;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static int f2228 = -199135833;

    public static class d extends gl {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static int f2229 = 0;

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static int f2230 = 1;

        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        private static long f2231 = 4747519430493474974L;

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻐ */
        public final bg mo6787() {
            bx bxVar = new bx(mo6789());
            int i10 = f2230 + 29;
            f2229 = i10 % 128;
            if (i10 % 2 == 0) {
                return bxVar;
            }
            throw null;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﻛ */
        public final String mo6788() {
            int i10 = f2230 + 75;
            f2229 = i10 % 128;
            int i11 = i10 % 2;
            String strIntern = m6819("\uee7c\uee1f\ue172ꎖ졃\uf183苇걫醴ꋲ\ue106趗櫵搣⒊伙⤺⧊樄\u0080\ue7ee\ueb84ꦉ쉨ꉓ괔\uef21蟡", Color.green(0)).intern();
            f2229 = (f2230 + 89) % 128;
            return strIntern;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ｋ */
        public final String mo6789() {
            f2230 = (f2229 + 17) % 128;
            String strIntern = m6819("ȒɽⅪ⣼㥩㆓\u09b5䀓ࣁ", ExpandableListView.getPackedPositionType(0L)).intern();
            f2230 = (f2229 + 89) % 128;
            return strIntern;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.gl
        /* JADX INFO: renamed from: ﾒ */
        public final Class mo6790() {
            int i10 = (f2230 + 3) % 128;
            f2229 = i10;
            f2230 = (i10 + 21) % 128;
            return OguryReward.class;
        }

        /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
        private static String m6819(String str, int i10) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (h.f2260) {
                try {
                    char[] cArrM6828 = h.m6828(f2231, cArr, i10);
                    h.f2262 = 4;
                    while (true) {
                        int i11 = h.f2262;
                        if (i11 < cArrM6828.length) {
                            h.f2261 = i11 - 4;
                            cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2231));
                            h.f2262++;
                        } else {
                            str2 = new String(cArrM6828, 4, cArrM6828.length - 4);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str2;
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻐ */
    public final bg mo6787() {
        cb cbVar = new cb(mo6789());
        int i10 = f2222 + 33;
        f2223 = i10 % 128;
        if (i10 % 2 == 0) {
            return cbVar;
        }
        throw null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﻛ */
    public final String mo6788() {
        f2223 = (f2222 + 109) % 128;
        String strIntern = m6818(199135833 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (short) (97 - TextUtils.lastIndexOf("", '0')), (-1596109533) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) Gravity.getAbsoluteGravity(0, 0), (-50) - View.combineMeasuredStates(0, 0)).intern();
        f2223 = (f2222 + 65) % 128;
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ｋ */
    public final String mo6789() {
        f2222 = (f2223 + 43) % 128;
        String strIntern = m6818((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 199135850, (short) ((-98) - Process.getGidForName("")), (-1596109527) - Color.blue(0), (byte) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), (ViewConfiguration.getKeyRepeatTimeout() >> 16) - 50).intern();
        int i10 = f2222 + 23;
        f2223 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 28 / 0;
        }
        return strIntern;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.gl
    /* JADX INFO: renamed from: ﾒ */
    public final Class mo6790() {
        int i10 = f2223 + 75;
        f2222 = i10 % 128;
        if (i10 % 2 != 0) {
            return Presage.class;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6818(int i10, short s10, int i11, byte b10, int i12) {
        String string;
        synchronized (o.f2973) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i13 = f2227;
                int i14 = i12 + i13;
                int i15 = i14 == -1 ? 1 : 0;
                if (i15 != 0) {
                    byte[] bArr = f2225;
                    i14 = bArr != null ? (byte) (bArr[f2228 + i10] + i13) : (short) (f2224[f2228 + i10] + i13);
                }
                if (i14 > 0) {
                    o.f2975 = ((i10 + i14) - 2) + f2228 + i15;
                    o.f2977 = b10;
                    char c10 = (char) (i11 + f2226);
                    o.f2976 = c10;
                    sb2.append(c10);
                    o.f2978 = o.f2976;
                    o.f2974 = 1;
                    while (o.f2974 < i14) {
                        byte[] bArr2 = f2225;
                        if (bArr2 != null) {
                            int i16 = o.f2975;
                            o.f2975 = i16 - 1;
                            o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                        } else {
                            short[] sArr = f2224;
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
}

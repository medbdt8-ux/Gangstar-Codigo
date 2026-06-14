package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;

/* JADX INFO: loaded from: classes7.dex */
public class jd {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2707 = 16;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2708 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f2709 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f2710;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f2711;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String f2712;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f2713;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String f2714;

    public static class a extends e {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private final String f2715;

        public a(String str, String str2, String str3) {
            super(str, str2);
            this.f2715 = str3;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.jd
        /* JADX INFO: renamed from: ﾇ */
        public final String mo7211() {
            return m7209(this.f2715);
        }
    }

    public static class b extends jd {

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static char[] f2716 = {'c', 29833, 59810, 24284, 2360, 32199, 57585, 22414, 56036, 16713, 46168, 15227};

        /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
        private static long f2717 = 6102337755019244774L;

        public b(String str, String str2) {
            super(str, m7213(View.resolveSize(0, 0), (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), Color.rgb(0, 0, 0) + 16777220).intern(), str2, m7213(TextUtils.lastIndexOf("", '0') + 5, (char) (2386 - TextUtils.getTrimmedLength("")), View.MeasureSpec.makeMeasureSpec(0, 0) + 8).intern(), (byte) 0);
        }

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static String m7213(int i10, char c10, int i11) {
            String str;
            synchronized (com.ironsource.adqualitysdk.sdk.i.d.f1646) {
                try {
                    char[] cArr = new char[i11];
                    com.ironsource.adqualitysdk.sdk.i.d.f1647 = 0;
                    while (true) {
                        int i12 = com.ironsource.adqualitysdk.sdk.i.d.f1647;
                        if (i12 < i11) {
                            cArr[i12] = (char) ((((long) f2716[i10 + i12]) ^ (((long) i12) * f2717)) ^ ((long) c10));
                            com.ironsource.adqualitysdk.sdk.i.d.f1647 = i12 + 1;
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

    public static class d extends b {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private final String f2718;

        public d(String str, String str2, String str3) {
            super(str, str2);
            this.f2718 = str3;
        }

        @Override // com.ironsource.adqualitysdk.sdk.i.jd
        /* JADX INFO: renamed from: ﾇ */
        public final String mo7211() {
            return m7209(this.f2718);
        }
    }

    public static class e extends jd {

        /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
        private static int[] f2719 = {683069588, -855387121, 306840573, 1836621482, 348450005, 2034240459, -399076252, 665856472, -1311810499, 1443459320, -754420661, 879977220, -1894217955, 1335375274, -525700597, 1748409512, -1311331082, -1963469035};

        public e(String str, String str2) {
            super(str, m7214(new int[]{-1839032181, 976355099}, View.resolveSize(0, 0) + 4).intern(), str2, m7214(new int[]{1729846901, 822615410, 2062254709, 1521620322}, View.resolveSizeAndState(0, 0, 0) + 8).intern(), (byte) 0);
        }

        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        private static String m7214(int[] iArr, int i10) {
            String str;
            synchronized (com.ironsource.adqualitysdk.sdk.i.e.f1914) {
                try {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) f2719.clone();
                    com.ironsource.adqualitysdk.sdk.i.e.f1913 = 0;
                    while (true) {
                        int i11 = com.ironsource.adqualitysdk.sdk.i.e.f1913;
                        if (i11 < iArr.length) {
                            int i12 = iArr[i11];
                            char c10 = (char) (i12 >> 16);
                            cArr[0] = c10;
                            char c11 = (char) i12;
                            cArr[1] = c11;
                            char c12 = (char) (iArr[i11 + 1] >> 16);
                            cArr[2] = c12;
                            char c13 = (char) iArr[i11 + 1];
                            cArr[3] = c13;
                            com.ironsource.adqualitysdk.sdk.i.e.f1915 = (c10 << 16) + c11;
                            com.ironsource.adqualitysdk.sdk.i.e.f1912 = (c12 << 16) + c13;
                            com.ironsource.adqualitysdk.sdk.i.e.m6722(iArr2);
                            for (int i13 = 0; i13 < 16; i13++) {
                                int i14 = com.ironsource.adqualitysdk.sdk.i.e.f1915 ^ iArr2[i13];
                                com.ironsource.adqualitysdk.sdk.i.e.f1915 = i14;
                                com.ironsource.adqualitysdk.sdk.i.e.f1912 = com.ironsource.adqualitysdk.sdk.i.e.m6723(i14) ^ com.ironsource.adqualitysdk.sdk.i.e.f1912;
                                int i15 = com.ironsource.adqualitysdk.sdk.i.e.f1915;
                                com.ironsource.adqualitysdk.sdk.i.e.f1915 = com.ironsource.adqualitysdk.sdk.i.e.f1912;
                                com.ironsource.adqualitysdk.sdk.i.e.f1912 = i15;
                            }
                            int i16 = com.ironsource.adqualitysdk.sdk.i.e.f1915;
                            com.ironsource.adqualitysdk.sdk.i.e.f1915 = com.ironsource.adqualitysdk.sdk.i.e.f1912;
                            com.ironsource.adqualitysdk.sdk.i.e.f1912 = i16;
                            com.ironsource.adqualitysdk.sdk.i.e.f1912 = i16 ^ iArr2[16];
                            com.ironsource.adqualitysdk.sdk.i.e.f1915 ^= iArr2[17];
                            int i17 = com.ironsource.adqualitysdk.sdk.i.e.f1913;
                            int i18 = com.ironsource.adqualitysdk.sdk.i.e.f1915;
                            cArr[0] = (char) (i18 >>> 16);
                            cArr[1] = (char) i18;
                            int i19 = com.ironsource.adqualitysdk.sdk.i.e.f1912;
                            cArr[2] = (char) (i19 >>> 16);
                            cArr[3] = (char) i19;
                            com.ironsource.adqualitysdk.sdk.i.e.m6722(iArr2);
                            int i20 = com.ironsource.adqualitysdk.sdk.i.e.f1913;
                            cArr2[i20 << 1] = cArr[0];
                            cArr2[(i20 << 1) + 1] = cArr[1];
                            cArr2[(i20 << 1) + 2] = cArr[2];
                            cArr2[(i20 << 1) + 3] = cArr[3];
                            com.ironsource.adqualitysdk.sdk.i.e.f1913 = i20 + 2;
                        } else {
                            str = new String(cArr2, 0, i10);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return str;
        }
    }

    /* synthetic */ jd(String str, String str2, String str3, String str4, byte b10) {
        this(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private String m7202() {
        int i10 = (f2709 + 43) % 128;
        f2708 = i10;
        String str = this.f2714;
        f2709 = (i10 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private String m7203() {
        String strIntern = m7206("\u0002\u0001\uffffￌ\u000f\u0002\n\f\u0011", 8 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), false, 3 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), 115 - View.MeasureSpec.getMode(0)).intern();
        String strM7204 = m7204();
        if (this.f2711) {
            f2708 = (f2709 + 37) % 128;
            if (!TextUtils.isEmpty(strM7204)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strIntern);
                sb2.append(m7206("\u0010\u0018\uffd1\u0007", 3 - ((byte) KeyEvent.getModifierMetaStateMask()), false, 3 - Color.blue(0), 110 - ExpandableListView.getPackedPositionType(0L)).intern());
                sb2.append(strM7204);
                sb2.append(m7206("\u0000", KeyEvent.getDeadChar(0, 0) + 1, false, Drawable.resolveOpacity(0, 0) + 1, 63 - Drawable.resolveOpacity(0, 0)).intern());
                strIntern = sb2.toString();
            }
        }
        f2708 = (f2709 + 59) % 128;
        return strIntern;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static String m7204() {
        f2708 = (f2709 + 101) % 128;
        String strMo5069 = ap.m5057().mo5069();
        f2709 = (f2708 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return strMo5069;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private String m7205() {
        int i10 = f2709 + 11;
        f2708 = i10 % 128;
        if (i10 % 2 == 0) {
            return this.f2710;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7207() {
        int i10 = f2708;
        this.f2711 = false;
        int i11 = i10 + 69;
        f2709 = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    protected final String m7209(String str) {
        String strM7203 = m7203();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM7203);
        sb2.append(m7210());
        sb2.append(m7206("\u0000", (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), false, 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16), TextUtils.getOffsetAfter("", 0) + 63).intern());
        sb2.append(m7206("\ufffb\b\ufffe", TextUtils.getOffsetAfter("", 0) + 3, false, 2 - Process.getGidForName(""), 118 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
        sb2.append(m7206("\u0000", -((byte) KeyEvent.getModifierMetaStateMask()), false, 1 - View.resolveSize(0, 0), Gravity.getAbsoluteGravity(0, 0) + 63).intern());
        sb2.append(str);
        sb2.append(m7206("\u0000", Color.argb(0, 0, 0, 0) + 1, false, 1 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 63 - (ViewConfiguration.getEdgeSlop() >> 16)).intern());
        sb2.append(m7205());
        sb2.append(m7206("\u0000", -TextUtils.lastIndexOf("", '0', 0, 0), true, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), View.MeasureSpec.makeMeasureSpec(0, 0) + 62).intern());
        sb2.append(m7206("\ufffb\b\ufffe", 4 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), false, 2 - TextUtils.indexOf((CharSequence) "", '0'), 118 - Color.red(0)).intern());
        sb2.append(m7206("\u0000", -ExpandableListView.getPackedPositionChild(0L), true, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 62 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)).intern());
        sb2.append(m7212());
        sb2.append(m7206("\u0000", 1 - KeyEvent.keyCodeFromString(""), true, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), TextUtils.lastIndexOf("", '0', 0) + 63).intern());
        sb2.append(m7202());
        String string = sb2.toString();
        int i10 = f2709 + 53;
        f2708 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 75 / 0;
        }
        return string;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    protected final String m7210() {
        int i10 = f2709 + 93;
        int i11 = i10 % 128;
        f2708 = i11;
        if (i10 % 2 != 0) {
            throw null;
        }
        String str = this.f2713;
        f2709 = (i11 + 57) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public String mo7211() {
        String strM7203 = m7203();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM7203);
        sb2.append(this.f2713);
        sb2.append(m7206("\u0000", 1 - TextUtils.indexOf("", ""), false, 1 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 63).intern());
        sb2.append(this.f2710);
        sb2.append(m7206("\u0000", (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1, true, (ViewConfiguration.getJumpTapTimeout() >> 16) + 1, 62 - TextUtils.indexOf("", "", 0, 0)).intern());
        sb2.append(m7206("\ufffb\b\ufffe", 3 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), false, 3 - TextUtils.getCapsMode("", 0, 0), 118 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
        sb2.append(m7206("\u0000", (ViewConfiguration.getJumpTapTimeout() >> 16) + 1, true, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (Process.myTid() >> 22) + 62).intern());
        sb2.append(this.f2712);
        sb2.append(m7206("\u0000", Drawable.resolveOpacity(0, 0) + 1, true, 1 - TextUtils.getOffsetAfter("", 0), (-16777154) - Color.rgb(0, 0, 0)).intern());
        sb2.append(this.f2714);
        String string = sb2.toString();
        int i10 = f2709 + 39;
        f2708 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 89 / 0;
        }
        return string;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    protected final String m7212() {
        int i10 = f2709;
        String str = this.f2712;
        f2708 = (i10 + 63) % 128;
        return str;
    }

    private jd(String str, String str2, String str3, String str4) {
        this.f2713 = str;
        this.f2710 = str2;
        this.f2712 = str3;
        this.f2714 = str4;
        this.f2711 = true;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7206(String str, int i10, boolean z10, int i11, int i12) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (com.ironsource.adqualitysdk.sdk.i.b.f640) {
            try {
                char[] cArr2 = new char[i10];
                com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                while (true) {
                    int i13 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                    if (i13 >= i10) {
                        break;
                    }
                    com.ironsource.adqualitysdk.sdk.i.b.f643 = cArr[i13];
                    cArr2[com.ironsource.adqualitysdk.sdk.i.b.f641] = (char) (com.ironsource.adqualitysdk.sdk.i.b.f643 + i12);
                    int i14 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                    cArr2[i14] = (char) (cArr2[i14] - f2707);
                    com.ironsource.adqualitysdk.sdk.i.b.f641 = i14 + 1;
                }
                if (i11 > 0) {
                    com.ironsource.adqualitysdk.sdk.i.b.f642 = i11;
                    char[] cArr3 = new char[i10];
                    System.arraycopy(cArr2, 0, cArr3, 0, i10);
                    int i15 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                    System.arraycopy(cArr3, 0, cArr2, i10 - i15, i15);
                    int i16 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                    System.arraycopy(cArr3, i16, cArr2, 0, i10 - i16);
                }
                if (z10) {
                    char[] cArr4 = new char[i10];
                    com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                    while (true) {
                        int i17 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                        if (i17 >= i10) {
                            break;
                        }
                        cArr4[i17] = cArr2[(i10 - i17) - 1];
                        com.ironsource.adqualitysdk.sdk.i.b.f641 = i17 + 1;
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final String m7208() {
        f2709 = (f2708 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        String strReplace = mo7211().replace(m7206("\u0000", View.combineMeasuredStates(0, 0) + 1, false, TextUtils.getOffsetAfter("", 0) + 1, 63 - View.resolveSize(0, 0)).intern(), m7206("\u0000", '1' - AndroidCharacter.getMirror('0'), true, 1 - View.combineMeasuredStates(0, 0), 61 - ImageFormat.getBitsPerPixel(0)).intern());
        int i10 = f2708 + 13;
        f2709 = i10 % 128;
        if (i10 % 2 != 0) {
            return strReplace;
        }
        throw null;
    }
}

package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class je {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2720 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2721 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static long f2722 = 6902626467495665191L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private final jc f2723;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private final int f2724;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final String f2725;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final String f2726;

    public interface b {
        /* JADX INFO: renamed from: ﻛ */
        void mo4969(int i10);
    }

    public interface d {
        /* JADX INFO: renamed from: ﾇ */
        void mo4966(List<jb> list);
    }

    public je(String str, String str2, jc jcVar) {
        this(str, str2, jcVar, (byte) 0);
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static jb m7215(JSONObject jSONObject) {
        jb jbVar = new jb(jSONObject);
        int i10 = f2720 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f2721 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 1 / 0;
        }
        return jbVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m7219(je jeVar) {
        int i10 = f2721 + 97;
        f2720 = i10 % 128;
        if (i10 % 2 != 0) {
            jeVar.m7217();
            throw null;
        }
        String strM7217 = jeVar.m7217();
        f2721 = (f2720 + 41) % 128;
        return strM7217;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String m7221(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f2726);
        sb2.append(str);
        String string = sb2.toString();
        int i10 = f2720 + 45;
        f2721 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 82 / 0;
        }
        return string;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static /* synthetic */ jc m7222(je jeVar) {
        int i10 = (f2720 + 109) % 128;
        f2721 = i10;
        jc jcVar = jeVar.f2723;
        f2720 = (i10 + 61) % 128;
        return jcVar;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ int m7223(je jeVar) {
        int i10 = f2720 + 111;
        int i11 = i10 % 128;
        f2721 = i11;
        int i12 = i10 % 2 == 0 ? 27718 : 10000;
        int i13 = i11 + 21;
        f2720 = i13 % 128;
        if (i13 % 2 == 0) {
            return i12;
        }
        throw null;
    }

    private je(String str, String str2, jc jcVar, byte b10) {
        this.f2726 = str2;
        this.f2724 = 10000;
        this.f2725 = str;
        this.f2723 = jcVar;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7216(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2722);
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

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m7220(je jeVar, String str) {
        f2721 = (f2720 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
        String strM7221 = jeVar.m7221(str);
        f2720 = (f2721 + 61) % 128;
        return strM7221;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m7224(je jeVar, jb jbVar) {
        int i10 = f2721 + 43;
        f2720 = i10 % 128;
        int i11 = i10 % 2;
        String strM7218 = jeVar.m7218(jbVar);
        if (i11 != 0) {
            int i12 = 96 / 0;
        }
        f2721 = (f2720 + 89) % 128;
        return strM7218;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m7225(final b bVar) {
        jc.m7186().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.5

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int[] f2748 = {-190269760, -975931896, -243964687, 2040525463, 1124922633, 1786734995, 2015309200, -279468542, 285143342, 1105572738, 892921821, 1533981270, -1227818744, 1304791477, -1099643551, 1765427160, 1788536290, -447234094};

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f2749 = 0;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f2750 = 1;

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                final int iM7196 = je.m7222(je.this).m7196(je.m7220(je.this, m7231(new int[]{2033453276, -1384175377}, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1).intern()));
                t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.5.4
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        bVar.mo4969(iM7196);
                    }
                });
                f2750 = (f2749 + 101) % 128;
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static String m7231(int[] iArr, int i10) {
                String str;
                synchronized (e.f1914) {
                    try {
                        char[] cArr = new char[4];
                        char[] cArr2 = new char[iArr.length << 1];
                        int[] iArr2 = (int[]) f2748.clone();
                        e.f1913 = 0;
                        while (true) {
                            int i11 = e.f1913;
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
                                e.f1915 = (c10 << 16) + c11;
                                e.f1912 = (c12 << 16) + c13;
                                e.m6722(iArr2);
                                for (int i13 = 0; i13 < 16; i13++) {
                                    int i14 = e.f1915 ^ iArr2[i13];
                                    e.f1915 = i14;
                                    e.f1912 = e.m6723(i14) ^ e.f1912;
                                    int i15 = e.f1915;
                                    e.f1915 = e.f1912;
                                    e.f1912 = i15;
                                }
                                int i16 = e.f1915;
                                e.f1915 = e.f1912;
                                e.f1912 = i16;
                                e.f1912 = i16 ^ iArr2[16];
                                e.f1915 ^= iArr2[17];
                                int i17 = e.f1913;
                                int i18 = e.f1915;
                                cArr[0] = (char) (i18 >>> 16);
                                cArr[1] = (char) i18;
                                int i19 = e.f1912;
                                cArr[2] = (char) (i19 >>> 16);
                                cArr[3] = (char) i19;
                                e.m6722(iArr2);
                                int i20 = e.f1913;
                                cArr2[i20 << 1] = cArr[0];
                                cArr2[(i20 << 1) + 1] = cArr[1];
                                cArr2[(i20 << 1) + 2] = cArr[2];
                                cArr2[(i20 << 1) + 3] = cArr[3];
                                e.f1913 = i20 + 2;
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
        });
        f2720 = (f2721 + 91) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7226(final int i10, final d dVar) {
        jc.m7186().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.4

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f2739 = 1;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f2740 = 0;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static int f2741 = 138;

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                final ArrayList arrayList = new ArrayList();
                for (String str : je.m7222(je.this).m7197(je.m7220(je.this, m7230("\u0000", (Process.myTid() >> 22) + 1, false, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 1, Color.green(0) + 180).intern()), i10).values()) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        arrayList.add(new jb(jSONObject.getJSONObject(m7230("\ufff9\f\ufff9\b\u0007\u000b\fￜ", ExpandableListView.getPackedPositionChild(0L) + 9, false, 3 - (ViewConfiguration.getEdgeSlop() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 242).intern()), jSONObject.optString(m7230("￼\b\b\ufff7", (ViewConfiguration.getLongPressTimeout() >> 16) + 4, true, 3 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 246).intern())));
                        f2740 = (f2739 + 3) % 128;
                    } catch (Exception unused) {
                        String strM7219 = je.m7219(je.this);
                        String strIntern = m7230("￠\ufffe\u0000\u0005\u0002\ufff0\u0011\f\u000f\ufffe\u0004\u0002", 12 - ExpandableListView.getPackedPositionGroup(0L), false, 12 - (ViewConfiguration.getWindowTouchSlop() >> 8), 238 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m7230("ￓￅ\u0018\u0019\u0017\u000e\u0013\fￅ\u001b\u0006\u0011\u001a\n\uffdfￅ￨\u0014\u001a\u0011\t\u0013ￌ\u0019ￅ\b\u0017\n\u0006\u0019\nￅ\b\u0006\b\r\n\tￅ\n\u001b\n\u0013\u0019", TextUtils.lastIndexOf("", '0', 0) + 45, false, 17 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (Process.myPid() >> 22) + 229).intern());
                        sb2.append(str);
                        k.m7405(strM7219, strIntern, sb2.toString(), true);
                    }
                }
                t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.4.5
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        dVar.mo4966(arrayList);
                    }
                });
                f2739 = (f2740 + 15) % 128;
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ﾒ */
            public final void mo5225(Throwable th) {
                super.mo5225(th);
                t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.4.4
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        dVar.mo4966(new ArrayList());
                    }
                });
                f2739 = (f2740 + 73) % 128;
            }

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static String m7230(String str, int i11, boolean z10, int i12, int i13) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (com.ironsource.adqualitysdk.sdk.i.b.f640) {
                    try {
                        char[] cArr2 = new char[i11];
                        com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                        while (true) {
                            int i14 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                            if (i14 >= i11) {
                                break;
                            }
                            com.ironsource.adqualitysdk.sdk.i.b.f643 = cArr[i14];
                            cArr2[com.ironsource.adqualitysdk.sdk.i.b.f641] = (char) (com.ironsource.adqualitysdk.sdk.i.b.f643 + i13);
                            int i15 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                            cArr2[i15] = (char) (cArr2[i15] - f2741);
                            com.ironsource.adqualitysdk.sdk.i.b.f641 = i15 + 1;
                        }
                        if (i12 > 0) {
                            com.ironsource.adqualitysdk.sdk.i.b.f642 = i12;
                            char[] cArr3 = new char[i11];
                            System.arraycopy(cArr2, 0, cArr3, 0, i11);
                            int i16 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                            System.arraycopy(cArr3, 0, cArr2, i11 - i16, i16);
                            int i17 = com.ironsource.adqualitysdk.sdk.i.b.f642;
                            System.arraycopy(cArr3, i17, cArr2, 0, i11 - i17);
                        }
                        if (z10) {
                            char[] cArr4 = new char[i11];
                            com.ironsource.adqualitysdk.sdk.i.b.f641 = 0;
                            while (true) {
                                int i18 = com.ironsource.adqualitysdk.sdk.i.b.f641;
                                if (i18 >= i11) {
                                    break;
                                }
                                cArr4[i18] = cArr2[(i11 - i18) - 1];
                                com.ironsource.adqualitysdk.sdk.i.b.f641 = i18 + 1;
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
        });
        f2721 = (f2720 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String m7218(jb jbVar) {
        f2721 = (f2720 + 83) % 128;
        String strM7221 = m7221(jbVar.m7184());
        int i10 = f2720 + 11;
        f2721 = i10 % 128;
        if (i10 % 2 != 0) {
            return strM7221;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7228(final jb jbVar, final it itVar) {
        jc.m7186().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.2

            /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
            private static int f2729 = 0;

            /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
            private static int f2730 = 1;

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static byte[] f2731 = {10, 114, 27, 119, 15, 89, 26, 13, 117, 118, 106, -54, 97, 100, -77, 108, -16, 17, -68, -78, -7, 24, -57, 101, -12, 36, 97, -71, 80, -68, 100, -70, 12, 15, -80, 97, -8, 15, -18, 34, -82, -63, -100, 96, 30, -68, 96, -3, 14, -75, -14, 14, -75, -70, -57, -114, -29, -74, -71, -52, -63, 5, 123, -69, -49, -45, -49, -46, -42, 0, 0, 0, 0};

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static short[] f2732 = null;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f2733 = -812986024;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static int f2734 = 46;

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f2735 = 180107074;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m7229(int i10, short s10, int i11, byte b10, int i12) {
                String string;
                synchronized (o.f2973) {
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        int i13 = f2734;
                        int i14 = i12 + i13;
                        int i15 = i14 == -1 ? 1 : 0;
                        if (i15 != 0) {
                            byte[] bArr = f2731;
                            i14 = bArr != null ? (byte) (bArr[f2735 + i10] + i13) : (short) (f2732[f2735 + i10] + i13);
                        }
                        if (i14 > 0) {
                            o.f2975 = ((i10 + i14) - 2) + f2735 + i15;
                            o.f2977 = b10;
                            char c10 = (char) (i11 + f2733);
                            o.f2976 = c10;
                            sb2.append(c10);
                            o.f2978 = o.f2976;
                            o.f2974 = 1;
                            while (o.f2974 < i14) {
                                byte[] bArr2 = f2731;
                                if (bArr2 != null) {
                                    int i16 = o.f2975;
                                    o.f2975 = i16 - 1;
                                    o.f2976 = (char) (o.f2978 + (((byte) (bArr2[i16] + s10)) ^ o.f2977));
                                } else {
                                    short[] sArr = f2732;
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

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                f2730 = (f2729 + 9) % 128;
                if (je.m7222(je.this).m7196(je.m7220(je.this, m7229((KeyEvent.getMaxKeyCode() >> 16) - 180107074, (short) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) - 96), KeyEvent.normalizeMetaState(0) + 812986066, (byte) ((-15) - (Process.myTid() >> 22)), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 46).intern())) <= je.m7223(je.this)) {
                    String strM7224 = je.m7224(je.this, jbVar);
                    if (TextUtils.isEmpty(strM7224)) {
                        k.m7405(je.m7219(je.this), m7229(KeyEvent.getDeadChar(0, 0) - 180107074, (short) (63 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (ViewConfiguration.getFadingEdgeLength() >> 16) + 812986091, (byte) ((-74) - Color.red(0)), (-33) - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), m7229((-180107063) - Color.green(0), (short) (TextUtils.indexOf((CharSequence) "", '0', 0) - 13), 812986107 - TextUtils.lastIndexOf("", '0', 0, 0), (byte) (ExpandableListView.getPackedPositionType(0L) - 83), (ViewConfiguration.getWindowTouchSlop() >> 8) - 1).intern(), true);
                        return;
                    }
                    try {
                        String string = jbVar.m7183().toString();
                        k.m7409(je.m7219(je.this), m7229((ViewConfiguration.getLongPressTimeout() >> 16) - 180107074, (short) (62 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 812986091 - (ViewConfiguration.getPressedStateDuration() >> 16), (byte) ((ViewConfiguration.getEdgeSlop() >> 16) - 74), Color.blue(0) - 34).intern(), m7229((ViewConfiguration.getJumpTapTimeout() >> 16) - 180107019, (short) (ExpandableListView.getPackedPositionGroup(0L) - 69), 812986091 - Color.argb(0, 0, 0, 0), (byte) (Color.alpha(0) - 113), TextUtils.indexOf("", "", 0, 0) - 31).intern(), string, true);
                        je.m7222(je.this).m7198(strM7224, string);
                    } catch (JSONException unused) {
                        return;
                    }
                }
                it itVar2 = itVar;
                if (itVar2 != null) {
                    f2729 = (f2730 + 83) % 128;
                    t.m7582(itVar2);
                }
            }
        });
        int i10 = f2721 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
        f2720 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String m7217() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m7216("\ude64섗\ue0e6莼ꌆ䋡斵տⓝ잟\ue76a蘹꧋䤒", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 8017).intern());
        sb2.append(this.f2725);
        sb2.append(m7216("\ude0e", ((byte) KeyEvent.getModifierMetaStateMask()) + 2802).intern());
        String string = sb2.toString();
        f2720 = (f2721 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7227(final jb jbVar) {
        jc.m7186().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.je.1
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                je.m7222(je.this).m7193(je.m7224(je.this, jbVar));
            }
        });
        f2720 = (f2721 + 105) % 128;
    }
}

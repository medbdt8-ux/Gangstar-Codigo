package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import com.ironsource.Sd;
import com.ironsource.adqualitysdk.sdk.i.dz;
import com.ironsource.mediationsdk.demandOnly.j;
import com.vungle.ads.internal.protos.Sdk;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public final class dr {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1819 = 1;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char[] f1820;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static long f1821;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f1822;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static Map<fo, fo> f1823;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Map<eb, eb> f1824;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f1825;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private int f1826 = 0;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f1827;

    interface e<T> {
        /* JADX INFO: renamed from: ﾇ */
        T mo6680(List<dz> list);
    }

    static {
        m6671();
        f1824 = new HashMap();
        f1823 = new HashMap();
        int i10 = f1819 + 93;
        f1822 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    public dr(String str, String str2) {
        this.f1825 = str;
        this.f1827 = str2;
    }

    /* JADX INFO: renamed from: リ, reason: contains not printable characters */
    private boolean m6634(List<dz> list) {
        if (this.f1826 < list.size()) {
            f1819 = (f1822 + 99) % 128;
            return true;
        }
        f1819 = (f1822 + 21) % 128;
        return false;
    }

    /* JADX INFO: renamed from: 丫, reason: contains not printable characters */
    private dz m6635(List<dz> list) {
        int i10 = f1822 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f1819 = i10 % 128;
        try {
        } catch (Exception e10) {
            m6672(m6667((Process.myPid() >> 22) + 1168, (char) Color.argb(0, 0, 0, 0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 33).intern(), e10);
        }
        if (i10 % 2 == 0) {
            m6634(list);
            throw null;
        }
        if (m6634(list)) {
            int i11 = this.f1826;
            this.f1826 = i11 + 1;
            return list.get(i11);
        }
        m6672(m6667((ViewConfiguration.getEdgeSlop() >> 16) + 1144, (char) TextUtils.indexOf("", ""), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 24).intern(), null);
        f1819 = (f1822 + 45) % 128;
        return null;
    }

    /* JADX INFO: renamed from: 乁, reason: contains not printable characters */
    private dz m6636(List<dz> list) {
        f1819 = (f1822 + 87) % 128;
        try {
            if (m6634(list)) {
                return list.get(this.f1826);
            }
            f1822 = (f1819 + 103) % 128;
            return null;
        } catch (Exception e10) {
            m6672(m6667(TextUtils.indexOf("", "", 0, 0) + Sd.a.f35757c, (char) (TextUtils.indexOf((CharSequence) "", '0') + 58970), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 36).intern(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    private List<eb> m6637(List<dz> list) {
        List<eb> listM6670 = m6670(list, m6667(775 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) (ImageFormat.getBitsPerPixel(0) + 1), View.MeasureSpec.makeMeasureSpec(0, 0) + 1).intern(), new e<eb>() { // from class: com.ironsource.adqualitysdk.sdk.i.dr.1

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static int f1828 = 0;

            /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
            private static int f1829 = 1;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static char[] f1830 = {'m', 160, 152, 141, 139, 156, 140, 'H', 148, 137, 155, 'W', 158, 154, 138, 157, 145};

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static boolean f1831 = true;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f1832 = 40;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static boolean f1833 = true;

            /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[PHI: r6
              0x0026: PHI (r6v2 com.ironsource.adqualitysdk.sdk.i.eb) = (r6v1 com.ironsource.adqualitysdk.sdk.i.eb), (r6v5 com.ironsource.adqualitysdk.sdk.i.eb) binds: [B:8:0x0024, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private com.ironsource.adqualitysdk.sdk.i.eb m6679(java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> r6) {
                /*
                    r5 = this;
                    int r0 = com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass1.f1828
                    int r0 = r0 + 51
                    int r1 = r0 % 128
                    com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass1.f1829 = r1
                    int r0 = r0 % 2
                    r1 = 0
                    if (r0 != 0) goto L1c
                    com.ironsource.adqualitysdk.sdk.i.dr r0 = com.ironsource.adqualitysdk.sdk.i.dr.this
                    com.ironsource.adqualitysdk.sdk.i.eb r6 = com.ironsource.adqualitysdk.sdk.i.dr.m6660(r0, r6)
                    boolean r0 = r6 instanceof com.ironsource.adqualitysdk.sdk.i.dv
                    r2 = 83
                    int r2 = r2 / 0
                    if (r0 != 0) goto L5a
                    goto L26
                L1c:
                    com.ironsource.adqualitysdk.sdk.i.dr r0 = com.ironsource.adqualitysdk.sdk.i.dr.this
                    com.ironsource.adqualitysdk.sdk.i.eb r6 = com.ironsource.adqualitysdk.sdk.i.dr.m6660(r0, r6)
                    boolean r0 = r6 instanceof com.ironsource.adqualitysdk.sdk.i.dv
                    if (r0 != 0) goto L5a
                L26:
                    int r0 = com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass1.f1828
                    int r0 = r0 + 23
                    int r0 = r0 % 128
                    com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass1.f1829 = r0
                    boolean r0 = r6 instanceof com.ironsource.adqualitysdk.sdk.i.en
                    if (r0 == 0) goto L33
                    goto L5a
                L33:
                    com.ironsource.adqualitysdk.sdk.i.dr r0 = com.ironsource.adqualitysdk.sdk.i.dr.this
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    r2.<init>()
                    r3 = 0
                    int r3 = android.widget.ExpandableListView.getPackedPositionChild(r3)
                    int r3 = r3 + 128
                    java.lang.String r4 = "\u0088\u0087\u0084\u008d\u0091\u0084\u0085\u0084\u008e\u0088\u0086\u0090\u008f\u0088\u008e\u008a\u008d\u008c\u008b\u008b\u008a\u0089\u0085\u0088\u0087\u0084\u0086\u0085\u0084\u0083\u0082\u0081"
                    java.lang.String r3 = m6678(r1, r3, r1, r4)
                    java.lang.String r3 = r3.intern()
                    r2.append(r3)
                    r2.append(r6)
                    java.lang.String r6 = r2.toString()
                    com.ironsource.adqualitysdk.sdk.i.dr.m6656(r0, r6)
                    return r1
                L5a:
                    int r0 = com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass1.f1829
                    int r0 = r0 + 91
                    int r2 = r0 % 128
                    com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass1.f1828 = r2
                    int r0 = r0 % 2
                    if (r0 != 0) goto L67
                    return r6
                L67:
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass1.m6679(java.util.List):com.ironsource.adqualitysdk.sdk.i.eb");
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.dr.e
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final /* synthetic */ eb mo6680(List list2) {
                int i10 = f1829 + 21;
                f1828 = i10 % 128;
                int i11 = i10 % 2;
                eb ebVarM6679 = m6679(list2);
                if (i11 != 0) {
                    int i12 = 21 / 0;
                }
                return ebVarM6679;
            }

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static String m6678(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                        char[] cArr2 = f1830;
                        int i11 = f1832;
                        if (f1833) {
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
                        if (f1831) {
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
        });
        int i10 = f1819 + 67;
        f1822 = i10 % 128;
        if (i10 % 2 == 0) {
            return listM6670;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008b  */
    /* JADX INFO: renamed from: ﬤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.adqualitysdk.sdk.i.eb m6638(java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> r9) {
        /*
            r8 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.dr.f1822
            int r0 = r0 + 35
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dr.f1819 = r0
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r8.m6640(r9)
        Lc:
            boolean r1 = r8.m6634(r9)
            if (r1 == 0) goto Lb0
            int r1 = com.ironsource.adqualitysdk.sdk.i.dr.f1822
            int r1 = r1 + 53
            int r1 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dr.f1819 = r1
            com.ironsource.adqualitysdk.sdk.i.dz r1 = r8.m6635(r9)
            java.lang.String r1 = r1.m6714()
            int r2 = r1.hashCode()
            r3 = 46
            java.lang.String r4 = ""
            r5 = 1
            r6 = 0
            r7 = 0
            if (r2 == r3) goto L68
            r3 = 91
            if (r2 == r3) goto L34
            goto L8b
        L34:
            int r2 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r2 = (byte) r2
            int r2 = r2 + 790
            float r3 = android.util.TypedValue.complexToFloat(r7)
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            int r3 = r3 + 21855
            char r3 = (char) r3
            r6 = 48
            int r4 = android.text.TextUtils.lastIndexOf(r4, r6, r7, r7)
            int r4 = -r4
            java.lang.String r2 = m6667(r2, r3, r4)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L8b
            int r1 = com.ironsource.adqualitysdk.sdk.i.dr.f1822
            int r1 = r1 + 11
            int r2 = r1 % 128
            com.ironsource.adqualitysdk.sdk.i.dr.f1819 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L66
            goto L8c
        L66:
            r7 = r5
            goto L8c
        L68:
            int r2 = android.os.Process.myTid()
            int r2 = r2 >> 22
            int r2 = 788 - r2
            int r3 = android.text.TextUtils.indexOf(r4, r4, r7)
            char r3 = (char) r3
            float r4 = android.util.TypedValue.complexToFraction(r7, r6, r6)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            int r4 = r4 + r5
            java.lang.String r2 = m6667(r2, r3, r4)
            java.lang.String r2 = r2.intern()
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L8b
            goto L8c
        L8b:
            r7 = -1
        L8c:
            if (r7 == 0) goto Laa
            if (r7 == r5) goto La4
            int r9 = r8.f1826
            int r9 = r9 - r5
            r8.f1826 = r9
            int r9 = com.ironsource.adqualitysdk.sdk.i.dr.f1819
            int r9 = r9 + 109
            int r1 = r9 % 128
            com.ironsource.adqualitysdk.sdk.i.dr.f1822 = r1
            int r9 = r9 % 2
            if (r9 != 0) goto La2
            return r0
        La2:
            r9 = 0
            throw r9
        La4:
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r8.m6662(r0, r9)
            goto Lc
        Laa:
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r8.m6653(r0, r9)
            goto Lc
        Lb0:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.m6638(java.util.List):com.ironsource.adqualitysdk.sdk.i.eb");
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    private Map<String, eb> m6639(List<dz> list) {
        HashMap map = new HashMap();
        for (Pair pair : m6670(list, m6667(764 - TextUtils.getTrimmedLength(""), (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 38167), 1 - (KeyEvent.getMaxKeyCode() >> 16)).intern(), new e<Pair<String, eb>>() { // from class: com.ironsource.adqualitysdk.sdk.i.dr.5
            @Override // com.ironsource.adqualitysdk.sdk.i.dr.e
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ Pair<String, eb> mo6680(List list2) {
                return dr.m6652(dr.this, list2);
            }
        })) {
            f1819 = (f1822 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
            map.put(pair.first, pair.second);
        }
        f1822 = (f1819 + 35) % 128;
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022a  */
    /* JADX INFO: renamed from: סּ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.adqualitysdk.sdk.i.eb m6640(java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> r18) {
        /*
            Method dump skipped, instruction units count: 890
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.m6640(java.util.List):com.ironsource.adqualitysdk.sdk.i.eb");
    }

    /* JADX INFO: renamed from: ףּ, reason: contains not printable characters */
    private Pair<String, eb> m6641(List<dz> list) {
        int i10 = f1819 + 9;
        f1822 = i10 % 128;
        if (i10 % 2 != 0) {
            m6635(list).m6718();
            throw null;
        }
        dz dzVarM6635 = m6635(list);
        if (!dzVarM6635.m6718()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6667(1048 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (27248 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 23 - TextUtils.lastIndexOf("", '0')).intern());
            sb2.append(dzVarM6635);
            m6672(sb2.toString(), null);
            f1822 = (f1819 + 11) % 128;
        }
        String strM6714 = dzVarM6635.m6714();
        m6673(list, m6667((ViewConfiguration.getMinimumFlingVelocity() >> 16) + j.a.f37995k, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), -TextUtils.lastIndexOf("", '0', 0)).intern(), strM6714, m6667(TextUtils.indexOf("", "") + 1072, (char) View.MeasureSpec.makeMeasureSpec(0, 0), 48 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)).intern());
        return new Pair<>(strM6714, m6677(list));
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    private fo m6642(List<dz> list) {
        m6659(list, m6667(43 - ExpandableListView.getPackedPositionType(0L), (char) Color.green(0), -TextUtils.lastIndexOf("", '0', 0)).intern(), m6667(726 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) Gravity.getAbsoluteGravity(0, 0), 38 - Color.alpha(0)).intern());
        fo foVarM6664 = m6664(new fm());
        int i10 = f1822 + 15;
        f1819 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 67 / 0;
        }
        return foVarM6664;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    private eb m6643(List<dz> list) {
        f1822 = (f1819 + 47) % 128;
        eb ebVarM6646 = m6646(list);
        if (!m6634(list)) {
            return ebVarM6646;
        }
        dm dmVarM6598 = dm.m6598(this.f1827, ebVarM6646.m6733());
        String strM6714 = m6635(list).m6714();
        int iHashCode = strM6714.hashCode();
        byte b10 = -1;
        if (iHashCode != 60) {
            if (iHashCode != 62) {
                if (iHashCode != 1084) {
                    if (iHashCode != 1921) {
                        if (iHashCode != 1952) {
                            if (iHashCode == 1983 && strM6714.equals(m6667(777 - TextUtils.getOffsetAfter("", 0), (char) Color.red(0), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1).intern())) {
                                b10 = 5;
                            }
                        } else if (strM6714.equals(m6667(768 - TextUtils.lastIndexOf("", '0', 0, 0), (char) Color.green(0), 2 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern())) {
                            b10 = 0;
                        }
                    } else if (strM6714.equals(m6667((ViewConfiguration.getWindowTouchSlop() >> 8) + 775, (char) (58888 - Process.getGidForName("")), TextUtils.indexOf("", "", 0) + 2).intern())) {
                        b10 = 4;
                    }
                } else if (strM6714.equals(m6667(772 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 58002), 2 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)).intern())) {
                    b10 = 1;
                }
            } else if (strM6714.equals(m6667(773 - TextUtils.lastIndexOf("", '0', 0, 0), (char) ((-1) - MotionEvent.axisFromString("")), Color.blue(0) + 1).intern())) {
                f1822 = (f1819 + 73) % 128;
                b10 = 3;
            }
        } else if (strM6714.equals(m6667(Color.alpha(0) + 773, (char) (TextUtils.indexOf("", "", 0, 0) + 47277), Drawable.resolveOpacity(0, 0) + 1).intern())) {
            f1822 = (f1819 + 87) % 128;
            b10 = 2;
        }
        if (b10 == 0) {
            return m6661(new er(ebVarM6646, m6643(list), dmVarM6598));
        }
        if (b10 == 1) {
            return m6661(new fd(ebVarM6646, m6643(list), dmVarM6598));
        }
        if (b10 == 2) {
            return m6661(new eu(ebVarM6646, m6643(list), dmVarM6598));
        }
        if (b10 == 3) {
            return m6661(new es(ebVarM6646, m6643(list), dmVarM6598));
        }
        if (b10 == 4) {
            return m6661(new ew(ebVarM6646, m6643(list), dmVarM6598));
        }
        if (b10 == 5) {
            return m6661(new eq(ebVarM6646, m6643(list), dmVarM6598));
        }
        this.f1826--;
        return ebVarM6646;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00ba  */
    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.adqualitysdk.sdk.i.eb m6644(java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> r11) {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.m6644(java.util.List):com.ironsource.adqualitysdk.sdk.i.eb");
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    private fk m6645(List<dz> list) {
        ArrayList arrayList = new ArrayList();
        dz dzVarM6636 = m6636(list);
        f1819 = (f1822 + 31) % 128;
        while (!dzVarM6636.m6717(m6667(TextUtils.lastIndexOf("", '0') + 765, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 38166), -ExpandableListView.getPackedPositionChild(0L)).intern())) {
            arrayList.add(m6666(list));
            dzVarM6636 = m6636(list);
            f1822 = (f1819 + 31) % 128;
        }
        this.f1826++;
        fk fkVar = (fk) m6664(new fk(arrayList));
        int i10 = f1819 + 75;
        f1822 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 14 / 0;
        }
        return fkVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ea  */
    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.adqualitysdk.sdk.i.eb m6646(java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> r15) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.m6646(java.util.List):com.ironsource.adqualitysdk.sdk.i.eb");
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private fo m6647(List<dz> list) {
        fo foVarM6664 = m6664(new fv(m6670(list, m6667(43 - (KeyEvent.getMaxKeyCode() >> 16), (char) (ViewConfiguration.getEdgeSlop() >> 16), TextUtils.getCapsMode("", 0, 0) + 1).intern(), new e<eb>() { // from class: com.ironsource.adqualitysdk.sdk.i.dr.2

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static int f1835 = 0;

            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            private static int f1836 = 1;

            /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
            private static long f1837 = -6185543914772484028L;

            /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[PHI: r5
              0x0025: PHI (r5v2 com.ironsource.adqualitysdk.sdk.i.eb) = (r5v1 com.ironsource.adqualitysdk.sdk.i.eb), (r5v6 com.ironsource.adqualitysdk.sdk.i.eb) binds: [B:8:0x0023, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private com.ironsource.adqualitysdk.sdk.i.eb m6681(java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> r5) {
                /*
                    r4 = this;
                    int r0 = com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass2.f1836
                    int r0 = r0 + 57
                    int r1 = r0 % 128
                    com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass2.f1835 = r1
                    int r0 = r0 % 2
                    r1 = 0
                    if (r0 == 0) goto L1b
                    com.ironsource.adqualitysdk.sdk.i.dr r0 = com.ironsource.adqualitysdk.sdk.i.dr.this
                    com.ironsource.adqualitysdk.sdk.i.eb r5 = r0.m6677(r5)
                    boolean r0 = r5 instanceof com.ironsource.adqualitysdk.sdk.i.en
                    r2 = 44
                    int r2 = r2 / r1
                    if (r0 != 0) goto L56
                    goto L25
                L1b:
                    com.ironsource.adqualitysdk.sdk.i.dr r0 = com.ironsource.adqualitysdk.sdk.i.dr.this
                    com.ironsource.adqualitysdk.sdk.i.eb r5 = r0.m6677(r5)
                    boolean r0 = r5 instanceof com.ironsource.adqualitysdk.sdk.i.en
                    if (r0 != 0) goto L56
                L25:
                    boolean r0 = r5 instanceof com.ironsource.adqualitysdk.sdk.i.dw
                    if (r0 == 0) goto L2a
                    goto L56
                L2a:
                    com.ironsource.adqualitysdk.sdk.i.dr r0 = com.ironsource.adqualitysdk.sdk.i.dr.this
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    r2.<init>()
                    int r1 = android.os.Process.getThreadPriority(r1)
                    int r1 = r1 + 20
                    int r1 = r1 >> 6
                    r3 = 64223(0xfadf, float:8.9996E-41)
                    int r3 = r3 - r1
                    java.lang.String r1 = "、쫣얊삼\udb5b홫턛\uec39\ue69c\ue1e5ﲓ\uf7a3\uf259赶蠔茹鷑颫鎈꺼\ua95cꐯ뼜먨듏俦䪋䖷䁅季噆"
                    java.lang.String r1 = m6682(r1, r3)
                    java.lang.String r1 = r1.intern()
                    r2.append(r1)
                    r2.append(r5)
                    java.lang.String r5 = r2.toString()
                    com.ironsource.adqualitysdk.sdk.i.dr.m6656(r0, r5)
                    r5 = 0
                    return r5
                L56:
                    int r0 = com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass2.f1836
                    int r0 = r0 + 53
                    int r0 = r0 % 128
                    com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass2.f1835 = r0
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.AnonymousClass2.m6681(java.util.List):com.ironsource.adqualitysdk.sdk.i.eb");
            }

            @Override // com.ironsource.adqualitysdk.sdk.i.dr.e
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ eb mo6680(List list2) {
                f1835 = (f1836 + 109) % 128;
                eb ebVarM6681 = m6681(list2);
                f1836 = (f1835 + 67) % 128;
                return ebVarM6681;
            }

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static String m6682(String str, int i10) {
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
                                cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f1837);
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
        })));
        int i10 = f1822 + 85;
        f1819 = i10 % 128;
        if (i10 % 2 != 0) {
            return foVarM6664;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private fo m6648(List<dz> list) {
        m6659(list, m6667(TextUtils.lastIndexOf("", '0') + 111, (char) (View.combineMeasuredStates(0, 0) + 40991), 1 - ExpandableListView.getPackedPositionType(0L)).intern(), m6667((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 310, (char) (53817 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 43 - KeyEvent.normalizeMetaState(0)).intern());
        eb ebVarM6677 = m6677(list);
        m6659(list, m6667((ViewConfiguration.getDoubleTapTimeout() >> 16) + 151, (char) (41613 - (ViewConfiguration.getScrollBarSize() >> 8)), Color.argb(0, 0, 0, 0) + 1).intern(), m6667((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 352, (char) Color.red(0), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 46).intern());
        fo foVarM6664 = m6664(new fu(ebVarM6677, m6666(list)));
        f1822 = (f1819 + 65) % 128;
        return foVarM6664;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0061  */
    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.adqualitysdk.sdk.i.fo m6649(java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> r9) {
        /*
            r8 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.dr.f1819
            int r0 = r0 + 89
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dr.f1822 = r1
            int r0 = r0 % 2
            java.lang.String r1 = ""
            r2 = 0
            r4 = 1
            r5 = 0
            if (r0 == 0) goto L39
            com.ironsource.adqualitysdk.sdk.i.dz r0 = r8.m6636(r9)
            r6 = 103(0x67, float:1.44E-43)
            int r1 = android.text.TextUtils.lastIndexOf(r1, r4)
            int r1 = r6 << r1
            long r6 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            int r6 = r5 / r6
            char r6 = (char) r6
            android.view.KeyEvent.normalizeMetaState(r5)
            java.lang.String r1 = m6667(r1, r6, r5)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.m6717(r1)
            if (r0 == 0) goto L6c
            goto L61
        L39:
            com.ironsource.adqualitysdk.sdk.i.dz r0 = r8.m6636(r9)
            r6 = 48
            int r1 = android.text.TextUtils.lastIndexOf(r1, r6)
            int r1 = 42 - r1
            long r6 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            int r6 = 1 - r6
            char r6 = (char) r6
            int r7 = android.view.KeyEvent.normalizeMetaState(r5)
            int r7 = r7 + r4
            java.lang.String r1 = m6667(r1, r6, r7)
            java.lang.String r1 = r1.intern()
            boolean r0 = r0.m6717(r1)
            if (r0 == 0) goto L6c
        L61:
            com.ironsource.adqualitysdk.sdk.i.fq r0 = new com.ironsource.adqualitysdk.sdk.i.fq
            r1 = 0
            r0.<init>(r1)
            com.ironsource.adqualitysdk.sdk.i.fo r0 = m6664(r0)
            goto L79
        L6c:
            com.ironsource.adqualitysdk.sdk.i.fq r0 = new com.ironsource.adqualitysdk.sdk.i.fq
            com.ironsource.adqualitysdk.sdk.i.eb r1 = r8.m6677(r9)
            r0.<init>(r1)
            com.ironsource.adqualitysdk.sdk.i.fo r0 = m6664(r0)
        L79:
            float r1 = android.media.AudioTrack.getMinVolume()
            r6 = 0
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            int r1 = 43 - r1
            int r6 = android.view.ViewConfiguration.getEdgeSlop()
            int r6 = r6 >> 16
            char r6 = (char) r6
            int r7 = android.graphics.Color.alpha(r5)
            int r4 = r4 - r7
            java.lang.String r1 = m6667(r1, r6, r4)
            java.lang.String r1 = r1.intern()
            int r4 = android.view.KeyEvent.normalizeMetaState(r5)
            int r4 = r4 + 655
            int r2 = android.widget.ExpandableListView.getPackedPositionGroup(r2)
            char r2 = (char) r2
            int r3 = android.view.KeyEvent.getMaxKeyCode()
            int r3 = r3 >> 16
            int r3 = r3 + 36
            java.lang.String r2 = m6667(r4, r2, r3)
            java.lang.String r2 = r2.intern()
            r8.m6673(r9, r1, r0, r2)
            int r9 = com.ironsource.adqualitysdk.sdk.i.dr.f1819
            int r9 = r9 + 55
            int r9 = r9 % 128
            com.ironsource.adqualitysdk.sdk.i.dr.f1822 = r9
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.m6649(java.util.List):com.ironsource.adqualitysdk.sdk.i.fo");
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private fo m6650(List<dz> list) {
        m6659(list, m6667((ViewConfiguration.getScrollBarSize() >> 8) + 43, (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 1 - TextUtils.getOffsetBefore("", 0)).intern(), m6667((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 691, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), 34 - TextUtils.lastIndexOf("", '0', 0)).intern());
        fo foVarM6664 = m6664(new fj());
        f1819 = (f1822 + 37) % 128;
        return foVarM6664;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private fo m6651(List<dz> list) {
        m6659(list, m6667((-1) - ImageFormat.getBitsPerPixel(0), (char) (1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (-16777215) - Color.rgb(0, 0, 0)).intern(), m6667(TextUtils.indexOf((CharSequence) "", '0', 0) + 401, (char) KeyEvent.normalizeMetaState(0), 44 - Gravity.getAbsoluteGravity(0, 0)).intern());
        fk fkVarM6645 = m6645(list);
        m6659(list, m6667((ViewConfiguration.getLongPressTimeout() >> 16) + 444, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 4).intern(), m6667(449 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) (26557 - TextUtils.lastIndexOf("", '0', 0, 0)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 52).intern());
        m6659(list, m6667(Color.red(0) + 110, (char) (40991 - TextUtils.indexOf("", "", 0, 0)), -TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern(), m6667(ExpandableListView.getPackedPositionChild(0L) + 503, (char) View.resolveSize(0, 0), View.MeasureSpec.getMode(0) + 41).intern());
        dz dzVarM6635 = m6635(list);
        m6657(dzVarM6635, dz.d.f1911, fkVarM6645, m6667(543 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (char) (31308 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 26 - TextUtils.indexOf((CharSequence) "", '0')).intern());
        en enVar = (en) m6661(new en(dzVarM6635.m6714(), dm.m6598(this.f1827, dzVarM6635.m6719())));
        m6659(list, m6667(150 - TextUtils.indexOf((CharSequence) "", '0'), (char) (41612 - TextUtils.lastIndexOf("", '0', 0, 0)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), m6667(570 - (ViewConfiguration.getScrollBarSize() >> 8), (char) Color.green(0), TextUtils.getCapsMode("", 0, 0) + 39).intern());
        m6659(list, m6667(View.getDefaultSize(0, 0), (char) Color.argb(0, 0, 0, 0), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1).intern(), m6667(609 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (char) (62963 - View.combineMeasuredStates(0, 0)), TextUtils.getOffsetAfter("", 0) + 46).intern());
        fo foVarM6664 = m6664(new fx(fkVarM6645, m6645(list), enVar));
        int i10 = f1819 + 37;
        f1822 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 8 / 0;
        }
        return foVarM6664;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ Pair m6652(dr drVar, List list) {
        f1819 = (f1822 + 93) % 128;
        Pair<String, eb> pairM6641 = drVar.m6641(list);
        f1822 = (f1819 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
        return pairM6641;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ eb m6660(dr drVar, List list) {
        int i10 = f1822 + 57;
        f1819 = i10 % 128;
        if (i10 % 2 != 0) {
            return drVar.m6640(list);
        }
        drVar.m6640(list);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private fo m6666(List<dz> list) {
        byte b10;
        String strM6714 = m6635(list).m6714();
        switch (strM6714.hashCode()) {
            case -934396624:
                b10 = !strM6714.equals(m6667((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 53, (char) View.MeasureSpec.getSize(0), 5 - TextUtils.indexOf((CharSequence) "", '0', 0)).intern()) ? (byte) -1 : (byte) 4;
                break;
            case -567202649:
                if (!strM6714.equals(m6667(64 - ImageFormat.getBitsPerPixel(0), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 8 - (Process.myTid() >> 22)).intern())) {
                    b10 = -1;
                } else {
                    f1822 = (f1819 + 45) % 128;
                    b10 = 6;
                }
                break;
            case 59:
                b10 = !strM6714.equals(m6667(43 - (ViewConfiguration.getTapTimeout() >> 16), (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 1).intern()) ? (byte) -1 : (byte) 0;
                break;
            case INVALID_RI_ENDPOINT_VALUE:
                b10 = !strM6714.equals(m6667(TextUtils.lastIndexOf("", '0') + 1, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1).intern()) ? (byte) -1 : (byte) 7;
                break;
            case 3357:
                if (!strM6714.equals(m6667((-16777172) - Color.rgb(0, 0, 0), (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), TextUtils.getTrimmedLength("") + 2).intern())) {
                    b10 = -1;
                } else {
                    f1822 = (f1819 + 27) % 128;
                    b10 = 1;
                }
                break;
            case 101577:
                b10 = !strM6714.equals(m6667(TextUtils.indexOf((CharSequence) "", '0', 0) + 47, (char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 3 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern()) ? (byte) -1 : (byte) 2;
                break;
            case 115131:
                b10 = !strM6714.equals(m6667((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 72, (char) (Process.myTid() >> 22), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 2).intern()) ? (byte) -1 : (byte) 8;
                break;
            case 116519:
                if (!strM6714.equals(m6667((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 76, (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 2).intern())) {
                    b10 = -1;
                } else {
                    f1822 = (f1819 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
                    b10 = 9;
                }
                break;
            case 94001407:
                b10 = !strM6714.equals(m6667(60 - TextUtils.getOffsetAfter("", 0), (char) (28942 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), 5 - (ViewConfiguration.getPressedStateDuration() >> 16)).intern()) ? (byte) -1 : (byte) 5;
                break;
            case 113101617:
                b10 = !strM6714.equals(m6667((ViewConfiguration.getScrollDefaultDelay() >> 16) + 49, (char) (52090 - ((byte) KeyEvent.getModifierMetaStateMask())), TextUtils.getOffsetAfter("", 0) + 5).intern()) ? (byte) -1 : (byte) 3;
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                return m6664(new fs(null));
            case 1:
                return m6669(list);
            case 2:
                return m6654(list);
            case 3:
                return m6648(list);
            case 4:
                return m6649(list);
            case 5:
                return m6650(list);
            case 6:
                return m6642(list);
            case 7:
                return m6645(list);
            case 8:
                return m6651(list);
            case 9:
                return m6647(list);
            default:
                this.f1826--;
                eb ebVarM6677 = m6677(list);
                m6673(list, m6667(43 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) View.MeasureSpec.getSize(0), ExpandableListView.getPackedPositionType(0L) + 1).intern(), ebVarM6677, m6667(78 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 59734), Color.alpha(0) + 31).intern());
                return m6664(new fs(ebVarM6677));
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    static void m6671() {
        char[] cArr = new char[1307];
        ByteBuffer.wrap("\u0000{\u0000mF\u0014\u008c\u0096Ó;\u0019«`Q¦\u0086íu3çy\u009dÀ\u0013\u0006ûM?\u0093ÕÚA êg|\u00adåóÒ:\u0001\u0080±Çe\r×T\u0007\u009aûáf'\u0017m\u009b´3ú¸AP\u0087ËÎ\u0000\u0014â[v¡\u0012ç\u0090.0t«»R\u0001ÆHm\u0000;\u0000iF\u0017\u0000fF\u001e\u008c\u0090Ë\f\u008dbGð\u0018DÒÚ\u0000rF\u0014\u008c\u0096Ó&\u0019¶`[ql7\rý\u0089¢<h¡\u0000cF\u001e\u008c\u008cÓ'\u0019\u00ad`[¦Óír\u0000tF\u0003\u008c\u009b\u0000vF\u0010\u008c\u0090é;¯NeÇ:vðû\u0089\rO\u0097\u0004aÚù\u0090\u0094)\u001bï\u00ad¤{z\u009f3XÉ¬\u008e(D³\u001a\u0084ÓZiä.3ä\u0093½\u0005s¯\b+ÎI\u0084Ð]o\u0013õ¨\u001c 7\u0000iF\u0017\u008cÂÓ \u0019°`T¦Òír3åy\u009cÀ\u0004\u0006¯Ml\u0093ÎÚF ðge\u00adíó\u0096:C\u0080¶Ç \r\u0096TA\u009a÷áe'\u0016m\u0084´+ú¨AZ\u0087\u008fÎB\u0014è[\"¡\u0012çÄ.rtî»\u0010¢¤²\\ô\">÷a\u0015«\u0085Òa\u0014ç_G\u0081ÐË©r1´\u009aÿY!ëht\u0092ÄÕA\u001fÝA³\u0088?2\u008eu\u001e¿£æa(ÅSS\u0095:ß²\u0006\rHØói5ÿ|5¦ÍéY\u00135U¸\u009c\u0004Æ\u0096\t\"³ºú\u0004<\u0096fé\r\u0098Kà\u0081lÞË\u0000fF\u001e\u008c\u0090Ós\u0019·`A¦Çíc3íy\u0094À\u000f\u0006µM8\u0093\u009dÚ] ÷g\u007f\u00adôó\u009e:\u0007\u0080ôÇ'\rÓT\u0007\u009aþáf'\u0016m\u0087´3úºA[\u0087ËÎ\u0000\u0014ó[{¡Sç\u0085.utá»\u001f\u0001\u008f\u0000fF\u001e\u008c\u0090Ós\u0019§`Z¦Èís3áy\u008dÀ\u0003\u0006´M\"\u0093\u009dÚ] ÷g\u007f\u00adôó\u009e:\u0007\u0080ôÇ \rØTC\u009a¸á~'\u0013m\u009f´4úíA\u0019\u0087\u0094Î\u0007ÂÖ\u0084¸N/\u0011\u0083Û\u0012¢âd~/Âñ\u0011»%\u0002«Ä\u0012\u008f\u0087Qa\u0018äâU¥ÀoW1%øúB\u001e\u0005\u0094Ï`\u0096ëXM#Ôåã¯7v\u008b8\u0010\u0083§Ea\fðÖ\\\u0099ÓcêÒN\u0094 ^²\u0001\u0006Ë\u0098²,tì?ZáÐ«´\u00126Ô\u008f\u009f\u0010Aê\bcò\u0086µZ\u007fÐ!¤è/R\u0081\u0015\u0018ß¯\u0086|HÄ3\u0010õ%¿½f\t(\u0098\u0093hUá\u001c|ÆÌ\u0089\u001bs(5¤üL¦\u009ei.Ó¶\u009a\b\\\u0094\u0000wF\u0019\u008c\u008bÓ?\u0019¡`\u0015¦Õíc3éy\u008dÀ\u000f\u0006¶M)\u0093ÓÚZ ¿gs\u00adîó\u009c:\u0007\u0080½Ç1\rßTH\u009aöá)'\tm\u0083´3ú¸AR\u0087ËÎ\u0000\u0014ó[g¡Sç\u008d.;tµ»^\u0001ÌH|\u008eªÔÜ\u001bDaô¨i\u0000tF\u0003\u008c\u009bÓs\u0019·`A¦Çíc3íy\u0094À\u000f\u0006µM8\u0093\u009dÚC êgc\u00adõóÒ:\u0001\u0080±Çe\rÕTH\u009aõáy'\u0015m\u009e´2ú©A\u001e\u0087\u0087ÎI\u0014ÿ[q¡\u001aç\u0080.0tæ»\u0010\u0001ÓHd\u008e\u00adÔÒ\u0000cF\u0010\u008c\u0096Ó0\u0019¬gÊ!½ë%´Í~\t\u0007ÿÁy\u008aÝTS\u001e*§±a\u000b*\u0086ô#½ãGI\u0000ÁÊJ\u0094 ]¹çJ \u0099jm3¹ý@\u0086Ø@¨\n9Ó\u008d\u009d\u0004&åàu©¾sM<ÅÆí\u0080;IË\u0013\u001bÜèfb/Äé\\³e|¡\u0006\u0017Ï\u0091\u0089uRë\u001cr¥ÉoS)>\u0000cF\u0010\u008c\u0096Ó0\u0019¬`\u0015¦Íír3ñy\u008eÀ\u0005\u0006©M(\u0093\u009dÚ] ÷g\u007f\u00adôó\u009e:\u0007\u0080ôÇ'\rÓT\u0007\u009aþáf'\u0016m\u0087´3úºA[\u0087ËÎ\u0000\u0014ó[{¡Sç\u0085.utá»\u001f\u0001\u008fz&<SöÚ©kcæ\u001a\u0010Ü\u008a\u0097|I \u0003ÓºU|ó7oéÖ \u0013Zµ\u001d)×£\u0089Ø@Júó½kwÝ.\u0002à²\u009b/]T\u0000cF\u0010\u008c\u0096Ó0\u0019¬`\u0015¦Öív3úy\u0098À\u0007\u0006ûM?\u0093ÕÚA êg|\u00adåóÒ:\u0001\u0080±Çe\rÐTH\u009aôáe'\u0015m\u009c´9ú©A\u001e\u0087ÍÎY\u0014±[c¡SçÃ.|táõ\u0090³ãye&Ãì_\u0095æS&\u0018\u0090Æ\u001a\u008c~5üóE¸Úf /©ÕL\u0092\u008eX\u0007\u0006rÏäu\u00072Ôø ¡ôo\b\u0014\u0095Òä\u0098hAÀ\u000fK´£r8;óáJ®\u0098Tî\u0012dÛÏ\u0081QN¡ô{½Í{\u0002!uî¸\u0094\u0007\u0000rF\u0014\u008c\u0096Ó&\u0019¶`[¦\u0086íd3üy\u0098À\u001e\u0006¾M!\u0093ØÚ@ ëg0\u00adòó\u009a:\f\u0080¡Ç)\rÒT\u0007\u009aýág'\u001emË´+ú¤AJ\u0087ÇÎ\u0000\u0014¶[9¡T\u0000bF\u0003\u008c\u0087Ó2\u0019¯`\u0015¦Õíc3éy\u008dÀ\u000f\u0006¶M)\u0093ÓÚZ ¿gc\u00adéó\u009d:\u0016\u0080¸Ç!\r\u0096TB\u009aöám'Zm\u009c´5ú¹AV\u0087\u008fÎ\u0007\u0014ª[%\u0000cF\u001e\u008c\u008cÓ'\u0019\u00ad`[¦Óír3¨y\u008aÀ\u001e\u0006ºM8\u0093ØÚC úg~\u00adõóÒ:\u0010\u0080¼Ç*\rÃTK\u009aüá)'\u001fm\u0085´8úíAI\u0087ÆÎT\u0014ù[\"¡Tçß.r\u0095j\u0000&FW\u0000|F\r\u0000=FLâ³¤Þ¸\u0091\u0000>æ5 E\u0000>FLÈñÌ\u0006\u0000+FZ+ñm\u0080\u0000*,\u0004YV\u0000.U\u0004\u0000=\u0015¥\rñK\u0084\u0081\rÞ¼\u00141mÇ«]à«>wt\tÍ\u0099\u000b4@¹\u009eO×Õ-#j« 4þI\u0000]ß(\u0099bSú\fVÆÉ¿-y¸2\u001eì\u0090¦à\u001f7ÙÉ\u0092AL¥\u0005!ÿ\u0083¸\u0019r\u0093,ýå>©oï%%½z\u0011°\u008eÉj\u000fÿDY\u009a×Ð§ip¯\u0095ä\u0019:ìsq\u0089ËÎ\n\u0000CF\u0010\u008c\u0097Ó4\u0019¬`A¦\u0086ír3ðy\u009aÀ\u000f\u0006«M8\u0093ÔÚA ñ\u0000EF\t\u008c\u0092Ó6\u0019§`A¦Ãís3¨y\u0090À\u000e\u0006¾M\"\u0093ÉÚG ùgy\u00adäó\u0080:C\u0080¶Ç0\rÂT\u0007\u009aÿáf'\u000emË\u0000rF\u0014\u008c\u0084Ó?\u0019¡`V¦Òí~3çy\u0097ÀJ\u0006¸M \u0093ÜÚ] ìg0\u00adïó\u0093:\u000e\u0080±Ç6\r\u0096TT\u009aðáf'\u000fm\u0087´8úíA\\\u0087ÊÎ\u0000\u0014÷[m¡\u001fç\u0088.:t±»R\u0001ÌH9\u008eèÔ\u0082\u001bLa´¨ îÉ5_{ÂÂs\b÷N\u009d\u0095\nÛ¸\"gh\u009f¯\u0001õ´<%\u0082RÈÄ\u000fy\u0000sF\u0004\u008c\u0080Ó \u0019§`G¦Ïíg3üyÙÀ\u0019\u0006³M#\u0093ÈÚB ûg0\u00adãó\u0097:C\u0080·Ç)\rÙTT\u009aýám'Zm\u009c´5ú¹AV\u0087\u008fÎ\u0007\u0014Ì[%\u0000nF\u0004\u008c\u008eÓ?\u0000sF\u0004\u008c\u0092Ó6\u0019¶\u0000sF\u0004\u008c\u0092Ó6\u0019¶`\u0015¦Õí\u007f3çy\u008cÀ\u0006\u0006¿Ml\u0093ßÚK ¿gv\u00adîó\u009e:\u000f\u0080»Ç2\rÓTC\u009a¸ák'\u0003mË´=úíAS\u0087ÊÎT\u0014ù[m¡\u0017çÄ.<t¨»A\u0001ÇHz\u008eëÔ\u008f\u001b\u0005a²¨ j5,yæâ¹Fs×\n1Ì³\u0087\u0003YØ\u0013ÚªnlÙ'Uù£°9JÏ\r\u0002Ç\u0084\u0099öP3êÃ\u00adZg²>w\u0000:\u0000jF\u0002\u008c\u008dÓ=\u0019ä`^¦Ãín3¨y\u008aÀ\u0002\u0006´M9\u0093ÑÚJ ¿gr\u00adäóÒ:\u0005\u0080»Ç)\rÚTH\u009aïál'\u001emË´>ú´A\u001e\u0087ÎÎ\u0000\u0014ç[c¡\u001fç\u0091.0tæ»V\u0001ÎHm\u008eïÔ\u0089\u001bLaú¨tî\u0098U\u0098\u0086HÀ<\nµU\u0003\u009fÀæb êk\\µÙÿ±F*\u0080ßË\r\u0015÷\\n¦\u009báC+Ìu¢¼/\u0006ÐAF'\u0082\u0000UF\u001f\u008c\u0087Ó+\u0019´`P¦Åíc3íy\u009dÀJ\u0006¾M\"\u0093ÙÚ\u000e ðgv\u00ad¡ó\u0086:\f\u0080¿Ç \rØTT\u0000EF\t\u008c\u0081Ó6\u0019´`A¦Ïíx3æyÙÀ\u001d\u0006³M%\u0093ÑÚK ¿gw\u00adäó\u0086:\u0017\u0080½Ç+\rÑT\u0007\u009aöál'\u0002m\u009f´|ú¹AQ\u0087ÄÎE\u0014ÿæ\u001c PjØ5oÿí\u0086\u0018@\u0096\u000b!Õ¿\u009f\u0080&Dàê«|u\u0088<\u0012Ææ\u00819K½\u0015ÎÜQfä!rë\u0088²^| \u0007$Á\u0003\u008bÜR`\u001cì§\u0013aÖ(\rò§½0GO\u0001Ó\u0000 F\u0010\u008c\u0084Ó'\u0019¡`G¦\u0086\u0000EF\t\u008c\u0092Ó6\u0019§`A¦Ãís3¨\u0000 F\u0013\u008c\u0097Ó'\u0019ä`G¦Ãít3íy\u0090À\u001c\u0006¾M(\u0093\u009d\u0000 F\\\u008cÂ\u007f\f9LóÌ¬|fý\u001f\u001bÙÕI\u009b\u000fÛÅ[\u009aëPf)\u0090ï\n¤üz%0S\u0089ÈO|\u0004âÚ\u0012\u0093Åi0.®ä/º\u0019sÜÉp\u008e®D\u0018\u001d\u009eÓ!¨\u00adnÃ$S".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 1307);
        f1820 = cArr;
        f1821 = 3083479107628189297L;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ironsource.adqualitysdk.sdk.i.eb m6677(java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> r9) {
        /*
            r8 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.dr.f1822
            int r0 = r0 + 115
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.dr.f1819 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto Lac
            com.ironsource.adqualitysdk.sdk.i.eb r0 = r8.m6643(r9)
            boolean r1 = r8.m6634(r9)
            if (r1 == 0) goto Lab
            java.lang.String r1 = r8.f1827
            int r2 = r0.m6733()
            com.ironsource.adqualitysdk.sdk.i.dm r1 = com.ironsource.adqualitysdk.sdk.i.dm.m6598(r1, r2)
            com.ironsource.adqualitysdk.sdk.i.dz r2 = r8.m6635(r9)
            java.lang.String r2 = r2.m6714()
            int r3 = r2.hashCode()
            r4 = 1216(0x4c0, float:1.704E-42)
            r5 = 1
            r6 = 0
            if (r3 == r4) goto L58
            r4 = 3968(0xf80, float:5.56E-42)
            if (r3 == r4) goto L37
            goto L84
        L37:
            int r3 = android.view.View.resolveSizeAndState(r6, r6, r6)
            int r3 = 767 - r3
            int r4 = android.view.KeyEvent.getDeadChar(r6, r6)
            char r4 = (char) r4
            int r6 = android.view.View.combineMeasuredStates(r6, r6)
            int r6 = 2 - r6
            java.lang.String r3 = m6667(r3, r4, r6)
            java.lang.String r3 = r3.intern()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L84
            r6 = r5
            goto L85
        L58:
            int r3 = android.view.View.MeasureSpec.getMode(r6)
            int r3 = r3 + 765
            int r4 = android.view.ViewConfiguration.getPressedStateDuration()
            int r4 = r4 >> 16
            char r4 = (char) r4
            int r7 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r7 = r7 >> 8
            int r7 = 2 - r7
            java.lang.String r3 = m6667(r3, r4, r7)
            java.lang.String r3 = r3.intern()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L84
            int r2 = com.ironsource.adqualitysdk.sdk.i.dr.f1819
            int r2 = r2 + 67
            int r2 = r2 % 128
            com.ironsource.adqualitysdk.sdk.i.dr.f1822 = r2
            goto L85
        L84:
            r6 = -1
        L85:
            if (r6 == 0) goto L9d
            if (r6 == r5) goto L8f
            int r9 = r8.f1826
            int r9 = r9 - r5
            r8.f1826 = r9
            return r0
        L8f:
            com.ironsource.adqualitysdk.sdk.i.fb r2 = new com.ironsource.adqualitysdk.sdk.i.fb
            com.ironsource.adqualitysdk.sdk.i.eb r9 = r8.m6677(r9)
            r2.<init>(r0, r9, r1)
            com.ironsource.adqualitysdk.sdk.i.eb r9 = m6661(r2)
            return r9
        L9d:
            com.ironsource.adqualitysdk.sdk.i.ek r2 = new com.ironsource.adqualitysdk.sdk.i.ek
            com.ironsource.adqualitysdk.sdk.i.eb r9 = r8.m6677(r9)
            r2.<init>(r0, r9, r1)
            com.ironsource.adqualitysdk.sdk.i.eb r9 = m6661(r2)
            return r9
        Lab:
            return r0
        Lac:
            r8.m6643(r9)
            r8.m6634(r9)
            r9 = 0
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.m6677(java.util.List):com.ironsource.adqualitysdk.sdk.i.eb");
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    static /* synthetic */ void m6656(dr drVar, String str) {
        int i10 = f1822 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1819 = i10 % 128;
        int i11 = i10 % 2;
        drVar.m6658(str);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static eb m6661(eb ebVar) {
        int i10 = f1819 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1822 = i10 % 128;
        if (i10 % 2 != 0) {
            f1824.get(ebVar);
            throw null;
        }
        eb ebVar2 = f1824.get(ebVar);
        if (ebVar2 == null) {
            f1824.put(ebVar, ebVar);
        } else {
            ebVar = ebVar2;
        }
        f1822 = (f1819 + 11) % 128;
        return ebVar;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private fo m6669(List<dz> list) {
        fo foVarM6666;
        m6659(list, m6667(110 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (40992 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1).intern(), m6667(110 - TextUtils.indexOf((CharSequence) "", '0', 0), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), View.getDefaultSize(0, 0) + 40).intern());
        eb ebVarM6677 = m6677(list);
        m6673(list, m6667(151 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) (41613 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), '1' - AndroidCharacter.getMirror('0')).intern(), ebVarM6677, m6667(153 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (45621 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), 44 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern());
        fo foVarM66662 = m6666(list);
        if (m6634(list) && m6636(list).m6717(m6667(196 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (3581 - (Process.myPid() >> 22)), 4 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
            int i10 = f1822 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
            f1819 = i10 % 128;
            int i11 = i10 % 2;
            this.f1826++;
            foVarM6666 = m6666(list);
            f1822 = (f1819 + 105) % 128;
        } else {
            foVarM6666 = null;
        }
        return m6664(new fp(ebVarM6677, foVarM66662, foVarM6666));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private fo m6654(List<dz> list) {
        m6659(list, m6667(110 - (ViewConfiguration.getTouchSlop() >> 8), (char) (TextUtils.lastIndexOf("", '0') + 40992), -TextUtils.indexOf((CharSequence) "", '0')).intern(), m6667((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 200, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), Drawable.resolveOpacity(0, 0) + 41).intern());
        eb ebVarM6663 = m6663(list, m6667(ExpandableListView.getPackedPositionType(0L) + 43, (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 1 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern());
        eb ebVarM6677 = m6677(list);
        m6673(list, m6667(42 - TextUtils.lastIndexOf("", '0', 0, 0), (char) KeyEvent.keyCodeFromString(""), 1 - View.resolveSize(0, 0)).intern(), ebVarM6677, m6667(241 - View.MeasureSpec.getSize(0), (char) View.MeasureSpec.makeMeasureSpec(0, 0), 33 - KeyEvent.getDeadChar(0, 0)).intern());
        fo foVarM6664 = m6664(new fr(ebVarM6663, ebVarM6677, m6663(list, m6667(151 - KeyEvent.normalizeMetaState(0), (char) (41613 - View.resolveSize(0, 0)), 1 - ((Process.getThreadPriority(0) + 20) >> 6)).intern()), m6666(list)));
        f1822 = (f1819 + 73) % 128;
        return foVarM6664;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static fo m6664(fo foVar) {
        fo foVar2 = f1823.get(foVar);
        if (foVar2 == null) {
            f1822 = (f1819 + 41) % 128;
            f1823.put(foVar, foVar);
        } else {
            foVar = foVar2;
        }
        int i10 = f1819 + 75;
        f1822 = i10 % 128;
        if (i10 % 2 == 0) {
            return foVar;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002c A[PHI: r0
      0x002c: PHI (r0v4 com.ironsource.adqualitysdk.sdk.i.dz) = (r0v3 com.ironsource.adqualitysdk.sdk.i.dz), (r0v10 com.ironsource.adqualitysdk.sdk.i.dz) binds: [B:8:0x002a, B:5:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.adqualitysdk.sdk.i.eb m6653(com.ironsource.adqualitysdk.sdk.i.eb r14, java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> r15) {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.m6653(com.ironsource.adqualitysdk.sdk.i.eb, java.util.List):com.ironsource.adqualitysdk.sdk.i.eb");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private eb m6674(dz dzVar) {
        f1822 = (f1819 + 39) % 128;
        dm dmVarM6598 = dm.m6598(this.f1827, dzVar.m6719());
        if (dzVar.m6713()) {
            try {
                try {
                    return m6661(new ff(Integer.valueOf(Integer.parseInt(dzVar.m6714())), dmVarM6598));
                } catch (Exception unused) {
                    return m6661(new fi(Long.valueOf(Long.parseLong(dzVar.m6714())), dmVarM6598));
                }
            } catch (Exception unused2) {
            }
        } else {
            if (dzVar.m6712()) {
                return m6661(new fg(Double.valueOf(Double.parseDouble(dzVar.m6714())), dmVarM6598));
            }
            if (dzVar.m6710()) {
                return m6661(new fe(Boolean.valueOf(Boolean.parseBoolean(dzVar.m6714())), dmVarM6598));
            }
        }
        eb ebVarM6661 = m6661(new fl(dzVar.m6714(), dmVarM6598));
        int i10 = f1819 + 55;
        f1822 = i10 % 128;
        if (i10 % 2 == 0) {
            return ebVarM6661;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final fk m6676(List<dz> list) {
        f1819 = (f1822 + 75) % 128;
        this.f1826 = 0;
        m6659(list, m6667(ViewConfiguration.getScrollDefaultDelay() >> 16, (char) KeyEvent.normalizeMetaState(0), ((Process.getThreadPriority(0) + 20) >> 6) + 1).intern(), m6667(-ImageFormat.getBitsPerPixel(0), (char) TextUtils.indexOf("", ""), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 42).intern());
        fk fkVarM6645 = m6645(list);
        f1822 = (f1819 + 77) % 128;
        return fkVarM6645;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private <T> List<T> m6670(List<dz> list, String str, e<T> eVar) {
        ArrayList arrayList = new ArrayList();
        if (!m6635(list).m6717(str)) {
            f1822 = (f1819 + 57) % 128;
            this.f1826--;
            arrayList.add(eVar.mo6680(list));
            dz dzVarM6635 = m6635(list);
            while (dzVarM6635.m6717(m6667(1119 - TextUtils.lastIndexOf("", '0', 0, 0), (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 21939), 1 - TextUtils.indexOf("", "", 0)).intern())) {
                int i10 = f1822 + 51;
                f1819 = i10 % 128;
                if (i10 % 2 == 0) {
                    arrayList.add(eVar.mo6680(list));
                    dzVarM6635 = m6635(list);
                    int i11 = 69 / 0;
                } else {
                    arrayList.add(eVar.mo6680(list));
                    dzVarM6635 = m6635(list);
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6667((ViewConfiguration.getTapTimeout() >> 16) + 1121, (char) (TextUtils.getTrimmedLength("") + 34340), View.resolveSize(0, 0) + 22).intern());
            sb2.append(str);
            sb2.append(m6667(1143 - (ViewConfiguration.getTouchSlop() >> 8), (char) (10148 - ImageFormat.getBitsPerPixel(0)), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1).intern());
            m6675(dzVarM6635, str, arrayList, sb2.toString());
        }
        f1822 = (f1819 + 17) % 128;
        return arrayList;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private eb m6663(List<dz> list, String str) {
        int i10 = f1822 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f1819 = i10 % 128;
        if (i10 % 2 != 0) {
            if (m6636(list).m6717(str)) {
                return null;
            }
            eb ebVarM6677 = m6677(list);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m6667(274 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 49848), 36 - ((Process.getThreadPriority(0) + 20) >> 6)).intern());
            sb2.append(str);
            m6673(list, str, ebVarM6677, sb2.toString());
            f1822 = (f1819 + 75) % 128;
            return ebVarM6677;
        }
        m6636(list).m6717(str);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void m6675(com.ironsource.adqualitysdk.sdk.i.dz r9, java.lang.String r10, java.lang.Object r11, java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.m6675(com.ironsource.adqualitysdk.sdk.i.dz, java.lang.String, java.lang.Object, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006a  */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ironsource.adqualitysdk.sdk.i.eb m6665(com.ironsource.adqualitysdk.sdk.i.dz r11, java.util.List<com.ironsource.adqualitysdk.sdk.i.dz> r12) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.m6665(com.ironsource.adqualitysdk.sdk.i.dz, java.util.List):com.ironsource.adqualitysdk.sdk.i.eb");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private eb m6662(eb ebVar, List<dz> list) {
        f1822 = (f1819 + 31) % 128;
        eb ebVarM6677 = m6677(list);
        m6673(list, m6667((ViewConfiguration.getJumpTapTimeout() >> 16) + 811, (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), ebVarM6677, m6667(View.resolveSizeAndState(0, 0, 0) + 956, (char) (ViewConfiguration.getFadingEdgeLength() >> 16), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 35).intern());
        dz dzVarM6635 = m6635(list);
        dm dmVarM6598 = dm.m6598(this.f1827, dzVarM6635.m6719());
        if (dzVarM6635.m6717(m6667(TextUtils.indexOf((CharSequence) "", '0') + 791, (char) Drawable.resolveOpacity(0, 0), 1 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern())) {
            eb ebVarM6661 = m6661(new eg(ebVar, ebVarM6677, m6677(list), dmVarM6598));
            int i10 = f1819 + 55;
            f1822 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 61 / 0;
            }
            return ebVarM6661;
        }
        this.f1826--;
        return m6661(new ei(ebVar, ebVarM6677, dmVarM6598));
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m6659(List<dz> list, String str, String str2) {
        int i10 = f1822 + Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE;
        f1819 = i10 % 128;
        int i11 = i10 % 2;
        m6673(list, str, null, str2);
        if (i11 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m6657(dz dzVar, dz.d dVar, Object obj, String str) {
        if (!(!dzVar.m6715().equals(dVar))) {
            return;
        }
        int i10 = f1819 + 111;
        f1822 = i10 % 128;
        int i11 = i10 % 2;
        m6658(m6655(dVar.toString(), dzVar.m6715().toString(), obj, str));
        if (i11 != 0) {
            int i12 = 47 / 0;
        }
        f1822 = (f1819 + 15) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m6673(List<dz> list, String str, Object obj, String str2) {
        int i10 = f1822 + 89;
        f1819 = i10 % 128;
        if (i10 % 2 != 0) {
            m6675(m6635(list), str, obj, str2);
            int i11 = f1822 + 11;
            f1819 = i11 % 128;
            if (i11 % 2 == 0) {
                int i12 = 39 / 0;
                return;
            }
            return;
        }
        m6675(m6635(list), str, obj, str2);
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0050  */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String m6655(java.lang.String r8, java.lang.String r9, java.lang.Object r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.dr.m6655(java.lang.String, java.lang.String, java.lang.Object, java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private List<eb> m6668(List<dz> list, String str) {
        List<eb> listM6670 = m6670(list, str, new e<eb>() { // from class: com.ironsource.adqualitysdk.sdk.i.dr.3
            @Override // com.ironsource.adqualitysdk.sdk.i.dr.e
            /* JADX INFO: renamed from: ﾇ */
            public final /* synthetic */ eb mo6680(List list2) {
                return dr.this.m6677((List<dz>) list2);
            }
        });
        f1822 = (f1819 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        return listM6670;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static String m6667(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f1820[i10 + i12]) ^ (((long) i12) * f1821)) ^ ((long) c10));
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
    private void m6658(String str) {
        int i10 = f1819 + 103;
        f1822 = i10 % 128;
        int i11 = i10 % 2;
        m6672(str, null);
        if (i11 != 0) {
            throw null;
        }
        int i12 = f1822 + 11;
        f1819 = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 5 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m6672(String str, Throwable th) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m6667(1272 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (32603 - TextUtils.lastIndexOf("", '0', 0, 0)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 7).intern());
        sb2.append(this.f1825);
        sb2.append(m6667(834 - AndroidCharacter.getMirror('0'), (char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 11306), 1 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
        sb2.append(this.f1827);
        co.m6212(sb2.toString(), str, th);
        throw new RuntimeException(m6667(View.resolveSizeAndState(0, 0, 0) + AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, (char) (Process.getGidForName("") + 18892), TextUtils.lastIndexOf("", '0') + 29).intern(), th);
    }
}

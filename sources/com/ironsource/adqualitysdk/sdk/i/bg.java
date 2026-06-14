package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public abstract class bg extends cy implements ck {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static char f768 = 5;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f770 = 0;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static int f771 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private String f773;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private String f774;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private Map<String, e> f775;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private String f776;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char[] f772 = {'s', 'e', 't', 'F', 'u', 'l', 'S', 'd', 'k', 'V', 'r', 'i', 'o', 'n', 'E', 'N', 'A', 'B', 'L', 'D', '.', 'b', 'h', ' ', 'f'};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f769 = 195;

    interface e {
        /* JADX INFO: renamed from: ﾒ */
        Object mo5354(List<Object> list, ch chVar);
    }

    public bg(String str) {
        this.f776 = str;
    }

    /* JADX INFO: renamed from: ᓮ, reason: contains not printable characters */
    static /* synthetic */ Object m5396(List list, Class cls) {
        f771 = (f770 + 83) % 128;
        Object objM6435 = cy.m6435(list, 0, cls);
        int i10 = f771 + 87;
        f770 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 12 / 0;
        }
        return objM6435;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ Class m5398(bg bgVar, String str) {
        int i10 = f770 + 75;
        f771 = i10 % 128;
        return bgVar.m5399(str, i10 % 2 == 0);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ String m5400(bg bgVar) {
        int i10 = (f771 + 1) % 128;
        f770 = i10;
        String str = bgVar.f773;
        int i11 = i10 + 101;
        f771 = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 83 / 0;
        }
        return str;
    }

    /* JADX INFO: renamed from: ﮐ */
    public boolean mo5392() {
        int i10 = (f770 + 3) % 128;
        f771 = i10;
        f770 = (i10 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        return false;
    }

    /* JADX INFO: renamed from: ﱟ */
    public boolean mo5393() {
        int i10 = f770;
        f771 = (i10 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
        int i11 = i10 + 7;
        f771 = i11 % 128;
        if (i11 % 2 != 0) {
            return false;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final boolean m5402() {
        if (this.f773 == null) {
            return false;
        }
        int i10 = (f770 + 37) % 128;
        f771 = i10;
        f770 = (i10 + 19) % 128;
        return true;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m5403() {
        Map<String, e> mapMo5353 = mo5353();
        this.f775 = mapMo5353;
        mapMo5353.put(m5397("\u0001\u0002\u0003\u0004\u0000\t\u0006\u0007\b\t\u0006\u0004\u000f\u0005\f\rÔ", 17 - (Process.myTid() >> 22), (byte) (View.getDefaultSize(0, 0) + 102)).intern(), new e() { // from class: com.ironsource.adqualitysdk.sdk.i.bg.2
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                bg.this.m5404((String) bg.m5396(list, String.class));
                return bg.m5400(bg.this);
            }
        });
        this.f775.put(m5397("\n\u0001\u0004\u0000\u008f\u008f\u0007\b\t\u0005\u0000\u000b\u0001\n\r\u000e\u000b\u0006\u0097", View.MeasureSpec.getSize(0) + 19, (byte) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35)).intern(), new e() { // from class: com.ironsource.adqualitysdk.sdk.i.bg.3
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return Boolean.valueOf(bg.this.m5402());
            }
        });
        this.f775.put(m5401("\u0006\ufffb\r\r\u0001\uffff\u000e\uffdd", 8 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), false, TextUtils.lastIndexOf("", '0') + 5, 297 - TextUtils.indexOf("", "")).intern(), new e() { // from class: com.ironsource.adqualitysdk.sdk.i.bg.4
            @Override // com.ironsource.adqualitysdk.sdk.i.bg.e
            /* JADX INFO: renamed from: ﾒ */
            public final Object mo5354(List<Object> list, ch chVar) {
                return bg.m5398(bg.this, (String) list.get(0));
            }
        });
        f770 = (f771 + 103) % 128;
    }

    /* JADX INFO: renamed from: ｋ */
    abstract Class mo5351(String str);

    @Override // com.ironsource.adqualitysdk.sdk.i.ck
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Object mo5407(String str, List<Object> list, ch chVar) {
        f770 = (f771 + 17) % 128;
        e eVar = this.f775.get(str);
        try {
        } catch (Exception e10) {
            String str2 = this.f776;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m5401("\u0019\u0006\uffc1\u0013\u0010\u0013\u0013￦\uffc8\uffc1\u0005\u0010\t\u0015\u0006\u000e\uffc1\u0006\u0017\n\u0015\u0002\u000f\uffc1\b\u000f\n\u0015\u0016\u0004\u0006", View.MeasureSpec.makeMeasureSpec(0, 0) + 31, true, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 7, KeyEvent.keyCodeFromString("") + 290).intern());
            sb2.append(str);
            sb2.append(m5401("\u0000", 1 - View.resolveSizeAndState(0, 0, 0), true, '1' - AndroidCharacter.getMirror('0'), 234 - View.resolveSize(0, 0)).intern());
            co.m6212(str2, sb2.toString(), e10);
        }
        if (eVar != null) {
            int i10 = f771 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
            f770 = i10 % 128;
            if (i10 % 2 == 0) {
                return eVar.mo5354(list, chVar);
            }
            Object objMo5354 = eVar.mo5354(list, chVar);
            int i11 = 57 / 0;
            return objMo5354;
        }
        String str3 = this.f776;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(m5401("\u0019\u0006\uffc1\u0013\u0010\u0013\u0013￦\uffc8\uffc1\u0005\u0010\t\u0015\u0006\u000e\uffc1\u0006\u0017\n\u0015\u0002\u000f\uffc1\b\u000f\n\u0015\u0016\u0004\u0006", 31 - View.combineMeasuredStates(0, 0), true, (KeyEvent.getMaxKeyCode() >> 16) + 8, 291 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))).intern());
        sb3.append(str);
        sb3.append(m5401("\u0012\u0012\u0017\u0015ￂ\u0016\u0011\u0010ￂ\u0006\u0011\n\u0016\u0007\u000fￂￜ\uffc9\u0006\u0007\u0016\u0014\u0011", 24 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), true, (Process.myPid() >> 22) + 18, ((Process.getThreadPriority(0) + 20) >> 6) + 289).intern());
        co.m6212(str3, sb3.toString(), null);
        int i12 = f770 + 105;
        f771 = i12 % 128;
        if (i12 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    abstract String mo5352();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Class m5408(String str) {
        f771 = (f770 + 23) % 128;
        Class clsM5399 = m5399(str, true);
        f771 = (f770 + 41) % 128;
        return clsM5399;
    }

    /* JADX INFO: renamed from: ﾇ */
    abstract Map<String, e> mo5353();

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public String mo5406() {
        String str = this.f773;
        if (str != null) {
            f771 = (f770 + 45) % 128;
            return str;
        }
        String strM5410 = m5410();
        int i10 = f770 + 109;
        f771 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 63 / 0;
        }
        return strM5410;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    final void m5409(hf hfVar, ch chVar, String str, Object... objArr) {
        try {
            ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
            arrayList.add(0, hfVar);
            chVar.mo6132(str, arrayList);
            int i10 = f770 + 109;
            f771 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            String str2 = this.f776;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m5397("\n\u000b\u000b\r\r\u0014\f\u000eD", 8 - MotionEvent.axisFromString(""), (byte) (36 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)))).intern());
            sb2.append(this);
            co.m6212(str2, sb2.toString(), th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0026 A[Catch: all -> 0x001c, TryCatch #1 {all -> 0x001c, blocks: (B:3:0x0001, B:5:0x000e, B:18:0x0045, B:19:0x0053, B:16:0x0026, B:11:0x001b, B:14:0x001e, B:7:0x0016), top: B:26:0x0001, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045 A[Catch: all -> 0x001c, TryCatch #1 {all -> 0x001c, blocks: (B:3:0x0001, B:5:0x000e, B:18:0x0045, B:19:0x0053, B:16:0x0026, B:11:0x001b, B:14:0x001e, B:7:0x0016), top: B:26:0x0001, inners: #0 }] */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized java.lang.String m5410() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = com.ironsource.adqualitysdk.sdk.i.bg.f770     // Catch: java.lang.Throwable -> L1c
            int r0 = r0 + 59
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.bg.f771 = r1     // Catch: java.lang.Throwable -> L1c
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L1e
            java.lang.String r0 = r4.f774     // Catch: java.lang.Throwable -> L1c
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L1c
            r2 = 49
            int r2 = r2 / r1
            if (r0 != 0) goto L45
            goto L26
        L1a:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L1c
        L1c:
            r0 = move-exception
            goto L57
        L1e:
            java.lang.String r0 = r4.f774     // Catch: java.lang.Throwable -> L1c
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L1c
            if (r0 != 0) goto L45
        L26:
            java.lang.String r0 = r4.f774     // Catch: java.lang.Throwable -> L1c
            java.lang.String r2 = "\n\u0013\u0011\u0012\u0013\r®"
            int r3 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch: java.lang.Throwable -> L1c
            int r3 = r3 + 7
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch: java.lang.Throwable -> L1c
            int r1 = r1 + 106
            byte r1 = (byte) r1     // Catch: java.lang.Throwable -> L1c
            java.lang.String r1 = m5397(r2, r3, r1)     // Catch: java.lang.Throwable -> L1c
            java.lang.String r1 = r1.intern()     // Catch: java.lang.Throwable -> L1c
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Throwable -> L1c
            if (r0 == 0) goto L53
        L45:
            java.lang.String r0 = r4.mo5352()     // Catch: java.lang.Throwable -> L1c
            r4.f774 = r0     // Catch: java.lang.Throwable -> L1c
            int r0 = com.ironsource.adqualitysdk.sdk.i.bg.f770     // Catch: java.lang.Throwable -> L1c
            int r0 = r0 + 25
            int r0 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.bg.f771 = r0     // Catch: java.lang.Throwable -> L1c
        L53:
            java.lang.String r0 = r4.f774     // Catch: java.lang.Throwable -> L1c
            monitor-exit(r4)
            return r0
        L57:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L1c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bg.m5410():java.lang.String");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Class m5405(String str) {
        try {
            if (!Prode.m4831()) {
                f771 = (f770 + 27) % 128;
                return m5399(str, false);
            }
            Class clsMo5351 = mo5351(str);
            int i10 = f770 + 3;
            f771 = i10 % 128;
            if (i10 % 2 != 0) {
                return clsMo5351;
            }
            throw null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m5404(String str) {
        int i10 = f770;
        this.f773 = str;
        f771 = (i10 + 3) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m5397(String str, int i10, byte b10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (g.f2124) {
            try {
                char[] cArr2 = f772;
                char c10 = f768;
                char[] cArr3 = new char[i10];
                if (i10 % 2 != 0) {
                    i10--;
                    cArr3[i10] = (char) (cArr[i10] - b10);
                }
                if (i10 > 1) {
                    g.f2130 = 0;
                    while (true) {
                        int i11 = g.f2130;
                        if (i11 >= i10) {
                            break;
                        }
                        g.f2127 = cArr[i11];
                        g.f2128 = cArr[g.f2130 + 1];
                        if (g.f2127 == g.f2128) {
                            cArr3[g.f2130] = (char) (g.f2127 - b10);
                            cArr3[g.f2130 + 1] = (char) (g.f2128 - b10);
                        } else {
                            g.f2129 = g.f2127 / c10;
                            g.f2125 = g.f2127 % c10;
                            g.f2131 = g.f2128 / c10;
                            g.f2126 = g.f2128 % c10;
                            if (g.f2125 == g.f2126) {
                                g.f2129 = ((g.f2129 + c10) - 1) % c10;
                                g.f2131 = ((g.f2131 + c10) - 1) % c10;
                                int i12 = (g.f2129 * c10) + g.f2125;
                                int i13 = (g.f2131 * c10) + g.f2126;
                                int i14 = g.f2130;
                                cArr3[i14] = cArr2[i12];
                                cArr3[i14 + 1] = cArr2[i13];
                            } else if (g.f2129 == g.f2131) {
                                g.f2125 = ((g.f2125 + c10) - 1) % c10;
                                g.f2126 = ((g.f2126 + c10) - 1) % c10;
                                int i15 = (g.f2129 * c10) + g.f2125;
                                int i16 = (g.f2131 * c10) + g.f2126;
                                int i17 = g.f2130;
                                cArr3[i17] = cArr2[i15];
                                cArr3[i17 + 1] = cArr2[i16];
                            } else {
                                int i18 = (g.f2129 * c10) + g.f2126;
                                int i19 = (g.f2131 * c10) + g.f2125;
                                int i20 = g.f2130;
                                cArr3[i20] = cArr2[i18];
                                cArr3[i20 + 1] = cArr2[i19];
                            }
                        }
                        g.f2130 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01af  */
    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.Class m5399(java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.bg.m5399(java.lang.String, boolean):java.lang.Class");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m5401(String str, int i10, boolean z10, int i11, int i12) {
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
                    cArr2[i14] = (char) (cArr2[i14] - f769);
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

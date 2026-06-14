package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Process;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class iz extends BroadcastReceiver {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f2639 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2640 = 1;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String f2641;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static int[] f2642;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private Context f2643;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f2644 = false;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Set<ir> f2645 = new HashSet();

    static {
        m7150();
        f2641 = m7156(new int[]{362797196, 488831885, 1718551964, 443239504, 1648586575, -1413239408, 498136272, -193080415, -2016260759, 159357696}, ImageFormat.getBitsPerPixel(0) + 21).intern();
        f2640 = (f2639 + 41) % 128;
    }

    public iz(Context context) {
        this.f2643 = context.getApplicationContext();
        k.m7391(f2641, m7156(new int[]{1664787886, -844200772, -931031075, 1840107010, 2012046161, 249695215, -1650946383, 1442285602, -1026196197, -741222029, -2075273936, 333229508, 1765894170, 727977005, 604621343, -254883052}, 30 - (ViewConfiguration.getDoubleTapTimeout() >> 16)).intern());
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(m7156(new int[]{1080192435, -1287715042, -596456046, 1772665126, 874187812, 1530028183, 547517435, -1449192500, 1370044797, -2036907579, -1491855480, -1846153906, 1252554326, -907114717, 823888907, -1058888307, -1728032597, -1578615882}, 36 - (Process.myTid() >> 22)).intern());
        this.f2643.registerReceiver(this, intentFilter);
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    static void m7150() {
        f2642 = new int[]{1411628438, 170451101, -967764136, -1258198381, 2072212863, 1731955302, -278694664, 1004264437, -1645303761, 1031183594, 1538137841, 1476865105, -84021536, -1641920999, -1595734604, 279220407, -54589078, -279515496};
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private synchronized Set<ir> m7151() {
        HashSet hashSet;
        hashSet = new HashSet(this.f2645);
        f2639 = (f2640 + 109) % 128;
        return hashSet;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    static /* synthetic */ String m7153() {
        String str;
        int i10 = f2640;
        int i11 = i10 + 95;
        f2639 = i11 % 128;
        if (i11 % 2 != 0) {
            str = f2641;
            int i12 = 34 / 0;
        } else {
            str = f2641;
        }
        int i13 = i10 + 69;
        f2639 = i13 % 128;
        if (i13 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m7157(iz izVar, boolean z10) {
        int i10 = f2639 + 51;
        f2640 = i10 % 128;
        int i11 = i10 % 2;
        izVar.m7152(z10);
        if (i11 == 0) {
            throw null;
        }
        f2640 = (f2639 + 81) % 128;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, final Intent intent) {
        t.m7586(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iz.4

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f2646 = 1;

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static long f2647 = -39966568424095470L;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int f2648;

            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                f2646 = (f2648 + 105) % 128;
                try {
                    if (intent.getAction().equals(m7165("蟕螴ⷵₚ\uec89Ꙑꋚ\ue514菲\ue8c6Ꚓ\ue100輫\ue432\uaa5a\uedb8譮\ue070금\uf630雛ﾄ뎑\uf248鋳\ufbca띕ﺚ鸬\uf761묇\ufae2驴\uf2a0胅윶ꗔ컩蒹썣", (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())) {
                        k.m7402(iz.m7153(), m7165("ព៘瑩⦨㣙퓓꯸鞒Ꮁ㲆꾯鎍ὥっꍲ齻ᬫ㐧꜠蒴ۀ⯵몘胼˞⾷빌谬่⌋눙", ViewConfiguration.getPressedStateDuration() >> 16).intern());
                        if (intent.getBooleanExtra(m7165("\u009cò\ufaec澔㮑ᝤ\uedf3吽Һ㿘\ue99d偹ࡸ㌧\ue556峋ర㝿", View.resolveSizeAndState(0, 0, 0)).intern(), false)) {
                            k.m7402(iz.m7153(), m7165("䨢䩶쪙쉨\u0be3\u0e6e䀩䴪丏\u0fe4䑷䤰䋜͔䣼䗆䚟܇䳣帏孰ᣀ儌婛弥\u1c8d喊嚕叱ု姕勾垳ᗧ戍", ViewConfiguration.getMaximumDrawingCacheSize() >> 24).intern());
                            t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iz.4.2
                                @Override // com.ironsource.adqualitysdk.sdk.i.it
                                /* JADX INFO: renamed from: ｋ */
                                public final void mo4866() {
                                    iz.this.m7160();
                                    iz.m7157(iz.this, false);
                                }
                            });
                            return;
                        } else {
                            if (iz.m7158(iz.this, context)) {
                                t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iz.4.1
                                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                                    /* JADX INFO: renamed from: ｋ */
                                    public final void mo4866() {
                                        iz.m7157(iz.this, true);
                                        iz.this.m7162();
                                    }
                                });
                                return;
                            }
                            t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.iz.4.5
                                @Override // com.ironsource.adqualitysdk.sdk.i.it
                                /* JADX INFO: renamed from: ｋ */
                                public final void mo4866() {
                                    iz.m7157(iz.this, false);
                                    iz.this.m7160();
                                }
                            });
                        }
                    }
                    int i10 = f2646 + 93;
                    f2648 = i10 % 128;
                    if (i10 % 2 != 0) {
                        throw null;
                    }
                } catch (Exception e10) {
                    jz.m7384(iz.m7153(), m7165("넹논셥㢴\u0005혌뫢镕딃П뺱鄜릉ࢨ뉮鶘분೬똭虫ꁯጲ", ExpandableListView.getPackedPositionGroup(0L)).intern(), e10, false);
                }
            }

            /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
            private static String m7165(String str, int i10) {
                String str2;
                Object charArray = str;
                if (str != null) {
                    charArray = str.toCharArray();
                }
                char[] cArr = (char[]) charArray;
                synchronized (h.f2260) {
                    try {
                        char[] cArrM6828 = h.m6828(f2647, cArr, i10);
                        h.f2262 = 4;
                        while (true) {
                            int i11 = h.f2262;
                            if (i11 < cArrM6828.length) {
                                h.f2261 = i11 - 4;
                                cArrM6828[h.f2262] = (char) (((long) (cArrM6828[r1] ^ cArrM6828[r1 % 4])) ^ (((long) h.f2261) * f2647));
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
        });
        int i10 = f2640 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE;
        f2639 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7159() {
        f2639 = (f2640 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        this.f2643.unregisterReceiver(this);
        f2639 = (f2640 + 77) % 128;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m7160() {
        f2640 = (f2639 + 11) % 128;
        Iterator<ir> it = m7151().iterator();
        while (it.hasNext()) {
            f2639 = (f2640 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
            it.next();
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized void m7163(ir irVar) {
        f2639 = (f2640 + 37) % 128;
        this.f2645.remove(irVar);
        int i10 = f2639 + 89;
        f2640 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 47 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ boolean m7158(iz izVar, Context context) {
        int i10 = f2640 + 69;
        f2639 = i10 % 128;
        if (i10 % 2 == 0) {
            return m7154(context);
        }
        m7154(context);
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized void m7161(ir irVar) {
        int i10 = f2639 + 27;
        f2640 = i10 % 128;
        if (i10 % 2 == 0) {
            this.f2645.add(irVar);
            throw null;
        }
        this.f2645.add(irVar);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m7162() {
        f2639 = (f2640 + 85) % 128;
        Iterator<ir> it = m7151().iterator();
        int i10 = f2639 + 29;
        while (true) {
            f2640 = i10 % 128;
            if (!it.hasNext()) {
                return;
            }
            f2639 = (f2640 + 105) % 128;
            it.next().mo4975();
            i10 = f2639 + 95;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized boolean m7164() {
        boolean z10;
        int i10 = f2640;
        z10 = this.f2644;
        int i11 = i10 + 11;
        f2639 = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private synchronized void m7152(boolean z10) {
        int i10 = f2640 + 13;
        f2639 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f2644 = z10;
            throw null;
        }
        this.f2644 = z10;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static NetworkInfo m7155(Context context) {
        int i10 = f2639 + 31;
        f2640 = i10 % 128;
        if (i10 % 2 == 0) {
            throw null;
        }
        if (context == null) {
            return null;
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService(m7156(new int[]{547517435, -1449192500, -2100034959, 2096910065, 1930498766, -140682540}, 12 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern())).getActiveNetworkInfo();
        int i11 = f2640 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f2639 = i11 % 128;
        if (i11 % 2 == 0) {
            return activeNetworkInfo;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7156(int[] iArr, int i10) {
        String str;
        synchronized (e.f1914) {
            try {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) f2642.clone();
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static boolean m7154(Context context) {
        int i10 = f2640 + 57;
        f2639 = i10 % 128;
        if (i10 % 2 == 0) {
            NetworkInfo networkInfoM7155 = m7155(context);
            if (networkInfoM7155 != null && networkInfoM7155.isConnected()) {
                String str = f2641;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(m7156(new int[]{362797196, 488831885, 261834162, -145465963}, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 7).intern());
                sb2.append(networkInfoM7155.getTypeName());
                sb2.append(m7156(new int[]{527365867, -597807278, 164928740, -250524715, 300887988, 456985777}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 11).intern());
                k.m7402(str, sb2.toString());
                return true;
            }
            f2639 = (f2640 + 93) % 128;
            return false;
        }
        m7155(context);
        throw null;
    }
}

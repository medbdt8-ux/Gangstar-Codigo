package com.ironsource.adqualitysdk.sdk.i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ExpandableListView;
import com.ironsource.adqualitysdk.sdk.i.hc;
import com.ironsource.adqualitysdk.sdk.i.hd;
import com.ironsource.adqualitysdk.sdk.i.he;
import com.ironsource.adqualitysdk.sdk.i.hg;
import com.ironsource.adqualitysdk.sdk.i.hj;
import com.ironsource.adqualitysdk.sdk.i.hl;
import com.ironsource.adqualitysdk.sdk.i.kc;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class cw extends cy {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static int f1531 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f1534 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f1536 = 271;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f1537 = true;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static boolean f1538 = true;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f1539 = {340, 385, 382, 303, 370, 372, 368, 387, 376, 381, 374, 357, 390, 350, 338, 379, 378, 347, 386, 355, 388, 375, 348, 371, 351, 392, 383, 344, 373, 380, 354, 336, 337, 353, 389};

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static char f1532 = 20923;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static char f1533 = 21128;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private static char f1535 = 27110;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static char f1540 = 9803;

    /* JADX INFO: renamed from: 爫, reason: contains not printable characters */
    public static WebChromeClient m6383(List<Object> list) {
        int i10 = f1531 + 85;
        f1534 = i10 % 128;
        return ki.m7487((WebView) cy.m6435(list, i10 % 2 == 0 ? 1 : 0, WebView.class));
    }

    /* JADX INFO: renamed from: טּ, reason: contains not printable characters */
    public static WebViewClient m6384(List<Object> list) {
        f1531 = (f1534 + 91) % 128;
        WebViewClient webViewClientM7485 = ki.m7485((WebView) cy.m6435(list, 0, WebView.class));
        int i10 = f1531 + 87;
        f1534 = i10 % 128;
        if (i10 % 2 != 0) {
            return webViewClientM7485;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﭖ, reason: contains not printable characters */
    public static jp m6385(List<Object> list) {
        f1534 = (f1531 + 41) % 128;
        jp jpVarM7293 = jp.m7293((WebView) cy.m6435(list, 0, WebView.class), m6392("Ꙕ䣿♃信ᩝ듹錴\uf0ba域쭲", 9 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern());
        f1531 = (f1534 + 21) % 128;
        return jpVarM7293;
    }

    /* JADX INFO: renamed from: ﭴ, reason: contains not printable characters */
    public static boolean m6386(List<Object> list) {
        int i10 = f1534 + 65;
        f1531 = i10 % 128;
        int i11 = i10 % 2;
        boolean zM7445 = kc.m7445(cy.m6435(list, 0, Object.class));
        f1531 = (f1534 + 9) % 128;
        return zM7445;
    }

    /* JADX INFO: renamed from: ﭸ, reason: contains not printable characters */
    public static Object m6387(List<Object> list) {
        int i10 = f1531 + 23;
        f1534 = i10 % 128;
        int i11 = i10 % 2;
        ((jp) cy.m6435(list, 0, jp.class)).m7301();
        f1534 = (f1531 + 39) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﮉ, reason: contains not printable characters */
    public static Object m6388(List<Object> list) {
        hf hfVar = (hf) cy.m6435(list, 0, hf.class);
        if (hfVar == null) {
            int i10 = f1534 + 19;
            f1531 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 10 / 0;
            }
            return null;
        }
        int i12 = f1534 + 71;
        f1531 = i12 % 128;
        if (i12 % 2 == 0) {
            return hfVar.mo5358();
        }
        hfVar.mo5358();
        throw null;
    }

    /* JADX INFO: renamed from: ﮌ, reason: contains not printable characters */
    public static Object m6389(List<Object> list) {
        int i10 = f1534 + 93;
        f1531 = i10 % 128;
        ((jp) cy.m6435(list, i10 % 2 != 0 ? 1 : 0, jp.class)).m7298();
        return null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static View.OnTouchListener m6390(List<Object> list) {
        f1531 = (f1534 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
        View.OnTouchListener onTouchListenerM7328 = ju.m7328((View) cy.m6435(list, 0, View.class));
        f1534 = (f1531 + 47) % 128;
        return onTouchListenerM7328;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ List m6394(List list, Object[] objArr) {
        f1534 = (f1531 + 47) % 128;
        List<Object> listM6396 = m6396((List<Object>) list, objArr);
        int i10 = f1534 + 49;
        f1531 = i10 % 128;
        if (i10 % 2 == 0) {
            return listM6396;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Object m6395(List<Object> list) {
        f1534 = (f1531 + 93) % 128;
        ja.m7172().m7177((il) cy.m6435(list, 0, il.class));
        int i10 = f1531 + 59;
        f1534 = i10 % 128;
        if (i10 % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final Object m6399(final cq cqVar, List<Object> list, final ds dsVar) {
        try {
            final du duVar = (du) cy.m6435(list, 0, du.class);
            final List<Object> listM6433 = cy.m6433(list, 1);
            hj.c cVar = new hj.c() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.16
                @Override // com.ironsource.adqualitysdk.sdk.i.hj.c
                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                public final void mo6423(hj hjVar, MediaPlayer mediaPlayer) {
                    duVar.m6699(dsVar, cqVar, cw.m6394(listM6433, new Object[]{this, hjVar, mediaPlayer}));
                }
            };
            f1534 = (f1531 + Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE) % 128;
            return cVar;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6393(null, ExpandableListView.getPackedPositionChild(0L) + 128, null, "\u0082\u0086\u008a\u0086\u0088\u0093\u0089\u0092\u0086\u0088\u0086\u0090\u009b\u009e\u0083\u008f\u0091\u0086\u0086\u009f\u008a\u008e\u0082\u0086\u009a\u0087\u0090\u0099\u0087\u0089\u0098\u0086\u0097\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), e10);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0044 A[PHI: r0 r2
      0x0044: PHI (r0v8 android.media.MediaPlayer) = (r0v4 android.media.MediaPlayer), (r0v10 android.media.MediaPlayer) binds: [B:8:0x0036, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0044: PHI (r2v4 com.ironsource.adqualitysdk.sdk.i.hd$c) = (r2v2 com.ironsource.adqualitysdk.sdk.i.hd$c), (r2v6 com.ironsource.adqualitysdk.sdk.i.hd$c) binds: [B:8:0x0036, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038 A[PHI: r0 r2
      0x0038: PHI (r0v5 android.media.MediaPlayer) = (r0v4 android.media.MediaPlayer), (r0v10 android.media.MediaPlayer) binds: [B:8:0x0036, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r2v3 com.ironsource.adqualitysdk.sdk.i.hd$c) = (r2v2 com.ironsource.adqualitysdk.sdk.i.hd$c), (r2v6 com.ironsource.adqualitysdk.sdk.i.hd$c) binds: [B:8:0x0036, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6402(java.util.List<java.lang.Object> r7) {
        /*
            r6 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.cw.f1531
            int r0 = r0 + 25
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1534 = r1
            r1 = 2
            int r0 = r0 % r1
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.hd$c> r2 = com.ironsource.adqualitysdk.sdk.i.hd.c.class
            r3 = 0
            java.lang.Class<android.media.MediaPlayer> r4 = android.media.MediaPlayer.class
            r5 = 1
            if (r0 != 0) goto L26
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r7, r5, r4)
            android.media.MediaPlayer r0 = (android.media.MediaPlayer) r0
            java.lang.Object r2 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r7, r3, r2)
            com.ironsource.adqualitysdk.sdk.i.hd$c r2 = (com.ironsource.adqualitysdk.sdk.i.hd.c) r2
            r3 = 4
            boolean r7 = m6397(r7, r3)
            if (r7 == 0) goto L44
            goto L38
        L26:
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r7, r3, r4)
            android.media.MediaPlayer r0 = (android.media.MediaPlayer) r0
            java.lang.Object r2 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r7, r5, r2)
            com.ironsource.adqualitysdk.sdk.i.hd$c r2 = (com.ironsource.adqualitysdk.sdk.i.hd.c) r2
            boolean r7 = m6397(r7, r1)
            if (r7 == 0) goto L44
        L38:
            int r7 = com.ironsource.adqualitysdk.sdk.i.cw.f1534
            int r7 = r7 + 101
            int r7 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1531 = r7
            com.ironsource.adqualitysdk.sdk.i.ju.m7330(r0, r2)
            goto L4c
        L44:
            com.ironsource.adqualitysdk.sdk.i.cw$4 r7 = new com.ironsource.adqualitysdk.sdk.i.cw$4
            r7.<init>()
            com.ironsource.adqualitysdk.sdk.i.ju.m7330(r0, r7)
        L4c:
            int r7 = com.ironsource.adqualitysdk.sdk.i.cw.f1534
            int r7 = r7 + 81
            int r0 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1531 = r0
            int r7 = r7 % r1
            r0 = 0
            if (r7 != 0) goto L59
            return r0
        L59:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cw.m6402(java.util.List):java.lang.Object");
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final Object m6403(final cq cqVar, List<Object> list, final ds dsVar) {
        try {
            final du duVar = (du) cy.m6435(list, 0, du.class);
            final List<Object> listM6433 = cy.m6433(list, 1);
            final boolean zM6397 = m6397(list, 2);
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.1

                /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                private static int f1542 = 0;

                /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                private static int f1544 = 1;

                /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
                private static char[] f1543 = {'E', 19132, 38382, 57349, 11082, 30246, 49341, 3020, 22096, 41329, 60514, 13974, 33225, 52239, 5931, 25191, 44180, 63469, 16916, 36139, 55414, 8833, 28113, 47310, 825, 20077, 39064, 58335, 12006, 31027, 50262, 3794, 22953, 42208, 61231, 14915, 33948, 53155, 6836};

                /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
                private static long f1541 = 585329460196494030L;

                /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
                private static String m6416(int i10, char c10, int i11) {
                    String str;
                    synchronized (d.f1646) {
                        try {
                            char[] cArr = new char[i11];
                            d.f1647 = 0;
                            while (true) {
                                int i12 = d.f1647;
                                if (i12 < i11) {
                                    cArr[i12] = (char) ((((long) f1543[i10 + i12]) ^ (((long) i12) * f1541)) ^ ((long) c10));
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

                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                    try {
                        final List<Object> listM6394 = cw.m6394(listM6433, new Object[]{this, view, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), Integer.valueOf(i15), Integer.valueOf(i16), Integer.valueOf(i17)});
                        if (!zM6397) {
                            t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.1.3
                                @Override // com.ironsource.adqualitysdk.sdk.i.it
                                /* JADX INFO: renamed from: ｋ */
                                public final void mo4866() {
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    duVar.m6699(dsVar, cqVar, listM6394);
                                }
                            });
                            return;
                        }
                        f1544 = (f1542 + 55) % 128;
                        duVar.m6699(dsVar, cqVar, listM6394);
                        int i18 = f1544 + 3;
                        f1542 = i18 % 128;
                        if (i18 % 2 != 0) {
                            int i19 = 7 / 0;
                        }
                    } catch (Throwable th) {
                        String strM6274 = cqVar.m6274();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m6416(View.resolveSizeAndState(0, 0, 0), (char) (ViewConfiguration.getPressedStateDuration() >> 16), 39 - (ViewConfiguration.getScrollDefaultDelay() >> 16)).intern());
                        sb2.append(duVar.m6698());
                        co.m6212(strM6274, sb2.toString(), th);
                    }
                }
            };
            int i10 = f1534 + 99;
            f1531 = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 27 / 0;
            }
            return onLayoutChangeListener;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6392("\udcfe⌭蓚㆖\uf712Ắ朘䇈㮿\uef2a⬙喙鉘畁빌㮣靭컞䉕蝻⹜\ud986㞒볈ퟛ驫鉘畁㗓᧙\ue457䆝܍鱾ઌ଼䉤\udcb1", 37 - View.MeasureSpec.makeMeasureSpec(0, 0)).intern(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final Object m6406(final cq cqVar, List<Object> list, final ds dsVar) {
        try {
            final du duVar = (du) cy.m6435(list, 0, du.class);
            final du duVar2 = (du) cy.m6435(list, 1, du.class);
            final List<Object> listM6433 = cy.m6433(list, 2);
            final boolean zM6397 = m6397(list, 3);
            View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.2

                /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
                private static int f1594 = 1;

                /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
                private static char[] f1595 = {'S', 201, 235, 237, 245, 247, 242, 203, 208, 242, 240, 240, 243, 250, 245, 225, 223, 237, 241, 238, 235, 220, 219, 243, 241, 241, 234, 228, 236, 233, 241, 251, 225, 222, 229, 190, 206, 242, 203, 208, 247, 247, 249, 226};

                /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
                private static int f1596;

                /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
                private void m6425(final du duVar3, View view) {
                    f1596 = (f1594 + 57) % 128;
                    try {
                        final List<Object> listM6394 = cw.m6394(listM6433, new Object[]{this, view});
                        if (!zM6397) {
                            t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.2.1
                                @Override // com.ironsource.adqualitysdk.sdk.i.it
                                /* JADX INFO: renamed from: ｋ */
                                public final void mo4866() {
                                    du duVar4 = duVar3;
                                    AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                    duVar4.m6699(dsVar, cqVar, listM6394);
                                }
                            });
                            return;
                        }
                        f1594 = (f1596 + Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) % 128;
                        duVar3.m6699(dsVar, cqVar, listM6394);
                        f1596 = (f1594 + 87) % 128;
                    } catch (Throwable th) {
                        String strM6274 = cqVar.m6274();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(m6426(new int[]{0, 44, 135, 0}, "\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001", true).intern());
                        sb2.append(duVar3.m6698());
                        co.m6212(strM6274, sb2.toString(), th);
                    }
                }

                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                private static String m6426(int[] iArr, String str, boolean z10) throws UnsupportedEncodingException {
                    String str2;
                    Object bytes = str;
                    if (str != null) {
                        bytes = str.getBytes("ISO-8859-1");
                    }
                    byte[] bArr = (byte[]) bytes;
                    synchronized (i.f2431) {
                        try {
                            int i10 = iArr[0];
                            int i11 = iArr[1];
                            int i12 = iArr[2];
                            int i13 = iArr[3];
                            char[] cArr = new char[i11];
                            System.arraycopy(f1595, i10, cArr, 0, i11);
                            if (bArr != null) {
                                char[] cArr2 = new char[i11];
                                i.f2430 = 0;
                                char c10 = 0;
                                while (true) {
                                    int i14 = i.f2430;
                                    if (i14 >= i11) {
                                        break;
                                    }
                                    if (bArr[i14] == 1) {
                                        cArr2[i14] = (char) (((cArr[i14] << 1) + 1) - c10);
                                    } else {
                                        cArr2[i14] = (char) ((cArr[i14] << 1) - c10);
                                    }
                                    c10 = cArr2[i14];
                                    i.f2430 = i14 + 1;
                                }
                                cArr = cArr2;
                            }
                            if (i13 > 0) {
                                char[] cArr3 = new char[i11];
                                System.arraycopy(cArr, 0, cArr3, 0, i11);
                                int i15 = i11 - i13;
                                System.arraycopy(cArr3, 0, cArr, i15, i13);
                                System.arraycopy(cArr3, i13, cArr, 0, i15);
                            }
                            if (z10) {
                                char[] cArr4 = new char[i11];
                                i.f2430 = 0;
                                while (true) {
                                    int i16 = i.f2430;
                                    if (i16 >= i11) {
                                        break;
                                    }
                                    cArr4[i16] = cArr[(i11 - i16) - 1];
                                    i.f2430 = i16 + 1;
                                }
                                cArr = cArr4;
                            }
                            if (i12 > 0) {
                                i.f2430 = 0;
                                while (true) {
                                    int i17 = i.f2430;
                                    if (i17 >= i11) {
                                        break;
                                    }
                                    cArr[i17] = (char) (cArr[i17] - iArr[2]);
                                    i.f2430 = i17 + 1;
                                }
                            }
                            str2 = new String(cArr);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return str2;
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View view) {
                    int i10 = f1596 + 75;
                    f1594 = i10 % 128;
                    if (i10 % 2 == 0) {
                        m6425(duVar, view);
                        throw null;
                    }
                    m6425(duVar, view);
                    f1594 = (f1596 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View view) {
                    int i10 = f1594 + 61;
                    f1596 = i10 % 128;
                    if (i10 % 2 == 0) {
                        m6425(duVar2, view);
                    } else {
                        m6425(duVar2, view);
                        throw null;
                    }
                }
            };
            int i10 = f1531 + 77;
            f1534 = i10 % 128;
            if (i10 % 2 != 0) {
                return onAttachStateChangeListener;
            }
            throw null;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6393(null, TextUtils.lastIndexOf("", '0', 0) + 128, null, "\u0082\u0086\u008a\u0086\u0088\u0093\u0089\u0092\u0086\u008b\u008a\u0087\u0096\u008f\u0086\u0088\u0087\u0088\u009f\u0096\u0085\u0087\u0088\u0088 \u008a\u008e\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), e10);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0046, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.ju.m7335(r0, new com.ironsource.adqualitysdk.sdk.i.cw.AnonymousClass13());
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004e, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0024, code lost:
    
        if ((!m6397(r7, 4)) != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0038, code lost:
    
        if (m6397(r7, 2) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003a, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.ju.m7335(r0, r1);
        com.ironsource.adqualitysdk.sdk.i.cw.f1531 = (com.ironsource.adqualitysdk.sdk.i.cw.f1534 + 5) % 128;
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6409(java.util.List<java.lang.Object> r7) {
        /*
            r6 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.cw.f1534
            int r0 = r0 + 95
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1531 = r1
            r1 = 2
            int r0 = r0 % r1
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.he$b> r2 = com.ironsource.adqualitysdk.sdk.i.he.b.class
            java.lang.Class<android.view.View> r3 = android.view.View.class
            r4 = 0
            r5 = 1
            if (r0 == 0) goto L27
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r7, r5, r3)
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r7, r4, r2)
            com.ironsource.adqualitysdk.sdk.i.he$b r1 = (com.ironsource.adqualitysdk.sdk.i.he.b) r1
            r2 = 4
            boolean r7 = m6397(r7, r2)
            r7 = r7 ^ r5
            if (r7 == r5) goto L46
            goto L3a
        L27:
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r7, r4, r3)
            android.view.View r0 = (android.view.View) r0
            java.lang.Object r2 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r7, r5, r2)
            com.ironsource.adqualitysdk.sdk.i.he$b r2 = (com.ironsource.adqualitysdk.sdk.i.he.b) r2
            boolean r7 = m6397(r7, r1)
            r1 = r2
            if (r7 == 0) goto L46
        L3a:
            com.ironsource.adqualitysdk.sdk.i.ju.m7335(r0, r1)
            int r7 = com.ironsource.adqualitysdk.sdk.i.cw.f1534
            int r7 = r7 + 5
            int r7 = r7 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1531 = r7
            goto L4e
        L46:
            com.ironsource.adqualitysdk.sdk.i.cw$13 r7 = new com.ironsource.adqualitysdk.sdk.i.cw$13
            r7.<init>()
            com.ironsource.adqualitysdk.sdk.i.ju.m7335(r0, r7)
        L4e:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cw.m6409(java.util.List):java.lang.Object");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object m6412(final cq cqVar, List<Object> list, final ds dsVar) {
        try {
            final du duVar = (du) cy.m6435(list, 0, du.class);
            final List<Object> listM6433 = cy.m6433(list, 1);
            hl.b bVar = new hl.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.14
                @Override // com.ironsource.adqualitysdk.sdk.i.hl.b
                /* JADX INFO: renamed from: ﾒ */
                public final boolean mo6420(hl hlVar, View view, MotionEvent motionEvent) {
                    return duVar.m6699(dsVar, cqVar, cw.m6394(listM6433, new Object[]{this, hlVar, view, motionEvent})).m6631();
                }
            };
            f1534 = (f1531 + 71) % 128;
            return bVar;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6393(null, (Process.myTid() >> 22) + 127, null, "\u0082\u0086\u008a\u0086\u0088\u0093\u0089\u0092\u0096\u0085\u0095\u0083\u0094\u008a\u008e\u008d\u0086\u0089\u008c\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final il m6414(final cq cqVar, List<Object> list, final ds dsVar) {
        final du duVar = (du) cy.m6435(list, 0, du.class);
        final ArrayList arrayList = new ArrayList();
        if (list.size() > 1) {
            f1534 = (f1531 + Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) % 128;
            arrayList.addAll((Collection) cy.m6435(list, 1, List.class));
        }
        if (duVar == null) {
            return null;
        }
        il ilVar = new il() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.5
            @Override // com.ironsource.adqualitysdk.sdk.i.il
            /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
            public final void mo6427() {
                arrayList.add(0, this);
                duVar.m6699(dsVar, cqVar, arrayList);
                arrayList.remove(0);
            }
        };
        f1531 = (f1534 + 41) % 128;
        return ilVar;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Object m6391(List<Object> list) {
        int i10 = f1531 + 39;
        f1534 = i10 % 128;
        ja.m7172().m7179((il) cy.m6435(list, i10 % 2 == 0 ? 1 : 0, il.class));
        return null;
    }

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public final Object m6405(final cq cqVar, List<Object> list, final ds dsVar) {
        try {
            final du duVar = (du) cy.m6435(list, 0, du.class);
            final List<Object> listM6433 = cy.m6433(list, 1);
            hc.c cVar = new hc.c() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.17
                @Override // com.ironsource.adqualitysdk.sdk.i.hc.c
                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final void mo6424(hc hcVar, MediaPlayer mediaPlayer) {
                    duVar.m6699(dsVar, cqVar, cw.m6394(listM6433, new Object[]{this, hcVar, mediaPlayer}));
                }
            };
            f1534 = (f1531 + 39) % 128;
            return cVar;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6393(null, 127 - TextUtils.indexOf("", ""), null, "\u0082\u0086\u008a\u0086\u0088\u0093\u0089\u0092\u008a\u0083\u0089\u0088\u0086\u0090\u009b\u009e\u0083\u008f\u008a\u008e\u0082\u0086\u009a\u0087\u0090\u0099\u0087\u0089\u0098\u0086\u0097\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final Object m6410(final cq cqVar, List<Object> list, final ds dsVar) {
        try {
            final du duVar = (du) cy.m6435(list, 0, du.class);
            final List<Object> listM6433 = cy.m6433(list, 1);
            he.b bVar = new he.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.7
                @Override // com.ironsource.adqualitysdk.sdk.i.he.b
                /* JADX INFO: renamed from: ﻐ */
                public final void mo6421(he heVar, View view) {
                    duVar.m6699(dsVar, cqVar, cw.m6394(listM6433, new Object[]{this, heVar, view}));
                }
            };
            int i10 = f1531 + 57;
            f1534 = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 95 / 0;
            }
            return bVar;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6393(null, KeyEvent.keyCodeFromString("") + 127, null, "\u0082\u0086\u008a\u0086\u0088\u0093\u0089\u0092\u0091\u0085\u0089\u0090\u008f\u008a\u008e\u008d\u0086\u0089\u008c\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final Object m6411(final cq cqVar, List<Object> list, final ds dsVar) {
        try {
            final du duVar = (du) cy.m6435(list, 0, du.class);
            final List<Object> listM6433 = cy.m6433(list, 1);
            hd.c cVar = new hd.c() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.11
                @Override // com.ironsource.adqualitysdk.sdk.i.hd.c
                /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
                public final void mo6419(hd hdVar, MediaPlayer mediaPlayer) {
                    duVar.m6699(dsVar, cqVar, cw.m6394(listM6433, new Object[]{this, hdVar, mediaPlayer}));
                }
            };
            f1531 = (f1534 + 111) % 128;
            return cVar;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6393(null, (ViewConfiguration.getScrollBarSize() >> 8) + 127, null, "\u0082\u0086\u008a\u0086\u0088\u0093\u0089\u0092\u0098\u0086\u0082\u0087\u009b\u0086\u0082\u0099\u008a\u008e\u0082\u0086\u009a\u0087\u0090\u0099\u0087\u0089\u0098\u0086\u0097\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), e10);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c A[PHI: r0 r2
      0x003c: PHI (r0v8 android.media.MediaPlayer) = (r0v4 android.media.MediaPlayer), (r0v10 android.media.MediaPlayer) binds: [B:8:0x0036, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r2v4 com.ironsource.adqualitysdk.sdk.i.hc$c) = (r2v2 com.ironsource.adqualitysdk.sdk.i.hc$c), (r2v6 com.ironsource.adqualitysdk.sdk.i.hc$c) binds: [B:8:0x0036, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038 A[PHI: r0 r2
      0x0038: PHI (r0v5 android.media.MediaPlayer) = (r0v4 android.media.MediaPlayer), (r0v10 android.media.MediaPlayer) binds: [B:8:0x0036, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0038: PHI (r2v3 com.ironsource.adqualitysdk.sdk.i.hc$c) = (r2v2 com.ironsource.adqualitysdk.sdk.i.hc$c), (r2v6 com.ironsource.adqualitysdk.sdk.i.hc$c) binds: [B:8:0x0036, B:5:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6400(java.util.List<java.lang.Object> r6) {
        /*
            r5 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.cw.f1531
            int r0 = r0 + 67
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1534 = r1
            r1 = 2
            int r0 = r0 % r1
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.hc$c> r2 = com.ironsource.adqualitysdk.sdk.i.hc.c.class
            java.lang.Class<android.media.MediaPlayer> r3 = android.media.MediaPlayer.class
            r4 = 0
            if (r0 != 0) goto L25
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r6, r4, r3)
            android.media.MediaPlayer r0 = (android.media.MediaPlayer) r0
            java.lang.Object r2 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r6, r4, r2)
            com.ironsource.adqualitysdk.sdk.i.hc$c r2 = (com.ironsource.adqualitysdk.sdk.i.hc.c) r2
            r3 = 3
            boolean r6 = m6397(r6, r3)
            if (r6 == 0) goto L3c
            goto L38
        L25:
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r6, r4, r3)
            android.media.MediaPlayer r0 = (android.media.MediaPlayer) r0
            r3 = 1
            java.lang.Object r2 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r6, r3, r2)
            com.ironsource.adqualitysdk.sdk.i.hc$c r2 = (com.ironsource.adqualitysdk.sdk.i.hc.c) r2
            boolean r6 = m6397(r6, r1)
            if (r6 == 0) goto L3c
        L38:
            com.ironsource.adqualitysdk.sdk.i.ju.m7337(r0, r2)
            goto L4c
        L3c:
            com.ironsource.adqualitysdk.sdk.i.cw$8 r6 = new com.ironsource.adqualitysdk.sdk.i.cw$8
            r6.<init>()
            com.ironsource.adqualitysdk.sdk.i.ju.m7337(r0, r6)
            int r6 = com.ironsource.adqualitysdk.sdk.i.cw.f1534
            int r6 = r6 + 9
            int r6 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1531 = r6
        L4c:
            int r6 = com.ironsource.adqualitysdk.sdk.i.cw.f1531
            int r6 = r6 + 79
            int r0 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1534 = r0
            int r6 = r6 % r1
            r0 = 0
            if (r6 != 0) goto L5b
            r6 = 69
            int r6 = r6 / r4
        L5b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cw.m6400(java.util.List):java.lang.Object");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final Object m6413(List<Object> list) {
        View view = (View) cy.m6435(list, 0, View.class);
        final hl.b bVar = (hl.b) cy.m6435(list, 1, hl.b.class);
        if (m6397(list, 2)) {
            ju.m7326(view, bVar);
            f1531 = (f1534 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE) % 128;
        } else {
            ju.m7326(view, new hl.b() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.12
                @Override // com.ironsource.adqualitysdk.sdk.i.hl.b
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final boolean mo6420(final hl hlVar, final View view2, final MotionEvent motionEvent) {
                    t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.12.2
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            bVar.mo6420(hlVar, view2, motionEvent);
                        }
                    });
                    return false;
                }
            });
        }
        int i10 = f1534 + 49;
        f1531 = i10 % 128;
        if (i10 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004a, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.ju.m7338(r0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004d, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0022, code lost:
    
        if (m6397(r6, 5) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0037, code lost:
    
        if (m6397(r6, 2) != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        com.ironsource.adqualitysdk.sdk.i.ju.m7338(r0, new com.ironsource.adqualitysdk.sdk.i.cw.AnonymousClass9());
        com.ironsource.adqualitysdk.sdk.i.cw.f1534 = (com.ironsource.adqualitysdk.sdk.i.cw.f1531 + 81) % 128;
     */
    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6404(java.util.List<java.lang.Object> r6) {
        /*
            r5 = this;
            int r0 = com.ironsource.adqualitysdk.sdk.i.cw.f1534
            int r0 = r0 + 123
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1531 = r1
            r1 = 2
            int r0 = r0 % r1
            java.lang.Class<com.ironsource.adqualitysdk.sdk.i.hg$a> r2 = com.ironsource.adqualitysdk.sdk.i.hg.a.class
            java.lang.Class<android.media.MediaPlayer> r3 = android.media.MediaPlayer.class
            r4 = 1
            if (r0 == 0) goto L25
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r6, r4, r3)
            android.media.MediaPlayer r0 = (android.media.MediaPlayer) r0
            java.lang.Object r1 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r6, r4, r2)
            com.ironsource.adqualitysdk.sdk.i.hg$a r1 = (com.ironsource.adqualitysdk.sdk.i.hg.a) r1
            r2 = 5
            boolean r6 = m6397(r6, r2)
            if (r6 == 0) goto L39
            goto L4a
        L25:
            r0 = 0
            java.lang.Object r0 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r6, r0, r3)
            android.media.MediaPlayer r0 = (android.media.MediaPlayer) r0
            java.lang.Object r2 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r6, r4, r2)
            com.ironsource.adqualitysdk.sdk.i.hg$a r2 = (com.ironsource.adqualitysdk.sdk.i.hg.a) r2
            boolean r6 = m6397(r6, r1)
            r1 = r2
            if (r6 == r4) goto L4a
        L39:
            com.ironsource.adqualitysdk.sdk.i.cw$9 r6 = new com.ironsource.adqualitysdk.sdk.i.cw$9
            r6.<init>()
            com.ironsource.adqualitysdk.sdk.i.ju.m7338(r0, r6)
            int r6 = com.ironsource.adqualitysdk.sdk.i.cw.f1531
            int r6 = r6 + 81
            int r6 = r6 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1534 = r6
            goto L4d
        L4a:
            com.ironsource.adqualitysdk.sdk.i.ju.m7338(r0, r1)
        L4d:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cw.m6404(java.util.List):java.lang.Object");
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static View.OnClickListener m6398(List<Object> list) {
        f1531 = (f1534 + 99) % 128;
        View.OnClickListener onClickListenerM7324 = ju.m7324((View) cy.m6435(list, 0, View.class));
        int i10 = f1531 + 71;
        f1534 = i10 % 128;
        if (i10 % 2 != 0) {
            return onClickListenerM7324;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public final Object m6407(List<Object> list) {
        f1534 = (f1531 + 15) % 128;
        MediaPlayer mediaPlayer = (MediaPlayer) cy.m6435(list, 0, MediaPlayer.class);
        final hj.c cVar = (hj.c) cy.m6435(list, 1, hj.c.class);
        if (m6397(list, 2)) {
            f1534 = (f1531 + 105) % 128;
            ju.m7331(mediaPlayer, cVar);
            return null;
        }
        ju.m7331(mediaPlayer, new hj.c() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.3
            @Override // com.ironsource.adqualitysdk.sdk.i.hj.c
            /* JADX INFO: renamed from: ｋ */
            public final void mo6423(final hj hjVar, final MediaPlayer mediaPlayer2) {
                t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.3.1
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        cVar.mo6423(hjVar, mediaPlayer2);
                    }
                });
            }
        });
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6393(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f1539;
                int i11 = f1536;
                if (f1537) {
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
                if (f1538) {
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

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static List<Object> m6396(List<Object> list, Object... objArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(objArr));
        if (list != null) {
            int i10 = f1531 + 33;
            f1534 = i10 % 128;
            if (i10 % 2 == 0) {
                arrayList.addAll(list);
                throw null;
            }
            arrayList.addAll(list);
        }
        int i11 = f1534 + 49;
        f1531 = i11 % 128;
        if (i11 % 2 == 0) {
            return arrayList;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final Object m6408(final cq cqVar, List<Object> list, final ds dsVar) {
        try {
            final du duVar = (du) cy.m6435(list, 0, du.class);
            final List<Object> listM6433 = cy.m6433(list, 1);
            hg.a aVar = new hg.a() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.15
                @Override // com.ironsource.adqualitysdk.sdk.i.hg.a
                /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
                public final boolean mo6422(hg hgVar, MediaPlayer mediaPlayer, int i10, int i11) {
                    return duVar.m6699(dsVar, cqVar, cw.m6394(listM6433, new Object[]{this, hgVar, mediaPlayer, Integer.valueOf(i10), Integer.valueOf(i11)})).m6631();
                }
            };
            int i10 = f1531 + 41;
            f1534 = i10 % 128;
            if (i10 % 2 != 0) {
                return aVar;
            }
            throw null;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6393(null, 127 - (ViewConfiguration.getWindowTouchSlop() >> 8), null, "\u0082\u0086\u008a\u0086\u0088\u0093\u0089\u0092\u0083\u009d\u008a\u009c\u008a\u008e\u0082\u0086\u009a\u0087\u0090\u0099\u0087\u0089\u0098\u0086\u0097\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Object m6415(final cq cqVar, List<Object> list) {
        final String simpleName;
        final boolean zBooleanValue = false;
        Class cls = (Class) cy.m6435(list, 0, Class.class);
        Object objM6435 = cy.m6435(list, 1, Object.class);
        if (list.size() > 2) {
            int i10 = f1534 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
            f1531 = i10 % 128;
            zBooleanValue = i10 % 2 != 0 ? ((Boolean) cy.m6435(list, 4, Boolean.class)).booleanValue() : ((Boolean) cy.m6435(list, 2, Boolean.class)).booleanValue();
        }
        if (list.size() > 3) {
            f1531 = (f1534 + 87) % 128;
            simpleName = (String) cy.m6435(list, 3, String.class);
            f1531 = (f1534 + 67) % 128;
        } else {
            simpleName = cls.getSimpleName();
        }
        return kc.m7444(cls, objM6435, new kc.c() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.10

            /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
            private static int f1553 = 1;

            /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
            private static int f1554;

            /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
            private static int[] f1555 = {-1874058107, 217732486, 269495940, -149873327, 1631073313, 1753004787, -2131412478, 53879673, 1003796795, -1972497713, 933001667, -440992710, -1581040627, 1583486745, -2098911703, -748815933, -1294239284, -1725033237};

            @Override // com.ironsource.adqualitysdk.sdk.i.kc.c
            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            public final void mo6418(Object obj, Method method, Object[] objArr) {
                List arrayList;
                int i11 = f1553 + Sdk.SDKError.Reason.TPAT_ERROR_VALUE;
                f1554 = i11 % 128;
                try {
                    if (i11 % 2 != 0) {
                        throw null;
                    }
                    if (method != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(simpleName);
                        sb2.append(m6417(new int[]{-2133936602, 2133640785}, (ViewConfiguration.getScrollBarSize() >> 8) + 1).intern());
                        sb2.append(method.getName());
                        String string = sb2.toString();
                        hf hfVar = (hf) obj;
                        if (objArr != null) {
                            arrayList = Arrays.asList(objArr);
                        } else {
                            arrayList = new ArrayList();
                            f1553 = (f1554 + 79) % 128;
                        }
                        List<Object> listM6394 = cw.m6394(arrayList, new Object[]{hfVar});
                        ArrayList arrayList2 = new ArrayList();
                        if (zBooleanValue) {
                            f1553 = (f1554 + 69) % 128;
                            arrayList2.add(listM6394);
                            listM6394 = arrayList2;
                        } else {
                            f1554 = (f1553 + 45) % 128;
                        }
                        cqVar.m6271().mo6132(string, listM6394);
                    }
                } catch (Exception e10) {
                    String strM6274 = cqVar.m6274();
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(m6417(new int[]{1807228331, 1762197228, 1526500478, -1534466594, -763786631, -775891642, -1510308347, -1199245749}, Drawable.resolveOpacity(0, 0) + 15).intern());
                    sb3.append(method.getName());
                    sb3.append(m6417(new int[]{-1208122386, -610177484, -1328478692, 1841723895, 429828087, -393426706}, (Process.myPid() >> 22) + 11).intern());
                    sb3.append(simpleName);
                    sb3.append(m6417(new int[]{893005038, 1515191017, -111288596, 527494264, -881424547, 1408378097}, 9 - (ViewConfiguration.getTapTimeout() >> 16)).intern());
                    co.m6212(strM6274, sb3.toString(), e10);
                }
            }

            /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
            private static String m6417(int[] iArr, int i11) {
                String str;
                synchronized (e.f1914) {
                    try {
                        char[] cArr = new char[4];
                        char[] cArr2 = new char[iArr.length << 1];
                        int[] iArr2 = (int[]) f1555.clone();
                        e.f1913 = 0;
                        while (true) {
                            int i12 = e.f1913;
                            if (i12 < iArr.length) {
                                int i13 = iArr[i12];
                                char c10 = (char) (i13 >> 16);
                                cArr[0] = c10;
                                char c11 = (char) i13;
                                cArr[1] = c11;
                                char c12 = (char) (iArr[i12 + 1] >> 16);
                                cArr[2] = c12;
                                char c13 = (char) iArr[i12 + 1];
                                cArr[3] = c13;
                                e.f1915 = (c10 << 16) + c11;
                                e.f1912 = (c12 << 16) + c13;
                                e.m6722(iArr2);
                                for (int i14 = 0; i14 < 16; i14++) {
                                    int i15 = e.f1915 ^ iArr2[i14];
                                    e.f1915 = i15;
                                    e.f1912 = e.m6723(i15) ^ e.f1912;
                                    int i16 = e.f1915;
                                    e.f1915 = e.f1912;
                                    e.f1912 = i16;
                                }
                                int i17 = e.f1915;
                                e.f1915 = e.f1912;
                                e.f1912 = i17;
                                e.f1912 = i17 ^ iArr2[16];
                                e.f1915 ^= iArr2[17];
                                int i18 = e.f1913;
                                int i19 = e.f1915;
                                cArr[0] = (char) (i19 >>> 16);
                                cArr[1] = (char) i19;
                                int i20 = e.f1912;
                                cArr[2] = (char) (i20 >>> 16);
                                cArr[3] = (char) i20;
                                e.m6722(iArr2);
                                int i21 = e.f1913;
                                cArr2[i21 << 1] = cArr[0];
                                cArr2[(i21 << 1) + 1] = cArr[1];
                                cArr2[(i21 << 1) + 2] = cArr[2];
                                cArr2[(i21 << 1) + 3] = cArr[3];
                                e.f1913 = i21 + 2;
                            } else {
                                str = new String(cArr2, 0, i11);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str;
            }
        });
    }

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    public final Object m6401(final cq cqVar, List<Object> list, final ds dsVar) {
        try {
            final du duVar = (du) cy.m6435(list, 0, du.class);
            final List<Object> listM6433 = cy.m6433(list, 1);
            final boolean zM6397 = m6397(list, 2);
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.6
                /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
                static /* synthetic */ void m6428(AnonymousClass6 anonymousClass6, du duVar2, ds dsVar2, cq cqVar2, List list2, Context context, Intent intent) {
                    duVar2.m6699(dsVar2, cqVar2, cw.m6394(list2, new Object[]{anonymousClass6, context, intent}));
                }

                @Override // android.content.BroadcastReceiver
                public final void onReceive(final Context context, final Intent intent) {
                    if (zM6397) {
                        duVar.m6699(dsVar, cqVar, cw.m6394(listM6433, new Object[]{this, context, intent}));
                    } else {
                        t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.cw.6.4
                            @Override // com.ironsource.adqualitysdk.sdk.i.it
                            /* JADX INFO: renamed from: ｋ */
                            public final void mo4866() {
                                AnonymousClass6 anonymousClass6 = AnonymousClass6.this;
                                AnonymousClass6.m6428(anonymousClass6, duVar, dsVar, cqVar, listM6433, context, intent);
                            }
                        });
                    }
                }
            };
            f1531 = (f1534 + 97) % 128;
            return broadcastReceiver;
        } catch (Exception e10) {
            co.m6212(cqVar.m6274(), m6393(null, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, null, "\u0082\u0086£\u0089\u0086\u0085\u0086¢\u0088\u0093\u0087\u0085\u0098\u0087\u0083\u0082¡\u0084\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0082\u0081").intern(), e10);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m6397(java.util.List<java.lang.Object> r3, int r4) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.cw.f1531
            int r0 = r0 + 19
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1534 = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L17
            int r0 = r3.size()
            r2 = 46
            int r2 = r2 / r1
            if (r0 <= r4) goto L4c
            goto L1d
        L17:
            int r0 = r3.size()
            if (r0 <= r4) goto L4c
        L1d:
            int r0 = com.ironsource.adqualitysdk.sdk.i.cw.f1534
            int r0 = r0 + 121
            int r2 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1531 = r2
            int r0 = r0 % 2
            java.lang.Class<java.lang.Boolean> r2 = java.lang.Boolean.class
            java.lang.Object r3 = com.ironsource.adqualitysdk.sdk.i.cy.m6435(r3, r4, r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            if (r0 != 0) goto L47
            boolean r3 = r3.booleanValue()
            r4 = 1
            if (r3 == r4) goto L39
            goto L4c
        L39:
            int r3 = com.ironsource.adqualitysdk.sdk.i.cw.f1534
            int r3 = r3 + 53
            int r0 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1531 = r0
            int r3 = r3 % 2
            if (r3 == 0) goto L46
            return r1
        L46:
            return r4
        L47:
            r3.booleanValue()
            r3 = 0
            throw r3
        L4c:
            int r3 = com.ironsource.adqualitysdk.sdk.i.cw.f1534
            int r3 = r3 + 47
            int r3 = r3 % 128
            com.ironsource.adqualitysdk.sdk.i.cw.f1531 = r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.cw.m6397(java.util.List, int):boolean");
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m6392(String str, int i10) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (n.f2972) {
            try {
                char[] cArr2 = new char[cArr.length];
                n.f2971 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i11 = n.f2971;
                    if (i11 < cArr.length) {
                        cArr3[0] = cArr[i11];
                        cArr3[1] = cArr[i11 + 1];
                        int i12 = 58224;
                        for (int i13 = 0; i13 < 16; i13++) {
                            char c10 = cArr3[1];
                            char c11 = cArr3[0];
                            char c12 = (char) (c10 - (((c11 + i12) ^ ((c11 << 4) + f1532)) ^ ((c11 >>> 5) + f1535)));
                            cArr3[1] = c12;
                            cArr3[0] = (char) (c11 - (((c12 >>> 5) + f1533) ^ ((c12 + i12) ^ ((c12 << 4) + f1540))));
                            i12 -= 40503;
                        }
                        int i14 = n.f2971;
                        cArr2[i14] = cArr3[0];
                        cArr2[i14 + 1] = cArr3[1];
                        n.f2971 = i14 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i10);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }
}

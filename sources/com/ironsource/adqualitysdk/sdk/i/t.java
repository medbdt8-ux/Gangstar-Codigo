package com.ironsource.adqualitysdk.sdk.i;

import android.media.AudioTrack;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.ErrorReason;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class t {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f3072 = 0;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f3073 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static boolean f3074;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static int f3075;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static boolean f3076;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static char[] f3077;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static final Handler f3078;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static final Handler f3079;

    static {
        m7581();
        f3079 = new Handler(Looper.getMainLooper());
        f3078 = m7588();
        f3073 = (f3072 + 99) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m7578(it itVar, long j10) {
        f3072 = (f3073 + 45) % 128;
        try {
            m7585().postDelayed(itVar, j10);
            int i10 = f3072 + 51;
            f3073 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        } catch (Error unused) {
            k.m7401(m7580(null, 127 - (Process.myTid() >> 22), null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m7580(null, Process.getGidForName("") + 128, null, "\u0082\u0085\u008e\u0096\u0095\u0088\u008f\u0093\u0087\u0085\u0094\u008f\u0093\u0090\u008f\u0082\u008e\u0089\u0085\u0086\u008e\u0082\u008f\u0088\u0092\u0090\u0091\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), false);
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static void m7581() {
        f3076 = true;
        f3074 = true;
        f3075 = Sdk.SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
        f3077 = new char[]{201, 236, 217, 253, 233, 244, 241, 252, 257, 219, 204, 211, 206, 237, 168, 247, 248, 251, 246, 245, 240, 250, 239, 234, 235, 243, 220, 202, 207, 180, 182};
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static void m7584(it itVar) {
        int i10 = f3072 + 77;
        f3073 = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                m7585().post(itVar);
            } else {
                m7585().post(itVar);
                throw null;
            }
        } catch (Error unused) {
            k.m7401(m7580(null, 127 - TextUtils.indexOf("", "", 0, 0), null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m7580(null, TextUtils.indexOf("", "", 0) + 127, null, "\u0082\u0085\u008e\u0096\u0095\u0088\u008f\u0093\u0087\u0085\u0094\u008f\u0093\u0090\u008f\u0088\u0092\u0090\u0091\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), false);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static Handler m7585() {
        int i10 = f3072 + 33;
        f3073 = i10 % 128;
        if (i10 % 2 != 0) {
            return f3079;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Handler m7588() {
        try {
            HandlerThread handlerThread = new HandlerThread(m7580(null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), null, "\u0082\u0085\u008e\u0096\u0095\u009b\u009d\u009c\u009c\u009b").intern());
            f3073 = (f3072 + 95) % 128;
            for (int i10 = 0; i10 < 3; i10++) {
                try {
                    handlerThread.start();
                    return new Handler(handlerThread.getLooper());
                } catch (Error unused) {
                    k.m7401(m7580(null, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 126, null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m7580(null, 127 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), null, "\u009f\u009f\u009f\u0097\u0093\u0087\u0089\u0096\u0088\u008e\u0096\u008f\u009e\u0096\u008e\u0086\u0082\u0093\u0085\u0095\u008f\u0082\u0093\u0084\u0090\u0096\u0097\u009a\u0099\u0085\u0098\u008f\u008e\u0088\u0085\u008e\u0096\u0099\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), true);
                }
            }
        } catch (Error unused2) {
            k.m7401(m7580(null, ((byte) KeyEvent.getModifierMetaStateMask()) + 128, null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m7580(null, KeyEvent.getDeadChar(0, 0) + 127, null, "\u0096\u008e\u0086\u0082\u0093\u0085\u0095\u008f\u0082\u0093\u0084\u0090\u0096\u0097\u009a\u0099\u0085\u0098\u008f\u008e\u0088\u0085\u008e\u0096\u0099\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), true);
        }
        f3073 = (f3072 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static void m7582(it itVar) {
        f3072 = (f3073 + 73) % 128;
        if (!m7579()) {
            m7584(itVar);
            return;
        }
        f3073 = (f3072 + 19) % 128;
        itVar.run();
        f3073 = (f3072 + 51) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m7586(it itVar) {
        int i10 = f3072 + 33;
        f3073 = i10 % 128;
        try {
            if (i10 % 2 == 0) {
                m7583().post(itVar);
                int i11 = 42 / 0;
            } else {
                m7583().post(itVar);
            }
            int i12 = f3072 + 13;
            f3073 = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 9 / 0;
            }
        } catch (Error unused) {
            k.m7401(m7580(null, 127 - (ViewConfiguration.getTapTimeout() >> 16), null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m7580(null, 127 - TextUtils.getOffsetBefore("", 0), null, "\u0096\u008e\u0086\u0082\u0093\u0085\u0095\u008f\u0082\u0093\u0084\u0090\u0096\u0097\u009a\u0099\u0085\u0098\u008f\u0097\u0093\u0087\u0088\u0088\u008e\u0097\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        if ((r0 % 2) == 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        m7586(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        m7586(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0032, code lost:
    
        r2.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (m7579() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
    
        if (m7579() != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
    
        r0 = com.ironsource.adqualitysdk.sdk.i.t.f3072 + 31;
        com.ironsource.adqualitysdk.sdk.i.t.f3073 = r0 % 128;
     */
    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m7577(com.ironsource.adqualitysdk.sdk.i.it r2) {
        /*
            int r0 = com.ironsource.adqualitysdk.sdk.i.t.f3072
            int r0 = r0 + 83
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.t.f3073 = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L17
            boolean r0 = m7579()
            r1 = 61
            int r1 = r1 / 0
            if (r0 != 0) goto L1d
            goto L32
        L17:
            boolean r0 = m7579()
            if (r0 == 0) goto L32
        L1d:
            int r0 = com.ironsource.adqualitysdk.sdk.i.t.f3072
            int r0 = r0 + 31
            int r1 = r0 % 128
            com.ironsource.adqualitysdk.sdk.i.t.f3073 = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L2d
            m7586(r2)
            return
        L2d:
            m7586(r2)
            r2 = 0
            throw r2
        L32:
            r2.run()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.adqualitysdk.sdk.i.t.m7577(com.ironsource.adqualitysdk.sdk.i.it):void");
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static Handler m7583() {
        int i10 = (f3073 + 41) % 128;
        f3072 = i10;
        Handler handler = f3078;
        f3073 = (i10 + ErrorReason.ERROR_REASON_WAS_EXPIRED_VALUE) % 128;
        return handler;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7580(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f3077;
                int i11 = f3075;
                if (f3074) {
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
                if (f3076) {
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

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static void m7587(it itVar, long j10) {
        f3072 = (f3073 + 79) % 128;
        try {
            m7583().postDelayed(itVar, j10);
            int i10 = f3072 + 51;
            f3073 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        } catch (Error unused) {
            k.m7401(m7580(null, ExpandableListView.getPackedPositionType(0L) + 127, null, "\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081").intern(), m7580(null, 127 - TextUtils.indexOf("", ""), null, "\u0096\u008e\u0086\u0082\u0093\u0085\u0095\u008f\u0082\u0093\u0084\u0090\u0096\u0097\u009a\u0099\u0085\u0098\u008f\u0097\u0093\u0087\u0088\u0088\u008e\u0097\u008f\u0090\u0088\u008f\u0082\u008e\u0086\u0087\u0085\u008d").intern(), false);
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static boolean m7579() {
        int i10 = f3073 + 37;
        f3072 = i10 % 128;
        if (i10 % 2 != 0) {
            Looper.myLooper();
            Looper.getMainLooper();
            throw null;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        f3072 = (f3073 + 93) % 128;
        return false;
    }
}

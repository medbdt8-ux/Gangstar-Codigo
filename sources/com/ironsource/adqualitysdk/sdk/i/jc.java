package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.ViewConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class jc {

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static long f2689 = -969255492840584038L;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static int f2690 = 0;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2691 = 1;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static Handler f2692;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private ic f2693;

    public interface c {
        /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
        void mo7200(String str);
    }

    public interface e {
        /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
        void mo7201();
    }

    public jc(Context context, String str, String str2) {
        this.f2693 = new ic(context, str, str2);
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static Handler m7186() {
        Handler handler;
        synchronized (jc.class) {
            try {
                if (f2692 == null) {
                    HandlerThread handlerThread = new HandlerThread(m7185("\u0cd1팼덥鎅珷刹㉽ኪ\uf2d1턵녫醉營倚さ", 57283 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern());
                    handlerThread.start();
                    f2692 = new Handler(handlerThread.getLooper());
                }
                handler = f2692;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    static /* synthetic */ void m7189(jc jcVar, e eVar) {
        int i10 = f2691 + 7;
        f2690 = i10 % 128;
        int i11 = i10 % 2;
        jcVar.m7187(eVar);
        if (i11 != 0) {
            throw null;
        }
        int i12 = f2691 + 57;
        f2690 = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7190(final String str, final c cVar) {
        m7186().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.5
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                final String strM7194 = jc.this.m7194(str);
                t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.5.4
                    @Override // com.ironsource.adqualitysdk.sdk.i.it
                    /* JADX INFO: renamed from: ｋ */
                    public final void mo4866() {
                        cVar.mo7200(strM7194);
                    }
                });
            }
        });
        int i10 = f2691 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE;
        f2690 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final String m7194(String str) {
        f2690 = (f2691 + 53) % 128;
        String strM7049 = this.f2693.m7049(str);
        f2691 = (f2690 + 31) % 128;
        return strM7049;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final int m7196(String str) {
        f2691 = (f2690 + 19) % 128;
        int iM7046 = this.f2693.m7046(str);
        int i10 = f2690 + 79;
        f2691 = i10 % 128;
        if (i10 % 2 != 0) {
            return iM7046;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7191(String str, String str2) {
        f2690 = (f2691 + 99) % 128;
        m7192(str, str2, null);
        int i10 = f2691 + 3;
        f2690 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m7195(String str, String str2) {
        f2691 = (f2690 + 3) % 128;
        m7198(str, str2);
        m7198(m7188(str), Long.toString(jy.m7376()));
        f2691 = (f2690 + 33) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final HashMap<String, String> m7197(String str, int i10) {
        int i11 = f2690 + 95;
        f2691 = i11 % 128;
        if (i11 % 2 != 0) {
            return this.f2693.m7047(str, i10);
        }
        this.f2693.m7047(str, i10);
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7198(String str, String str2) {
        f2690 = (f2691 + 7) % 128;
        this.f2693.m7045(str, str2);
        f2691 = (f2690 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private void m7187(e eVar) {
        f2690 = (f2691 + 47) % 128;
        if (eVar != null) {
            t.m7582(new it(eVar) { // from class: com.ironsource.adqualitysdk.sdk.i.jc.4
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                }
            });
        }
        f2690 = (f2691 + Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE) % 128;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7192(final String str, final String str2, final e eVar) {
        m7186().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.3
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                jc.this.m7198(str, str2);
                jc.m7189(jc.this, eVar);
            }
        });
        int i10 = f2691 + 89;
        f2690 = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 86 / 0;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m7199(final String str, final String str2, final e eVar) {
        m7186().post(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jc.1
            @Override // com.ironsource.adqualitysdk.sdk.i.it
            /* JADX INFO: renamed from: ｋ */
            public final void mo4866() {
                jc.this.m7195(str, str2);
                jc.m7189(jc.this, eVar);
            }
        });
        int i10 = f2691 + 51;
        f2690 = i10 % 128;
        if (i10 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static String m7185(String str, int i10) {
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
                        cArr2[i11] = (char) (((long) (cArr[i11] ^ (f.f2028 * i11))) ^ f2689);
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

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7188(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(m7185("\u0cb4뒃簑▶\ued3a隦幔ߍ콓烳㡭", 47221 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern());
        String string = sb2.toString();
        int i10 = f2690 + 21;
        f2691 = i10 % 128;
        if (i10 % 2 != 0) {
            return string;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final void m7193(String str) {
        int i10 = f2690 + 33;
        f2691 = i10 % 128;
        if (i10 % 2 != 0) {
            this.f2693.m7048(str);
        } else {
            this.f2693.m7048(str);
            throw null;
        }
    }
}

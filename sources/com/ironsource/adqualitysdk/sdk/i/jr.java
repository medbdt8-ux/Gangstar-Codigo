package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import android.webkit.WebView;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public final class jr {

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    private static boolean f2845 = true;

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static boolean f2846 = true;

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    private static int f2847 = 0;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2848 = 1;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private static char[] f2849 = {'k', 'y', 'v', 'j', '}', 139, '^', 135, ']', 130, '~', 'w', 136, 131, 134, 'Y', '4', '{', 'N', 'o', 'b', 'W', 'h', 's', 'U', 'f', 'a', 'q', 'c', 'g', 'l'};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static dp f2850 = null;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private static int f2851 = 20;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private final String f2852;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private final boolean f2853;

    public jr(String str, boolean z10) {
        this.f2852 = str;
        this.f2853 = z10;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static void m7307(dp dpVar) {
        int i10 = f2848 + 11;
        int i11 = i10 % 128;
        f2847 = i11;
        int i12 = i10 % 2;
        f2850 = dpVar;
        if (i12 != 0) {
            throw null;
        }
        int i13 = i11 + 59;
        f2848 = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 96 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    static /* synthetic */ String m7308(jr jrVar) {
        f2848 = (f2847 + 59) % 128;
        String strM7312 = jrVar.m7312();
        f2847 = (f2848 + 43) % 128;
        return strM7312;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private String m7310() {
        String strReplace;
        f2847 = (f2848 + 45) % 128;
        String strM6621 = f2850.m6621();
        try {
            String strReplace2 = strM6621.replace(m7309(null, 127 - View.resolveSizeAndState(0, 0, 0), null, "\u009c\u009c\u0090\u009b\u0099\u0095\u0098\u009a\u0099\u0084\u0098\u0097\u0096\u0090\u0087\u0095\u0089\u0094\u0094").intern(), m7311()).replace(m7309(null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, null, "\u009c\u009c\u009e\u0087\u0098\u0095\u009d\u009b\u009b\u009d\u0096\u0094\u0094").intern(), f2850.m6619());
            if (this.f2853) {
                f2848 = (f2847 + 61) % 128;
                strReplace = strReplace2.replace(m7309(null, 127 - Color.blue(0), null, "\u009c\u009c\u009e\u0087\u0098\u0099\u009a\u0097\u009f\u0090\u0094\u0094").intern(), f2850.m6620());
            } else {
                strReplace = strReplace2.replace(m7309(null, 127 - (Process.myPid() >> 22), null, "\u009c\u009c\u009e\u0087\u0098\u0099\u009a\u0097\u009f\u0090\u0094\u0094").intern(), "");
                f2848 = (f2847 + 21) % 128;
            }
            return strReplace.replace(m7309(null, 127 - Color.red(0), null, "\u009c\u009c\u009e\u0087\u0098\u009a\u009d\u0097\u0096\u0090\u0095\u0095\u009d\u0096\u0094\u0094").intern(), this.f2852);
        } catch (Throwable th) {
            String strIntern = m7309(null, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 126, null, "\u008f\u008e\u008d\u008c\u0082\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7309(null, 127 - Color.alpha(0), null, "\u0091\u0093\u008d\u008c\u0082\u008b\u008a\u0089\u008e\u0097\u0088\u0087\u008d\u0082\u0092\u0091\u008a\u0085\u0091\u008f\u008e\u008f\u008f\u0090").intern());
            sb2.append(th.getLocalizedMessage());
            k.m7411(strIntern, sb2.toString());
            return strM6621;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private String m7312() {
        f2847 = (f2848 + 3) % 128;
        String strM7055 = id.m7055(m7310().getBytes());
        f2847 = (f2848 + 61) % 128;
        return strM7055;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final void m7313(final WebView webView) {
        try {
            t.m7577(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jr.3
                @Override // com.ironsource.adqualitysdk.sdk.i.it
                /* JADX INFO: renamed from: ｋ */
                public final void mo4866() {
                    final String strM7308 = jr.m7308(jr.this);
                    t.m7582(new it() { // from class: com.ironsource.adqualitysdk.sdk.i.jr.3.2
                        @Override // com.ironsource.adqualitysdk.sdk.i.it
                        /* JADX INFO: renamed from: ｋ */
                        public final void mo4866() {
                            ki.m7497(webView, strM7308);
                        }
                    });
                }
            });
            int i10 = f2847 + 17;
            f2848 = i10 % 128;
            if (i10 % 2 == 0) {
                throw null;
            }
        } catch (Exception e10) {
            String strIntern = m7309(null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, null, "\u008f\u008e\u008d\u008c\u0082\u008b\u008a\u0089\u0088\u0087\u0086\u0082\u0085\u0084\u0083\u0082\u0081").intern();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(m7309(null, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 126, null, "\u0091\u0093\u0086\u0082\u0085\u0084\u0083\u0082\u0086\u0091\u008e\u008d\u0091\u0088\u008b\u0091\u0092\u008a\u0085\u008d\u008c\u0082\u008b\u008a\u0085\u0091\u008f\u008e\u008f\u008f\u0090").intern());
            sb2.append(e10.getLocalizedMessage());
            k.m7411(strIntern, sb2.toString());
        }
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private static String m7309(String str, int i10, int[] iArr, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f2849;
                int i11 = f2851;
                if (f2845) {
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
                if (f2846) {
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
    private static String m7311() {
        int i10 = f2848 + 97;
        f2847 = i10 % 128;
        if (i10 % 2 != 0) {
            ap.m5057().mo5070().m5152();
            throw null;
        }
        String strM5152 = ap.m5057().mo5070().m5152();
        f2847 = (f2848 + 43) % 128;
        return strM5152;
    }
}

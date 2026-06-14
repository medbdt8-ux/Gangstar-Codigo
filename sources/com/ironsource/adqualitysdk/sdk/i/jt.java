package com.ironsource.adqualitysdk.sdk.i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ironsource.adqualitysdk.sdk.i.bb;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public final class jt {

    /* JADX INFO: renamed from: ﱟ, reason: contains not printable characters */
    private static int f2864 = 1;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    private static int f2865;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static char[] f2866 = {'W', 40527, 15414, 55848, 30913, 5815, 46219, 21347, 61736, 36622, 11713, 52128, 27019, 2123, 42531, 17432, 'E', 40536, 15398, 55825, 30938, 5874, 46235, 21315, 61732, 36622, 11725, 52128, 27039, 2050, 42523, 17427, 58050, 32924, 7837, 48507, 23359, 63793, 38896, 13743, 54165, 29300, 4144, 37203, 3918, 44336, 19207, 59852, 34788, 9613, 49749, 24626, 7704, 48347, 23222, 63625, 39188, 14093, 54533, 29652, 4511, 36746, 11386, 51761, 26633, 1775, 42131, 17034, 58213, 33079, 16150, 56826};

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static long f2867 = 7554628286931770922L;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private WeakReference<bb.e> f2868;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private boolean f2869;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private WeakReference<WebView> f2870;

    public jt(WebView webView) {
        this.f2870 = new WeakReference<>(webView);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private static void m7317(bb.e eVar) {
        new WeakReference(eVar);
        f2864 = (f2865 + 85) % 128;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private static String m7318(int i10, char c10, int i11) {
        String str;
        synchronized (d.f1646) {
            try {
                char[] cArr = new char[i11];
                d.f1647 = 0;
                while (true) {
                    int i12 = d.f1647;
                    if (i12 < i11) {
                        cArr[i12] = (char) ((((long) f2866[i10 + i12]) ^ (((long) i12) * f2867)) ^ ((long) c10));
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
    public final WebView m7319() {
        f2865 = (f2864 + 93) % 128;
        WebView webView = this.f2870.get();
        int i10 = f2865 + 23;
        f2864 = i10 % 128;
        if (i10 % 2 != 0) {
            return webView;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final bb.e m7322() {
        WeakReference<bb.e> weakReference = this.f2868;
        if (weakReference == null) {
            f2865 = (f2864 + 63) % 128;
            return null;
        }
        bb.e eVar = weakReference.get();
        int i10 = f2865 + 111;
        f2864 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 18 / 0;
        }
        return eVar;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final boolean m7323() {
        int i10 = f2864;
        boolean z10 = this.f2869;
        f2865 = (i10 + 91) % 128;
        return z10;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private void m7316(bb.e eVar) {
        this.f2868 = new WeakReference<>(eVar);
        int i10 = f2865 + 81;
        f2864 = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 94 / 0;
        }
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7321(WebViewClient webViewClient) {
        f2865 = (f2864 + 15) % 128;
        WebView webViewM7319 = m7319();
        if (webViewM7319 != null) {
            try {
                hk hkVar = new hk(ki.m7485(webViewM7319), webViewClient);
                m7316((bb.e) hkVar);
                webViewM7319.setWebViewClient(hkVar);
                this.f2869 = true;
                int i10 = f2864 + 87;
                f2865 = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
                return;
            } catch (Exception e10) {
                jz.m7384(m7318(TextUtils.indexOf((CharSequence) "", '0', 0) + 1, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), TextUtils.indexOf("", "") + 16).intern(), m7318(17 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (ViewConfiguration.getTouchSlop() >> 8) + 27).intern(), e10, false);
            }
        }
        this.f2869 = false;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7320(WebChromeClient webChromeClient) {
        f2865 = (f2864 + 21) % 128;
        WebView webViewM7319 = m7319();
        if (webViewM7319 != null) {
            f2864 = (f2865 + Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE) % 128;
            try {
                WebChromeClient webChromeClientM7487 = ki.m7487(webViewM7319);
                if (webChromeClientM7487 == null || webChromeClientM7487 != null) {
                    return;
                }
                hh hhVar = new hh(webChromeClientM7487, webChromeClient);
                m7317(hhVar);
                webViewM7319.setWebChromeClient(hhVar);
            } catch (Exception e10) {
                jz.m7384(m7318(ViewConfiguration.getMaximumFlingVelocity() >> 16, (char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 16 - (ViewConfiguration.getKeyRepeatDelay() >> 16)).intern(), m7318(43 - Color.alpha(0), (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 37141), MotionEvent.axisFromString("") + 30).intern(), e10, false);
            }
        }
    }
}

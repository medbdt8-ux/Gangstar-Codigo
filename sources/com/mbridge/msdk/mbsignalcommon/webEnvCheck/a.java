package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.mbsignalcommon.base.b;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Boolean f43647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Handler f43648b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f43649c;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.webEnvCheck.a$a, reason: collision with other inner class name */
    class RunnableC0527a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f43650a;

        RunnableC0527a(Context context) {
            this.f43650a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.f43647a == null) {
                try {
                    Boolean unused = a.f43647a = Boolean.valueOf(a.a(this.f43650a));
                } catch (Exception unused2) {
                    Boolean unused3 = a.f43647a = Boolean.FALSE;
                }
            }
        }
    }

    public static boolean b(Context context) {
        g gVarB;
        try {
            gVarB = h.b().b(c.n().b());
        } catch (Exception unused) {
            gVarB = null;
        }
        if (gVarB != null) {
            f43649c = Boolean.valueOf(gVarB.D0());
        } else {
            f43649c = Boolean.FALSE;
        }
        Boolean bool = f43649c;
        if (bool == null || !bool.booleanValue()) {
            return true;
        }
        if (Looper.getMainLooper() == Looper.myLooper()) {
            if (f43647a == null) {
                try {
                    f43647a = Boolean.valueOf(a(context));
                } catch (Exception unused2) {
                    f43647a = Boolean.FALSE;
                }
            }
            if (f43647a == null) {
                f43647a = new Boolean(false);
            }
            return f43647a.booleanValue();
        }
        if (f43647a == null && f43648b == null) {
            f43648b = new Handler(Looper.getMainLooper());
            f43648b.post(new RunnableC0527a(context));
        }
        if (f43647a == null) {
            return true;
        }
        return f43647a.booleanValue();
    }

    public static boolean a(Context context) {
        WebView webView;
        try {
            webView = new WebView(context);
            webView.setWebViewClient(new b());
        } catch (Exception unused) {
            webView = null;
        }
        if (webView == null) {
            return false;
        }
        a(webView);
        return true;
    }

    private static void a(WebView webView) {
        try {
            webView.destroy();
        } catch (Exception e10) {
            if (MBridgeConstans.DEBUG) {
                q0.b("MBWebViewChecker", "destroy webview error", e10);
            }
        }
    }
}

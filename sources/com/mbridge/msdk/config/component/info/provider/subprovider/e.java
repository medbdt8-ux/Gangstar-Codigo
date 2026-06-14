package com.mbridge.msdk.config.component.info.provider.subprovider;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: loaded from: classes7.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static String f40760c = "UserAgentProvider";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f40761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f40762b = "";

    /* JADX INFO: Access modifiers changed from: private */
    interface a {
        void a(String str);
    }

    public e(final Context context) {
        this.f40761a = "";
        try {
            a(context, new a() { // from class: com.mbridge.msdk.config.component.info.provider.subprovider.l
                @Override // com.mbridge.msdk.config.component.info.provider.subprovider.e.a
                public final void a(String str) {
                    this.f40773a.a(context, str);
                }
            });
        } catch (Throwable th) {
            q0.b(f40760c, th.getMessage(), th);
            if (TextUtils.isEmpty(this.f40761a)) {
                this.f40761a = b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context, String str) {
        if (!TextUtils.isEmpty(str) || MBridgeConstans.DNT_GUA_ON_UI) {
            this.f40761a = str;
        } else {
            a(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Context context, a aVar) {
        String defaultUserAgent;
        try {
            defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        } catch (Throwable th) {
            q0.b(f40760c, th.getMessage(), th);
            defaultUserAgent = "";
        }
        if (!TextUtils.isEmpty(defaultUserAgent)) {
            a(defaultUserAgent);
        }
        if (aVar != null) {
            aVar.a(defaultUserAgent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        a(this.f40761a);
    }

    public String c() {
        return (TextUtils.isEmpty(this.f40761a) && TextUtils.isEmpty(this.f40762b)) ? b() : TextUtils.isEmpty(this.f40761a) ? TextUtils.isEmpty(this.f40762b) ? "" : this.f40762b : this.f40761a;
    }

    private void a(final Context context, final a aVar) {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new Runnable() { // from class: com.mbridge.msdk.config.component.info.provider.subprovider.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f40769a.a();
            }
        });
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new Runnable() { // from class: com.mbridge.msdk.config.component.info.provider.subprovider.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f40770a.b(context, aVar);
            }
        });
    }

    private void a(final Context context) {
        if (TextUtils.isEmpty(this.f40761a)) {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new Runnable() { // from class: com.mbridge.msdk.config.component.info.provider.subprovider.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f40767a.b(context);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Context context) {
        try {
            this.f40761a = new WebView(context).getSettings().getUserAgentString();
        } catch (Throwable th) {
            q0.b(f40760c, th.getMessage(), th);
        }
        if (TextUtils.isEmpty(this.f40761a)) {
            this.f40761a = b();
        } else {
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new Runnable() { // from class: com.mbridge.msdk.config.component.info.provider.subprovider.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f40766a.d();
                }
            });
        }
    }

    private void a(String str) {
        Context contextD;
        if (TextUtils.isEmpty(str) || (contextD = com.mbridge.msdk.foundation.controller.c.n().d()) == null) {
            return;
        }
        com.mbridge.msdk.config.component.common.util.b.a(contextD).b(TJAdUnitConstants.String.USER_AGENT, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
        if (contextD == null) {
            return;
        }
        this.f40762b = com.mbridge.msdk.config.component.common.util.b.a(contextD).a(TJAdUnitConstants.String.USER_AGENT, b());
    }

    private String b() {
        String str = Build.VERSION.RELEASE;
        String str2 = Build.MODEL;
        String str3 = Build.DISPLAY;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Mozilla/5.0 (Linux; Android ");
            sb2.append(str);
            sb2.append("; ");
            sb2.append(str2);
            sb2.append(" Build/");
            if (TextUtils.isEmpty(str3)) {
                str3 = "";
            }
            sb2.append(str3);
            sb2.append(") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19");
            return sb2.toString();
        }
        return "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
    }
}

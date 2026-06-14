package com.fyber.inneractive.sdk.util;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.ironsource.N6;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f18835a = new AtomicBoolean(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile String f18836b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f18837c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f18838d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p1 f18839e = new p1(this);

    public final String a() {
        if (!TextUtils.isEmpty(this.f18836b)) {
            return this.f18836b;
        }
        if (this.f18839e != null && this.f18835a.get()) {
            Handler handler = r.f18828b;
            handler.removeCallbacks(this.f18839e);
            handler.postDelayed(this.f18839e, 50L);
        }
        return System.getProperty("http.agent");
    }

    public final void b() {
        if (this.f18837c == null || !TextUtils.isEmpty(this.f18836b)) {
            return;
        }
        this.f18836b = this.f18837c.getSharedPreferences("fyber.ua", 0).getString(N6.f35389d0, null);
        if (!TextUtils.isEmpty(this.f18836b)) {
            IAlog.a("UserAgentProvider | populated user agent from shared prefs", new Object[0]);
            this.f18838d.compareAndSet(false, true);
        }
        r.f18827a.execute(new r1(this));
    }

    public final void c() {
        String defaultUserAgent;
        Context context = this.f18837c;
        if (context != null) {
            try {
                defaultUserAgent = WebSettings.getDefaultUserAgent(context);
            } catch (Throwable unused) {
                this.f18835a.set(false);
                defaultUserAgent = null;
            }
            if (TextUtils.isEmpty(defaultUserAgent)) {
                return;
            }
            this.f18836b = defaultUserAgent;
            if (!TextUtils.isEmpty(this.f18836b)) {
                IAlog.a("UserAgentProvider | populated user agent form updateUserAgentIfPossible", new Object[0]);
                this.f18838d.compareAndSet(false, true);
            }
            r.f18827a.execute(new q1(this, defaultUserAgent));
        }
    }
}

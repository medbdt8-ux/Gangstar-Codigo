package com.fyber.inneractive.sdk.flow;

import android.os.Handler;
import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f15569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.fyber.inneractive.sdk.interfaces.b f15570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f15571c = new b(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f15572d = new c(this);

    public d(com.fyber.inneractive.sdk.interfaces.b bVar) {
        this.f15570b = bVar;
    }

    public final void a() {
        IAlog.a("%s : ContentLoadTimeoutHandler destroying timeout handler", IAlog.a(this));
        if (this.f15569a != null) {
            IAlog.a("%s : ContentLoadTimeoutHandler stopping timeout handler", IAlog.a(this));
            Handler handler = this.f15569a;
            if (handler != null) {
                handler.removeCallbacks(this.f15572d);
            }
            this.f15569a.getLooper().quitSafely();
            this.f15569a = null;
        }
    }
}

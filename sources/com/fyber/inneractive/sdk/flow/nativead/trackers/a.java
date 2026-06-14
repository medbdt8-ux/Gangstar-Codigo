package com.fyber.inneractive.sdk.flow.nativead.trackers;

import android.os.Handler;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.flow.w0;
import com.fyber.inneractive.sdk.network.z0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.v;
import com.fyber.inneractive.sdk.web.m;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w0 f15773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b f15774b;

    public a(w0 w0Var) {
        this.f15773a = w0Var;
    }

    public final void a(c cVar) {
        for (String str : this.f15773a.f15966w) {
            if (!TextUtils.isEmpty(str)) {
                IAlog.a("%sHitting URL: %s", IAlog.a(this), str);
                z0.b(str);
            }
        }
        b bVar = new b(this.f15773a.f15967x, cVar);
        this.f15774b = bVar;
        if (bVar.f15779d == null || bVar.f15778c == null) {
            IAlog.b("%sWas destroyed, create a new instance", b.f15775e);
        } else {
            bVar.a();
        }
    }

    public final void a() {
        b bVar = this.f15774b;
        if (bVar != null) {
            IAlog.a("%sDestroy called", b.f15775e);
            Handler handler = bVar.f15779d;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                bVar.f15779d = null;
            }
            m mVar = bVar.f15778c;
            if (mVar != null) {
                v.a(mVar);
                mVar.destroy();
                bVar.f15778c = null;
            }
            bVar.f15777b = null;
            this.f15774b = null;
        }
        this.f15773a = null;
    }
}

package com.fyber.inneractive.sdk.player.ui.remote;

import com.fyber.inneractive.sdk.ignite.m;
import com.fyber.inneractive.sdk.player.ui.o;
import com.fyber.inneractive.sdk.player.ui.s;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements com.fyber.inneractive.sdk.web.remoteui.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s f18328a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f18335h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f18329b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18330c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18331d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18332e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18333f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f18334g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f18336i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f18337j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public m f18338k = m.NONE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f18339l = "";

    public f(o oVar) {
        this.f18328a = null;
        this.f18335h = false;
        this.f18328a = oVar;
        this.f18335h = oVar.H;
    }

    @Override // com.fyber.inneractive.sdk.web.remoteui.a
    public final void a(com.fyber.inneractive.sdk.network.events.b bVar, String str, boolean z10, HashMap map) {
        s sVar = this.f18328a;
        if (sVar == null) {
            IAlog.a("%s: showFallback: fallback won't be displayed because it is null", "RemoteUiFallbackHandler");
            return;
        }
        sVar.g(this.f18329b);
        this.f18328a.d(this.f18336i);
        this.f18328a.f(this.f18333f);
        this.f18328a.a(this.f18332e, this.f18338k);
        this.f18328a.c(this.f18335h);
        this.f18328a.a(this.f18337j, this.f18339l);
        this.f18328a.b(this.f18334g);
        this.f18328a.e(this.f18330c);
        this.f18328a.a(this.f18331d);
    }
}

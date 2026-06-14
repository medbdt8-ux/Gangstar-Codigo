package com.fyber.inneractive.sdk.player.mediaplayer;

import android.view.Surface;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Surface f18215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f18216b;

    public f(p pVar, Surface surface) {
        this.f18216b = pVar;
        this.f18215a = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.a(this.f18216b, this.f18215a);
    }
}

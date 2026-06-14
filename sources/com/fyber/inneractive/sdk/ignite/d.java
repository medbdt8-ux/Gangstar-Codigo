package com.fyber.inneractive.sdk.ignite;

import com.fyber.inneractive.sdk.util.IAlog;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f15996a;

    public d(h hVar) {
        this.f15996a = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h hVar = this.f15996a;
        IAlog.a("onInstallTimeout after %d msec", Long.valueOf(hVar.f16012k));
        for (r rVar : hVar.f16009h) {
            if (rVar != null) {
                rVar.a((String) null, j.INSTALL_TIMEOUT.a(), (String) null);
            }
        }
    }
}

package com.fyber.inneractive.sdk.util;

import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object[] f18789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.fyber.inneractive.sdk.web.e f18790b;

    public c(com.fyber.inneractive.sdk.web.e eVar) {
        this.f18790b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18790b.getClass();
        com.fyber.inneractive.sdk.web.e eVar = this.f18790b;
        boolean z10 = eVar.f18883f;
        if (z10) {
            return;
        }
        d dVar = new d(eVar);
        eVar.f18881d = dVar;
        if (z10) {
            return;
        }
        try {
            eVar.f18878a.execute(dVar);
        } catch (NullPointerException e10) {
            IAlog.f("AsyncTaskExecutor : execute(): Unable to execute the null task: %s", e10.getMessage());
        } catch (RejectedExecutionException e11) {
            IAlog.f("AsyncTaskExecutor : execute(): Unable to execute the task: %s", e11.getMessage());
        }
    }
}

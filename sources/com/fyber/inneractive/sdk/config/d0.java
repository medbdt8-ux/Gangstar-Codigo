package com.fyber.inneractive.sdk.config;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IAConfigManager f15276a;

    public d0(IAConfigManager iAConfigManager) {
        this.f15276a = iAConfigManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IAConfigManager iAConfigManager = this.f15276a;
        if (iAConfigManager.f15245p == null) {
            iAConfigManager.f15245p = j.a(iAConfigManager.f15235f);
        }
        com.fyber.inneractive.sdk.util.r.f18828b.post(new c0(this));
    }
}

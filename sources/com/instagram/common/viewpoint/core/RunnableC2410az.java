package com.instagram.common.viewpoint.core;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.az, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class RunnableC2410az implements Runnable {
    public final /* synthetic */ C2411b0 A00;
    public final /* synthetic */ InterfaceC2412b1 A01;

    public RunnableC2410az(C2411b0 c2411b0, InterfaceC2412b1 interfaceC2412b1) {
        this.A00 = c2411b0;
        this.A01 = interfaceC2412b1;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (WU.A02(this)) {
            return;
        }
        try {
            this.A01.ACz();
        } catch (Throwable th) {
            WU.A00(th, this);
        }
    }
}

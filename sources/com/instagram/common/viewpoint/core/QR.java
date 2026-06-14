package com.instagram.common.viewpoint.core;

import java.util.ArrayList;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class QR implements Runnable {
    public final /* synthetic */ C7P A00;
    public final /* synthetic */ ArrayList A01;

    public QR(C7P c7p, ArrayList arrayList) {
        this.A00 = c7p;
        this.A01 = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (C2096Qa c2096Qa : this.A01) {
            this.A00.A0e(c2096Qa.A04, c2096Qa.A00, c2096Qa.A01, c2096Qa.A02, c2096Qa.A03);
        }
        this.A01.clear();
        this.A00.A05.remove(this.A01);
    }
}

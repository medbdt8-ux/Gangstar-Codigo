package com.instagram.common.viewpoint.core;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ss, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public class CallableC2164Ss implements Callable<Boolean> {
    public final BlockingQueue<Boolean> A00 = new LinkedBlockingQueue();
    public final /* synthetic */ C2169Sx A01;

    public CallableC2164Ss(C2169Sx c2169Sx, C2165St c2165St) {
        this.A01 = c2169Sx;
        new Handler(Looper.getMainLooper()).post(new C2766gl(this, c2169Sx, c2165St));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final Boolean call() throws Exception {
        return this.A00.take();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A03(C2165St c2165St) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C2694fb c2694fbA06 = C2694fb.A06(this.A01.A04.A02());
        Uri uriA00 = XB.A00(c2165St.A08);
        long jA0S = c2165St.A00;
        if (jA0S == -1) {
            jA0S = C2213Up.A0S(this.A01.A04);
        }
        c2694fbA06.A0I(uriA00, new C2765gk(this, c2165St, jA0S, jCurrentTimeMillis), jA0S);
    }
}

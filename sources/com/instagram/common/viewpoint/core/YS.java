package com.instagram.common.viewpoint.core;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class YS {
    public static YS A02;
    public final C2086Pp A00;
    public final YU A01;

    public YS(C2763gi c2763gi, Executor executor, C2194Tw c2194Tw) {
        this.A01 = new YU(c2763gi);
        this.A00 = new C2086Pp(executor, c2194Tw, c2763gi);
    }

    private void A00() {
        this.A01.A03(this.A00);
    }

    public static void A01(C2763gi c2763gi, Executor executor, C2194Tw c2194Tw) {
        if (!C2213Up.A1c(c2763gi)) {
            return;
        }
        if (A02 == null) {
            A02 = new YS(c2763gi, executor, c2194Tw);
            A02.A00();
        } else {
            A02.A02(c2194Tw);
        }
    }

    private void A02(C2194Tw c2194Tw) {
        this.A00.A07(c2194Tw);
    }
}

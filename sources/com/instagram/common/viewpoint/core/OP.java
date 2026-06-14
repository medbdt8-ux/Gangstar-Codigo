package com.instagram.common.viewpoint.core;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public abstract class OP {

    @Nullable
    public static OO A00;
    public static final AtomicBoolean A01 = new AtomicBoolean();

    public static OO A00(C2759ge c2759ge) {
        if (A00 == null) {
            A00 = new OO(c2759ge);
        }
        return A00;
    }

    public static void A01(C2759ge c2759ge) {
        if (AbstractC2216Us.A0F(c2759ge)) {
            A03(c2759ge);
        }
    }

    public static void A02(C2759ge c2759ge) {
        if (AbstractC2216Us.A0E(c2759ge)) {
            A03(c2759ge);
        }
    }

    public static void A03(C2759ge c2759ge) {
        if (A01.compareAndSet(false, true)) {
            Y4.A01.execute(new C2862iN(c2759ge));
        }
    }
}

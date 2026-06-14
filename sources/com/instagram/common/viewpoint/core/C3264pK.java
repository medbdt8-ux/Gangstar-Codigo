package com.instagram.common.viewpoint.core;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.pK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes2.dex */
public final class C3264pK implements C4W {
    public Message A00;
    public C3263pJ A01;

    public C3264pK() {
    }

    private void A00() {
        this.A00 = null;
        this.A01 = null;
        C3263pJ.A01(this);
    }

    public final C3264pK A01(Message message, C3263pJ c3263pJ) {
        this.A00 = message;
        this.A01 = c3263pJ;
        return this;
    }

    public final void A02() {
        ((Message) AbstractC15473y.A01(this.A00)).sendToTarget();
        A00();
    }

    public final boolean A03(Handler handler) {
        boolean success = handler.sendMessageAtFrontOfQueue((Message) AbstractC15473y.A01(this.A00));
        A00();
        return success;
    }
}

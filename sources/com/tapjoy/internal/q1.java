package com.tapjoy.internal;

import com.tapjoy.TJConnectListener;

/* JADX INFO: loaded from: classes8.dex */
public final class q1 extends TJConnectListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJConnectListener f53409a;

    public q1(TJConnectListener tJConnectListener) {
        this.f53409a = tJConnectListener;
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectFailure(int i10, String str) {
        TJConnectListener tJConnectListener = this.f53409a;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectFailure(i10, str);
        }
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectSuccess() {
        TJConnectListener tJConnectListener = this.f53409a;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectSuccess();
        }
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectWarning(int i10, String str) {
        TJConnectListener tJConnectListener = this.f53409a;
        if (tJConnectListener != null) {
            tJConnectListener.onConnectWarning(i10, str);
        }
    }
}

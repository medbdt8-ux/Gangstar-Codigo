package com.tapjoy.internal;

import com.tapjoy.TJConnectListener;
import com.tapjoy.TJSetUserIDListener;

/* JADX INFO: loaded from: classes8.dex */
public final class v0 implements TJSetUserIDListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TJConnectListener f53452a;

    public v0(TJConnectListener tJConnectListener) {
        this.f53452a = tJConnectListener;
    }

    @Override // com.tapjoy.TJSetUserIDListener
    public final void onSetUserIDFailure(int i10, String str) {
        this.f53452a.onConnectWarning(i10, str);
    }

    @Override // com.tapjoy.TJSetUserIDListener
    public final void onSetUserIDSuccess() {
        this.f53452a.onConnectSuccess();
    }
}

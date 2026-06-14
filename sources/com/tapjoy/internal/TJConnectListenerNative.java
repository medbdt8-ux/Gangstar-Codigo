package com.tapjoy.internal;

import com.tapjoy.TJConnectListener;

/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJConnectListenerNative extends TJConnectListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53230a;

    public TJConnectListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f53230a = j10;
    }

    @a0
    public static Object create(long j10) {
        return new TJConnectListenerNative(j10);
    }

    @a0
    private static native void onConnectFailureNative(long j10, int i10, String str);

    @a0
    private static native void onConnectSuccessNative(long j10);

    @a0
    private static native void onConnectWarningNative(long j10, int i10, String str);

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectFailure(int i10, String str) {
        onConnectFailureNative(this.f53230a, i10, str);
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectSuccess() {
        onConnectSuccessNative(this.f53230a);
    }

    @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
    public final void onConnectWarning(int i10, String str) {
        onConnectWarningNative(this.f53230a, i10, str);
    }
}

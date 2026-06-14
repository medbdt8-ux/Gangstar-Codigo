package com.tapjoy.internal;

import com.tapjoy.TJSetUserIDListener;

/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJSetUserIDListenerNative implements TJSetUserIDListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53236a;

    public TJSetUserIDListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f53236a = j10;
    }

    @a0
    public static Object create(long j10) {
        return new TJSetUserIDListenerNative(j10);
    }

    @a0
    private static native void onSetUserIDFailureNative(long j10, int i10, String str);

    @a0
    private static native void onSetUserIDSuccessNative(long j10);

    @Override // com.tapjoy.TJSetUserIDListener
    public final void onSetUserIDFailure(int i10, String str) {
        onSetUserIDFailureNative(this.f53236a, i10, str);
    }

    @Override // com.tapjoy.TJSetUserIDListener
    public final void onSetUserIDSuccess() {
        onSetUserIDSuccessNative(this.f53236a);
    }
}

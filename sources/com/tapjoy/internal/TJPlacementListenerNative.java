package com.tapjoy.internal;

import com.tapjoy.TJActionRequest;
import com.tapjoy.TJError;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;

/* JADX INFO: loaded from: classes8.dex */
@a0
public class TJPlacementListenerNative implements TJPlacementListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53233a;

    public TJPlacementListenerNative(long j10) {
        if (j10 == 0) {
            throw new IllegalArgumentException();
        }
        this.f53233a = j10;
    }

    @a0
    public static Object create(long j10) {
        return new TJPlacementListenerNative(j10);
    }

    @a0
    @Deprecated
    private static native void onClickNative(long j10, TJPlacement tJPlacement, String str);

    @a0
    private static native void onContentDismissNative(long j10, TJPlacement tJPlacement, String str);

    @a0
    private static native void onContentReadyNative(long j10, TJPlacement tJPlacement, String str);

    @a0
    private static native void onContentShowNative(long j10, TJPlacement tJPlacement, String str);

    @a0
    @Deprecated
    private static native void onPurchaseRequestNative(long j10, TJPlacement tJPlacement, String str, TJActionRequest tJActionRequest, String str2, String str3, String str4);

    @a0
    private static native void onRequestFailureNative(long j10, TJPlacement tJPlacement, String str, int i10, String str2);

    @a0
    private static native void onRequestSuccessNative(long j10, TJPlacement tJPlacement, String str);

    @a0
    @Deprecated
    private static native void onRewardRequestNative(long j10, TJPlacement tJPlacement, String str, TJActionRequest tJActionRequest, String str2, String str3, String str4, int i10);

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentDismiss(TJPlacement tJPlacement) {
        onContentDismissNative(this.f53233a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentReady(TJPlacement tJPlacement) {
        onContentReadyNative(this.f53233a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onContentShow(TJPlacement tJPlacement) {
        onContentShowNative(this.f53233a, tJPlacement, tJPlacement.getName());
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
        onRequestFailureNative(this.f53233a, tJPlacement, tJPlacement.getName(), tJError.code, tJError.message);
    }

    @Override // com.tapjoy.TJPlacementListener
    public final void onRequestSuccess(TJPlacement tJPlacement) {
        onRequestSuccessNative(this.f53233a, tJPlacement, tJPlacement.getName());
    }
}

package com.tapjoy;

import android.content.DialogInterface;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f53503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TJAdUnitJSBridge f53504b;

    public m(TJAdUnitJSBridge tJAdUnitJSBridge, String str) {
        this.f53504b = tJAdUnitJSBridge;
        this.f53503a = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        int i11;
        if (i10 != -3) {
            i11 = 0;
            if (i10 != -2 && i10 == -1) {
                i11 = 2;
            }
        } else {
            i11 = 1;
        }
        try {
            this.f53504b.invokeJSCallback(this.f53503a, Integer.valueOf(i11));
        } catch (Exception e10) {
            TapjoyLog.w(e10.getMessage());
        }
    }
}

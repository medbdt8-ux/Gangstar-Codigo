package com.google.android.play.core.review.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends h3.a implements h3.c {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // h3.c
    public final void zzc(String str, Bundle bundle, h3.e eVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        zzc.zzc(parcelA, bundle);
        zzc.zzd(parcelA, eVar);
        b(2, parcelA);
    }
}

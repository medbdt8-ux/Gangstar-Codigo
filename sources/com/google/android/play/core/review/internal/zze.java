package com.google.android.play.core.review.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zze extends h3.b implements h3.c {
    public static h3.c zzb(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.inappreview.protocol.IInAppReviewService");
        return iInterfaceQueryLocalInterface instanceof h3.c ? (h3.c) iInterfaceQueryLocalInterface : new a(iBinder);
    }

    @Override // h3.c
    public abstract /* synthetic */ void zzc(String str, Bundle bundle, h3.e eVar) throws RemoteException;
}

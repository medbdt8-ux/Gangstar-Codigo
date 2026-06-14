package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzbyz implements com.google.android.gms.ads.internal.util.client.zzq {
    static final /* synthetic */ zzbyz zza = new zzbyz();

    private /* synthetic */ zzbyz() {
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzq
    public final /* synthetic */ Object zza(Object obj) {
        IBinder iBinder = (IBinder) obj;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCreator");
        return iInterfaceQueryLocalInterface instanceof zzbys ? (zzbys) iInterfaceQueryLocalInterface : new zzbys(iBinder);
    }
}

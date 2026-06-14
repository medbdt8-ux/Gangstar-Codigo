package com.google.android.gms.games.internal.v2.appshortcuts;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class zzw extends com.google.android.gms.internal.games_v2.zza implements IInterface {
    zzw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsService");
    }

    public final void zzd(zzy zzyVar, zzs zzsVar, List list, List list2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzd(parcelZza, zzyVar);
        com.google.android.gms.internal.games_v2.zzc.zzc(parcelZza, zzsVar);
        parcelZza.writeTypedList(list);
        parcelZza.writeTypedList(list2);
        zzc(3, parcelZza);
    }

    public final void zze(zzy zzyVar, zzs zzsVar, zzj zzjVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games_v2.zzc.zzd(parcelZza, zzyVar);
        com.google.android.gms.internal.games_v2.zzc.zzc(parcelZza, zzsVar);
        com.google.android.gms.internal.games_v2.zzc.zzc(parcelZza, zzjVar);
        zzc(4, parcelZza);
    }
}

package com.google.android.gms.games.internal.v2.appshortcuts;

import android.content.Intent;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzx extends com.google.android.gms.internal.games_v2.zzb implements zzy {
    public zzx() {
        super("com.google.android.gms.games.internal.v2.appshortcuts.IAppShortcutsServiceCallback");
    }

    @Override // com.google.android.gms.internal.games_v2.zzb
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            Status status = (Status) com.google.android.gms.internal.games_v2.zzc.zza(parcel, Status.CREATOR);
            com.google.android.gms.internal.games_v2.zzc.zzb(parcel);
            zzd(status);
        } else if (i10 == 2) {
            zzh zzhVar = (zzh) com.google.android.gms.internal.games_v2.zzc.zza(parcel, zzh.CREATOR);
            com.google.android.gms.internal.games_v2.zzc.zzb(parcel);
            zzb(zzhVar);
        } else {
            if (i10 != 3) {
                return false;
            }
            Intent intent = (Intent) com.google.android.gms.internal.games_v2.zzc.zza(parcel, Intent.CREATOR);
            com.google.android.gms.internal.games_v2.zzc.zzb(parcel);
            zzc(intent);
        }
        return true;
    }
}

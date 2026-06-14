package com.google.android.gms.games.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzam extends com.google.android.gms.internal.games_v2.zzb implements zzan {
    public zzam() {
        super("com.google.android.gms.games.internal.IGamesClient");
    }

    @Override // com.google.android.gms.internal.games_v2.zzb
    protected final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1001) {
            return false;
        }
        com.google.android.gms.internal.games_v2.zzaf zzafVarZzb = zzb();
        parcel2.writeNoException();
        int i12 = com.google.android.gms.internal.games_v2.zzc.zza;
        parcel2.writeInt(1);
        zzafVarZzb.writeToParcel(parcel2, 1);
        return true;
    }
}

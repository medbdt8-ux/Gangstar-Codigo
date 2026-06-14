package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhh extends zzas implements zzhj {
    zzhh(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.tagmanager.internal.ITagManagerService");
    }

    @Override // com.google.android.gms.internal.gtm.zzhj
    public final void zze() throws RemoteException {
        zzl(102, zza());
    }

    @Override // com.google.android.gms.internal.gtm.zzhj
    public final void zzf(String str, Bundle bundle, String str2, long j10, boolean z10) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzau.zzd(parcelZza, bundle);
        parcelZza.writeString(str2);
        parcelZza.writeLong(j10);
        zzau.zzc(parcelZza, z10);
        zzl(101, parcelZza);
    }

    @Override // com.google.android.gms.internal.gtm.zzhj
    public final void zzg(String str, String str2, String str3) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.gtm.zzhj
    public final void zzh(String str, String str2, String str3, zzhg zzhgVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeString(null);
        zzau.zze(parcelZza, zzhgVar);
        zzl(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.gtm.zzhj
    public final void zzi() throws RemoteException {
        zzl(3, zza());
    }
}

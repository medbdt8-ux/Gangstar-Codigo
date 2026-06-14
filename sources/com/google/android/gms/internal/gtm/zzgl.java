package com.google.android.gms.internal.gtm;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
final class zzgl implements Runnable, zzpi {
    final /* synthetic */ zzgq zza;

    /* synthetic */ zzgl(zzgq zzgqVar, zzgk zzgkVar) {
        this.zza = zzgqVar;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        Preconditions.checkState(this.zza.zzm == 1);
        ArrayList arrayList = new ArrayList();
        this.zza.zzp = false;
        if (zzhs.zza().zze(this.zza.zzb)) {
            arrayList.add(0);
        } else {
            zzgq zzgqVar = this.zza;
            zzgqVar.zzp = zzgqVar.zzk.zzf();
            if (this.zza.zzp) {
                arrayList.add(1);
                arrayList.add(0);
            } else {
                arrayList.add(0);
                arrayList.add(1);
            }
            arrayList.add(2);
        }
        this.zza.zzf.zzc(this.zza.zzb, this.zza.zzd, this.zza.zzc, arrayList, this, this.zza.zzk);
    }

    @Override // com.google.android.gms.internal.gtm.zzpi
    public final void zza(zzps zzpsVar) {
        if (zzpsVar.getStatus() == Status.RESULT_SUCCESS) {
            this.zza.zzg.execute(new zzgp(this.zza, zzpsVar));
        } else {
            this.zza.zzg.execute(new zzgj(this.zza, null));
        }
    }
}

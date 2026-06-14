package com.google.android.gms.internal.gtm;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
final class zzgo implements Runnable, zzpi {
    final /* synthetic */ zzgq zza;

    @Override // java.lang.Runnable
    @WorkerThread
    public final void run() {
        Preconditions.checkState(this.zza.zzm == 2);
        if (zzhs.zza().zze(this.zza.zzb)) {
            return;
        }
        String str = this.zza.zzb;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 24);
        sb2.append("Refreshing container ");
        sb2.append(str);
        sb2.append("...");
        zzhl.zzd(sb2.toString());
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        this.zza.zzf.zzc(this.zza.zzb, this.zza.zzd, this.zza.zzc, arrayList, this, this.zza.zzk);
    }

    @Override // com.google.android.gms.internal.gtm.zzpi
    public final void zza(zzps zzpsVar) {
        if (zzpsVar.getStatus() != Status.RESULT_SUCCESS) {
            zzgq zzgqVar = this.zza;
            zzgq.zzr(zzgqVar, zzgqVar.zzk.zzc());
            return;
        }
        String str = this.zza.zzb;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 47);
        sb2.append("Refreshed container ");
        sb2.append(str);
        sb2.append(". Reinitializing runtime...");
        zzhl.zzd(sb2.toString());
        this.zza.zzg.execute(new zzgp(this.zza, zzpsVar));
    }
}

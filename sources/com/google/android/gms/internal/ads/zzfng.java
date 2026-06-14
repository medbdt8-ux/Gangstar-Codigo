package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import com.google.common.util.concurrent.k0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes6.dex */
public final class zzfng {
    private final Context zza;
    private final Executor zzb;
    private final zzgut zzc;
    private final com.google.android.gms.ads.internal.util.client.zzu zzd;
    private final zzfmy zze;
    private final zzflp zzf;
    private final zzcjk zzg;

    zzfng(Context context, Executor executor, zzgut zzgutVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzfmy zzfmyVar, zzflp zzflpVar, zzcjk zzcjkVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzgutVar;
        this.zzd = zzuVar;
        this.zze = zzfmyVar;
        this.zzf = zzflpVar;
        this.zzg = zzcjkVar;
    }

    public final void zza(List list, @Nullable com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzb((String) it.next(), zzvVar, null, null);
        }
    }

    public final void zzb(final String str, @Nullable com.google.android.gms.ads.internal.util.client.zzv zzvVar, @Nullable zzflm zzflmVar, @Nullable zzdbd zzdbdVar) {
        k0 k0VarSubmit;
        zzflc zzflcVarZzn = null;
        if (zzflp.zza() && ((Boolean) zzbgn.zzd.zze()).booleanValue()) {
            zzflcVarZzn = zzflc.zzn(this.zza, 14);
            zzflcVarZzn.zza();
        }
        if (zzvVar != null) {
            k0VarSubmit = new zzfmx(zzvVar.zza(), this.zzd, this.zzc, this.zze, this.zzg).zza(str);
        } else {
            k0VarSubmit = this.zzc.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzfnf
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return this.zza.zzc(str);
                }
            });
        }
        zzgui.zzr(k0VarSubmit, new zzfne(this, zzflcVarZzn, zzflmVar, zzdbdVar), this.zzb);
    }

    final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzt zzc(String str) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzjN)).booleanValue() || (!com.google.android.gms.ads.internal.zzt.zzc().zzi(str) && !com.google.android.gms.ads.internal.zzt.zzc().zzj(str))) {
            return this.zzd.zzc(str, null);
        }
        String strZzb = this.zzg.zzb();
        HashMap map = new HashMap();
        if (strZzb != null) {
            map.put((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzjO), strZzb);
        }
        return this.zzd.zzc(str, map);
    }

    final /* synthetic */ com.google.android.gms.ads.internal.util.client.zzu zzd() {
        return this.zzd;
    }

    final /* synthetic */ zzflp zze() {
        return this.zzf;
    }
}

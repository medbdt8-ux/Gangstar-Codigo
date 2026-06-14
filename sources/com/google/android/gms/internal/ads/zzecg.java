package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzecg implements zzeci {
    private final Map zza;
    private final zzgus zzb;
    private final zzdbs zzc;

    public zzecg(Map map, zzgus zzgusVar, zzdbs zzdbsVar) {
        this.zza = map;
        this.zzb = zzgusVar;
        this.zzc = zzdbsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeci
    public final k0 zza(final zzbxj zzbxjVar) {
        this.zzc.zzdT(zzbxjVar);
        k0 k0VarZzc = zzgui.zzc(new zzdzv(3));
        for (String str : ((String) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzjc)).split(",")) {
            final zzifw zzifwVar = (zzifw) this.zza.get(str.trim());
            if (zzifwVar != null) {
                k0VarZzc = zzgui.zzh(k0VarZzc, zzdzv.class, new zzgtq() { // from class: com.google.android.gms.internal.ads.zzecf
                    @Override // com.google.android.gms.internal.ads.zzgtq
                    public final /* synthetic */ k0 zza(Object obj) {
                        return ((zzeci) zzifwVar.zzb()).zza(zzbxjVar);
                    }
                }, this.zzb);
            }
        }
        zzgui.zzr(k0VarZzc, new zzece(this), zzcbv.zzg);
        return k0VarZzc;
    }

    final /* synthetic */ zzdbs zzb() {
        return this.zzc;
    }
}

package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.k0;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class zzcus {
    private final zzebk zza;
    private final zzfgn zzb;
    private final zzfks zzc;
    private final zzcns zzd;
    private final zzelc zze;
    private final zzded zzf;

    @Nullable
    private zzfgf zzg;
    private final zzecv zzh;
    private final zzcxs zzi;
    private final Executor zzj;
    private final zzecg zzk;
    private final zzehp zzl;

    zzcus(zzebk zzebkVar, zzfgn zzfgnVar, zzfks zzfksVar, zzcns zzcnsVar, zzelc zzelcVar, zzded zzdedVar, @Nullable zzfgf zzfgfVar, zzecv zzecvVar, zzcxs zzcxsVar, Executor executor, zzecg zzecgVar, zzehp zzehpVar) {
        this.zza = zzebkVar;
        this.zzb = zzfgnVar;
        this.zzc = zzfksVar;
        this.zzd = zzcnsVar;
        this.zze = zzelcVar;
        this.zzf = zzdedVar;
        this.zzg = zzfgfVar;
        this.zzh = zzecvVar;
        this.zzi = zzcxsVar;
        this.zzj = executor;
        this.zzk = zzecgVar;
        this.zzl = zzehpVar;
    }

    public final k0 zza(k0 k0Var) {
        if (this.zzg != null) {
            zzfks zzfksVar = this.zzc;
            zzfkm zzfkmVar = zzfkm.SERVER_TRANSACTION;
            Objects.requireNonNull(zzfksVar);
            return zzfkd.zza(zzgui.zza(this.zzg), zzfkmVar, zzfksVar).zzi();
        }
        com.google.android.gms.ads.internal.zzt.zzj().zzb();
        zzfkj zzfkjVarZza = this.zzc.zza(zzfkm.SERVER_TRANSACTION, k0Var);
        final zzecg zzecgVar = this.zzk;
        Objects.requireNonNull(zzecgVar);
        return zzfkjVarZza.zzc(new zzgtq() { // from class: com.google.android.gms.internal.ads.zzcur
            @Override // com.google.android.gms.internal.ads.zzgtq
            public final /* synthetic */ k0 zza(Object obj) {
                return zzecgVar.zza((zzbxj) obj);
            }
        }).zzi();
    }

    public final k0 zzb() {
        com.google.android.gms.ads.internal.client.zzm zzmVar = this.zzb.zzd;
        if (zzmVar.zzx == null && zzmVar.zzs == null) {
            return zza(this.zzi.zzb());
        }
        zzfks zzfksVar = this.zzc;
        zzfkm zzfkmVar = zzfkm.PRELOADED_LOADER;
        Objects.requireNonNull(zzfksVar);
        return zzfkd.zza(this.zza.zza(), zzfkmVar, zzfksVar).zzi();
    }

    public final k0 zzc(k0 k0Var) {
        zzfkj zzfkjVarZzc = this.zzc.zza(zzfkm.RENDERER, k0Var).zzb(new zzfjx() { // from class: com.google.android.gms.internal.ads.zzcuq
            @Override // com.google.android.gms.internal.ads.zzfjx
            public final /* synthetic */ Object zza(Object obj) throws Exception {
                zzfgf zzfgfVar = (zzfgf) obj;
                this.zza.zzi(zzfgfVar);
                return zzfgfVar;
            }
        }).zzc(this.zze);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzgh)).booleanValue()) {
            zzfkjVarZzc = zzfkjVarZzc.zzh(((Integer) com.google.android.gms.ads.internal.client.zzbd.zzc().zzd(zzbeu.zzgi)).intValue(), TimeUnit.SECONDS);
        }
        return zzfkjVarZzc.zzi();
    }

    public final zzded zzd() {
        return this.zzf;
    }

    public final k0 zze(final zzfij zzfijVar) {
        zzfjz zzfjzVarZzi = this.zzc.zza(zzfkm.GET_CACHE_KEY, this.zzi.zzb()).zzc(new zzgtq() { // from class: com.google.android.gms.internal.ads.zzcup
            @Override // com.google.android.gms.internal.ads.zzgtq
            public final /* synthetic */ k0 zza(Object obj) {
                return this.zza.zzj(zzfijVar, (zzbxj) obj);
            }
        }).zzi();
        zzgui.zzr(zzfjzVarZzi, new zzcun(this), this.zzj);
        return zzfjzVarZzi;
    }

    public final k0 zzf(zzbxj zzbxjVar) {
        zzfjz zzfjzVarZzi = this.zzc.zza(zzfkm.NOTIFY_CACHE_HIT, this.zzh.zzb(zzbxjVar)).zzi();
        zzgui.zzr(zzfjzVarZzi, new zzcuo(this), this.zzj);
        return zzfjzVarZzi;
    }

    public final com.google.android.gms.ads.internal.client.zze zzg(Throwable th) {
        return zzfhp.zzb(th, this.zzl);
    }

    public final void zzh(zzfgf zzfgfVar) {
        this.zzg = zzfgfVar;
    }

    final /* synthetic */ zzfgf zzi(zzfgf zzfgfVar) throws Exception {
        this.zzd.zza(zzfgfVar);
        return zzfgfVar;
    }

    final /* synthetic */ k0 zzj(zzfij zzfijVar, zzbxj zzbxjVar) {
        zzbxjVar.zzi = zzfijVar;
        return this.zzh.zza(zzbxjVar);
    }

    final /* synthetic */ zzded zzk() {
        return this.zzf;
    }
}

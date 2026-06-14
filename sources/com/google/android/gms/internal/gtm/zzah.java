package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes6.dex */
public final class zzah extends zzut<zzai, zzah> implements zzwl {
    private zzah() {
        super(zzai.zza);
    }

    public final zzah zza() {
        if (this.zzb) {
            zzF();
            this.zzb = false;
        }
        ((zzai) this.zza).zzf = zzuz.zzag();
        return this;
    }

    public final zzah zzb(String str) {
        if (this.zzb) {
            zzF();
            this.zzb = false;
        }
        zzai.zzl((zzai) this.zza, str);
        return this;
    }

    public final zzah zzc(zzaa zzaaVar) {
        if (this.zzb) {
            zzF();
            this.zzb = false;
        }
        zzai.zzk((zzai) this.zza, zzaaVar);
        return this;
    }

    /* synthetic */ zzah(zzn zznVar) {
        super(zzai.zza);
    }
}

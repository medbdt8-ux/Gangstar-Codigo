package com.google.android.gms.internal.ads;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class zzaaw implements zzbt {
    private final Context zza;
    private final zzbs zzb;
    private final SparseArray zzc;
    private final boolean zzd;
    private final zzabx zze;
    private final zzdc zzf;
    private final CopyOnWriteArraySet zzg;
    private final long zzh;
    private final zzabb zzi;
    private zzel zzj = new zzel(10);
    private zzv zzk;
    private zzdm zzl;

    @Nullable
    private Pair zzm;
    private int zzn;
    private int zzo;
    private long zzp;
    private long zzq;
    private int zzr;

    /* synthetic */ zzaaw(zzaao zzaaoVar, byte[] bArr) {
        this.zza = zzaaoVar.zze();
        zzbs zzbsVarZzg = zzaaoVar.zzg();
        zzbsVarZzg.getClass();
        this.zzb = zzbsVarZzg;
        this.zzc = new SparseArray();
        zzgpe.zzi();
        this.zzd = zzaaoVar.zzh();
        zzdc zzdcVarZzi = zzaaoVar.zzi();
        this.zzf = zzdcVarZzi;
        this.zzh = zzaaoVar.zzj() != -9223372036854775807L ? -zzaaoVar.zzj() : -9223372036854775807L;
        zzabb zzabbVarZzk = zzaaoVar.zzk();
        this.zzi = zzabbVarZzk;
        this.zze = new zzaab(zzaaoVar.zzf(), zzabbVarZzk, zzdcVarZzi);
        new zzaan(this);
        this.zzg = new CopyOnWriteArraySet();
        this.zzk = new zzt().zzM();
        this.zzp = -9223372036854775807L;
        this.zzq = -9223372036854775807L;
        this.zzr = -1;
        this.zzo = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zzi zzC(@Nullable zzi zziVar) {
        return (zziVar == null || !zziVar.zzf()) ? zzi.zza : zziVar;
    }

    final /* synthetic */ void zzA(long j10) {
        this.zzq = j10;
    }

    public final void zza(int i10) {
        this.zzr = 1;
    }

    public final zzabx zzb(int i10) {
        SparseArray sparseArray = this.zzc;
        if (zzep.zza(sparseArray, 0)) {
            return (zzabx) sparseArray.get(0);
        }
        zzaaq zzaaqVar = new zzaaq(this, this.zza, 0);
        this.zzg.add(zzaaqVar);
        sparseArray.put(0, zzaaqVar);
        return zzaaqVar;
    }

    public final void zzc(Surface surface, zzeh zzehVar) {
        Pair pair = this.zzm;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((zzeh) this.zzm.second).equals(zzehVar)) {
            return;
        }
        this.zzm = Pair.create(surface, zzehVar);
        zzehVar.zza();
        zzehVar.zzb();
    }

    public final void zzd() {
        zzeh zzehVar = zzeh.zza;
        zzehVar.zza();
        zzehVar.zzb();
        this.zzm = null;
    }

    public final void zze() {
        this.zze.zza();
    }

    public final void zzf() {
        this.zze.zzb();
    }

    public final void zzg() {
        if (this.zzo == 2) {
            return;
        }
        zzdm zzdmVar = this.zzl;
        if (zzdmVar != null) {
            zzdmVar.zzl(null);
        }
        this.zzm = null;
        this.zzo = 2;
    }

    final /* synthetic */ void zzh() {
        this.zzn--;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061 A[Catch: zzdj -> 0x0031, TRY_LEAVE, TryCatch #1 {zzdj -> 0x0031, blocks: (B:7:0x0010, B:9:0x0015, B:11:0x001b, B:14:0x0023, B:18:0x0033, B:20:0x0039, B:23:0x0040, B:28:0x0061), top: B:40:0x0010 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final /* synthetic */ boolean zzi(com.google.android.gms.internal.ads.zzv r11, int r12) throws com.google.android.gms.internal.ads.zzabw {
        /*
            r10 = this;
            int r12 = r10.zzo
            if (r12 != 0) goto L6
            r12 = 1
            goto L7
        L6:
            r12 = 0
        L7:
            com.google.android.gms.internal.ads.zzgmd.zzh(r12)
            com.google.android.gms.internal.ads.zzi r12 = r11.zzE
            com.google.android.gms.internal.ads.zzi r12 = zzC(r12)
            int r0 = r12.zzd     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            r1 = 7
            if (r0 != r1) goto L33
            int r0 = android.os.Build.VERSION.SDK_INT     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            r2 = 34
            if (r0 >= r2) goto L21
            boolean r0 = com.google.android.gms.internal.ads.zzdk.zzd()     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            if (r0 != 0) goto L23
        L21:
            r0 = r1
            goto L33
        L23:
            com.google.android.gms.internal.ads.zzh r12 = r12.zzd()     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            r0 = 6
            r12.zzc(r0)     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            com.google.android.gms.internal.ads.zzi r12 = r12.zzg()     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
        L2f:
            r2 = r12
            goto L64
        L31:
            r12 = move-exception
            goto L91
        L33:
            boolean r1 = com.google.android.gms.internal.ads.zzdk.zzc(r0)     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            if (r1 != 0) goto L5a
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            r2 = 29
            if (r1 >= r2) goto L40
            goto L5a
        L40:
            java.lang.String r12 = "PlaybackVidGraphWrapper"
            java.lang.String r1 = "Color transfer %d is not supported. Falling back to OpenGl tone mapping."
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            java.lang.String r2 = com.google.android.gms.internal.ads.zzep.zza     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            java.util.Locale r2 = java.util.Locale.US     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            java.lang.String r0 = java.lang.String.format(r2, r1, r0)     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            com.google.android.gms.internal.ads.zzdt.zzc(r12, r0)     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            com.google.android.gms.internal.ads.zzi r12 = com.google.android.gms.internal.ads.zzi.zza     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            goto L2f
        L5a:
            r1 = 2
            if (r0 == r1) goto L61
            r1 = 10
            if (r0 != r1) goto L2f
        L61:
            com.google.android.gms.internal.ads.zzi r12 = com.google.android.gms.internal.ads.zzi.zza     // Catch: com.google.android.gms.internal.ads.zzdj -> L31
            goto L2f
        L64:
            com.google.android.gms.internal.ads.zzdc r12 = r10.zzf
            android.os.Looper r0 = android.os.Looper.myLooper()
            r0.getClass()
            r9 = 0
            com.google.android.gms.internal.ads.zzdm r12 = r12.zzd(r0, r9)
            r10.zzl = r12
            com.google.android.gms.internal.ads.zzbs r0 = r10.zzb     // Catch: com.google.android.gms.internal.ads.zzbo -> L8a
            android.content.Context r1 = r10.zza     // Catch: com.google.android.gms.internal.ads.zzbo -> L8a
            com.google.android.gms.internal.ads.zzl r3 = com.google.android.gms.internal.ads.zzl.zzb     // Catch: com.google.android.gms.internal.ads.zzbo -> L8a
            java.util.Objects.requireNonNull(r12)     // Catch: com.google.android.gms.internal.ads.zzbo -> L8a
            com.google.android.gms.internal.ads.zzaap r5 = new com.google.android.gms.internal.ads.zzaap     // Catch: com.google.android.gms.internal.ads.zzbo -> L8a
            r5.<init>()     // Catch: com.google.android.gms.internal.ads.zzbo -> L8a
            r6 = 0
            r8 = 0
            r4 = r10
            r0.zza(r1, r2, r3, r4, r5, r6, r8)     // Catch: com.google.android.gms.internal.ads.zzbo -> L8a
            throw r9     // Catch: com.google.android.gms.internal.ads.zzbo -> L8a
        L8a:
            r12 = move-exception
            com.google.android.gms.internal.ads.zzabw r0 = new com.google.android.gms.internal.ads.zzabw
            r0.<init>(r12, r11)
            throw r0
        L91:
            com.google.android.gms.internal.ads.zzabw r0 = new com.google.android.gms.internal.ads.zzabw
            r0.<init>(r12, r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaaw.zzi(com.google.android.gms.internal.ads.zzv, int):boolean");
    }

    final /* synthetic */ boolean zzj(boolean z10) {
        return this.zze.zzh(false);
    }

    final /* synthetic */ void zzk() {
        this.zze.zzi();
    }

    final /* synthetic */ void zzl(long j10, long j11) throws zzabw {
        this.zze.zzv(j10, j11);
    }

    final /* synthetic */ void zzm(boolean z10) {
        if (this.zzo == 1) {
            this.zzn++;
            zzabx zzabxVar = this.zze;
            zzabxVar.zzg(z10);
            while (this.zzj.zzc() > 1) {
                this.zzj.zzd();
            }
            if (this.zzj.zzc() == 1) {
                zzaav zzaavVar = (zzaav) this.zzj.zzd();
                zzaavVar.getClass();
                zzabxVar.zzs(1, this.zzk, zzaavVar.zza, zzaavVar.zzb, zzgpe.zzi());
            }
            this.zzp = -9223372036854775807L;
            this.zzq = -9223372036854775807L;
            zzdm zzdmVar = this.zzl;
            zzdmVar.getClass();
            zzdmVar.zzm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzaar
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzh();
                }
            });
        }
    }

    final /* synthetic */ void zzn(boolean z10) {
        this.zze.zzw(z10);
    }

    final /* synthetic */ void zzo() {
        this.zze.zzt();
    }

    final /* synthetic */ void zzp(zzaax zzaaxVar) {
        this.zze.zzl(zzaaxVar);
    }

    final /* synthetic */ void zzq(float f10) {
        this.zzi.zzc(f10);
        this.zze.zzm(f10);
    }

    final /* synthetic */ void zzr(int i10) {
        this.zze.zzr(i10);
    }

    final /* synthetic */ boolean zzs() {
        int i10 = this.zzr;
        return i10 != -1 && i10 == 0;
    }

    final /* synthetic */ boolean zzt() {
        return this.zzd;
    }

    final /* synthetic */ long zzu() {
        return this.zzh;
    }

    final /* synthetic */ zzabb zzv() {
        return this.zzi;
    }

    final /* synthetic */ zzel zzw() {
        return this.zzj;
    }

    final /* synthetic */ void zzx(zzel zzelVar) {
        this.zzj = zzelVar;
    }

    final /* synthetic */ long zzy() {
        return this.zzp;
    }

    final /* synthetic */ long zzz() {
        return this.zzq;
    }
}

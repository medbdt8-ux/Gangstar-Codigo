package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public final class zztw implements zzvn {
    private final zzadg zza;

    @Nullable
    private zzada zzb;

    @Nullable
    private zzadb zzc;

    public zztw(zzadg zzadgVar) {
        this.zza = zzadgVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // com.google.android.gms.internal.ads.zzvn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(com.google.android.gms.internal.ads.zzj r8, android.net.Uri r9, java.util.Map r10, long r11, long r13, com.google.android.gms.internal.ads.zzadd r15) throws java.io.IOException {
        /*
            r7 = this;
            com.google.android.gms.internal.ads.zzacr r6 = new com.google.android.gms.internal.ads.zzacr
            r0 = r6
            r1 = r8
            r2 = r11
            r4 = r13
            r0.<init>(r1, r2, r4)
            r7.zzc = r6
            com.google.android.gms.internal.ads.zzada r8 = r7.zzb
            if (r8 == 0) goto L10
            return
        L10:
            com.google.android.gms.internal.ads.zzadg r8 = r7.zza
            com.google.android.gms.internal.ads.zzada[] r8 = r8.zzb(r9, r10)
            int r10 = r8.length
            com.google.android.gms.internal.ads.zzgpb r13 = com.google.android.gms.internal.ads.zzgpe.zzv(r10)
            r14 = 0
            r0 = 1
            if (r10 != r0) goto L24
            r8 = r8[r14]
            r7.zzb = r8
            goto L7f
        L24:
            r1 = r14
        L25:
            if (r1 >= r10) goto L7b
            r2 = r8[r1]
            boolean r3 = r2.zza(r6)     // Catch: java.lang.Throwable -> L38 java.io.EOFException -> L6b
            if (r3 == 0) goto L3a
            r7.zzb = r2     // Catch: java.lang.Throwable -> L38 java.io.EOFException -> L6b
            com.google.android.gms.internal.ads.zzgmd.zzh(r0)
            r6.zzl()
            goto L7b
        L38:
            r8 = move-exception
            goto L57
        L3a:
            java.util.List r2 = r2.zzb()     // Catch: java.lang.Throwable -> L38 java.io.EOFException -> L6b
            r13.zzh(r2)     // Catch: java.lang.Throwable -> L38 java.io.EOFException -> L6b
            com.google.android.gms.internal.ads.zzada r2 = r7.zzb
            if (r2 != 0) goto L4d
            long r2 = r6.zzn()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L4f
        L4d:
            r2 = r0
            goto L50
        L4f:
            r2 = r14
        L50:
            com.google.android.gms.internal.ads.zzgmd.zzh(r2)
            r6.zzl()
            goto L78
        L57:
            com.google.android.gms.internal.ads.zzada r9 = r7.zzb
            if (r9 != 0) goto L63
            long r9 = r6.zzn()
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L64
        L63:
            r14 = r0
        L64:
            com.google.android.gms.internal.ads.zzgmd.zzh(r14)
            r6.zzl()
            throw r8
        L6b:
            com.google.android.gms.internal.ads.zzada r2 = r7.zzb
            if (r2 != 0) goto L4d
            long r2 = r6.zzn()
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 != 0) goto L4f
            goto L4d
        L78:
            int r1 = r1 + 1
            goto L25
        L7b:
            com.google.android.gms.internal.ads.zzada r10 = r7.zzb
            if (r10 == 0) goto L85
        L7f:
            com.google.android.gms.internal.ads.zzada r8 = r7.zzb
            r8.zzc(r15)
            return
        L85:
            com.google.android.gms.internal.ads.zzww r10 = new com.google.android.gms.internal.ads.zzww
            com.google.android.gms.internal.ads.zzgpe r8 = com.google.android.gms.internal.ads.zzgpe.zzr(r8)
            com.google.android.gms.internal.ads.zztv r11 = com.google.android.gms.internal.ads.zztv.zza
            java.util.List r8 = com.google.android.gms.internal.ads.zzgqe.zzc(r8, r11)
            java.lang.String r11 = ", "
            java.lang.String r8 = com.google.android.gms.internal.ads.zzglx.zzd(r8, r11)
            int r11 = r8.length()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            int r11 = r11 + 58
            r12.<init>(r11)
            java.lang.String r11 = "None of the available extractors ("
            r12.append(r11)
            r12.append(r8)
            java.lang.String r8 = ") could read the stream."
            r12.append(r8)
            java.lang.String r8 = r12.toString()
            com.google.android.gms.internal.ads.zzgpe r11 = r13.zzi()
            r10.<init>(r8, r9, r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztw.zza(com.google.android.gms.internal.ads.zzj, android.net.Uri, java.util.Map, long, long, com.google.android.gms.internal.ads.zzadd):void");
    }

    @Override // com.google.android.gms.internal.ads.zzvn
    public final void zzb() {
        if (this.zzb != null) {
            this.zzb = null;
        }
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzvn
    public final void zzc() {
        zzada zzadaVar = this.zzb;
        if (zzadaVar != null && (zzadaVar instanceof zzahs)) {
            ((zzahs) zzadaVar).zzg();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvn
    public final long zzd() {
        zzadb zzadbVar = this.zzc;
        if (zzadbVar != null) {
            return zzadbVar.zzn();
        }
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzvn
    public final void zze(long j10, long j11) {
        zzada zzadaVar = this.zzb;
        zzadaVar.getClass();
        zzadaVar.zze(j10, j11);
    }

    @Override // com.google.android.gms.internal.ads.zzvn
    public final int zzf(zzaea zzaeaVar) throws IOException {
        zzadb zzadbVar;
        zzada zzadaVar = this.zzb;
        if (zzadaVar == null || (zzadbVar = this.zzc) == null) {
            throw null;
        }
        return zzadaVar.zzd(zzadbVar, zzaeaVar);
    }
}

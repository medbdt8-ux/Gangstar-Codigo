package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzanj implements zzaof {
    private final zzamq zza;
    private final zzef zzb = new zzef(new byte[10], 10);
    private int zzc = 0;
    private int zzd;
    private zzem zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzanj(zzamq zzamqVar) {
        this.zza = zzamqVar;
    }

    private final void zze(int i10) {
        this.zzc = i10;
        this.zzd = 0;
    }

    private final boolean zzf(zzeg zzegVar, @Nullable byte[] bArr, int i10) {
        int iMin = Math.min(zzegVar.zzd(), i10 - this.zzd);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            zzegVar.zzk(iMin);
        } else {
            zzegVar.zzm(bArr, this.zzd, iMin);
        }
        int i11 = this.zzd + iMin;
        this.zzd = i11;
        return i11 == i10;
    }

    @Override // com.google.android.gms.internal.ads.zzaof
    public final void zza(zzem zzemVar, zzadd zzaddVar, zzaoe zzaoeVar) {
        this.zze = zzemVar;
        this.zza.zzb(zzaddVar, zzaoeVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaof
    public final void zzb() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zza();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [com.google.android.gms.internal.ads.zzef] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v6, types: [int] */
    /* JADX WARN: Type inference failed for: r9v7, types: [com.google.android.gms.internal.ads.zzamq] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzaof
    public final void zzc(zzeg zzegVar, int i10) throws zzat {
        int i11;
        int i12;
        ?? r22;
        zzeg zzegVar2;
        int i13;
        int i14;
        int i15;
        long jZze;
        char c10;
        zzeg zzegVar3 = zzegVar;
        this.zze.getClass();
        int i16 = -1;
        int i17 = 2;
        ?? r62 = 0;
        if ((i10 & 1) != 0) {
            int i18 = this.zzc;
            if (i18 != 0 && i18 != 1) {
                if (i18 != 2) {
                    int i19 = this.zzj;
                    if (i19 != -1) {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i19).length() + 48);
                        sb2.append("Unexpected start indicator: expected ");
                        sb2.append(i19);
                        sb2.append(" more bytes");
                        zzdt.zzc("PesReader", sb2.toString());
                    }
                    this.zza.zze(zzegVar.zze() == 0);
                } else {
                    zzdt.zzc("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            zze(1);
        }
        int i20 = i10;
        while (zzegVar.zzd() > 0) {
            int i21 = this.zzc;
            if (i21 == 0) {
                i11 = i20;
                i12 = i17;
                r22 = r62;
                zzegVar2 = zzegVar3;
                i13 = i16;
                zzegVar2.zzk(zzegVar.zzd());
            } else if (i21 == 1) {
                i11 = i20;
                zzef zzefVar = this.zzb;
                zzegVar2 = zzegVar;
                if (zzf(zzegVar2, zzefVar.zza, 9)) {
                    r22 = 0;
                    zzefVar.zzf(0);
                    int iZzj = zzefVar.zzj(24);
                    if (iZzj != 1) {
                        StringBuilder sb3 = new StringBuilder(String.valueOf(iZzj).length() + 30);
                        sb3.append("Unexpected start code prefix: ");
                        sb3.append(iZzj);
                        zzdt.zzc("PesReader", sb3.toString());
                        i13 = -1;
                        this.zzj = -1;
                        i14 = 0;
                        i12 = 2;
                    } else {
                        zzefVar.zzh(8);
                        int iZzj2 = zzefVar.zzj(16);
                        zzefVar.zzh(5);
                        this.zzk = zzefVar.zzi();
                        i12 = 2;
                        zzefVar.zzh(2);
                        this.zzf = zzefVar.zzi();
                        this.zzg = zzefVar.zzi();
                        zzefVar.zzh(6);
                        int iZzj3 = zzefVar.zzj(8);
                        this.zzi = iZzj3;
                        if (iZzj2 == 0) {
                            this.zzj = -1;
                            i13 = -1;
                        } else {
                            int i22 = (iZzj2 - 3) - iZzj3;
                            this.zzj = i22;
                            if (i22 < 0) {
                                StringBuilder sb4 = new StringBuilder(String.valueOf(i22).length() + 36);
                                sb4.append("Found negative packet payload size: ");
                                sb4.append(i22);
                                zzdt.zzc("PesReader", sb4.toString());
                                i13 = -1;
                                this.zzj = -1;
                            } else {
                                i13 = -1;
                            }
                        }
                        i14 = 2;
                    }
                    zze(i14);
                } else {
                    i13 = -1;
                    r22 = 0;
                    i12 = 2;
                }
            } else if (i21 != i17) {
                int iZzd = zzegVar.zzd();
                int i23 = this.zzj;
                ?? r92 = i23 == i16 ? r62 : iZzd - i23;
                if (r92 > 0) {
                    iZzd -= r92;
                    zzegVar3.zzf(zzegVar.zzg() + iZzd);
                }
                ?? r93 = this.zza;
                r93.zzd(zzegVar3);
                int i24 = this.zzj;
                if (i24 != i16) {
                    int i25 = i24 - iZzd;
                    this.zzj = i25;
                    if (i25 == 0) {
                        r93.zze(r62);
                        zze(1);
                    }
                }
                i11 = i20;
                i12 = i17;
                r22 = r62;
                zzegVar2 = zzegVar3;
                i13 = i16;
            } else {
                int iMin = Math.min(10, this.zzi);
                ?? r10 = this.zzb;
                if (zzf(zzegVar3, r10.zza, iMin) && zzf(zzegVar3, null, this.zzi)) {
                    r10.zzf(r62);
                    if (this.zzf) {
                        r10.zzh(4);
                        long jZzj = r10.zzj(3);
                        r10.zzh(1);
                        int iZzj4 = r10.zzj(15) << 15;
                        r10.zzh(1);
                        long jZzj2 = r10.zzj(15);
                        r10.zzh(1);
                        if (this.zzh || !this.zzg) {
                            i15 = i20;
                            c10 = 30;
                        } else {
                            r10.zzh(4);
                            long jZzj3 = ((long) r10.zzj(3)) << 30;
                            r10.zzh(1);
                            int iZzj5 = r10.zzj(15) << 15;
                            r10.zzh(1);
                            i15 = i20;
                            long jZzj4 = r10.zzj(15);
                            r10.zzh(1);
                            this.zze.zze(jZzj4 | ((long) iZzj5) | jZzj3);
                            this.zzh = true;
                            c10 = 30;
                        }
                        jZze = this.zze.zze((jZzj << c10) | ((long) iZzj4) | jZzj2);
                    } else {
                        i15 = i20;
                        jZze = -9223372036854775807L;
                    }
                    int i26 = i15 | (true != this.zzk ? 0 : 4);
                    this.zza.zzc(jZze, i26);
                    zze(3);
                    zzegVar3 = zzegVar;
                    i20 = i26;
                    i16 = -1;
                    i17 = 2;
                    r62 = 0;
                } else {
                    i11 = i20;
                    i13 = i16;
                    i12 = i17;
                    r22 = r62;
                    zzegVar2 = zzegVar;
                }
            }
            i16 = i13;
            r62 = r22;
            zzegVar3 = zzegVar2;
            i17 = i12;
            i20 = i11;
        }
    }

    public final boolean zzd(boolean z10) {
        return this.zzc == 3 && this.zzj == -1;
    }
}

package com.google.android.gms.internal.gtm;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzak extends zzuv<zzak, zzal> implements zzwl {
    private static final zzvf<Integer, zzao> zze = new zzvf<Integer, zzao>() { // from class: com.google.android.gms.internal.gtm.zzak.1
        @Override // com.google.android.gms.internal.gtm.zzvf
        /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
        public zzao zzb(Integer num) {
            zzao zzaoVarZzb = zzao.zzb(num.intValue());
            return zzaoVarZzb == null ? zzao.ESCAPE_HTML : zzaoVarZzb;
        }
    };
    private static final zzak zzf;
    private int zzg;
    private long zzo;
    private boolean zzp;
    private boolean zzs;
    private byte zzt = 2;
    private int zzh = 1;
    private String zzi = "";
    private zzvh<zzak> zzj = zzuz.zzag();
    private zzvh<zzak> zzk = zzuz.zzag();
    private zzvh<zzak> zzl = zzuz.zzag();
    private String zzm = "";
    private String zzn = "";
    private zzvh<zzak> zzq = zzuz.zzag();
    private zzve zzr = zzuz.zzaf();

    static {
        zzak zzakVar = new zzak();
        zzf = zzakVar;
        zzuz.zzak(zzak.class, zzakVar);
    }

    private zzak() {
    }

    static /* synthetic */ void zzA(zzak zzakVar, String str) {
        str.getClass();
        zzakVar.zzg |= 4;
        zzakVar.zzm = str;
    }

    static /* synthetic */ void zzB(zzak zzakVar, String str) {
        str.getClass();
        zzakVar.zzg |= 8;
        zzakVar.zzn = str;
    }

    static /* synthetic */ void zzC(zzak zzakVar, String str) {
        str.getClass();
        zzakVar.zzg |= 2;
        zzakVar.zzi = str;
    }

    static /* synthetic */ void zzD(zzak zzakVar, long j10) {
        zzakVar.zzg |= 16;
        zzakVar.zzo = j10;
    }

    static /* synthetic */ void zzE(zzak zzakVar, boolean z10) {
        zzakVar.zzg |= 32;
        zzakVar.zzp = z10;
    }

    static /* synthetic */ void zzF(zzak zzakVar, zzak zzakVar2) {
        zzakVar2.getClass();
        zzvh<zzak> zzvhVar = zzakVar.zzq;
        if (!zzvhVar.zzc()) {
            zzakVar.zzq = zzuz.zzah(zzvhVar);
        }
        zzakVar.zzq.add(zzakVar2);
    }

    static /* synthetic */ void zzH(zzak zzakVar, Iterable iterable) {
        zzve zzveVar = zzakVar.zzr;
        if (!zzveVar.zzc()) {
            int size = zzveVar.size();
            zzakVar.zzr = zzveVar.zzd(size == 0 ? 10 : size + size);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            zzakVar.zzr.zzh(((zzao) it.next()).zza());
        }
    }

    static /* synthetic */ void zzJ(zzak zzakVar, boolean z10) {
        zzakVar.zzg |= 64;
        zzakVar.zzs = z10;
    }

    static /* synthetic */ void zzK(zzak zzakVar, zzak zzakVar2) {
        zzakVar2.getClass();
        zzakVar.zzal();
        zzakVar.zzj.add(zzakVar2);
    }

    static /* synthetic */ void zzL(zzak zzakVar, Iterable iterable) {
        zzakVar.zzal();
        zzsh.zzS(iterable, zzakVar.zzj);
    }

    static /* synthetic */ void zzP(zzak zzakVar, int i10) {
        zzakVar.zzh = i10;
        zzakVar.zzg |= 1;
    }

    private final void zzal() {
        zzvh<zzak> zzvhVar = this.zzj;
        if (zzvhVar.zzc()) {
            return;
        }
        this.zzj = zzuz.zzah(zzvhVar);
    }

    private final void zzam() {
        zzvh<zzak> zzvhVar = this.zzk;
        if (zzvhVar.zzc()) {
            return;
        }
        this.zzk = zzuz.zzah(zzvhVar);
    }

    private final void zzan() {
        zzvh<zzak> zzvhVar = this.zzl;
        if (zzvhVar.zzc()) {
            return;
        }
        this.zzl = zzuz.zzah(zzvhVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static zzal zzg() {
        return (zzal) zzf.zzY();
    }

    public static zzak zzi() {
        return zzf;
    }

    static /* synthetic */ void zzu(zzak zzakVar, zzak zzakVar2) {
        zzakVar2.getClass();
        zzakVar.zzam();
        zzakVar.zzk.add(zzakVar2);
    }

    static /* synthetic */ void zzv(zzak zzakVar, Iterable iterable) {
        zzakVar.zzam();
        zzsh.zzS(iterable, zzakVar.zzk);
    }

    static /* synthetic */ void zzx(zzak zzakVar, zzak zzakVar2) {
        zzakVar2.getClass();
        zzakVar.zzan();
        zzakVar.zzl.add(zzakVar2);
    }

    static /* synthetic */ void zzy(zzak zzakVar, Iterable iterable) {
        zzakVar.zzan();
        zzsh.zzS(iterable, zzakVar.zzl);
    }

    public final boolean zzM() {
        return this.zzp;
    }

    public final boolean zzN() {
        return this.zzs;
    }

    public final int zzO() {
        int iZza = zzar.zza(this.zzh);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    public final int zza() {
        return this.zzj.size();
    }

    @Override // com.google.android.gms.internal.gtm.zzuz
    protected final Object zzb(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzt);
        }
        if (i11 == 2) {
            return zzuz.zzaj(zzf, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0005\u0005\u0001ᔌ\u0000\u0002ဈ\u0001\u0003Л\u0004Л\u0005Л\u0006ဈ\u0002\u0007ဈ\u0003\bဂ\u0004\tဇ\u0006\n\u001e\u000bЛ\fဇ\u0005", new Object[]{"zzg", "zzh", zzaq.zza, "zzi", "zzj", zzak.class, "zzk", zzak.class, "zzl", zzak.class, "zzm", "zzn", "zzo", "zzs", "zzr", zzao.zzc(), "zzq", zzak.class, "zzp"});
        }
        if (i11 == 3) {
            return new zzak();
        }
        zzaj zzajVar = null;
        if (i11 == 4) {
            return new zzal(zzajVar);
        }
        if (i11 == 5) {
            return zzf;
        }
        this.zzt = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int zzc() {
        return this.zzk.size();
    }

    public final int zzd() {
        return this.zzl.size();
    }

    public final int zze() {
        return this.zzq.size();
    }

    public final long zzf() {
        return this.zzo;
    }

    public final zzak zzj(int i10) {
        return this.zzj.get(i10);
    }

    public final zzak zzk(int i10) {
        return this.zzk.get(i10);
    }

    public final zzak zzl(int i10) {
        return this.zzl.get(i10);
    }

    public final zzak zzm(int i10) {
        return this.zzq.get(i10);
    }

    public final String zzn() {
        return this.zzn;
    }

    public final String zzo() {
        return this.zzm;
    }

    public final String zzp() {
        return this.zzi;
    }

    public final List<zzao> zzq() {
        return new zzvg(this.zzr, zze);
    }

    public final List<zzak> zzr() {
        return this.zzj;
    }

    public final List<zzak> zzs() {
        return this.zzq;
    }
}

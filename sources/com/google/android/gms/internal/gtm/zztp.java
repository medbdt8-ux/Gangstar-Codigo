package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class zztp {
    private final zzto zza;

    private zztp(zzto zztoVar) {
        zzvi.zzf(zztoVar, "output");
        this.zza = zztoVar;
        zztoVar.zza = this;
    }

    public static zztp zza(zzto zztoVar) {
        zztp zztpVar = zztoVar.zza;
        return zztpVar != null ? zztpVar : new zztp(zztoVar);
    }

    public final void zzA(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzh(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).longValue();
            i12 += 8;
        }
        this.zza.zzq(i12);
        while (i11 < list.size()) {
            this.zza.zzi(list.get(i11).longValue());
            i11++;
        }
    }

    public final void zzB(int i10, int i11) throws IOException {
        this.zza.zzp(i10, (i11 >> 31) ^ (i11 + i11));
    }

    public final void zzC(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                zzto zztoVar = this.zza;
                int iIntValue = list.get(i11).intValue();
                zztoVar.zzp(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int iZzD = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            int iIntValue2 = list.get(i12).intValue();
            iZzD += zzto.zzD((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
        }
        this.zza.zzq(iZzD);
        while (i11 < list.size()) {
            zzto zztoVar2 = this.zza;
            int iIntValue3 = list.get(i11).intValue();
            zztoVar2.zzq((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
            i11++;
        }
    }

    public final void zzD(int i10, long j10) throws IOException {
        this.zza.zzr(i10, (j10 >> 63) ^ (j10 + j10));
    }

    public final void zzE(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                zzto zztoVar = this.zza;
                long jLongValue = list.get(i11).longValue();
                zztoVar.zzr(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int iZzE = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long jLongValue2 = list.get(i12).longValue();
            iZzE += zzto.zzE((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        this.zza.zzq(iZzE);
        while (i11 < list.size()) {
            zzto zztoVar2 = this.zza;
            long jLongValue3 = list.get(i11).longValue();
            zztoVar2.zzs((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i11++;
        }
    }

    public final void zzF(int i10) throws IOException {
        this.zza.zzo(i10, 3);
    }

    public final void zzG(int i10, String str) throws IOException {
        this.zza.zzm(i10, str);
    }

    public final void zzH(int i10, List<String> list) throws IOException {
        int i11 = 0;
        if (!(list instanceof zzvs)) {
            while (i11 < list.size()) {
                this.zza.zzm(i10, list.get(i11));
                i11++;
            }
            return;
        }
        zzvs zzvsVar = (zzvs) list;
        while (i11 < list.size()) {
            Object objZzf = zzvsVar.zzf(i11);
            if (objZzf instanceof String) {
                this.zza.zzm(i10, (String) objZzf);
            } else {
                this.zza.zze(i10, (zztd) objZzf);
            }
            i11++;
        }
    }

    public final void zzI(int i10, int i11) throws IOException {
        this.zza.zzp(i10, i11);
    }

    public final void zzJ(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzp(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int iZzD = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZzD += zzto.zzD(list.get(i12).intValue());
        }
        this.zza.zzq(iZzD);
        while (i11 < list.size()) {
            this.zza.zzq(list.get(i11).intValue());
            i11++;
        }
    }

    public final void zzK(int i10, long j10) throws IOException {
        this.zza.zzr(i10, j10);
    }

    public final void zzL(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzr(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int iZzE = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZzE += zzto.zzE(list.get(i12).longValue());
        }
        this.zza.zzq(iZzE);
        while (i11 < list.size()) {
            this.zza.zzs(list.get(i11).longValue());
            i11++;
        }
    }

    public final void zzb(int i10, boolean z10) throws IOException {
        this.zza.zzd(i10, z10);
    }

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
    public final void zzc(int i10, List<Boolean> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzd(i10, list.get(i11).booleanValue());
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).booleanValue();
            i12++;
        }
        this.zza.zzq(i12);
        while (i11 < list.size()) {
            this.zza.zzb(list.get(i11).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    public final void zzd(int i10, zztd zztdVar) throws IOException {
        this.zza.zze(i10, zztdVar);
    }

    public final void zze(int i10, List<zztd> list) throws IOException {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.zza.zze(i10, list.get(i11));
        }
    }

    public final void zzf(int i10, double d10) throws IOException {
        this.zza.zzh(i10, Double.doubleToRawLongBits(d10));
    }

    public final void zzg(int i10, List<Double> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzh(i10, Double.doubleToRawLongBits(list.get(i11).doubleValue()));
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).doubleValue();
            i12 += 8;
        }
        this.zza.zzq(i12);
        while (i11 < list.size()) {
            this.zza.zzi(Double.doubleToRawLongBits(list.get(i11).doubleValue()));
            i11++;
        }
    }

    public final void zzh(int i10) throws IOException {
        this.zza.zzo(i10, 4);
    }

    public final void zzi(int i10, int i11) throws IOException {
        this.zza.zzj(i10, i11);
    }

    public final void zzj(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzj(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int iZzx = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZzx += zzto.zzx(list.get(i12).intValue());
        }
        this.zza.zzq(iZzx);
        while (i11 < list.size()) {
            this.zza.zzk(list.get(i11).intValue());
            i11++;
        }
    }

    public final void zzk(int i10, int i11) throws IOException {
        this.zza.zzf(i10, i11);
    }

    public final void zzl(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzf(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).intValue();
            i12 += 4;
        }
        this.zza.zzq(i12);
        while (i11 < list.size()) {
            this.zza.zzg(list.get(i11).intValue());
            i11++;
        }
    }

    public final void zzm(int i10, long j10) throws IOException {
        this.zza.zzh(i10, j10);
    }

    public final void zzn(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzh(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).longValue();
            i12 += 8;
        }
        this.zza.zzq(i12);
        while (i11 < list.size()) {
            this.zza.zzi(list.get(i11).longValue());
            i11++;
        }
    }

    public final void zzo(int i10, float f10) throws IOException {
        this.zza.zzf(i10, Float.floatToRawIntBits(f10));
    }

    public final void zzp(int i10, List<Float> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzf(i10, Float.floatToRawIntBits(list.get(i11).floatValue()));
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).floatValue();
            i12 += 4;
        }
        this.zza.zzq(i12);
        while (i11 < list.size()) {
            this.zza.zzg(Float.floatToRawIntBits(list.get(i11).floatValue()));
            i11++;
        }
    }

    public final void zzq(int i10, Object obj, zzwx zzwxVar) throws IOException {
        zzto zztoVar = this.zza;
        zztoVar.zzo(i10, 3);
        zzwxVar.zzn((zzwk) obj, zztoVar.zza);
        zztoVar.zzo(i10, 4);
    }

    public final void zzr(int i10, int i11) throws IOException {
        this.zza.zzj(i10, i11);
    }

    public final void zzs(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzj(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int iZzx = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZzx += zzto.zzx(list.get(i12).intValue());
        }
        this.zza.zzq(iZzx);
        while (i11 < list.size()) {
            this.zza.zzk(list.get(i11).intValue());
            i11++;
        }
    }

    public final void zzt(int i10, long j10) throws IOException {
        this.zza.zzr(i10, j10);
    }

    public final void zzu(int i10, List<Long> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzr(i10, list.get(i11).longValue());
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int iZzE = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iZzE += zzto.zzE(list.get(i12).longValue());
        }
        this.zza.zzq(iZzE);
        while (i11 < list.size()) {
            this.zza.zzs(list.get(i11).longValue());
            i11++;
        }
    }

    public final void zzv(int i10, Object obj, zzwx zzwxVar) throws IOException {
        zzwk zzwkVar = (zzwk) obj;
        zztl zztlVar = (zztl) this.zza;
        zztlVar.zzq((i10 << 3) | 2);
        zzsh zzshVar = (zzsh) zzwkVar;
        int iZzQ = zzshVar.zzQ();
        if (iZzQ == -1) {
            iZzQ = zzwxVar.zza(zzshVar);
            zzshVar.zzT(iZzQ);
        }
        zztlVar.zzq(iZzQ);
        zzwxVar.zzn(zzwkVar, zztlVar.zza);
    }

    public final void zzw(int i10, Object obj) throws IOException {
        if (obj instanceof zztd) {
            zztl zztlVar = (zztl) this.zza;
            zztlVar.zzq(11);
            zztlVar.zzp(2, i10);
            zztlVar.zze(3, (zztd) obj);
            zztlVar.zzq(12);
            return;
        }
        zzto zztoVar = this.zza;
        zzwk zzwkVar = (zzwk) obj;
        zztl zztlVar2 = (zztl) zztoVar;
        zztlVar2.zzq(11);
        zztlVar2.zzp(2, i10);
        zztlVar2.zzq(26);
        zztlVar2.zzq(zzwkVar.zzX());
        zzwkVar.zzaq(zztoVar);
        zztlVar2.zzq(12);
    }

    public final void zzx(int i10, int i11) throws IOException {
        this.zza.zzf(i10, i11);
    }

    public final void zzy(int i10, List<Integer> list, boolean z10) throws IOException {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.zza.zzf(i10, list.get(i11).intValue());
                i11++;
            }
            return;
        }
        this.zza.zzo(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            list.get(i13).intValue();
            i12 += 4;
        }
        this.zza.zzq(i12);
        while (i11 < list.size()) {
            this.zza.zzg(list.get(i11).intValue());
            i11++;
        }
    }

    public final void zzz(int i10, long j10) throws IOException {
        this.zza.zzh(i10, j10);
    }
}

package com.google.android.gms.internal.gtm;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes6.dex */
final class zzwz {
    private static final Class<?> zza;
    private static final zzxo<?, ?> zzb;
    private static final zzxo<?, ?> zzc;
    private static final zzxo<?, ?> zzd;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        zza = cls;
        zzb = zzab(false);
        zzc = zzab(true);
        zzd = new zzxq();
    }

    public static zzxo<?, ?> zzA() {
        return zzc;
    }

    public static zzxo<?, ?> zzB() {
        return zzd;
    }

    static <UT, UB> UB zzC(int i10, List<Integer> list, zzvd zzvdVar, UB ub2, zzxo<UT, UB> zzxoVar) {
        if (zzvdVar == null) {
            return ub2;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i11 = 0;
            for (int i12 = 0; i12 < size; i12++) {
                Integer num = list.get(i12);
                int iIntValue = num.intValue();
                if (zzvdVar.zza(iIntValue)) {
                    if (i12 != i11) {
                        list.set(i11, num);
                    }
                    i11++;
                } else {
                    ub2 = (UB) zzD(i10, iIntValue, ub2, zzxoVar);
                }
            }
            if (i11 != size) {
                list.subList(i11, size).clear();
                return ub2;
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = it.next().intValue();
                if (!zzvdVar.zza(iIntValue2)) {
                    ub2 = (UB) zzD(i10, iIntValue2, ub2, zzxoVar);
                    it.remove();
                }
            }
        }
        return ub2;
    }

    static <UT, UB> UB zzD(int i10, int i11, UB ub2, zzxo<UT, UB> zzxoVar) {
        if (ub2 == null) {
            ub2 = zzxoVar.zzf();
        }
        zzxoVar.zzl(ub2, i10, i11);
        return ub2;
    }

    static <T, FT extends zzun<FT>> void zzE(zzuk<FT> zzukVar, T t10, T t11) {
        zzuo<T> zzuoVarZzb = zzukVar.zzb(t11);
        if (zzuoVarZzb.zza.isEmpty()) {
            return;
        }
        zzukVar.zzc(t10).zzh(zzuoVarZzb);
    }

    static <T, UT, UB> void zzF(zzxo<UT, UB> zzxoVar, T t10, T t11) {
        zzxoVar.zzo(t10, zzxoVar.zze(zzxoVar.zzd(t10), zzxoVar.zzd(t11)));
    }

    public static void zzG(Class<?> cls) {
        Class<?> cls2;
        if (!zzuz.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    static boolean zzH(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T> void zzI(zzwf zzwfVar, T t10, T t11, long j10) {
        zzxy.zzs(t10, j10, zzwf.zzc(zzxy.zzf(t10, j10), zzxy.zzf(t11, j10)));
    }

    public static void zzJ(int i10, List<Boolean> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzc(i10, list, z10);
    }

    public static void zzK(int i10, List<zztd> list, zztp zztpVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zze(i10, list);
    }

    public static void zzL(int i10, List<Double> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzg(i10, list, z10);
    }

    public static void zzM(int i10, List<Integer> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzj(i10, list, z10);
    }

    public static void zzN(int i10, List<Integer> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzl(i10, list, z10);
    }

    public static void zzO(int i10, List<Long> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzn(i10, list, z10);
    }

    public static void zzP(int i10, List<Float> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzp(i10, list, z10);
    }

    public static void zzQ(int i10, List<?> list, zztp zztpVar, zzwx zzwxVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zztpVar.zzq(i10, list.get(i11), zzwxVar);
        }
    }

    public static void zzR(int i10, List<Integer> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzs(i10, list, z10);
    }

    public static void zzS(int i10, List<Long> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzu(i10, list, z10);
    }

    public static void zzT(int i10, List<?> list, zztp zztpVar, zzwx zzwxVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            zztpVar.zzv(i10, list.get(i11), zzwxVar);
        }
    }

    public static void zzU(int i10, List<Integer> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzy(i10, list, z10);
    }

    public static void zzV(int i10, List<Long> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzA(i10, list, z10);
    }

    public static void zzW(int i10, List<Integer> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzC(i10, list, z10);
    }

    public static void zzX(int i10, List<Long> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzE(i10, list, z10);
    }

    public static void zzY(int i10, List<String> list, zztp zztpVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzH(i10, list);
    }

    public static void zzZ(int i10, List<Integer> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzJ(i10, list, z10);
    }

    static int zza(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzto.zzD(i10 << 3) + 1);
    }

    public static void zzaa(int i10, List<Long> list, zztp zztpVar, boolean z10) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zztpVar.zzL(i10, list, z10);
    }

    private static zzxo<?, ?> zzab(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (zzxo) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    static int zzb(List<?> list) {
        return list.size();
    }

    static int zzc(int i10, List<zztd> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzC = size * zzto.zzC(i10);
        for (int i11 = 0; i11 < list.size(); i11++) {
            iZzC += zzto.zzu(list.get(i11));
        }
        return iZzC;
    }

    static int zzd(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzto.zzC(i10));
    }

    static int zze(List<Integer> list) {
        int iZzx;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            iZzx = 0;
            while (i10 < size) {
                iZzx += zzto.zzx(zzvaVar.zze(i10));
                i10++;
            }
        } else {
            iZzx = 0;
            while (i10 < size) {
                iZzx += zzto.zzx(list.get(i10).intValue());
                i10++;
            }
        }
        return iZzx;
    }

    static int zzf(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzto.zzD(i10 << 3) + 4);
    }

    static int zzg(List<?> list) {
        return list.size() * 4;
    }

    static int zzh(int i10, List<?> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (zzto.zzD(i10 << 3) + 8);
    }

    static int zzi(List<?> list) {
        return list.size() * 8;
    }

    static int zzj(int i10, List<zzwk> list, zzwx zzwxVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzv = 0;
        for (int i11 = 0; i11 < size; i11++) {
            iZzv += zzto.zzv(i10, list.get(i11), zzwxVar);
        }
        return iZzv;
    }

    static int zzk(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzl(list) + (size * zzto.zzC(i10));
    }

    static int zzl(List<Integer> list) {
        int iZzx;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            iZzx = 0;
            while (i10 < size) {
                iZzx += zzto.zzx(zzvaVar.zze(i10));
                i10++;
            }
        } else {
            iZzx = 0;
            while (i10 < size) {
                iZzx += zzto.zzx(list.get(i10).intValue());
                i10++;
            }
        }
        return iZzx;
    }

    static int zzm(int i10, List<Long> list, boolean z10) {
        if (list.size() == 0) {
            return 0;
        }
        return zzn(list) + (list.size() * zzto.zzC(i10));
    }

    static int zzn(List<Long> list) {
        int iZzE;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            iZzE = 0;
            while (i10 < size) {
                iZzE += zzto.zzE(zzvzVar.zze(i10));
                i10++;
            }
        } else {
            iZzE = 0;
            while (i10 < size) {
                iZzE += zzto.zzE(list.get(i10).longValue());
                i10++;
            }
        }
        return iZzE;
    }

    static int zzo(int i10, Object obj, zzwx zzwxVar) {
        if (!(obj instanceof zzvq)) {
            return zzto.zzD(i10 << 3) + zzto.zzA((zzwk) obj, zzwxVar);
        }
        int iZzD = zzto.zzD(i10 << 3);
        int iZza = ((zzvq) obj).zza();
        return iZzD + zzto.zzD(iZza) + iZza;
    }

    static int zzp(int i10, List<?> list, zzwx zzwxVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzC = zzto.zzC(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            Object obj = list.get(i11);
            iZzC += obj instanceof zzvq ? zzto.zzy((zzvq) obj) : zzto.zzA((zzwk) obj, zzwxVar);
        }
        return iZzC;
    }

    static int zzq(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzr(list) + (size * zzto.zzC(i10));
    }

    static int zzr(List<Integer> list) {
        int iZzD;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            iZzD = 0;
            while (i10 < size) {
                int iZze = zzvaVar.zze(i10);
                iZzD += zzto.zzD((iZze >> 31) ^ (iZze + iZze));
                i10++;
            }
        } else {
            iZzD = 0;
            while (i10 < size) {
                int iIntValue = list.get(i10).intValue();
                iZzD += zzto.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
        }
        return iZzD;
    }

    static int zzs(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzt(list) + (size * zzto.zzC(i10));
    }

    static int zzt(List<Long> list) {
        int iZzE;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            iZzE = 0;
            while (i10 < size) {
                long jZze = zzvzVar.zze(i10);
                iZzE += zzto.zzE((jZze >> 63) ^ (jZze + jZze));
                i10++;
            }
        } else {
            iZzE = 0;
            while (i10 < size) {
                long jLongValue = list.get(i10).longValue();
                iZzE += zzto.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                i10++;
            }
        }
        return iZzE;
    }

    static int zzu(int i10, List<?> list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int iZzC = zzto.zzC(i10) * size;
        if (list instanceof zzvs) {
            zzvs zzvsVar = (zzvs) list;
            while (i11 < size) {
                Object objZzf = zzvsVar.zzf(i11);
                iZzC += objZzf instanceof zztd ? zzto.zzu((zztd) objZzf) : zzto.zzB((String) objZzf);
                i11++;
            }
        } else {
            while (i11 < size) {
                Object obj = list.get(i11);
                iZzC += obj instanceof zztd ? zzto.zzu((zztd) obj) : zzto.zzB((String) obj);
                i11++;
            }
        }
        return iZzC;
    }

    static int zzv(int i10, List<Integer> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzw(list) + (size * zzto.zzC(i10));
    }

    static int zzw(List<Integer> list) {
        int iZzD;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzva) {
            zzva zzvaVar = (zzva) list;
            iZzD = 0;
            while (i10 < size) {
                iZzD += zzto.zzD(zzvaVar.zze(i10));
                i10++;
            }
        } else {
            iZzD = 0;
            while (i10 < size) {
                iZzD += zzto.zzD(list.get(i10).intValue());
                i10++;
            }
        }
        return iZzD;
    }

    static int zzx(int i10, List<Long> list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzy(list) + (size * zzto.zzC(i10));
    }

    static int zzy(List<Long> list) {
        int iZzE;
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzvz) {
            zzvz zzvzVar = (zzvz) list;
            iZzE = 0;
            while (i10 < size) {
                iZzE += zzto.zzE(zzvzVar.zze(i10));
                i10++;
            }
        } else {
            iZzE = 0;
            while (i10 < size) {
                iZzE += zzto.zzE(list.get(i10).longValue());
                i10++;
            }
        }
        return iZzE;
    }

    public static zzxo<?, ?> zzz() {
        return zzb;
    }
}

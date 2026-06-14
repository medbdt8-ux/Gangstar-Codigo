package com.google.android.gms.internal.gtm;

import com.fyber.inneractive.sdk.bidder.TokenParametersOuterClass$TokenParameters;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes6.dex */
final class zzwn<T> implements zzwx<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzxy.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzwk zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final boolean zzj;
    private final int[] zzk;
    private final int zzl;
    private final int zzm;
    private final zzvy zzn;
    private final zzxo<?, ?> zzo;
    private final zzuk<?> zzp;
    private final zzwq zzq;
    private final zzwf zzr;

    /* JADX WARN: Multi-variable type inference failed */
    private zzwn(int[] iArr, int[] iArr2, Object[] objArr, int i10, int i11, zzwk zzwkVar, boolean z10, boolean z11, int[] iArr3, int i12, int i13, zzwq zzwqVar, zzvy zzvyVar, zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwf zzwfVar) {
        this.zzc = iArr;
        this.zzd = iArr2;
        this.zze = objArr;
        this.zzf = i10;
        this.zzi = i11 instanceof zzuz;
        this.zzj = zzwkVar;
        boolean z12 = false;
        if (zzxoVar != 0 && zzxoVar.zzi(i11)) {
            z12 = true;
        }
        this.zzh = z12;
        this.zzk = z11;
        this.zzl = iArr3;
        this.zzm = i12;
        this.zzq = i13;
        this.zzn = zzwqVar;
        this.zzo = zzvyVar;
        this.zzp = zzxoVar;
        this.zzg = i11;
        this.zzr = zzukVar;
    }

    private final int zzA(int i10, int i11) {
        int length = (this.zzc.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.zzc[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static int zzB(int i10) {
        return (i10 >>> 20) & 255;
    }

    private final int zzC(int i10) {
        return this.zzc[i10 + 1];
    }

    private static <T> long zzD(T t10, long j10) {
        return ((Long) zzxy.zzf(t10, j10)).longValue();
    }

    private final zzvd zzE(int i10) {
        int i11 = i10 / 3;
        return (zzvd) this.zzd[i11 + i11 + 1];
    }

    private final zzwx zzF(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        zzwx zzwxVar = (zzwx) this.zzd[i12];
        if (zzwxVar != null) {
            return zzwxVar;
        }
        zzwx<T> zzwxVarZzb = zzwt.zza().zzb((Class) this.zzd[i12 + 1]);
        this.zzd[i12] = zzwxVarZzb;
        return zzwxVarZzb;
    }

    private final <UT, UB> UB zzG(Object obj, int i10, UB ub2, zzxo<UT, UB> zzxoVar) {
        int i11 = this.zzc[i10];
        Object objZzf = zzxy.zzf(obj, zzC(i10) & 1048575);
        if (objZzf == null || zzE(i10) == null) {
            return ub2;
        }
        throw null;
    }

    private final Object zzH(int i10) {
        int i11 = i10 / 3;
        return this.zzd[i11 + i11];
    }

    private static Field zzI(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            sb2.append("Field ");
            sb2.append(str);
            sb2.append(" for ");
            sb2.append(name);
            sb2.append(" not found. Known fields are ");
            sb2.append(string);
            throw new RuntimeException(sb2.toString());
        }
    }

    private final void zzJ(T t10, T t11, int i10) {
        long jZzC = zzC(i10) & 1048575;
        if (zzQ(t11, i10)) {
            Object objZzf = zzxy.zzf(t10, jZzC);
            Object objZzf2 = zzxy.zzf(t11, jZzC);
            if (objZzf != null && objZzf2 != null) {
                zzxy.zzs(t10, jZzC, zzvi.zzg(objZzf, objZzf2));
                zzM(t10, i10);
            } else if (objZzf2 != null) {
                zzxy.zzs(t10, jZzC, objZzf2);
                zzM(t10, i10);
            }
        }
    }

    private final void zzK(T t10, T t11, int i10) {
        int iZzC = zzC(i10);
        int i11 = this.zzc[i10];
        long j10 = iZzC & 1048575;
        if (zzT(t11, i11, i10)) {
            Object objZzf = zzT(t10, i11, i10) ? zzxy.zzf(t10, j10) : null;
            Object objZzf2 = zzxy.zzf(t11, j10);
            if (objZzf != null && objZzf2 != null) {
                zzxy.zzs(t10, j10, zzvi.zzg(objZzf, objZzf2));
                zzN(t10, i11, i10);
            } else if (objZzf2 != null) {
                zzxy.zzs(t10, j10, objZzf2);
                zzN(t10, i11, i10);
            }
        }
    }

    private final void zzL(Object obj, int i10, zzww zzwwVar) throws IOException {
        if (zzP(i10)) {
            zzxy.zzs(obj, i10 & 1048575, zzwwVar.zzx());
        } else if (this.zzi) {
            zzxy.zzs(obj, i10 & 1048575, zzwwVar.zzv());
        } else {
            zzxy.zzs(obj, i10 & 1048575, zzwwVar.zzq());
        }
    }

    private final void zzM(T t10, int i10) {
        int iZzz = zzz(i10);
        long j10 = 1048575 & iZzz;
        if (j10 == 1048575) {
            return;
        }
        zzxy.zzq(t10, j10, (1 << (iZzz >>> 20)) | zzxy.zzc(t10, j10));
    }

    private final void zzN(T t10, int i10, int i11) {
        zzxy.zzq(t10, zzz(i11) & 1048575, i10);
    }

    private final boolean zzO(T t10, T t11, int i10) {
        return zzQ(t10, i10) == zzQ(t11, i10);
    }

    private static boolean zzP(int i10) {
        return (i10 & 536870912) != 0;
    }

    private final boolean zzQ(T t10, int i10) {
        int iZzz = zzz(i10);
        long j10 = iZzz & 1048575;
        if (j10 != 1048575) {
            return (zzxy.zzc(t10, j10) & (1 << (iZzz >>> 20))) != 0;
        }
        int iZzC = zzC(i10);
        long j11 = iZzC & 1048575;
        switch (zzB(iZzC)) {
            case 0:
                return zzxy.zza(t10, j11) != 0.0d;
            case 1:
                return zzxy.zzb(t10, j11) != 0.0f;
            case 2:
                return zzxy.zzd(t10, j11) != 0;
            case 3:
                return zzxy.zzd(t10, j11) != 0;
            case 4:
                return zzxy.zzc(t10, j11) != 0;
            case 5:
                return zzxy.zzd(t10, j11) != 0;
            case 6:
                return zzxy.zzc(t10, j11) != 0;
            case 7:
                return zzxy.zzw(t10, j11);
            case 8:
                Object objZzf = zzxy.zzf(t10, j11);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zztd) {
                    return !zztd.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzxy.zzf(t10, j11) != null;
            case 10:
                return !zztd.zzb.equals(zzxy.zzf(t10, j11));
            case 11:
                return zzxy.zzc(t10, j11) != 0;
            case 12:
                return zzxy.zzc(t10, j11) != 0;
            case 13:
                return zzxy.zzc(t10, j11) != 0;
            case 14:
                return zzxy.zzd(t10, j11) != 0;
            case 15:
                return zzxy.zzc(t10, j11) != 0;
            case 16:
                return zzxy.zzd(t10, j11) != 0;
            case 17:
                return zzxy.zzf(t10, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzR(T t10, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? zzQ(t10, i10) : (i12 & i13) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zzS(Object obj, int i10, zzwx zzwxVar) {
        return zzwxVar.zzk(zzxy.zzf(obj, i10 & 1048575));
    }

    private final boolean zzT(T t10, int i10, int i11) {
        return zzxy.zzc(t10, (long) (zzz(i11) & 1048575)) == i10;
    }

    private static <T> boolean zzU(T t10, long j10) {
        return ((Boolean) zzxy.zzf(t10, j10)).booleanValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void zzV(T r18, com.google.android.gms.internal.gtm.zztp r19) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzV(java.lang.Object, com.google.android.gms.internal.gtm.zztp):void");
    }

    private final <K, V> void zzW(zztp zztpVar, int i10, Object obj, int i11) throws IOException {
        if (obj == null) {
            return;
        }
        throw null;
    }

    private static final void zzX(int i10, Object obj, zztp zztpVar) throws IOException {
        if (obj instanceof String) {
            zztpVar.zzG(i10, (String) obj);
        } else {
            zztpVar.zzd(i10, (zztd) obj);
        }
    }

    static zzxp zzd(Object obj) {
        zzuz zzuzVar = (zzuz) obj;
        zzxp zzxpVar = zzuzVar.zzc;
        if (zzxpVar != zzxp.zzc()) {
            return zzxpVar;
        }
        zzxp zzxpVarZze = zzxp.zze();
        zzuzVar.zzc = zzxpVarZze;
        return zzxpVarZze;
    }

    static <T> zzwn<T> zzl(Class<T> cls, zzwh zzwhVar, zzwq zzwqVar, zzvy zzvyVar, zzxo<?, ?> zzxoVar, zzuk<?> zzukVar, zzwf zzwfVar) {
        if (zzwhVar instanceof zzwv) {
            return zzm((zzwv) zzwhVar, zzwqVar, zzvyVar, zzxoVar, zzukVar, zzwfVar);
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0384  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static <T> com.google.android.gms.internal.gtm.zzwn<T> zzm(com.google.android.gms.internal.gtm.zzwv r34, com.google.android.gms.internal.gtm.zzwq r35, com.google.android.gms.internal.gtm.zzvy r36, com.google.android.gms.internal.gtm.zzxo<?, ?> r37, com.google.android.gms.internal.gtm.zzuk<?> r38, com.google.android.gms.internal.gtm.zzwf r39) {
        /*
            Method dump skipped, instruction units count: 1025
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzm(com.google.android.gms.internal.gtm.zzwv, com.google.android.gms.internal.gtm.zzwq, com.google.android.gms.internal.gtm.zzvy, com.google.android.gms.internal.gtm.zzxo, com.google.android.gms.internal.gtm.zzuk, com.google.android.gms.internal.gtm.zzwf):com.google.android.gms.internal.gtm.zzwn");
    }

    private static <T> double zzo(T t10, long j10) {
        return ((Double) zzxy.zzf(t10, j10)).doubleValue();
    }

    private static <T> float zzp(T t10, long j10) {
        return ((Float) zzxy.zzf(t10, j10)).floatValue();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final int zzq(T t10) {
        int i10;
        int iZzD;
        int iZzD2;
        int iZzD3;
        int iZzE;
        int iZzD4;
        int iZzx;
        int iZzD5;
        int iZzD6;
        int iZzd;
        int iZzD7;
        int iZzo;
        int iZzC;
        int iZzD8;
        int i11;
        Unsafe unsafe = zzb;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        for (int i15 = 0; i15 < this.zzc.length; i15 += 3) {
            int iZzC2 = zzC(i15);
            int i16 = this.zzc[i15];
            int iZzB = zzB(iZzC2);
            if (iZzB <= 17) {
                int i17 = this.zzc[i15 + 2];
                int i18 = i17 & 1048575;
                i10 = 1 << (i17 >>> 20);
                if (i18 != i14) {
                    i13 = unsafe.getInt(t10, i18);
                    i14 = i18;
                }
            } else {
                i10 = 0;
            }
            long j10 = iZzC2 & 1048575;
            switch (iZzB) {
                case 0:
                    if ((i13 & i10) != 0) {
                        iZzD = zzto.zzD(i16 << 3);
                        iZzo = iZzD + 8;
                        i12 += iZzo;
                    }
                    break;
                case 1:
                    if ((i13 & i10) != 0) {
                        iZzD2 = zzto.zzD(i16 << 3);
                        iZzo = iZzD2 + 4;
                        i12 += iZzo;
                    }
                    break;
                case 2:
                    if ((i13 & i10) != 0) {
                        long j11 = unsafe.getLong(t10, j10);
                        iZzD3 = zzto.zzD(i16 << 3);
                        iZzE = zzto.zzE(j11);
                        iZzo = iZzD3 + iZzE;
                        i12 += iZzo;
                    }
                    break;
                case 3:
                    if ((i13 & i10) != 0) {
                        long j12 = unsafe.getLong(t10, j10);
                        iZzD3 = zzto.zzD(i16 << 3);
                        iZzE = zzto.zzE(j12);
                        iZzo = iZzD3 + iZzE;
                        i12 += iZzo;
                    }
                    break;
                case 4:
                    if ((i13 & i10) != 0) {
                        int i19 = unsafe.getInt(t10, j10);
                        iZzD4 = zzto.zzD(i16 << 3);
                        iZzx = zzto.zzx(i19);
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 5:
                    if ((i13 & i10) != 0) {
                        iZzD = zzto.zzD(i16 << 3);
                        iZzo = iZzD + 8;
                        i12 += iZzo;
                    }
                    break;
                case 6:
                    if ((i13 & i10) != 0) {
                        iZzD2 = zzto.zzD(i16 << 3);
                        iZzo = iZzD2 + 4;
                        i12 += iZzo;
                    }
                    break;
                case 7:
                    if ((i13 & i10) != 0) {
                        iZzD5 = zzto.zzD(i16 << 3);
                        iZzo = iZzD5 + 1;
                        i12 += iZzo;
                    }
                    break;
                case 8:
                    if ((i13 & i10) != 0) {
                        Object object = unsafe.getObject(t10, j10);
                        if (object instanceof zztd) {
                            iZzD6 = zzto.zzD(i16 << 3);
                            iZzd = ((zztd) object).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i11 = iZzD6 + iZzD7 + iZzd;
                            i12 += i11;
                        } else {
                            iZzD4 = zzto.zzD(i16 << 3);
                            iZzx = zzto.zzB((String) object);
                            i11 = iZzD4 + iZzx;
                            i12 += i11;
                        }
                    }
                    break;
                case 9:
                    if ((i13 & i10) != 0) {
                        iZzo = zzwz.zzo(i16, unsafe.getObject(t10, j10), zzF(i15));
                        i12 += iZzo;
                    }
                    break;
                case 10:
                    if ((i13 & i10) != 0) {
                        zztd zztdVar = (zztd) unsafe.getObject(t10, j10);
                        iZzD6 = zzto.zzD(i16 << 3);
                        iZzd = zztdVar.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i11 = iZzD6 + iZzD7 + iZzd;
                        i12 += i11;
                    }
                    break;
                case 11:
                    if ((i13 & i10) != 0) {
                        int i20 = unsafe.getInt(t10, j10);
                        iZzD4 = zzto.zzD(i16 << 3);
                        iZzx = zzto.zzD(i20);
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 12:
                    if ((i13 & i10) != 0) {
                        int i21 = unsafe.getInt(t10, j10);
                        iZzD4 = zzto.zzD(i16 << 3);
                        iZzx = zzto.zzx(i21);
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 13:
                    if ((i13 & i10) != 0) {
                        iZzD2 = zzto.zzD(i16 << 3);
                        iZzo = iZzD2 + 4;
                        i12 += iZzo;
                    }
                    break;
                case 14:
                    if ((i13 & i10) != 0) {
                        iZzD = zzto.zzD(i16 << 3);
                        iZzo = iZzD + 8;
                        i12 += iZzo;
                    }
                    break;
                case 15:
                    if ((i13 & i10) != 0) {
                        int i22 = unsafe.getInt(t10, j10);
                        iZzD4 = zzto.zzD(i16 << 3);
                        iZzx = zzto.zzD((i22 >> 31) ^ (i22 + i22));
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 16:
                    if ((i13 & i10) != 0) {
                        long j13 = unsafe.getLong(t10, j10);
                        iZzD4 = zzto.zzD(i16 << 3);
                        iZzx = zzto.zzE((j13 >> 63) ^ (j13 + j13));
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 17:
                    if ((i13 & i10) != 0) {
                        iZzo = zzto.zzv(i16, (zzwk) unsafe.getObject(t10, j10), zzF(i15));
                        i12 += iZzo;
                    }
                    break;
                case 18:
                    iZzo = zzwz.zzh(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 19:
                    iZzo = zzwz.zzf(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 20:
                    iZzo = zzwz.zzm(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 21:
                    iZzo = zzwz.zzx(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 22:
                    iZzo = zzwz.zzk(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 23:
                    iZzo = zzwz.zzh(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 24:
                    iZzo = zzwz.zzf(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 25:
                    iZzo = zzwz.zza(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 26:
                    iZzo = zzwz.zzu(i16, (List) unsafe.getObject(t10, j10));
                    i12 += iZzo;
                    break;
                case 27:
                    iZzo = zzwz.zzp(i16, (List) unsafe.getObject(t10, j10), zzF(i15));
                    i12 += iZzo;
                    break;
                case 28:
                    iZzo = zzwz.zzc(i16, (List) unsafe.getObject(t10, j10));
                    i12 += iZzo;
                    break;
                case 29:
                    iZzo = zzwz.zzv(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 30:
                    iZzo = zzwz.zzd(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 31:
                    iZzo = zzwz.zzf(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 32:
                    iZzo = zzwz.zzh(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 33:
                    iZzo = zzwz.zzq(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 34:
                    iZzo = zzwz.zzs(i16, (List) unsafe.getObject(t10, j10), false);
                    i12 += iZzo;
                    break;
                case 35:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 36:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 37:
                    iZzx = zzwz.zzn((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 38:
                    iZzx = zzwz.zzy((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 39:
                    iZzx = zzwz.zzl((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 40:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 41:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 42:
                    iZzx = zzwz.zzb((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 43:
                    iZzx = zzwz.zzw((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 44:
                    iZzx = zzwz.zze((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 45:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 46:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 47:
                    iZzx = zzwz.zzr((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 48:
                    iZzx = zzwz.zzt((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i16);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 49:
                    iZzo = zzwz.zzj(i16, (List) unsafe.getObject(t10, j10), zzF(i15));
                    i12 += iZzo;
                    break;
                case 50:
                    zzwf.zza(i16, unsafe.getObject(t10, j10), zzH(i15));
                    break;
                case 51:
                    if (zzT(t10, i16, i15)) {
                        iZzD = zzto.zzD(i16 << 3);
                        iZzo = iZzD + 8;
                        i12 += iZzo;
                    }
                    break;
                case 52:
                    if (zzT(t10, i16, i15)) {
                        iZzD2 = zzto.zzD(i16 << 3);
                        iZzo = iZzD2 + 4;
                        i12 += iZzo;
                    }
                    break;
                case 53:
                    if (zzT(t10, i16, i15)) {
                        long jZzD = zzD(t10, j10);
                        iZzD3 = zzto.zzD(i16 << 3);
                        iZzE = zzto.zzE(jZzD);
                        iZzo = iZzD3 + iZzE;
                        i12 += iZzo;
                    }
                    break;
                case 54:
                    if (zzT(t10, i16, i15)) {
                        long jZzD2 = zzD(t10, j10);
                        iZzD3 = zzto.zzD(i16 << 3);
                        iZzE = zzto.zzE(jZzD2);
                        iZzo = iZzD3 + iZzE;
                        i12 += iZzo;
                    }
                    break;
                case 55:
                    if (zzT(t10, i16, i15)) {
                        int iZzs = zzs(t10, j10);
                        iZzD4 = zzto.zzD(i16 << 3);
                        iZzx = zzto.zzx(iZzs);
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 56:
                    if (zzT(t10, i16, i15)) {
                        iZzD = zzto.zzD(i16 << 3);
                        iZzo = iZzD + 8;
                        i12 += iZzo;
                    }
                    break;
                case 57:
                    if (zzT(t10, i16, i15)) {
                        iZzD2 = zzto.zzD(i16 << 3);
                        iZzo = iZzD2 + 4;
                        i12 += iZzo;
                    }
                    break;
                case 58:
                    if (zzT(t10, i16, i15)) {
                        iZzD5 = zzto.zzD(i16 << 3);
                        iZzo = iZzD5 + 1;
                        i12 += iZzo;
                    }
                    break;
                case 59:
                    if (zzT(t10, i16, i15)) {
                        Object object2 = unsafe.getObject(t10, j10);
                        if (object2 instanceof zztd) {
                            iZzD6 = zzto.zzD(i16 << 3);
                            iZzd = ((zztd) object2).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i11 = iZzD6 + iZzD7 + iZzd;
                            i12 += i11;
                        } else {
                            iZzD4 = zzto.zzD(i16 << 3);
                            iZzx = zzto.zzB((String) object2);
                            i11 = iZzD4 + iZzx;
                            i12 += i11;
                        }
                    }
                    break;
                case 60:
                    if (zzT(t10, i16, i15)) {
                        iZzo = zzwz.zzo(i16, unsafe.getObject(t10, j10), zzF(i15));
                        i12 += iZzo;
                    }
                    break;
                case 61:
                    if (zzT(t10, i16, i15)) {
                        zztd zztdVar2 = (zztd) unsafe.getObject(t10, j10);
                        iZzD6 = zzto.zzD(i16 << 3);
                        iZzd = zztdVar2.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i11 = iZzD6 + iZzD7 + iZzd;
                        i12 += i11;
                    }
                    break;
                case 62:
                    if (zzT(t10, i16, i15)) {
                        int iZzs2 = zzs(t10, j10);
                        iZzD4 = zzto.zzD(i16 << 3);
                        iZzx = zzto.zzD(iZzs2);
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 63:
                    if (zzT(t10, i16, i15)) {
                        int iZzs3 = zzs(t10, j10);
                        iZzD4 = zzto.zzD(i16 << 3);
                        iZzx = zzto.zzx(iZzs3);
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 64:
                    if (zzT(t10, i16, i15)) {
                        iZzD2 = zzto.zzD(i16 << 3);
                        iZzo = iZzD2 + 4;
                        i12 += iZzo;
                    }
                    break;
                case 65:
                    if (zzT(t10, i16, i15)) {
                        iZzD = zzto.zzD(i16 << 3);
                        iZzo = iZzD + 8;
                        i12 += iZzo;
                    }
                    break;
                case 66:
                    if (zzT(t10, i16, i15)) {
                        int iZzs4 = zzs(t10, j10);
                        iZzD4 = zzto.zzD(i16 << 3);
                        iZzx = zzto.zzD((iZzs4 >> 31) ^ (iZzs4 + iZzs4));
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case 67:
                    if (zzT(t10, i16, i15)) {
                        long jZzD3 = zzD(t10, j10);
                        iZzD4 = zzto.zzD(i16 << 3);
                        iZzx = zzto.zzE((jZzD3 >> 63) ^ (jZzD3 + jZzD3));
                        i11 = iZzD4 + iZzx;
                        i12 += i11;
                    }
                    break;
                case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                    if (zzT(t10, i16, i15)) {
                        iZzo = zzto.zzv(i16, (zzwk) unsafe.getObject(t10, j10), zzF(i15));
                        i12 += iZzo;
                    }
                    break;
            }
        }
        zzxo<?, ?> zzxoVar = this.zzo;
        int iZza = i12 + zzxoVar.zza(zzxoVar.zzd(t10));
        if (!this.zzh) {
            return iZza;
        }
        zzuo<T> zzuoVarZzb = this.zzp.zzb(t10);
        int iZza2 = 0;
        for (int i23 = 0; i23 < zzuoVarZzb.zza.zzb(); i23++) {
            Map.Entry entryZzg = zzuoVarZzb.zza.zzg(i23);
            iZza2 += zzuo.zza((zzun) entryZzg.getKey(), entryZzg.getValue());
        }
        for (Map.Entry entry : zzuoVarZzb.zza.zzc()) {
            iZza2 += zzuo.zza((zzun) entry.getKey(), entry.getValue());
        }
        return iZza + iZza2;
    }

    private final int zzr(T t10) {
        int iZzD;
        int iZzD2;
        int iZzD3;
        int iZzE;
        int iZzD4;
        int iZzx;
        int iZzD5;
        int iZzD6;
        int iZzd;
        int iZzD7;
        int iZzo;
        int iZzC;
        int iZzD8;
        int i10;
        Unsafe unsafe = zzb;
        int i11 = 0;
        for (int i12 = 0; i12 < this.zzc.length; i12 += 3) {
            int iZzC2 = zzC(i12);
            int iZzB = zzB(iZzC2);
            int i13 = this.zzc[i12];
            long j10 = iZzC2 & 1048575;
            if (iZzB >= zzup.zzJ.zza() && iZzB <= zzup.zzW.zza()) {
                int i14 = this.zzc[i12 + 2];
            }
            switch (iZzB) {
                case 0:
                    if (zzQ(t10, i12)) {
                        iZzD = zzto.zzD(i13 << 3);
                        iZzo = iZzD + 8;
                        i11 += iZzo;
                    }
                    break;
                case 1:
                    if (zzQ(t10, i12)) {
                        iZzD2 = zzto.zzD(i13 << 3);
                        iZzo = iZzD2 + 4;
                        i11 += iZzo;
                    }
                    break;
                case 2:
                    if (zzQ(t10, i12)) {
                        long jZzd = zzxy.zzd(t10, j10);
                        iZzD3 = zzto.zzD(i13 << 3);
                        iZzE = zzto.zzE(jZzd);
                        i11 += iZzD3 + iZzE;
                    }
                    break;
                case 3:
                    if (zzQ(t10, i12)) {
                        long jZzd2 = zzxy.zzd(t10, j10);
                        iZzD3 = zzto.zzD(i13 << 3);
                        iZzE = zzto.zzE(jZzd2);
                        i11 += iZzD3 + iZzE;
                    }
                    break;
                case 4:
                    if (zzQ(t10, i12)) {
                        int iZzc = zzxy.zzc(t10, j10);
                        iZzD4 = zzto.zzD(i13 << 3);
                        iZzx = zzto.zzx(iZzc);
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 5:
                    if (zzQ(t10, i12)) {
                        iZzD = zzto.zzD(i13 << 3);
                        iZzo = iZzD + 8;
                        i11 += iZzo;
                    }
                    break;
                case 6:
                    if (zzQ(t10, i12)) {
                        iZzD2 = zzto.zzD(i13 << 3);
                        iZzo = iZzD2 + 4;
                        i11 += iZzo;
                    }
                    break;
                case 7:
                    if (zzQ(t10, i12)) {
                        iZzD5 = zzto.zzD(i13 << 3);
                        iZzo = iZzD5 + 1;
                        i11 += iZzo;
                    }
                    break;
                case 8:
                    if (zzQ(t10, i12)) {
                        Object objZzf = zzxy.zzf(t10, j10);
                        if (objZzf instanceof zztd) {
                            iZzD6 = zzto.zzD(i13 << 3);
                            iZzd = ((zztd) objZzf).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i10 = iZzD6 + iZzD7 + iZzd;
                            i11 += i10;
                        } else {
                            iZzD4 = zzto.zzD(i13 << 3);
                            iZzx = zzto.zzB((String) objZzf);
                            i10 = iZzD4 + iZzx;
                            i11 += i10;
                        }
                    }
                    break;
                case 9:
                    if (zzQ(t10, i12)) {
                        iZzo = zzwz.zzo(i13, zzxy.zzf(t10, j10), zzF(i12));
                        i11 += iZzo;
                    }
                    break;
                case 10:
                    if (zzQ(t10, i12)) {
                        zztd zztdVar = (zztd) zzxy.zzf(t10, j10);
                        iZzD6 = zzto.zzD(i13 << 3);
                        iZzd = zztdVar.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i10 = iZzD6 + iZzD7 + iZzd;
                        i11 += i10;
                    }
                    break;
                case 11:
                    if (zzQ(t10, i12)) {
                        int iZzc2 = zzxy.zzc(t10, j10);
                        iZzD4 = zzto.zzD(i13 << 3);
                        iZzx = zzto.zzD(iZzc2);
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 12:
                    if (zzQ(t10, i12)) {
                        int iZzc3 = zzxy.zzc(t10, j10);
                        iZzD4 = zzto.zzD(i13 << 3);
                        iZzx = zzto.zzx(iZzc3);
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 13:
                    if (zzQ(t10, i12)) {
                        iZzD2 = zzto.zzD(i13 << 3);
                        iZzo = iZzD2 + 4;
                        i11 += iZzo;
                    }
                    break;
                case 14:
                    if (zzQ(t10, i12)) {
                        iZzD = zzto.zzD(i13 << 3);
                        iZzo = iZzD + 8;
                        i11 += iZzo;
                    }
                    break;
                case 15:
                    if (zzQ(t10, i12)) {
                        int iZzc4 = zzxy.zzc(t10, j10);
                        iZzD4 = zzto.zzD(i13 << 3);
                        iZzx = zzto.zzD((iZzc4 >> 31) ^ (iZzc4 + iZzc4));
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 16:
                    if (zzQ(t10, i12)) {
                        long jZzd3 = zzxy.zzd(t10, j10);
                        iZzD4 = zzto.zzD(i13 << 3);
                        iZzx = zzto.zzE((jZzd3 >> 63) ^ (jZzd3 + jZzd3));
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 17:
                    if (zzQ(t10, i12)) {
                        iZzo = zzto.zzv(i13, (zzwk) zzxy.zzf(t10, j10), zzF(i12));
                        i11 += iZzo;
                    }
                    break;
                case 18:
                    iZzo = zzwz.zzh(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 19:
                    iZzo = zzwz.zzf(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 20:
                    iZzo = zzwz.zzm(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 21:
                    iZzo = zzwz.zzx(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 22:
                    iZzo = zzwz.zzk(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 23:
                    iZzo = zzwz.zzh(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 24:
                    iZzo = zzwz.zzf(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 25:
                    iZzo = zzwz.zza(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 26:
                    iZzo = zzwz.zzu(i13, (List) zzxy.zzf(t10, j10));
                    i11 += iZzo;
                    break;
                case 27:
                    iZzo = zzwz.zzp(i13, (List) zzxy.zzf(t10, j10), zzF(i12));
                    i11 += iZzo;
                    break;
                case 28:
                    iZzo = zzwz.zzc(i13, (List) zzxy.zzf(t10, j10));
                    i11 += iZzo;
                    break;
                case 29:
                    iZzo = zzwz.zzv(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 30:
                    iZzo = zzwz.zzd(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 31:
                    iZzo = zzwz.zzf(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 32:
                    iZzo = zzwz.zzh(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 33:
                    iZzo = zzwz.zzq(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 34:
                    iZzo = zzwz.zzs(i13, (List) zzxy.zzf(t10, j10), false);
                    i11 += iZzo;
                    break;
                case 35:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 36:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 37:
                    iZzx = zzwz.zzn((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 38:
                    iZzx = zzwz.zzy((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 39:
                    iZzx = zzwz.zzl((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 40:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 41:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 42:
                    iZzx = zzwz.zzb((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 43:
                    iZzx = zzwz.zzw((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 44:
                    iZzx = zzwz.zze((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 45:
                    iZzx = zzwz.zzg((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 46:
                    iZzx = zzwz.zzi((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 47:
                    iZzx = zzwz.zzr((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 48:
                    iZzx = zzwz.zzt((List) unsafe.getObject(t10, j10));
                    if (iZzx > 0) {
                        iZzC = zzto.zzC(i13);
                        iZzD8 = zzto.zzD(iZzx);
                        iZzD4 = iZzC + iZzD8;
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 49:
                    iZzo = zzwz.zzj(i13, (List) zzxy.zzf(t10, j10), zzF(i12));
                    i11 += iZzo;
                    break;
                case 50:
                    zzwf.zza(i13, zzxy.zzf(t10, j10), zzH(i12));
                    break;
                case 51:
                    if (zzT(t10, i13, i12)) {
                        iZzD = zzto.zzD(i13 << 3);
                        iZzo = iZzD + 8;
                        i11 += iZzo;
                    }
                    break;
                case 52:
                    if (zzT(t10, i13, i12)) {
                        iZzD2 = zzto.zzD(i13 << 3);
                        iZzo = iZzD2 + 4;
                        i11 += iZzo;
                    }
                    break;
                case 53:
                    if (zzT(t10, i13, i12)) {
                        long jZzD = zzD(t10, j10);
                        iZzD3 = zzto.zzD(i13 << 3);
                        iZzE = zzto.zzE(jZzD);
                        i11 += iZzD3 + iZzE;
                    }
                    break;
                case 54:
                    if (zzT(t10, i13, i12)) {
                        long jZzD2 = zzD(t10, j10);
                        iZzD3 = zzto.zzD(i13 << 3);
                        iZzE = zzto.zzE(jZzD2);
                        i11 += iZzD3 + iZzE;
                    }
                    break;
                case 55:
                    if (zzT(t10, i13, i12)) {
                        int iZzs = zzs(t10, j10);
                        iZzD4 = zzto.zzD(i13 << 3);
                        iZzx = zzto.zzx(iZzs);
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 56:
                    if (zzT(t10, i13, i12)) {
                        iZzD = zzto.zzD(i13 << 3);
                        iZzo = iZzD + 8;
                        i11 += iZzo;
                    }
                    break;
                case 57:
                    if (zzT(t10, i13, i12)) {
                        iZzD2 = zzto.zzD(i13 << 3);
                        iZzo = iZzD2 + 4;
                        i11 += iZzo;
                    }
                    break;
                case 58:
                    if (zzT(t10, i13, i12)) {
                        iZzD5 = zzto.zzD(i13 << 3);
                        iZzo = iZzD5 + 1;
                        i11 += iZzo;
                    }
                    break;
                case 59:
                    if (zzT(t10, i13, i12)) {
                        Object objZzf2 = zzxy.zzf(t10, j10);
                        if (objZzf2 instanceof zztd) {
                            iZzD6 = zzto.zzD(i13 << 3);
                            iZzd = ((zztd) objZzf2).zzd();
                            iZzD7 = zzto.zzD(iZzd);
                            i10 = iZzD6 + iZzD7 + iZzd;
                            i11 += i10;
                        } else {
                            iZzD4 = zzto.zzD(i13 << 3);
                            iZzx = zzto.zzB((String) objZzf2);
                            i10 = iZzD4 + iZzx;
                            i11 += i10;
                        }
                    }
                    break;
                case 60:
                    if (zzT(t10, i13, i12)) {
                        iZzo = zzwz.zzo(i13, zzxy.zzf(t10, j10), zzF(i12));
                        i11 += iZzo;
                    }
                    break;
                case 61:
                    if (zzT(t10, i13, i12)) {
                        zztd zztdVar2 = (zztd) zzxy.zzf(t10, j10);
                        iZzD6 = zzto.zzD(i13 << 3);
                        iZzd = zztdVar2.zzd();
                        iZzD7 = zzto.zzD(iZzd);
                        i10 = iZzD6 + iZzD7 + iZzd;
                        i11 += i10;
                    }
                    break;
                case 62:
                    if (zzT(t10, i13, i12)) {
                        int iZzs2 = zzs(t10, j10);
                        iZzD4 = zzto.zzD(i13 << 3);
                        iZzx = zzto.zzD(iZzs2);
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 63:
                    if (zzT(t10, i13, i12)) {
                        int iZzs3 = zzs(t10, j10);
                        iZzD4 = zzto.zzD(i13 << 3);
                        iZzx = zzto.zzx(iZzs3);
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 64:
                    if (zzT(t10, i13, i12)) {
                        iZzD2 = zzto.zzD(i13 << 3);
                        iZzo = iZzD2 + 4;
                        i11 += iZzo;
                    }
                    break;
                case 65:
                    if (zzT(t10, i13, i12)) {
                        iZzD = zzto.zzD(i13 << 3);
                        iZzo = iZzD + 8;
                        i11 += iZzo;
                    }
                    break;
                case 66:
                    if (zzT(t10, i13, i12)) {
                        int iZzs4 = zzs(t10, j10);
                        iZzD4 = zzto.zzD(i13 << 3);
                        iZzx = zzto.zzD((iZzs4 >> 31) ^ (iZzs4 + iZzs4));
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case 67:
                    if (zzT(t10, i13, i12)) {
                        long jZzD3 = zzD(t10, j10);
                        iZzD4 = zzto.zzD(i13 << 3);
                        iZzx = zzto.zzE((jZzD3 >> 63) ^ (jZzD3 + jZzD3));
                        i10 = iZzD4 + iZzx;
                        i11 += i10;
                    }
                    break;
                case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                    if (zzT(t10, i13, i12)) {
                        iZzo = zzto.zzv(i13, (zzwk) zzxy.zzf(t10, j10), zzF(i12));
                        i11 += iZzo;
                    }
                    break;
            }
        }
        zzxo<?, ?> zzxoVar = this.zzo;
        return i11 + zzxoVar.zza(zzxoVar.zzd(t10));
    }

    private static <T> int zzs(T t10, long j10) {
        return ((Integer) zzxy.zzf(t10, j10)).intValue();
    }

    private final <K, V> int zzt(T t10, byte[] bArr, int i10, int i11, int i12, long j10, zzsl zzslVar) throws IOException {
        Unsafe unsafe = zzb;
        Object objZzH = zzH(i12);
        Object object = unsafe.getObject(t10, j10);
        if (zzwf.zzb(object)) {
            zzwe<K, V> zzweVarZzb = zzwe.zza().zzb();
            zzwf.zzc(zzweVarZzb, object);
            unsafe.putObject(t10, j10, zzweVarZzb);
        }
        throw null;
    }

    private final int zzu(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, zzsl zzslVar) throws IOException {
        Unsafe unsafe = zzb;
        long j11 = this.zzc[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Double.valueOf(Double.longBitsToDouble(zzsm.zzo(bArr, i10))));
                unsafe.putInt(t10, j11, i13);
                return i10 + 8;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Float.valueOf(Float.intBitsToFloat(zzsm.zzb(bArr, i10))));
                unsafe.putInt(t10, j11, i13);
                return i10 + 4;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iZzm = zzsm.zzm(bArr, i10, zzslVar);
                unsafe.putObject(t10, j10, Long.valueOf(zzslVar.zzb));
                unsafe.putInt(t10, j11, i13);
                return iZzm;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iZzj = zzsm.zzj(bArr, i10, zzslVar);
                unsafe.putObject(t10, j10, Integer.valueOf(zzslVar.zza));
                unsafe.putInt(t10, j11, i13);
                return iZzj;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Long.valueOf(zzsm.zzo(bArr, i10)));
                unsafe.putInt(t10, j11, i13);
                return i10 + 8;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(t10, j10, Integer.valueOf(zzsm.zzb(bArr, i10)));
                unsafe.putInt(t10, j11, i13);
                return i10 + 4;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iZzm2 = zzsm.zzm(bArr, i10, zzslVar);
                unsafe.putObject(t10, j10, Boolean.valueOf(zzslVar.zzb != 0));
                unsafe.putInt(t10, j11, i13);
                return iZzm2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iZzj2 = zzsm.zzj(bArr, i10, zzslVar);
                int i18 = zzslVar.zza;
                if (i18 == 0) {
                    unsafe.putObject(t10, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !zzyd.zzf(bArr, iZzj2, iZzj2 + i18)) {
                        throw zzvk.zzd();
                    }
                    unsafe.putObject(t10, j10, new String(bArr, iZzj2, i18, zzvi.zza));
                    iZzj2 += i18;
                }
                unsafe.putInt(t10, j11, i13);
                return iZzj2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                int iZzd = zzsm.zzd(zzF(i17), bArr, i10, i11, zzslVar);
                Object object = unsafe.getInt(t10, j11) == i13 ? unsafe.getObject(t10, j10) : null;
                if (object == null) {
                    unsafe.putObject(t10, j10, zzslVar.zzc);
                } else {
                    unsafe.putObject(t10, j10, zzvi.zzg(object, zzslVar.zzc));
                }
                unsafe.putInt(t10, j11, i13);
                return iZzd;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iZza = zzsm.zza(bArr, i10, zzslVar);
                unsafe.putObject(t10, j10, zzslVar.zzc);
                unsafe.putInt(t10, j11, i13);
                return iZza;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iZzj3 = zzsm.zzj(bArr, i10, zzslVar);
                int i19 = zzslVar.zza;
                zzvd zzvdVarZzE = zzE(i17);
                if (zzvdVarZzE == null || zzvdVarZzE.zza(i19)) {
                    unsafe.putObject(t10, j10, Integer.valueOf(i19));
                    unsafe.putInt(t10, j11, i13);
                } else {
                    zzd(t10).zzh(i12, Long.valueOf(i19));
                }
                return iZzj3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int iZzj4 = zzsm.zzj(bArr, i10, zzslVar);
                unsafe.putObject(t10, j10, Integer.valueOf(zztj.zzs(zzslVar.zza)));
                unsafe.putInt(t10, j11, i13);
                return iZzj4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iZzm3 = zzsm.zzm(bArr, i10, zzslVar);
                unsafe.putObject(t10, j10, Long.valueOf(zztj.zzt(zzslVar.zzb)));
                unsafe.putInt(t10, j11, i13);
                return iZzm3;
            case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                if (i14 != 3) {
                    return i10;
                }
                int iZzc = zzsm.zzc(zzF(i17), bArr, i10, i11, (i12 & (-8)) | 4, zzslVar);
                Object object2 = unsafe.getInt(t10, j11) == i13 ? unsafe.getObject(t10, j10) : null;
                if (object2 == null) {
                    unsafe.putObject(t10, j10, zzslVar.zzc);
                } else {
                    unsafe.putObject(t10, j10, zzvi.zzg(object2, zzslVar.zzc));
                }
                unsafe.putInt(t10, j11, i13);
                return iZzc;
            default:
                return i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x029e, code lost:
    
        if (r0 != r15) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02a0, code lost:
    
        r15 = r29;
        r14 = r30;
        r12 = r31;
        r13 = r33;
        r11 = r34;
        r8 = r18;
        r1 = r19;
        r6 = r23;
        r7 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x02bb, code lost:
    
        r2 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x02f1, code lost:
    
        if (r0 != r15) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0310, code lost:
    
        if (r0 != r15) goto L101;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0086. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int zzv(T r30, byte[] r31, int r32, int r33, com.google.android.gms.internal.gtm.zzsl r34) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzv(java.lang.Object, byte[], int, int, com.google.android.gms.internal.gtm.zzsl):int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int zzw(T t10, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, zzsl zzslVar) throws IOException {
        int i17;
        int i18;
        int i19;
        int i20;
        int iZzj;
        int iZzj2 = i10;
        Unsafe unsafe = zzb;
        zzvh zzvhVarZzd = (zzvh) unsafe.getObject(t10, j11);
        if (!zzvhVarZzd.zzc()) {
            int size = zzvhVarZzd.size();
            zzvhVarZzd = zzvhVarZzd.zzd(size == 0 ? 10 : size + size);
            unsafe.putObject(t10, j11, zzvhVarZzd);
        }
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    zzug zzugVar = (zzug) zzvhVarZzd;
                    int iZzj3 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i21 = zzslVar.zza + iZzj3;
                    while (iZzj3 < i21) {
                        zzugVar.zze(Double.longBitsToDouble(zzsm.zzo(bArr, iZzj3)));
                        iZzj3 += 8;
                    }
                    if (iZzj3 == i21) {
                        return iZzj3;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 1) {
                    zzug zzugVar2 = (zzug) zzvhVarZzd;
                    zzugVar2.zze(Double.longBitsToDouble(zzsm.zzo(bArr, i10)));
                    while (true) {
                        i17 = iZzj2 + 8;
                        if (i17 < i11) {
                            iZzj2 = zzsm.zzj(bArr, i17, zzslVar);
                            if (i12 == zzslVar.zza) {
                                zzugVar2.zze(Double.longBitsToDouble(zzsm.zzo(bArr, iZzj2)));
                            }
                        }
                    }
                    return i17;
                }
                return iZzj2;
            case 19:
            case 36:
                if (i14 == 2) {
                    zzuq zzuqVar = (zzuq) zzvhVarZzd;
                    int iZzj4 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i22 = zzslVar.zza + iZzj4;
                    while (iZzj4 < i22) {
                        zzuqVar.zze(Float.intBitsToFloat(zzsm.zzb(bArr, iZzj4)));
                        iZzj4 += 4;
                    }
                    if (iZzj4 == i22) {
                        return iZzj4;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 5) {
                    zzuq zzuqVar2 = (zzuq) zzvhVarZzd;
                    zzuqVar2.zze(Float.intBitsToFloat(zzsm.zzb(bArr, i10)));
                    while (true) {
                        i18 = iZzj2 + 4;
                        if (i18 < i11) {
                            iZzj2 = zzsm.zzj(bArr, i18, zzslVar);
                            if (i12 == zzslVar.zza) {
                                zzuqVar2.zze(Float.intBitsToFloat(zzsm.zzb(bArr, iZzj2)));
                            }
                        }
                    }
                    return i18;
                }
                return iZzj2;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    zzvz zzvzVar = (zzvz) zzvhVarZzd;
                    int iZzj5 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i23 = zzslVar.zza + iZzj5;
                    while (iZzj5 < i23) {
                        iZzj5 = zzsm.zzm(bArr, iZzj5, zzslVar);
                        zzvzVar.zzf(zzslVar.zzb);
                    }
                    if (iZzj5 == i23) {
                        return iZzj5;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 0) {
                    zzvz zzvzVar2 = (zzvz) zzvhVarZzd;
                    int iZzm = zzsm.zzm(bArr, iZzj2, zzslVar);
                    zzvzVar2.zzf(zzslVar.zzb);
                    while (iZzm < i11) {
                        int iZzj6 = zzsm.zzj(bArr, iZzm, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return iZzm;
                        }
                        iZzm = zzsm.zzm(bArr, iZzj6, zzslVar);
                        zzvzVar2.zzf(zzslVar.zzb);
                    }
                    return iZzm;
                }
                return iZzj2;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i14 == 2) {
                    return zzsm.zzf(bArr, iZzj2, zzvhVarZzd, zzslVar);
                }
                if (i14 == 0) {
                    return zzsm.zzl(i12, bArr, i10, i11, zzvhVarZzd, zzslVar);
                }
                return iZzj2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i14 == 2) {
                    zzvz zzvzVar3 = (zzvz) zzvhVarZzd;
                    int iZzj7 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i24 = zzslVar.zza + iZzj7;
                    while (iZzj7 < i24) {
                        zzvzVar3.zzf(zzsm.zzo(bArr, iZzj7));
                        iZzj7 += 8;
                    }
                    if (iZzj7 == i24) {
                        return iZzj7;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 1) {
                    zzvz zzvzVar4 = (zzvz) zzvhVarZzd;
                    zzvzVar4.zzf(zzsm.zzo(bArr, i10));
                    while (true) {
                        i19 = iZzj2 + 8;
                        if (i19 < i11) {
                            iZzj2 = zzsm.zzj(bArr, i19, zzslVar);
                            if (i12 == zzslVar.zza) {
                                zzvzVar4.zzf(zzsm.zzo(bArr, iZzj2));
                            }
                        }
                    }
                    return i19;
                }
                return iZzj2;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 == 2) {
                    zzva zzvaVar = (zzva) zzvhVarZzd;
                    int iZzj8 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i25 = zzslVar.zza + iZzj8;
                    while (iZzj8 < i25) {
                        zzvaVar.zzh(zzsm.zzb(bArr, iZzj8));
                        iZzj8 += 4;
                    }
                    if (iZzj8 == i25) {
                        return iZzj8;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 5) {
                    zzva zzvaVar2 = (zzva) zzvhVarZzd;
                    zzvaVar2.zzh(zzsm.zzb(bArr, i10));
                    while (true) {
                        i20 = iZzj2 + 4;
                        if (i20 < i11) {
                            iZzj2 = zzsm.zzj(bArr, i20, zzslVar);
                            if (i12 == zzslVar.zza) {
                                zzvaVar2.zzh(zzsm.zzb(bArr, iZzj2));
                            }
                        }
                    }
                    return i20;
                }
                return iZzj2;
            case 25:
            case 42:
                if (i14 == 2) {
                    zzsr zzsrVar = (zzsr) zzvhVarZzd;
                    iZzj = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i26 = zzslVar.zza + iZzj;
                    while (iZzj < i26) {
                        iZzj = zzsm.zzm(bArr, iZzj, zzslVar);
                        zzsrVar.zze(zzslVar.zzb != 0);
                    }
                    if (iZzj != i26) {
                        throw zzvk.zzj();
                    }
                    return iZzj;
                }
                if (i14 == 0) {
                    zzsr zzsrVar2 = (zzsr) zzvhVarZzd;
                    int iZzm2 = zzsm.zzm(bArr, iZzj2, zzslVar);
                    zzsrVar2.zze(zzslVar.zzb != 0);
                    while (iZzm2 < i11) {
                        int iZzj9 = zzsm.zzj(bArr, iZzm2, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return iZzm2;
                        }
                        iZzm2 = zzsm.zzm(bArr, iZzj9, zzslVar);
                        zzsrVar2.zze(zzslVar.zzb != 0);
                    }
                    return iZzm2;
                }
                return iZzj2;
            case 26:
                if (i14 == 2) {
                    if ((j10 & 536870912) == 0) {
                        int iZzj10 = zzsm.zzj(bArr, iZzj2, zzslVar);
                        int i27 = zzslVar.zza;
                        if (i27 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i27 == 0) {
                            zzvhVarZzd.add("");
                        } else {
                            zzvhVarZzd.add(new String(bArr, iZzj10, i27, zzvi.zza));
                            iZzj10 += i27;
                        }
                        while (iZzj10 < i11) {
                            int iZzj11 = zzsm.zzj(bArr, iZzj10, zzslVar);
                            if (i12 != zzslVar.zza) {
                                return iZzj10;
                            }
                            iZzj10 = zzsm.zzj(bArr, iZzj11, zzslVar);
                            int i28 = zzslVar.zza;
                            if (i28 < 0) {
                                throw zzvk.zzf();
                            }
                            if (i28 == 0) {
                                zzvhVarZzd.add("");
                            } else {
                                zzvhVarZzd.add(new String(bArr, iZzj10, i28, zzvi.zza));
                                iZzj10 += i28;
                            }
                        }
                        return iZzj10;
                    }
                    int iZzj12 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i29 = zzslVar.zza;
                    if (i29 < 0) {
                        throw zzvk.zzf();
                    }
                    if (i29 == 0) {
                        zzvhVarZzd.add("");
                    } else {
                        int i30 = iZzj12 + i29;
                        if (!zzyd.zzf(bArr, iZzj12, i30)) {
                            throw zzvk.zzd();
                        }
                        zzvhVarZzd.add(new String(bArr, iZzj12, i29, zzvi.zza));
                        iZzj12 = i30;
                    }
                    while (iZzj12 < i11) {
                        int iZzj13 = zzsm.zzj(bArr, iZzj12, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return iZzj12;
                        }
                        iZzj12 = zzsm.zzj(bArr, iZzj13, zzslVar);
                        int i31 = zzslVar.zza;
                        if (i31 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i31 == 0) {
                            zzvhVarZzd.add("");
                        } else {
                            int i32 = iZzj12 + i31;
                            if (!zzyd.zzf(bArr, iZzj12, i32)) {
                                throw zzvk.zzd();
                            }
                            zzvhVarZzd.add(new String(bArr, iZzj12, i31, zzvi.zza));
                            iZzj12 = i32;
                        }
                    }
                    return iZzj12;
                }
                return iZzj2;
            case 27:
                if (i14 == 2) {
                    return zzsm.zze(zzF(i15), i12, bArr, i10, i11, zzvhVarZzd, zzslVar);
                }
                return iZzj2;
            case 28:
                if (i14 == 2) {
                    int iZzj14 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i33 = zzslVar.zza;
                    if (i33 < 0) {
                        throw zzvk.zzf();
                    }
                    if (i33 > bArr.length - iZzj14) {
                        throw zzvk.zzj();
                    }
                    if (i33 == 0) {
                        zzvhVarZzd.add(zztd.zzb);
                    } else {
                        zzvhVarZzd.add(zztd.zzn(bArr, iZzj14, i33));
                        iZzj14 += i33;
                    }
                    while (iZzj14 < i11) {
                        int iZzj15 = zzsm.zzj(bArr, iZzj14, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return iZzj14;
                        }
                        iZzj14 = zzsm.zzj(bArr, iZzj15, zzslVar);
                        int i34 = zzslVar.zza;
                        if (i34 < 0) {
                            throw zzvk.zzf();
                        }
                        if (i34 > bArr.length - iZzj14) {
                            throw zzvk.zzj();
                        }
                        if (i34 == 0) {
                            zzvhVarZzd.add(zztd.zzb);
                        } else {
                            zzvhVarZzd.add(zztd.zzn(bArr, iZzj14, i34));
                            iZzj14 += i34;
                        }
                    }
                    return iZzj14;
                }
                return iZzj2;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iZzj = zzsm.zzl(i12, bArr, i10, i11, zzvhVarZzd, zzslVar);
                    }
                    return iZzj2;
                }
                iZzj = zzsm.zzf(bArr, iZzj2, zzvhVarZzd, zzslVar);
                zzuz zzuzVar = (zzuz) t10;
                zzxp zzxpVar = zzuzVar.zzc;
                if (zzxpVar == zzxp.zzc()) {
                    zzxpVar = null;
                }
                Object objZzC = zzwz.zzC(i13, zzvhVarZzd, zzE(i15), zzxpVar, this.zzo);
                if (objZzC != null) {
                    zzuzVar.zzc = (zzxp) objZzC;
                    return iZzj;
                }
                return iZzj;
            case 33:
            case 47:
                if (i14 == 2) {
                    zzva zzvaVar3 = (zzva) zzvhVarZzd;
                    int iZzj16 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i35 = zzslVar.zza + iZzj16;
                    while (iZzj16 < i35) {
                        iZzj16 = zzsm.zzj(bArr, iZzj16, zzslVar);
                        zzvaVar3.zzh(zztj.zzs(zzslVar.zza));
                    }
                    if (iZzj16 == i35) {
                        return iZzj16;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 0) {
                    zzva zzvaVar4 = (zzva) zzvhVarZzd;
                    int iZzj17 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    zzvaVar4.zzh(zztj.zzs(zzslVar.zza));
                    while (iZzj17 < i11) {
                        int iZzj18 = zzsm.zzj(bArr, iZzj17, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return iZzj17;
                        }
                        iZzj17 = zzsm.zzj(bArr, iZzj18, zzslVar);
                        zzvaVar4.zzh(zztj.zzs(zzslVar.zza));
                    }
                    return iZzj17;
                }
                return iZzj2;
            case 34:
            case 48:
                if (i14 == 2) {
                    zzvz zzvzVar5 = (zzvz) zzvhVarZzd;
                    int iZzj19 = zzsm.zzj(bArr, iZzj2, zzslVar);
                    int i36 = zzslVar.zza + iZzj19;
                    while (iZzj19 < i36) {
                        iZzj19 = zzsm.zzm(bArr, iZzj19, zzslVar);
                        zzvzVar5.zzf(zztj.zzt(zzslVar.zzb));
                    }
                    if (iZzj19 == i36) {
                        return iZzj19;
                    }
                    throw zzvk.zzj();
                }
                if (i14 == 0) {
                    zzvz zzvzVar6 = (zzvz) zzvhVarZzd;
                    int iZzm3 = zzsm.zzm(bArr, iZzj2, zzslVar);
                    zzvzVar6.zzf(zztj.zzt(zzslVar.zzb));
                    while (iZzm3 < i11) {
                        int iZzj20 = zzsm.zzj(bArr, iZzm3, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return iZzm3;
                        }
                        iZzm3 = zzsm.zzm(bArr, iZzj20, zzslVar);
                        zzvzVar6.zzf(zztj.zzt(zzslVar.zzb));
                    }
                    return iZzm3;
                }
                return iZzj2;
            default:
                if (i14 == 3) {
                    zzwx zzwxVarZzF = zzF(i15);
                    int i37 = (i12 & (-8)) | 4;
                    int iZzc = zzsm.zzc(zzwxVarZzF, bArr, i10, i11, i37, zzslVar);
                    zzvhVarZzd.add(zzslVar.zzc);
                    while (iZzc < i11) {
                        int iZzj21 = zzsm.zzj(bArr, iZzc, zzslVar);
                        if (i12 != zzslVar.zza) {
                            return iZzc;
                        }
                        iZzc = zzsm.zzc(zzwxVarZzF, bArr, iZzj21, i11, i37, zzslVar);
                        zzvhVarZzd.add(zzslVar.zzc);
                    }
                    return iZzc;
                }
                return iZzj2;
        }
    }

    private final int zzx(int i10) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzA(i10, 0);
    }

    private final int zzy(int i10, int i11) {
        if (i10 < this.zze || i10 > this.zzf) {
            return -1;
        }
        return zzA(i10, i11);
    }

    private final int zzz(int i10) {
        return this.zzc[i10 + 2];
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zza(T t10) {
        return this.zzj ? zzr(t10) : zzq(t10);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final int zzb(T t10) {
        int i10;
        int iZzc;
        int length = this.zzc.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iZzC = zzC(i12);
            int i13 = this.zzc[i12];
            long j10 = 1048575 & iZzC;
            int iHashCode = 37;
            switch (zzB(iZzC)) {
                case 0:
                    i10 = i11 * 53;
                    iZzc = zzvi.zzc(Double.doubleToLongBits(zzxy.zza(t10, j10)));
                    i11 = i10 + iZzc;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iZzc = Float.floatToIntBits(zzxy.zzb(t10, j10));
                    i11 = i10 + iZzc;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t10, j10));
                    i11 = i10 + iZzc;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t10, j10));
                    i11 = i10 + iZzc;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iZzc = zzxy.zzc(t10, j10);
                    i11 = i10 + iZzc;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t10, j10));
                    i11 = i10 + iZzc;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iZzc = zzxy.zzc(t10, j10);
                    i11 = i10 + iZzc;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iZzc = zzvi.zza(zzxy.zzw(t10, j10));
                    i11 = i10 + iZzc;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iZzc = ((String) zzxy.zzf(t10, j10)).hashCode();
                    i11 = i10 + iZzc;
                    break;
                case 9:
                    Object objZzf = zzxy.zzf(t10, j10);
                    if (objZzf != null) {
                        iHashCode = objZzf.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i10 = i11 * 53;
                    iZzc = zzxy.zzf(t10, j10).hashCode();
                    i11 = i10 + iZzc;
                    break;
                case 11:
                    i10 = i11 * 53;
                    iZzc = zzxy.zzc(t10, j10);
                    i11 = i10 + iZzc;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iZzc = zzxy.zzc(t10, j10);
                    i11 = i10 + iZzc;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iZzc = zzxy.zzc(t10, j10);
                    i11 = i10 + iZzc;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t10, j10));
                    i11 = i10 + iZzc;
                    break;
                case 15:
                    i10 = i11 * 53;
                    iZzc = zzxy.zzc(t10, j10);
                    i11 = i10 + iZzc;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iZzc = zzvi.zzc(zzxy.zzd(t10, j10));
                    i11 = i10 + iZzc;
                    break;
                case 17:
                    Object objZzf2 = zzxy.zzf(t10, j10);
                    if (objZzf2 != null) {
                        iHashCode = objZzf2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i10 = i11 * 53;
                    iZzc = zzxy.zzf(t10, j10).hashCode();
                    i11 = i10 + iZzc;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iZzc = zzxy.zzf(t10, j10).hashCode();
                    i11 = i10 + iZzc;
                    break;
                case 51:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzvi.zzc(Double.doubleToLongBits(zzo(t10, j10)));
                        i11 = i10 + iZzc;
                    }
                    break;
                case 52:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = Float.floatToIntBits(zzp(t10, j10));
                        i11 = i10 + iZzc;
                    }
                    break;
                case 53:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzvi.zzc(zzD(t10, j10));
                        i11 = i10 + iZzc;
                    }
                    break;
                case 54:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzvi.zzc(zzD(t10, j10));
                        i11 = i10 + iZzc;
                    }
                    break;
                case 55:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzs(t10, j10);
                        i11 = i10 + iZzc;
                    }
                    break;
                case 56:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzvi.zzc(zzD(t10, j10));
                        i11 = i10 + iZzc;
                    }
                    break;
                case 57:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzs(t10, j10);
                        i11 = i10 + iZzc;
                    }
                    break;
                case 58:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzvi.zza(zzU(t10, j10));
                        i11 = i10 + iZzc;
                    }
                    break;
                case 59:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = ((String) zzxy.zzf(t10, j10)).hashCode();
                        i11 = i10 + iZzc;
                    }
                    break;
                case 60:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzxy.zzf(t10, j10).hashCode();
                        i11 = i10 + iZzc;
                    }
                    break;
                case 61:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzxy.zzf(t10, j10).hashCode();
                        i11 = i10 + iZzc;
                    }
                    break;
                case 62:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzs(t10, j10);
                        i11 = i10 + iZzc;
                    }
                    break;
                case 63:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzs(t10, j10);
                        i11 = i10 + iZzc;
                    }
                    break;
                case 64:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzs(t10, j10);
                        i11 = i10 + iZzc;
                    }
                    break;
                case 65:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzvi.zzc(zzD(t10, j10));
                        i11 = i10 + iZzc;
                    }
                    break;
                case 66:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzs(t10, j10);
                        i11 = i10 + iZzc;
                    }
                    break;
                case 67:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzvi.zzc(zzD(t10, j10));
                        i11 = i10 + iZzc;
                    }
                    break;
                case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                    if (zzT(t10, i13, i12)) {
                        i10 = i11 * 53;
                        iZzc = zzxy.zzf(t10, j10).hashCode();
                        i11 = i10 + iZzc;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.zzo.zzd(t10).hashCode();
        return this.zzh ? (iHashCode2 * 53) + this.zzp.zzb(t10).zza.hashCode() : iHashCode2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:195:0x0636, code lost:
    
        if (r2 == r3) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x0638, code lost:
    
        r30.putInt(r13, r2, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x063e, code lost:
    
        r2 = r8.zzl;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0642, code lost:
    
        if (r2 >= r8.zzm) goto L283;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0644, code lost:
    
        r8.zzG(r13, r8.zzk[r2], null, r8.zzo);
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0651, code lost:
    
        if (r9 != 0) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0653, code lost:
    
        if (r0 != r6) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x065a, code lost:
    
        throw com.google.android.gms.internal.gtm.zzvk.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x065b, code lost:
    
        if (r0 > r6) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x065d, code lost:
    
        if (r1 != r9) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x065f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0664, code lost:
    
        throw com.google.android.gms.internal.gtm.zzvk.zzg();
     */
    /* JADX WARN: Removed duplicated region for block: B:182:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final int zzc(T r33, byte[] r34, int r35, int r36, int r37, com.google.android.gms.internal.gtm.zzsl r38) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.gtm.zzsl):int");
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final T zze() {
        return (T) ((zzuz) this.zzg).zzb(4, null, null);
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzf(T t10) {
        int i10;
        int i11 = this.zzl;
        while (true) {
            i10 = this.zzm;
            if (i11 >= i10) {
                break;
            }
            long jZzC = zzC(this.zzk[i11]) & 1048575;
            Object objZzf = zzxy.zzf(t10, jZzC);
            if (objZzf != null) {
                ((zzwe) objZzf).zzc();
                zzxy.zzs(t10, jZzC, objZzf);
            }
            i11++;
        }
        int length = this.zzk.length;
        while (i10 < length) {
            this.zzn.zzb(t10, this.zzk[i10]);
            i10++;
        }
        this.zzo.zzm(t10);
        if (this.zzh) {
            this.zzp.zzf(t10);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzg(T t10, T t11) {
        t11.getClass();
        for (int i10 = 0; i10 < this.zzc.length; i10 += 3) {
            int iZzC = zzC(i10);
            long j10 = 1048575 & iZzC;
            int i11 = this.zzc[i10];
            switch (zzB(iZzC)) {
                case 0:
                    if (zzQ(t11, i10)) {
                        zzxy.zzo(t10, j10, zzxy.zza(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 1:
                    if (zzQ(t11, i10)) {
                        zzxy.zzp(t10, j10, zzxy.zzb(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 2:
                    if (zzQ(t11, i10)) {
                        zzxy.zzr(t10, j10, zzxy.zzd(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 3:
                    if (zzQ(t11, i10)) {
                        zzxy.zzr(t10, j10, zzxy.zzd(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 4:
                    if (zzQ(t11, i10)) {
                        zzxy.zzq(t10, j10, zzxy.zzc(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 5:
                    if (zzQ(t11, i10)) {
                        zzxy.zzr(t10, j10, zzxy.zzd(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 6:
                    if (zzQ(t11, i10)) {
                        zzxy.zzq(t10, j10, zzxy.zzc(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 7:
                    if (zzQ(t11, i10)) {
                        zzxy.zzm(t10, j10, zzxy.zzw(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 8:
                    if (zzQ(t11, i10)) {
                        zzxy.zzs(t10, j10, zzxy.zzf(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 9:
                    zzJ(t10, t11, i10);
                    break;
                case 10:
                    if (zzQ(t11, i10)) {
                        zzxy.zzs(t10, j10, zzxy.zzf(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 11:
                    if (zzQ(t11, i10)) {
                        zzxy.zzq(t10, j10, zzxy.zzc(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 12:
                    if (zzQ(t11, i10)) {
                        zzxy.zzq(t10, j10, zzxy.zzc(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 13:
                    if (zzQ(t11, i10)) {
                        zzxy.zzq(t10, j10, zzxy.zzc(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 14:
                    if (zzQ(t11, i10)) {
                        zzxy.zzr(t10, j10, zzxy.zzd(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 15:
                    if (zzQ(t11, i10)) {
                        zzxy.zzq(t10, j10, zzxy.zzc(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 16:
                    if (zzQ(t11, i10)) {
                        zzxy.zzr(t10, j10, zzxy.zzd(t11, j10));
                        zzM(t10, i10);
                    }
                    break;
                case 17:
                    zzJ(t10, t11, i10);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzn.zzc(t10, t11, j10);
                    break;
                case 50:
                    zzwz.zzI(this.zzr, t10, t11, j10);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzT(t11, i11, i10)) {
                        zzxy.zzs(t10, j10, zzxy.zzf(t11, j10));
                        zzN(t10, i11, i10);
                    }
                    break;
                case 60:
                    zzK(t10, t11, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzT(t11, i11, i10)) {
                        zzxy.zzs(t10, j10, zzxy.zzf(t11, j10));
                        zzN(t10, i11, i10);
                    }
                    break;
                case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                    zzK(t10, t11, i10);
                    break;
            }
        }
        zzwz.zzF(this.zzo, t10, t11);
        if (this.zzh) {
            zzwz.zzE(this.zzp, t10, t11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzh(T t10, zzww zzwwVar, zzuj zzujVar) throws IOException {
        zzujVar.getClass();
        zzxo<?, ?> zzxoVar = this.zzo;
        zzuk<?> zzukVar = this.zzp;
        zzuo zzuoVarZzc = null;
        Object objZze = null;
        while (true) {
            try {
                int iZzc = zzwwVar.zzc();
                int iZzx = zzx(iZzc);
                if (iZzx >= 0) {
                    int iZzC = zzC(iZzx);
                    try {
                        switch (zzB(iZzC)) {
                            case 0:
                                zzxy.zzo(t10, iZzC & 1048575, zzwwVar.zza());
                                zzM(t10, iZzx);
                                break;
                            case 1:
                                zzxy.zzp(t10, iZzC & 1048575, zzwwVar.zzb());
                                zzM(t10, iZzx);
                                break;
                            case 2:
                                zzxy.zzr(t10, iZzC & 1048575, zzwwVar.zzl());
                                zzM(t10, iZzx);
                                break;
                            case 3:
                                zzxy.zzr(t10, iZzC & 1048575, zzwwVar.zzo());
                                zzM(t10, iZzx);
                                break;
                            case 4:
                                zzxy.zzq(t10, iZzC & 1048575, zzwwVar.zzg());
                                zzM(t10, iZzx);
                                break;
                            case 5:
                                zzxy.zzr(t10, iZzC & 1048575, zzwwVar.zzk());
                                zzM(t10, iZzx);
                                break;
                            case 6:
                                zzxy.zzq(t10, iZzC & 1048575, zzwwVar.zzf());
                                zzM(t10, iZzx);
                                break;
                            case 7:
                                zzxy.zzm(t10, iZzC & 1048575, zzwwVar.zzS());
                                zzM(t10, iZzx);
                                break;
                            case 8:
                                zzL(t10, iZzC, zzwwVar);
                                zzM(t10, iZzx);
                                break;
                            case 9:
                                if (zzQ(t10, iZzx)) {
                                    long j10 = iZzC & 1048575;
                                    zzxy.zzs(t10, j10, zzvi.zzg(zzxy.zzf(t10, j10), zzwwVar.zzu(zzF(iZzx), zzujVar)));
                                } else {
                                    zzxy.zzs(t10, iZzC & 1048575, zzwwVar.zzu(zzF(iZzx), zzujVar));
                                    zzM(t10, iZzx);
                                }
                                break;
                            case 10:
                                zzxy.zzs(t10, iZzC & 1048575, zzwwVar.zzq());
                                zzM(t10, iZzx);
                                break;
                            case 11:
                                zzxy.zzq(t10, iZzC & 1048575, zzwwVar.zzj());
                                zzM(t10, iZzx);
                                break;
                            case 12:
                                int iZze = zzwwVar.zze();
                                zzvd zzvdVarZzE = zzE(iZzx);
                                if (zzvdVarZzE == null || zzvdVarZzE.zza(iZze)) {
                                    zzxy.zzq(t10, iZzC & 1048575, iZze);
                                    zzM(t10, iZzx);
                                } else {
                                    objZze = zzwz.zzD(iZzc, iZze, objZze, zzxoVar);
                                }
                                break;
                            case 13:
                                zzxy.zzq(t10, iZzC & 1048575, zzwwVar.zzh());
                                zzM(t10, iZzx);
                                break;
                            case 14:
                                zzxy.zzr(t10, iZzC & 1048575, zzwwVar.zzm());
                                zzM(t10, iZzx);
                                break;
                            case 15:
                                zzxy.zzq(t10, iZzC & 1048575, zzwwVar.zzi());
                                zzM(t10, iZzx);
                                break;
                            case 16:
                                zzxy.zzr(t10, iZzC & 1048575, zzwwVar.zzn());
                                zzM(t10, iZzx);
                                break;
                            case 17:
                                if (zzQ(t10, iZzx)) {
                                    long j11 = iZzC & 1048575;
                                    zzxy.zzs(t10, j11, zzvi.zzg(zzxy.zzf(t10, j11), zzwwVar.zzs(zzF(iZzx), zzujVar)));
                                } else {
                                    zzxy.zzs(t10, iZzC & 1048575, zzwwVar.zzs(zzF(iZzx), zzujVar));
                                    zzM(t10, iZzx);
                                }
                                break;
                            case 18:
                                zzwwVar.zzA(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 19:
                                zzwwVar.zzE(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 20:
                                zzwwVar.zzH(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 21:
                                zzwwVar.zzR(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 22:
                                zzwwVar.zzG(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 23:
                                zzwwVar.zzD(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 24:
                                zzwwVar.zzC(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 25:
                                zzwwVar.zzy(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 26:
                                if (zzP(iZzC)) {
                                    zzwwVar.zzP(this.zzn.zza(t10, iZzC & 1048575));
                                } else {
                                    zzwwVar.zzN(this.zzn.zza(t10, iZzC & 1048575));
                                }
                                break;
                            case 27:
                                zzwwVar.zzI(this.zzn.zza(t10, iZzC & 1048575), zzF(iZzx), zzujVar);
                                break;
                            case 28:
                                zzwwVar.zzz(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 29:
                                zzwwVar.zzQ(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 30:
                                List<Integer> listZza = this.zzn.zza(t10, iZzC & 1048575);
                                zzwwVar.zzB(listZza);
                                objZze = zzwz.zzC(iZzc, listZza, zzE(iZzx), objZze, zzxoVar);
                                break;
                            case 31:
                                zzwwVar.zzJ(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 32:
                                zzwwVar.zzK(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 33:
                                zzwwVar.zzL(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 34:
                                zzwwVar.zzM(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 35:
                                zzwwVar.zzA(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 36:
                                zzwwVar.zzE(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 37:
                                zzwwVar.zzH(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 38:
                                zzwwVar.zzR(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 39:
                                zzwwVar.zzG(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 40:
                                zzwwVar.zzD(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 41:
                                zzwwVar.zzC(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 42:
                                zzwwVar.zzy(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 43:
                                zzwwVar.zzQ(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 44:
                                List<Integer> listZza2 = this.zzn.zza(t10, iZzC & 1048575);
                                zzwwVar.zzB(listZza2);
                                objZze = zzwz.zzC(iZzc, listZza2, zzE(iZzx), objZze, zzxoVar);
                                break;
                            case 45:
                                zzwwVar.zzJ(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 46:
                                zzwwVar.zzK(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 47:
                                zzwwVar.zzL(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 48:
                                zzwwVar.zzM(this.zzn.zza(t10, iZzC & 1048575));
                                break;
                            case 49:
                                zzwwVar.zzF(this.zzn.zza(t10, iZzC & 1048575), zzF(iZzx), zzujVar);
                                break;
                            case 50:
                                Object objZzH = zzH(iZzx);
                                long jZzC = zzC(iZzx) & 1048575;
                                Object objZzf = zzxy.zzf(t10, jZzC);
                                if (objZzf == null) {
                                    objZzf = zzwe.zza().zzb();
                                    zzxy.zzs(t10, jZzC, objZzf);
                                } else if (zzwf.zzb(objZzf)) {
                                    Object objZzb = zzwe.zza().zzb();
                                    zzwf.zzc(objZzb, objZzf);
                                    zzxy.zzs(t10, jZzC, objZzb);
                                    objZzf = objZzb;
                                }
                                throw null;
                            case 51:
                                zzxy.zzs(t10, iZzC & 1048575, Double.valueOf(zzwwVar.zza()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 52:
                                zzxy.zzs(t10, iZzC & 1048575, Float.valueOf(zzwwVar.zzb()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 53:
                                zzxy.zzs(t10, iZzC & 1048575, Long.valueOf(zzwwVar.zzl()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 54:
                                zzxy.zzs(t10, iZzC & 1048575, Long.valueOf(zzwwVar.zzo()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 55:
                                zzxy.zzs(t10, iZzC & 1048575, Integer.valueOf(zzwwVar.zzg()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 56:
                                zzxy.zzs(t10, iZzC & 1048575, Long.valueOf(zzwwVar.zzk()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 57:
                                zzxy.zzs(t10, iZzC & 1048575, Integer.valueOf(zzwwVar.zzf()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 58:
                                zzxy.zzs(t10, iZzC & 1048575, Boolean.valueOf(zzwwVar.zzS()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 59:
                                zzL(t10, iZzC, zzwwVar);
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 60:
                                if (zzT(t10, iZzc, iZzx)) {
                                    long j12 = iZzC & 1048575;
                                    zzxy.zzs(t10, j12, zzvi.zzg(zzxy.zzf(t10, j12), zzwwVar.zzu(zzF(iZzx), zzujVar)));
                                } else {
                                    zzxy.zzs(t10, iZzC & 1048575, zzwwVar.zzu(zzF(iZzx), zzujVar));
                                    zzM(t10, iZzx);
                                }
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 61:
                                zzxy.zzs(t10, iZzC & 1048575, zzwwVar.zzq());
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 62:
                                zzxy.zzs(t10, iZzC & 1048575, Integer.valueOf(zzwwVar.zzj()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 63:
                                int iZze2 = zzwwVar.zze();
                                zzvd zzvdVarZzE2 = zzE(iZzx);
                                if (zzvdVarZzE2 == null || zzvdVarZzE2.zza(iZze2)) {
                                    zzxy.zzs(t10, iZzC & 1048575, Integer.valueOf(iZze2));
                                    zzN(t10, iZzc, iZzx);
                                } else {
                                    objZze = zzwz.zzD(iZzc, iZze2, objZze, zzxoVar);
                                }
                                break;
                            case 64:
                                zzxy.zzs(t10, iZzC & 1048575, Integer.valueOf(zzwwVar.zzh()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 65:
                                zzxy.zzs(t10, iZzC & 1048575, Long.valueOf(zzwwVar.zzm()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 66:
                                zzxy.zzs(t10, iZzC & 1048575, Integer.valueOf(zzwwVar.zzi()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case 67:
                                zzxy.zzs(t10, iZzC & 1048575, Long.valueOf(zzwwVar.zzn()));
                                zzN(t10, iZzc, iZzx);
                                break;
                            case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                                zzxy.zzs(t10, iZzC & 1048575, zzwwVar.zzs(zzF(iZzx), zzujVar));
                                zzN(t10, iZzc, iZzx);
                                break;
                            default:
                                if (objZze == null) {
                                    objZze = zzxoVar.zzf();
                                }
                                if (!zzxoVar.zzp((Object) objZze, zzwwVar)) {
                                    for (int i10 = this.zzl; i10 < this.zzm; i10++) {
                                        zzG(t10, this.zzk[i10], objZze, zzxoVar);
                                    }
                                    zzxoVar.zzn(t10, (Object) objZze);
                                    return;
                                }
                                break;
                                break;
                        }
                    } catch (zzvj unused) {
                        zzxoVar.zzq(zzwwVar);
                        if (objZze == null) {
                            objZze = zzxoVar.zzc(t10);
                        }
                        if (!zzxoVar.zzp((Object) objZze, zzwwVar)) {
                            for (int i11 = this.zzl; i11 < this.zzm; i11++) {
                                zzG(t10, this.zzk[i11], objZze, zzxoVar);
                            }
                            if (objZze != null) {
                                zzxoVar.zzn(t10, (Object) objZze);
                                return;
                            }
                            return;
                        }
                    }
                } else {
                    if (iZzc == Integer.MAX_VALUE) {
                        for (int i12 = this.zzl; i12 < this.zzm; i12++) {
                            zzG(t10, this.zzk[i12], objZze, zzxoVar);
                        }
                        if (objZze != null) {
                            zzxoVar.zzn(t10, (Object) objZze);
                            return;
                        }
                        return;
                    }
                    Object objZzd = !this.zzh ? null : zzukVar.zzd(zzujVar, this.zzg, iZzc);
                    if (objZzd != null) {
                        if (zzuoVarZzc == null) {
                            zzuoVarZzc = zzukVar.zzc(t10);
                        }
                        zzuo zzuoVar = zzuoVarZzc;
                        objZze = zzukVar.zze(zzwwVar, objZzd, zzujVar, zzuoVar, objZze, zzxoVar);
                        zzuoVarZzc = zzuoVar;
                    } else {
                        zzxoVar.zzq(zzwwVar);
                        if (objZze == null) {
                            objZze = zzxoVar.zzc(t10);
                        }
                        if (!zzxoVar.zzp((Object) objZze, zzwwVar)) {
                            for (int i13 = this.zzl; i13 < this.zzm; i13++) {
                                zzG(t10, this.zzk[i13], objZze, zzxoVar);
                            }
                            if (objZze != null) {
                                zzxoVar.zzn(t10, (Object) objZze);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                for (int i14 = this.zzl; i14 < this.zzm; i14++) {
                    zzG(t10, this.zzk[i14], objZze, zzxoVar);
                }
                if (objZze != null) {
                    zzxoVar.zzn(t10, (Object) objZze);
                }
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final void zzi(T t10, byte[] bArr, int i10, int i11, zzsl zzslVar) throws IOException {
        if (this.zzj) {
            zzv(t10, bArr, i10, i11, zzslVar);
        } else {
            zzc(t10, bArr, i10, i11, 0, zzslVar);
        }
    }

    @Override // com.google.android.gms.internal.gtm.zzwx
    public final boolean zzj(T t10, T t11) {
        boolean zZzH;
        int length = this.zzc.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iZzC = zzC(i10);
            long j10 = iZzC & 1048575;
            switch (zzB(iZzC)) {
                case 0:
                    if (!zzO(t10, t11, i10) || Double.doubleToLongBits(zzxy.zza(t10, j10)) != Double.doubleToLongBits(zzxy.zza(t11, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzO(t10, t11, i10) || Float.floatToIntBits(zzxy.zzb(t10, j10)) != Float.floatToIntBits(zzxy.zzb(t11, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzO(t10, t11, i10) || zzxy.zzd(t10, j10) != zzxy.zzd(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzO(t10, t11, i10) || zzxy.zzd(t10, j10) != zzxy.zzd(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzO(t10, t11, i10) || zzxy.zzc(t10, j10) != zzxy.zzc(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzO(t10, t11, i10) || zzxy.zzd(t10, j10) != zzxy.zzd(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzO(t10, t11, i10) || zzxy.zzc(t10, j10) != zzxy.zzc(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzO(t10, t11, i10) || zzxy.zzw(t10, j10) != zzxy.zzw(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzO(t10, t11, i10) || !zzwz.zzH(zzxy.zzf(t10, j10), zzxy.zzf(t11, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzO(t10, t11, i10) || !zzwz.zzH(zzxy.zzf(t10, j10), zzxy.zzf(t11, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzO(t10, t11, i10) || !zzwz.zzH(zzxy.zzf(t10, j10), zzxy.zzf(t11, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzO(t10, t11, i10) || zzxy.zzc(t10, j10) != zzxy.zzc(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzO(t10, t11, i10) || zzxy.zzc(t10, j10) != zzxy.zzc(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzO(t10, t11, i10) || zzxy.zzc(t10, j10) != zzxy.zzc(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzO(t10, t11, i10) || zzxy.zzd(t10, j10) != zzxy.zzd(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzO(t10, t11, i10) || zzxy.zzc(t10, j10) != zzxy.zzc(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzO(t10, t11, i10) || zzxy.zzd(t10, j10) != zzxy.zzd(t11, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzO(t10, t11, i10) || !zzwz.zzH(zzxy.zzf(t10, j10), zzxy.zzf(t11, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzH = zzwz.zzH(zzxy.zzf(t10, j10), zzxy.zzf(t11, j10));
                    break;
                case 50:
                    zZzH = zzwz.zzH(zzxy.zzf(t10, j10), zzxy.zzf(t11, j10));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case TokenParametersOuterClass$TokenParameters.IGNITEPACKAGENAME_FIELD_NUMBER /* 68 */:
                    long jZzz = zzz(i10) & 1048575;
                    if (zzxy.zzc(t10, jZzz) != zzxy.zzc(t11, jZzz) || !zzwz.zzH(zzxy.zzf(t10, j10), zzxy.zzf(t11, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zZzH) {
                return false;
            }
        }
        if (!this.zzo.zzd(t10).equals(this.zzo.zzd(t11))) {
            return false;
        }
        if (this.zzh) {
            return this.zzp.zzb(t10).equals(this.zzp.zzb(t11));
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009b  */
    @Override // com.google.android.gms.internal.gtm.zzwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean zzk(T r18) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzk(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    @Override // com.google.android.gms.internal.gtm.zzwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzn(T r13, com.google.android.gms.internal.gtm.zztp r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzwn.zzn(java.lang.Object, com.google.android.gms.internal.gtm.zztp):void");
    }
}

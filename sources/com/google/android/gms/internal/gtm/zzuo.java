package com.google.android.gms.internal.gtm;

import com.google.android.gms.internal.gtm.zzun;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class zzuo<T extends zzun<T>> {
    private static final zzuo zzb = new zzuo(true);
    final zzxk<T, Object> zza = new zzxa(16);
    private boolean zzc;
    private boolean zzd;

    private zzuo() {
    }

    public static int zza(zzun<?> zzunVar, Object obj) {
        zzye zzyeVarZzd = zzunVar.zzd();
        int iZza = zzunVar.zza();
        zzunVar.zzg();
        int iZzC = zzto.zzC(iZza);
        if (zzyeVarZzd == zzye.zzj) {
            zzvi.zzi((zzwk) obj);
            iZzC += iZzC;
        }
        zzyf zzyfVar = zzyf.INT;
        int iZzE = 4;
        switch (zzyeVarZzd.ordinal()) {
            case 0:
                ((Double) obj).doubleValue();
                iZzE = 8;
                return iZzC + iZzE;
            case 1:
                ((Float) obj).floatValue();
                return iZzC + iZzE;
            case 2:
                iZzE = zzto.zzE(((Long) obj).longValue());
                return iZzC + iZzE;
            case 3:
                iZzE = zzto.zzE(((Long) obj).longValue());
                return iZzC + iZzE;
            case 4:
                iZzE = zzto.zzx(((Integer) obj).intValue());
                return iZzC + iZzE;
            case 5:
                ((Long) obj).longValue();
                iZzE = 8;
                return iZzC + iZzE;
            case 6:
                ((Integer) obj).intValue();
                return iZzC + iZzE;
            case 7:
                ((Boolean) obj).booleanValue();
                iZzE = 1;
                return iZzC + iZzE;
            case 8:
                iZzE = obj instanceof zztd ? zzto.zzu((zztd) obj) : zzto.zzB((String) obj);
                return iZzC + iZzE;
            case 9:
                iZzE = zzto.zzw((zzwk) obj);
                return iZzC + iZzE;
            case 10:
                iZzE = obj instanceof zzvp ? zzto.zzy((zzvp) obj) : zzto.zzz((zzwk) obj);
                return iZzC + iZzE;
            case 11:
                iZzE = obj instanceof zztd ? zzto.zzu((zztd) obj) : zzto.zzt((byte[]) obj);
                return iZzC + iZzE;
            case 12:
                iZzE = zzto.zzD(((Integer) obj).intValue());
                return iZzC + iZzE;
            case 13:
                iZzE = obj instanceof zzvb ? zzto.zzx(((zzvb) obj).zza()) : zzto.zzx(((Integer) obj).intValue());
                return iZzC + iZzE;
            case 14:
                ((Integer) obj).intValue();
                return iZzC + iZzE;
            case 15:
                ((Long) obj).longValue();
                iZzE = 8;
                return iZzC + iZzE;
            case 16:
                int iIntValue = ((Integer) obj).intValue();
                iZzE = zzto.zzD((iIntValue >> 31) ^ (iIntValue + iIntValue));
                return iZzC + iZzE;
            case 17:
                long jLongValue = ((Long) obj).longValue();
                iZzE = zzto.zzE((jLongValue >> 63) ^ (jLongValue + jLongValue));
                return iZzC + iZzE;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static <T extends zzun<T>> zzuo<T> zzd() {
        return zzb;
    }

    private static Object zzl(Object obj) {
        if (obj instanceof zzwp) {
            return ((zzwp) obj).zzc();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    private final void zzm(Map.Entry<T, Object> entry) {
        zzwk zzwkVarZzC;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzvp) {
            throw null;
        }
        key.zzg();
        if (key.zze() != zzyf.MESSAGE) {
            this.zza.put(key, zzl(value));
            return;
        }
        Object objZze = zze(key);
        if (objZze == null) {
            this.zza.put(key, zzl(value));
            return;
        }
        if (objZze instanceof zzwp) {
            zzwkVarZzC = key.zzc((zzwp) objZze, (zzwp) value);
        } else {
            zzwj zzwjVarZzap = ((zzwk) objZze).zzap();
            key.zzb(zzwjVarZzap, (zzwk) value);
            zzwkVarZzC = zzwjVarZzap.zzC();
        }
        this.zza.put(key, zzwkVarZzC);
    }

    private static <T extends zzun<T>> boolean zzn(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zze() == zzyf.MESSAGE) {
            key.zzg();
            Object value = entry.getValue();
            if (!(value instanceof zzwk)) {
                if (value instanceof zzvp) {
                    return true;
                }
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            if (!((zzwk) value).zzas()) {
                return false;
            }
        }
        return true;
    }

    private static final int zzo(Map.Entry<T, Object> entry) {
        int iZzD;
        int iZzD2;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zze() != zzyf.MESSAGE) {
            return zza(key, value);
        }
        key.zzg();
        key.zzf();
        if (value instanceof zzvp) {
            int iZza = entry.getKey().zza();
            int iZzD3 = zzto.zzD(8);
            int iZza2 = ((zzvp) value).zza();
            iZzD = iZzD3 + iZzD3 + zzto.zzD(16) + zzto.zzD(iZza);
            iZzD2 = zzto.zzD(24) + zzto.zzD(iZza2) + iZza2;
        } else {
            int iZza3 = entry.getKey().zza();
            int iZzD4 = zzto.zzD(8);
            iZzD = iZzD4 + iZzD4 + zzto.zzD(16) + zzto.zzD(iZza3);
            iZzD2 = zzto.zzD(24) + zzto.zzz((zzwk) value);
        }
        return iZzD + iZzD2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzuo) {
            return this.zza.equals(((zzuo) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final int zzb() {
        int iZzo = 0;
        for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
            iZzo += zzo(this.zza.zzg(i10));
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            iZzo += zzo((Map.Entry) it.next());
        }
        return iZzo;
    }

    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final zzuo<T> clone() {
        zzuo<T> zzuoVar = new zzuo<>();
        for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
            Map.Entry<K, Object> entryZzg = this.zza.zzg(i10);
            zzuoVar.zzi((zzun) entryZzg.getKey(), entryZzg.getValue());
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzuoVar.zzi((zzun) entry.getKey(), entry.getValue());
        }
        zzuoVar.zzd = this.zzd;
        return zzuoVar;
    }

    public final Object zze(T t10) {
        Object obj = this.zza.get(t10);
        if (obj instanceof zzvp) {
            throw null;
        }
        return obj;
    }

    public final Iterator<Map.Entry<T, Object>> zzf() {
        return this.zzd ? new zzvo(this.zza.entrySet().iterator()) : this.zza.entrySet().iterator();
    }

    public final void zzg() {
        if (this.zzc) {
            return;
        }
        this.zza.zza();
        this.zzc = true;
    }

    public final void zzh(zzuo<T> zzuoVar) {
        for (int i10 = 0; i10 < zzuoVar.zza.zzb(); i10++) {
            zzm(zzuoVar.zza.zzg(i10));
        }
        Iterator it = zzuoVar.zza.zzc().iterator();
        while (it.hasNext()) {
            zzm((Map.Entry) it.next());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.gtm.zzvb) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if ((r4 instanceof byte[]) == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0046, code lost:
    
        if (r0 == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0020, code lost:
    
        if ((r4 instanceof com.google.android.gms.internal.gtm.zzvp) == false) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzi(T r3, java.lang.Object r4) {
        /*
            r2 = this;
            r3.zzg()
            com.google.android.gms.internal.gtm.zzye r0 = r3.zzd()
            com.google.android.gms.internal.gtm.zzvi.zze(r4)
            com.google.android.gms.internal.gtm.zzye r1 = com.google.android.gms.internal.gtm.zzye.zza
            com.google.android.gms.internal.gtm.zzyf r1 = com.google.android.gms.internal.gtm.zzyf.INT
            com.google.android.gms.internal.gtm.zzyf r0 = r0.zza()
            int r0 = r0.ordinal()
            switch(r0) {
                case 0: goto L44;
                case 1: goto L41;
                case 2: goto L3e;
                case 3: goto L3b;
                case 4: goto L38;
                case 5: goto L35;
                case 6: goto L2c;
                case 7: goto L23;
                case 8: goto L1a;
                default: goto L19;
            }
        L19:
            goto L55
        L1a:
            boolean r0 = r4 instanceof com.google.android.gms.internal.gtm.zzwk
            if (r0 != 0) goto L48
            boolean r0 = r4 instanceof com.google.android.gms.internal.gtm.zzvp
            if (r0 == 0) goto L55
            goto L48
        L23:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 != 0) goto L48
            boolean r0 = r4 instanceof com.google.android.gms.internal.gtm.zzvb
            if (r0 == 0) goto L55
            goto L48
        L2c:
            boolean r0 = r4 instanceof com.google.android.gms.internal.gtm.zztd
            if (r0 != 0) goto L48
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L55
            goto L48
        L35:
            boolean r0 = r4 instanceof java.lang.String
            goto L46
        L38:
            boolean r0 = r4 instanceof java.lang.Boolean
            goto L46
        L3b:
            boolean r0 = r4 instanceof java.lang.Double
            goto L46
        L3e:
            boolean r0 = r4 instanceof java.lang.Float
            goto L46
        L41:
            boolean r0 = r4 instanceof java.lang.Long
            goto L46
        L44:
            boolean r0 = r4 instanceof java.lang.Integer
        L46:
            if (r0 == 0) goto L55
        L48:
            boolean r0 = r4 instanceof com.google.android.gms.internal.gtm.zzvp
            if (r0 == 0) goto L4f
            r0 = 1
            r2.zzd = r0
        L4f:
            com.google.android.gms.internal.gtm.zzxk<T extends com.google.android.gms.internal.gtm.zzun<T>, java.lang.Object> r0 = r2.zza
            r0.put(r3, r4)
            return
        L55:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            int r1 = r3.zza()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            com.google.android.gms.internal.gtm.zzye r3 = r3.zzd()
            com.google.android.gms.internal.gtm.zzyf r3 = r3.zza()
            java.lang.Class r4 = r4.getClass()
            java.lang.String r4 = r4.getName()
            java.lang.Object[] r3 = new java.lang.Object[]{r1, r3, r4}
            java.lang.String r4 = "Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n"
            java.lang.String r3 = java.lang.String.format(r4, r3)
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzuo.zzi(com.google.android.gms.internal.gtm.zzun, java.lang.Object):void");
    }

    public final boolean zzj() {
        return this.zzc;
    }

    public final boolean zzk() {
        for (int i10 = 0; i10 < this.zza.zzb(); i10++) {
            if (!zzn(this.zza.zzg(i10))) {
                return false;
            }
        }
        Iterator it = this.zza.zzc().iterator();
        while (it.hasNext()) {
            if (!zzn((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private zzuo(boolean z10) {
        zzg();
        zzg();
    }
}

package com.google.android.gms.measurement.internal;

import com.google.android.gms.measurement.internal.zzje;
import java.util.EnumMap;

/* JADX INFO: loaded from: classes6.dex */
final class zzah {
    private final EnumMap<zzje.zza, zzak> zza;

    zzah() {
        this.zza = new EnumMap<>(zzje.zza.class);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("1");
        for (zzje.zza zzaVar : zzje.zza.values()) {
            zzak zzakVar = this.zza.get(zzaVar);
            if (zzakVar == null) {
                zzakVar = zzak.UNSET;
            }
            sb2.append(zzakVar.zzl);
        }
        return sb2.toString();
    }

    public final zzak zza(zzje.zza zzaVar) {
        zzak zzakVar = this.zza.get(zzaVar);
        return zzakVar == null ? zzak.UNSET : zzakVar;
    }

    private zzah(EnumMap<zzje.zza, zzak> enumMap) {
        EnumMap<zzje.zza, zzak> enumMap2 = new EnumMap<>(zzje.zza.class);
        this.zza = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public static zzah zza(String str) {
        EnumMap enumMap = new EnumMap(zzje.zza.class);
        if (str.length() >= zzje.zza.values().length) {
            int i10 = 0;
            if (str.charAt(0) == '1') {
                zzje.zza[] zzaVarArrValues = zzje.zza.values();
                int length = zzaVarArrValues.length;
                int i11 = 1;
                while (i10 < length) {
                    enumMap.put(zzaVarArrValues[i10], zzak.zza(str.charAt(i11)));
                    i10++;
                    i11++;
                }
                return new zzah(enumMap);
            }
        }
        return new zzah();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(com.google.android.gms.measurement.internal.zzje.zza r3, int r4) {
        /*
            r2 = this;
            com.google.android.gms.measurement.internal.zzak r0 = com.google.android.gms.measurement.internal.zzak.UNSET
            r1 = -30
            if (r4 == r1) goto L1e
            r1 = -20
            if (r4 == r1) goto L1b
            r1 = -10
            if (r4 == r1) goto L18
            if (r4 == 0) goto L1b
            r1 = 30
            if (r4 == r1) goto L15
            goto L20
        L15:
            com.google.android.gms.measurement.internal.zzak r0 = com.google.android.gms.measurement.internal.zzak.INITIALIZATION
            goto L20
        L18:
            com.google.android.gms.measurement.internal.zzak r0 = com.google.android.gms.measurement.internal.zzak.MANIFEST
            goto L20
        L1b:
            com.google.android.gms.measurement.internal.zzak r0 = com.google.android.gms.measurement.internal.zzak.API
            goto L20
        L1e:
            com.google.android.gms.measurement.internal.zzak r0 = com.google.android.gms.measurement.internal.zzak.TCF
        L20:
            java.util.EnumMap<com.google.android.gms.measurement.internal.zzje$zza, com.google.android.gms.measurement.internal.zzak> r4 = r2.zza
            r4.put(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzah.zza(com.google.android.gms.measurement.internal.zzje$zza, int):void");
    }

    public final void zza(zzje.zza zzaVar, zzak zzakVar) {
        this.zza.put(zzaVar, zzakVar);
    }
}

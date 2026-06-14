package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzhvy {
    static final zzhvy zza = new zzhvy(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzhvy zzd;
    private final Map zze;

    zzhvy() {
        this.zze = new HashMap();
    }

    public static zzhvy zza() {
        int i10 = zzhuv.zza;
        return zza;
    }

    public static zzhvy zzb() {
        zzhvy zzhvyVar = zzd;
        if (zzhvyVar != null) {
            return zzhvyVar;
        }
        synchronized (zzhvy.class) {
            try {
                zzhvy zzhvyVar2 = zzd;
                if (zzhvyVar2 != null) {
                    return zzhvyVar2;
                }
                int i10 = zzhuv.zza;
                zzhvy zzhvyVarZzb = zzhwg.zzb(zzhvy.class);
                zzd = zzhvyVarZzb;
                return zzhvyVarZzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzhwm zzc(zzhxz zzhxzVar, int i10) {
        return (zzhwm) this.zze.get(new zzhvx(zzhxzVar, i10));
    }

    zzhvy(boolean z10) {
        this.zze = Collections.emptyMap();
    }
}

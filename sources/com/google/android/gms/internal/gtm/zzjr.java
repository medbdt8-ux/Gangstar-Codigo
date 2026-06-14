package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.ShowFirstParty;
import com.tapjoy.TJDeviceNetworkKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzjr {
    private static final Map<String, zzjq> zza;

    static {
        HashMap map = new HashMap();
        map.put(zza.CONTAINS.toString(), new zzjq("contains"));
        map.put(zza.ENDS_WITH.toString(), new zzjq("endsWith"));
        map.put(zza.EQUALS.toString(), new zzjq("equals"));
        map.put(zza.GREATER_EQUALS.toString(), new zzjq("greaterEquals"));
        map.put(zza.GREATER_THAN.toString(), new zzjq("greaterThan"));
        map.put(zza.LESS_EQUALS.toString(), new zzjq("lessEquals"));
        map.put(zza.LESS_THAN.toString(), new zzjq("lessThan"));
        map.put(zza.REGEX.toString(), new zzjq("regex", new String[]{zzb.ARG0.toString(), zzb.ARG1.toString(), zzb.IGNORE_CASE.toString()}));
        map.put(zza.STARTS_WITH.toString(), new zzjq("startsWith"));
        zza = map;
    }

    @ShowFirstParty
    public static zzrf zza(String str, Map<String, zzqw<?>> map, zzib zzibVar) {
        Map<String, zzjq> map2 = zza;
        if (!map2.containsKey(str)) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 47);
            sb2.append("Fail to convert ");
            sb2.append(str);
            sb2.append(" to the internal representation");
            throw new RuntimeException(sb2.toString());
        }
        zzjq zzjqVar = map2.get(str);
        String[] strArrZzb = zzjqVar.zzb();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < strArrZzb.length; i10++) {
            if (map.containsKey(strArrZzb[i10])) {
                arrayList.add(map.get(strArrZzb[i10]));
            } else {
                arrayList.add(zzra.zze);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new zzrh("gtmUtils"));
        zzrf zzrfVar = new zzrf("15", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(zzrfVar);
        arrayList3.add(new zzrh(TJDeviceNetworkKt.TJC_CONNECTION_TYPE_MOBILE));
        zzrf zzrfVar2 = new zzrf("17", arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(zzrfVar2);
        arrayList4.add(new zzrh(zzjqVar.zza()));
        arrayList4.add(new zzrd(arrayList));
        return new zzrf("2", arrayList4);
    }

    public static String zzb(zza zzaVar) {
        return zzc(zzaVar.toString());
    }

    public static String zzc(String str) {
        Map<String, zzjq> map = zza;
        if (map.containsKey(str)) {
            return map.get(str).zza();
        }
        return null;
    }
}

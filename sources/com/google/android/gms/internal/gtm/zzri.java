package com.google.android.gms.internal.gtm;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzri {
    public static Bundle zza(Map<String, zzqw<?>> map) {
        if (map == null) {
            return null;
        }
        Bundle bundle = new Bundle(map.size());
        for (Map.Entry<String, zzqw<?>> entry : map.entrySet()) {
            if (entry.getValue() instanceof zzrh) {
                bundle.putString(entry.getKey(), ((zzrh) entry.getValue()).zzk());
            } else if (entry.getValue() instanceof zzqx) {
                bundle.putBoolean(entry.getKey(), ((zzqx) entry.getValue()).zzi().booleanValue());
            } else if (entry.getValue() instanceof zzqy) {
                bundle.putDouble(entry.getKey(), ((zzqy) entry.getValue()).zzi().doubleValue());
            } else {
                if (!(entry.getValue() instanceof zzre)) {
                    throw new IllegalArgumentException(String.format("Invalid param type for key '%s'. Only boolean, double and string types and maps of thereof are supported.", entry.getKey()));
                }
                bundle.putBundle(entry.getKey(), zza(((zzre) entry.getValue()).zza));
            }
        }
        return bundle;
    }

    public static zzqw<?> zzb(@Nullable Object obj) {
        if (obj == null) {
            return zzra.zzd;
        }
        if (obj instanceof zzqw) {
            return (zzqw) obj;
        }
        if (obj instanceof Boolean) {
            return new zzqx((Boolean) obj);
        }
        if (obj instanceof Short) {
            return new zzqy(Double.valueOf(((Short) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new zzqy(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Long) {
            return new zzqy(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Float) {
            return new zzqy(Double.valueOf(((Float) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            return new zzqy((Double) obj);
        }
        if (obj instanceof Byte) {
            return new zzrh(obj.toString());
        }
        if (obj instanceof Character) {
            return new zzrh(obj.toString());
        }
        if (obj instanceof String) {
            return new zzrh((String) obj);
        }
        if (obj instanceof List) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(zzb(it.next()));
            }
            return new zzrd(arrayList);
        }
        if (obj instanceof Map) {
            HashMap map = new HashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Preconditions.checkArgument(entry.getKey() instanceof String);
                map.put((String) entry.getKey(), zzb(entry.getValue()));
            }
            return new zzre(map);
        }
        if (!(obj instanceof Bundle)) {
            String strValueOf = String.valueOf(obj.getClass());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 20);
            sb2.append("Type not supported: ");
            sb2.append(strValueOf);
            throw new UnsupportedOperationException(sb2.toString());
        }
        HashMap map2 = new HashMap();
        Bundle bundle = (Bundle) obj;
        for (String str : bundle.keySet()) {
            map2.put(str, zzb(bundle.get(str)));
        }
        return new zzre(map2);
    }

    public static zzqw zzc(zzib zzibVar, zzqw zzqwVar) {
        Preconditions.checkNotNull(zzqwVar);
        if (!zzj(zzqwVar) && !(zzqwVar instanceof zzqz) && !(zzqwVar instanceof zzrd) && !(zzqwVar instanceof zzre)) {
            if (!(zzqwVar instanceof zzrf)) {
                throw new UnsupportedOperationException("Attempting to evaluate unknown type");
            }
            zzqwVar = zzd(zzibVar, (zzrf) zzqwVar);
        }
        if (zzqwVar == null) {
            throw new IllegalArgumentException("AbstractType evaluated to Java null");
        }
        if (zzqwVar instanceof zzrf) {
            throw new IllegalArgumentException("AbstractType evaluated to illegal type Statement.");
        }
        return zzqwVar;
    }

    public static zzqw zzd(zzib zzibVar, zzrf zzrfVar) {
        String strZzi = zzrfVar.zzi();
        List<zzqw<?>> listZzj = zzrfVar.zzj();
        zzqw<?> zzqwVarZzb = zzibVar.zzb(strZzi);
        if (zzqwVarZzb == null) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(strZzi).length() + 28);
            sb2.append("Function '");
            sb2.append(strZzi);
            sb2.append("' is not supported");
            throw new UnsupportedOperationException(sb2.toString());
        }
        if (zzqwVarZzb instanceof zzqz) {
            return ((zzqz) zzqwVarZzb).zzi().zzd(zzibVar, (zzqw[]) listZzj.toArray(new zzqw[listZzj.size()]));
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(strZzi).length() + 29);
        sb3.append("Function '");
        sb3.append(strZzi);
        sb3.append("' is not a function");
        throw new UnsupportedOperationException(sb3.toString());
    }

    public static zzqw zze(zzqw<?> zzqwVar) {
        if (!(zzqwVar instanceof zzre)) {
            return zzqwVar;
        }
        HashSet hashSet = new HashSet();
        Map<String, zzqw<?>> map = ((zzre) zzqwVar).zza;
        for (Map.Entry<String, zzqw<?>> entry : map.entrySet()) {
            if (entry.getValue() == zzra.zze) {
                hashSet.add(entry.getKey());
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            map.remove((String) it.next());
        }
        return zzqwVar;
    }

    public static zzra zzf(zzib zzibVar, List<zzqw<?>> list) {
        for (zzqw<?> zzqwVar : list) {
            Preconditions.checkArgument(zzqwVar instanceof zzrf);
            zzqw zzqwVarZzc = zzc(zzibVar, zzqwVar);
            if (zzi(zzqwVarZzc)) {
                return (zzra) zzqwVarZzc;
            }
        }
        return zzra.zze;
    }

    public static Object zzg(zzqw<?> zzqwVar) {
        if (zzqwVar == null || zzqwVar == zzra.zzd) {
            return null;
        }
        if (zzqwVar instanceof zzqx) {
            return ((zzqx) zzqwVar).zzi();
        }
        if (zzqwVar instanceof zzqy) {
            zzqy zzqyVar = (zzqy) zzqwVar;
            double dDoubleValue = zzqyVar.zzi().doubleValue();
            return (Double.isInfinite(dDoubleValue) || dDoubleValue - Math.floor(dDoubleValue) >= 1.0E-5d) ? zzqyVar.zzi().toString() : Integer.valueOf((int) dDoubleValue);
        }
        if (zzqwVar instanceof zzrh) {
            return ((zzrh) zzqwVar).zzk();
        }
        if (zzqwVar instanceof zzrd) {
            ArrayList arrayList = new ArrayList();
            for (zzqw<?> zzqwVar2 : ((zzrd) zzqwVar).zzk()) {
                Object objZzg = zzg(zzqwVar2);
                if (objZzg == null) {
                    zzhl.zza(String.format("Failure to convert a list element to object: %s (%s)", zzqwVar2, zzqwVar2.getClass().getCanonicalName()));
                    return null;
                }
                arrayList.add(objZzg);
            }
            return arrayList;
        }
        if (!(zzqwVar instanceof zzre)) {
            String strValueOf = String.valueOf(zzqwVar.getClass());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
            sb2.append("Converting to Object from unknown abstract type: ");
            sb2.append(strValueOf);
            zzhl.zza(sb2.toString());
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, zzqw<?>> entry : ((zzre) zzqwVar).zza.entrySet()) {
            Object objZzg2 = zzg(entry.getValue());
            if (objZzg2 == null) {
                zzhl.zza(String.format("Failure to convert a map's value to object: %s (%s)", entry.getValue(), entry.getValue().getClass().getCanonicalName()));
                return null;
            }
            map.put(entry.getKey(), objZzg2);
        }
        return map;
    }

    public static Map<String, Object> zzh(Bundle bundle) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                map.put(str, zzh((Bundle) obj));
            } else if (obj instanceof List) {
                map.put(str, zzk((List) obj));
            } else {
                map.put(str, obj);
            }
        }
        return map;
    }

    public static boolean zzi(zzqw zzqwVar) {
        if (zzqwVar == zzra.zzc || zzqwVar == zzra.zzb) {
            return true;
        }
        return (zzqwVar instanceof zzra) && ((zzra) zzqwVar).zzj();
    }

    public static boolean zzj(zzqw zzqwVar) {
        return (zzqwVar instanceof zzqx) || (zzqwVar instanceof zzqy) || (zzqwVar instanceof zzrh) || zzqwVar == zzra.zzd || zzqwVar == zzra.zze;
    }

    private static List<Object> zzk(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof Bundle) {
                arrayList.add(zzh((Bundle) obj));
            } else if (obj instanceof List) {
                arrayList.add(zzk((List) obj));
            } else {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}

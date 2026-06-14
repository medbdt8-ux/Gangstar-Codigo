package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.ironsource.C3411b4;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class zzoe extends zzjv {
    private static final void zzb(Set<Character> set, String str) {
        for (int i10 = 0; i10 < str.length(); i10++) {
            set.add(Character.valueOf(str.charAt(i10)));
        }
    }

    private static final String zzc(String str, int i10, Set<Character> set) {
        if (i10 == 1) {
            try {
                return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20");
            } catch (UnsupportedEncodingException unused) {
                return str;
            }
        }
        if (i10 != 2) {
            return str;
        }
        String strReplace = str.replace("\\", "\\\\");
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            String string = it.next().toString();
            String strValueOf = String.valueOf(string);
            strReplace = strReplace.replace(string, strValueOf.length() != 0 ? "\\".concat(strValueOf) : new String("\\"));
        }
        return strReplace;
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzqw<?> zzqwVar;
        zzqw<?> zzqwVar2;
        boolean z10 = true;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0);
        zzqw<?> zzqwVar3 = zzqwVarArr[0];
        zzqw<?> zzqwVar4 = length > 1 ? zzqwVarArr[1] : zzra.zze;
        int i10 = 2;
        String strZzd = (length <= 2 || (zzqwVar2 = zzqwVarArr[2]) == zzra.zze) ? "" : zzju.zzd(zzqwVar2);
        String strZzd2 = C3411b4.j.f36696b;
        if (length > 3 && (zzqwVar = zzqwVarArr[3]) != zzra.zze) {
            strZzd2 = zzju.zzd(zzqwVar);
        }
        HashSet hashSet = null;
        if (zzqwVar4 != zzra.zze) {
            Preconditions.checkArgument(zzqwVar4 instanceof zzrh);
            if ("url".equals(zzqwVar4.zzc())) {
                i10 = 1;
            } else {
                if (!"backslash".equals(zzqwVar4.zzc())) {
                    return new zzrh("");
                }
                hashSet = new HashSet();
                zzb(hashSet, strZzd);
                zzb(hashSet, strZzd2);
                hashSet.remove('\\');
            }
        } else {
            i10 = 0;
        }
        StringBuilder sb2 = new StringBuilder();
        if (zzqwVar3 instanceof zzrd) {
            for (zzqw<?> zzqwVar5 : ((zzrd) zzqwVar3).zzk()) {
                if (!z10) {
                    sb2.append(strZzd);
                }
                sb2.append(zzc(zzju.zzd(zzqwVar5), i10, hashSet));
                z10 = false;
            }
        } else if (zzqwVar3 instanceof zzre) {
            Map<String, zzqw<?>> mapZzi = ((zzre) zzqwVar3).zzi();
            for (String str : mapZzi.keySet()) {
                if (!z10) {
                    sb2.append(strZzd);
                }
                String strZzd3 = zzju.zzd(mapZzi.get(str));
                sb2.append(zzc(str, i10, hashSet));
                sb2.append(strZzd2);
                sb2.append(zzc(strZzd3, i10, hashSet));
                z10 = false;
            }
        } else {
            sb2.append(zzc(zzju.zzd(zzqwVar3), i10, hashSet));
        }
        return new zzrh(sb2.toString());
    }
}

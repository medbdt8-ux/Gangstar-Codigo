package com.google.android.gms.internal.gtm;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.common.internal.Preconditions;
import com.tapjoy.TJAdUnitConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzrh extends zzqw<String> {
    private static final Map<String, zzjt> zzb;
    private final String zzc;

    static {
        HashMap map = new HashMap();
        map.put("charAt", new zzmj());
        map.put("concat", new zzmk());
        map.put("hasOwnProperty", zzlu.zza);
        map.put("indexOf", new zzml());
        map.put("lastIndexOf", new zzmm());
        map.put("match", new zzmn());
        map.put("replace", new zzmo());
        map.put(AppLovinEventTypes.USER_EXECUTED_SEARCH, new zzmp());
        map.put("slice", new zzmq());
        map.put(TJAdUnitConstants.String.STYLE_SPLIT, new zzmr());
        map.put("substring", new zzms());
        map.put("toLocaleLowerCase", new zzmt());
        map.put("toLocaleUpperCase", new zzmu());
        map.put("toLowerCase", new zzmv());
        map.put("toUpperCase", new zzmx());
        map.put("toString", new zzmw());
        map.put("trim", new zzmy());
        zzb = Collections.unmodifiableMap(map);
    }

    public zzrh(String str) {
        Preconditions.checkNotNull(str);
        this.zzc = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzrh) {
            return this.zzc.equals(((zzrh) obj).zzc);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    /* JADX INFO: renamed from: toString */
    public final String zzc() {
        return this.zzc.toString();
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final zzjt zza(String str) {
        if (zzg(str)) {
            return zzb.get(str);
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 51);
        sb2.append("Native Method ");
        sb2.append(str);
        sb2.append(" is not defined for type ListWrapper.");
        throw new IllegalStateException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final /* bridge */ /* synthetic */ String zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final Iterator<zzqw<?>> zze() {
        return new zzrg(this);
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final boolean zzg(String str) {
        return zzb.containsKey(str);
    }

    public final zzqw<?> zzi(int i10) {
        return (i10 < 0 || i10 >= this.zzc.length()) ? zzra.zze : new zzrh(String.valueOf(this.zzc.charAt(i10)));
    }

    public final String zzk() {
        return this.zzc;
    }
}

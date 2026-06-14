package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class zzrd extends zzqw<List<zzqw<?>>> {
    private static final Map<String, zzjt> zzb;
    private final ArrayList<zzqw<?>> zzc;

    static {
        HashMap map = new HashMap();
        map.put("concat", new zzjw());
        map.put("every", new zzjx());
        map.put("filter", new zzjy());
        map.put("forEach", new zzjz());
        map.put("indexOf", new zzka());
        map.put("hasOwnProperty", zzlu.zza);
        map.put("join", new zzkb());
        map.put("lastIndexOf", new zzkc());
        map.put("map", new zzkd());
        map.put("pop", new zzke());
        map.put("push", new zzkf());
        map.put("reduce", new zzkg());
        map.put("reduceRight", new zzkh());
        map.put("reverse", new zzki());
        map.put("shift", new zzkj());
        map.put("slice", new zzkk());
        map.put("some", new zzkl());
        map.put("sort", new zzkp());
        map.put("splice", new zzkq());
        map.put("toString", new zzmw());
        map.put("unshift", new zzkr());
        zzb = Collections.unmodifiableMap(map);
    }

    public zzrd(List<zzqw<?>> list) {
        Preconditions.checkNotNull(list);
        this.zzc = new ArrayList<>(list);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzrd) {
            ArrayList<zzqw<?>> arrayList = ((zzrd) obj).zzc;
            if (this.zzc.size() == arrayList.size()) {
                boolean zEquals = true;
                for (int i10 = 0; i10 < this.zzc.size(); i10++) {
                    zEquals = this.zzc.get(i10) == null ? arrayList.get(i10) == null : this.zzc.get(i10).equals(arrayList.get(i10));
                    if (!zEquals) {
                        break;
                    }
                }
                return zEquals;
            }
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
    public final /* bridge */ /* synthetic */ List<zzqw<?>> zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final Iterator<zzqw<?>> zze() {
        return new zzrc(this, new zzrb(this), super.zzd());
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final boolean zzg(String str) {
        return zzb.containsKey(str);
    }

    public final zzqw<?> zzi(int i10) {
        if (i10 < 0 || i10 >= this.zzc.size()) {
            return zzra.zze;
        }
        zzqw<?> zzqwVar = this.zzc.get(i10);
        return zzqwVar == null ? zzra.zze : zzqwVar;
    }

    public final List<zzqw<?>> zzk() {
        return this.zzc;
    }

    public final void zzl(int i10, zzqw<?> zzqwVar) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i10 >= this.zzc.size()) {
            zzm(i10 + 1);
        }
        this.zzc.set(i10, zzqwVar);
    }

    public final void zzm(int i10) {
        Preconditions.checkArgument(i10 >= 0, "Invalid array length");
        if (this.zzc.size() == i10) {
            return;
        }
        if (this.zzc.size() >= i10) {
            ArrayList<zzqw<?>> arrayList = this.zzc;
            arrayList.subList(i10, arrayList.size()).clear();
            return;
        }
        this.zzc.ensureCapacity(i10);
        for (int size = this.zzc.size(); size < i10; size++) {
            this.zzc.add(null);
        }
    }

    public final boolean zzn(int i10) {
        return i10 >= 0 && i10 < this.zzc.size() && this.zzc.get(i10) != null;
    }
}

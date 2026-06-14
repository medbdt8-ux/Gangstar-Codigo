package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class zzqm {
    private final List<zzqj> zza;
    private final List<zzqj> zzb;
    private final List<zzqj> zzc;
    private final List<zzqj> zzd;

    /* synthetic */ zzqm(List list, List list2, List list3, List list4, zzql zzqlVar) {
        this.zza = Collections.unmodifiableList(list);
        this.zzb = Collections.unmodifiableList(list2);
        this.zzc = Collections.unmodifiableList(list3);
        this.zzd = Collections.unmodifiableList(list4);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        String strValueOf3 = String.valueOf(this.zzc);
        String strValueOf4 = String.valueOf(this.zzd);
        int length = strValueOf.length();
        int length2 = strValueOf2.length();
        StringBuilder sb2 = new StringBuilder(length + 71 + length2 + strValueOf3.length() + strValueOf4.length());
        sb2.append("Positive predicates: ");
        sb2.append(strValueOf);
        sb2.append("  Negative predicates: ");
        sb2.append(strValueOf2);
        sb2.append("  Add tags: ");
        sb2.append(strValueOf3);
        sb2.append("  Remove tags: ");
        sb2.append(strValueOf4);
        return sb2.toString();
    }

    public final List<zzqj> zza() {
        return this.zzc;
    }

    public final List<zzqj> zzb() {
        return this.zzb;
    }

    public final List<zzqj> zzc() {
        return this.zza;
    }

    public final List<zzqj> zzd() {
        return this.zzd;
    }
}

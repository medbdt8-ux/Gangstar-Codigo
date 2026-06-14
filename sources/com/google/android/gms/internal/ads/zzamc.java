package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzamc implements Comparator {
    static final /* synthetic */ zzamc zza = new zzamc();

    private /* synthetic */ zzamc() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        return Long.compare(((zzalt) obj).zzb, ((zzalt) obj2).zzb);
    }
}

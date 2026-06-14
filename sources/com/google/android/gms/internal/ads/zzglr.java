package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzglr implements zzgme {
    protected zzglr() {
    }

    public static zzglr zzc(char c10) {
        return new zzglo(c10);
    }

    @Override // com.google.android.gms.internal.ads.zzgme
    @Deprecated
    public final /* synthetic */ boolean zza(Object obj) {
        return zzb(((Character) obj).charValue());
    }

    public abstract boolean zzb(char c10);
}

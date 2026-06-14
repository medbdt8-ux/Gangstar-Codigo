package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public class zzdzv extends Exception {
    private final int zza;

    public zzdzv(int i10) {
        this.zza = i10;
    }

    public final int zza() {
        return this.zza;
    }

    public zzdzv(int i10, String str) {
        super(str);
        this.zza = i10;
    }

    public zzdzv(int i10, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }
}

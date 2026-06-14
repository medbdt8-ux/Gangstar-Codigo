package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class zzgc extends IOException {
    public final int zza;

    public zzgc(int i10) {
        this.zza = i10;
    }

    public zzgc(@Nullable String str, int i10) {
        super(str);
        this.zza = i10;
    }

    public zzgc(@Nullable String str, @Nullable Throwable th, int i10) {
        super(str, th);
        this.zza = i10;
    }

    public zzgc(@Nullable Throwable th, int i10) {
        super(th);
        this.zza = i10;
    }
}

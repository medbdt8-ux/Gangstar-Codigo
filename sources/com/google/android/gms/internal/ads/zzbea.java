package com.google.android.gms.internal.ads;

import android.os.Environment;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
final /* synthetic */ class zzbea implements Callable {
    static final /* synthetic */ zzbea zza = new zzbea();

    private /* synthetic */ zzbea() {
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() {
        return Boolean.valueOf("mounted".equals(Environment.getExternalStorageState()));
    }
}

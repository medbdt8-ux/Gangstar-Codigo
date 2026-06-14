package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import androidx.compose.material.MenuKt;
import com.google.common.util.concurrent.k0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes6.dex */
final class zzgdc extends zzgdh {
    private final Context zza;
    private final Map zzb;

    zzgdc(zzauc zzaucVar, zzgcd zzgcdVar, Map map, Context context, zzgjd zzgjdVar) {
        super("yl2V2fIFd/+gtM2i3wtw7rRydnC7INCVtpRFdnYEC9BkEYS1KI4o6evRDqm9gjRN", "/ngo8an629JW3IpM1KyGjEthGKpic0JTOThCbrYq6ZE=", zzaucVar, zzgcdVar, zzgjdVar.zza(MenuKt.InTransitionDuration));
        this.zza = context;
        this.zzb = map;
    }

    @Override // com.google.android.gms.internal.ads.zzgdh
    protected final void zza(Method method, zzauc zzaucVar) throws IllegalAccessException, InvocationTargetException {
        Long lValueOf = -1L;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                Long l10 = (Long) method.invoke("", this.zza);
                if (l10 == null) {
                    throw null;
                }
                lValueOf = l10;
            } else {
                k0 k0Var = (k0) this.zzb.get("gs");
                if (k0Var != null && k0Var.isDone()) {
                    lValueOf = Long.valueOf(((zzauz) k0Var.get()).zze());
                }
            }
        } catch (InterruptedException | ExecutionException unused) {
        }
        synchronized (zzaucVar) {
            zzaucVar.zzR(lValueOf.longValue());
        }
    }
}

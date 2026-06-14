package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import com.ironsource.C3411b4;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes6.dex */
abstract class zzgth extends zzgtz implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    k0 zza;
    Object zzb;

    zzgth(k0 k0Var, Object obj) {
        k0Var.getClass();
        this.zza = k0Var;
        this.zzb = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k0 k0Var = this.zza;
        Object obj = this.zzb;
        if ((isCancelled() | (k0Var == null)) || (obj == null)) {
            return;
        }
        this.zza = null;
        if (k0Var.isCancelled()) {
            zzk(k0Var);
            return;
        }
        try {
            try {
                Object objZzf = zzf(obj, zzgui.zzs(k0Var));
                this.zzb = null;
                zze(objZzf);
            } catch (Throwable th) {
                try {
                    zzgva.zza(th);
                    zzb(th);
                } finally {
                    this.zzb = null;
                }
            }
        } catch (Error e10) {
            zzb(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (ExecutionException e11) {
            zzb(e11.getCause());
        } catch (Exception e12) {
            zzb(e12);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    protected final void zzc() {
        zzm(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgtb
    protected final String zzd() {
        String string;
        k0 k0Var = this.zza;
        Object obj = this.zzb;
        String strZzd = super.zzd();
        if (k0Var != null) {
            String string2 = k0Var.toString();
            StringBuilder sb2 = new StringBuilder(string2.length() + 16);
            sb2.append("inputFuture=[");
            sb2.append(string2);
            sb2.append("], ");
            string = sb2.toString();
        } else {
            string = "";
        }
        if (obj == null) {
            if (strZzd != null) {
                return string.concat(strZzd);
            }
            return null;
        }
        int length = string.length();
        String string3 = obj.toString();
        StringBuilder sb3 = new StringBuilder(length + 10 + string3.length() + 1);
        sb3.append(string);
        sb3.append("function=[");
        sb3.append(string3);
        sb3.append(C3411b4.j.f36702e);
        return sb3.toString();
    }

    abstract void zze(Object obj);

    abstract Object zzf(Object obj, Object obj2) throws Exception;
}

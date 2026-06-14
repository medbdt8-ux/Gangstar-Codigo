package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.k0;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class zzgui extends zzguk {
    public static k0 zza(Object obj) {
        return obj == null ? zzgum.zza : new zzgum(obj);
    }

    public static k0 zzb() {
        return zzgum.zza;
    }

    public static k0 zzc(Throwable th) {
        th.getClass();
        return new zzgul(th);
    }

    public static k0 zzd(Callable callable, Executor executor) {
        zzgvh zzgvhVar = new zzgvh(callable);
        executor.execute(zzgvhVar);
        return zzgvhVar;
    }

    public static k0 zze(Runnable runnable, Executor executor) {
        zzgvh zzgvhVarZze = zzgvh.zze(runnable, null);
        executor.execute(zzgvhVarZze);
        return zzgvhVarZze;
    }

    public static k0 zzf(zzgtp zzgtpVar, Executor executor) {
        zzgvh zzgvhVar = new zzgvh(zzgtpVar);
        executor.execute(zzgvhVar);
        return zzgvhVar;
    }

    public static k0 zzg(k0 k0Var, Class cls, zzglu zzgluVar, Executor executor) {
        int i10 = zzgta.zzd;
        zzgsz zzgszVar = new zzgsz(k0Var, cls, zzgluVar);
        k0Var.addListener(zzgszVar, zzguz.zzd(executor, zzgszVar));
        return zzgszVar;
    }

    public static k0 zzh(k0 k0Var, Class cls, zzgtq zzgtqVar, Executor executor) {
        int i10 = zzgta.zzd;
        zzgsy zzgsyVar = new zzgsy(k0Var, cls, zzgtqVar);
        k0Var.addListener(zzgsyVar, zzguz.zzd(executor, zzgsyVar));
        return zzgsyVar;
    }

    public static k0 zzi(k0 k0Var, long j10, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return k0Var.isDone() ? k0Var : zzgve.zze(k0Var, j10, timeUnit, scheduledExecutorService);
    }

    public static k0 zzj(k0 k0Var, zzgtq zzgtqVar, Executor executor) {
        int i10 = zzgth.zzc;
        zzgtf zzgtfVar = new zzgtf(k0Var, zzgtqVar);
        k0Var.addListener(zzgtfVar, zzguz.zzd(executor, zzgtfVar));
        return zzgtfVar;
    }

    public static k0 zzk(k0 k0Var, zzglu zzgluVar, Executor executor) {
        int i10 = zzgth.zzc;
        zzgtg zzgtgVar = new zzgtg(k0Var, zzgluVar);
        k0Var.addListener(zzgtgVar, zzguz.zzd(executor, zzgtgVar));
        return zzgtgVar;
    }

    @SafeVarargs
    public static k0 zzl(k0... k0VarArr) {
        return new zzgtr(zzgpe.zzr(k0VarArr), true);
    }

    public static k0 zzm(Iterable iterable) {
        return new zzgtr(zzgpe.zzp(iterable), true);
    }

    public static zzguh zzn(Iterable iterable) {
        return new zzguh(false, zzgpe.zzp(iterable), null);
    }

    @SafeVarargs
    public static zzguh zzo(k0... k0VarArr) {
        return new zzguh(true, zzgpe.zzr(k0VarArr), null);
    }

    public static zzguh zzp(Iterable iterable) {
        return new zzguh(true, zzgpe.zzp(iterable), null);
    }

    @SafeVarargs
    public static k0 zzq(k0... k0VarArr) {
        return new zzgtr(zzgpe.zzr(k0VarArr), false);
    }

    public static void zzr(k0 k0Var, zzguf zzgufVar, Executor executor) {
        zzgufVar.getClass();
        k0Var.addListener(new zzgug(k0Var, zzgufVar), executor);
    }

    public static Object zzs(Future future) throws ExecutionException {
        if (future.isDone()) {
            return zzgvj.zza(future);
        }
        throw new IllegalStateException(zzgmu.zzd("Future was expected to be done: %s", future));
    }

    public static Object zzt(Future future) {
        try {
            return zzgvj.zza(future);
        } catch (ExecutionException e10) {
            if (e10.getCause() instanceof Error) {
                throw new zzgty((Error) e10.getCause());
            }
            throw new zzgvi(e10.getCause());
        }
    }
}

package com.google.android.gms.analytics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzet;
import com.google.android.gms.internal.gtm.zzeu;
import com.google.android.gms.internal.gtm.zzfa;
import com.google.android.gms.internal.gtm.zzfq;
import com.google.android.gms.internal.gtm.zzfr;
import com.google.android.gms.internal.gtm.zzft;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
@VisibleForTesting
public final class GoogleAnalytics extends zza {

    @Nullable
    private static List<Runnable> zzb = new ArrayList();
    private boolean zzc;
    private Set<zzv> zzd;
    private boolean zze;
    private boolean zzf;
    private volatile boolean zzg;
    private boolean zzh;

    @VisibleForTesting
    public GoogleAnalytics(zzbv zzbvVar) {
        super(zzbvVar);
        this.zzd = new HashSet();
    }

    @RecentlyNonNull
    @RequiresPermission(allOf = {"android.permission.INTERNET", "android.permission.ACCESS_NETWORK_STATE"})
    public static GoogleAnalytics getInstance(@RecentlyNonNull Context context) {
        return zzbv.zzg(context).zzc();
    }

    public static void zzf() {
        synchronized (GoogleAnalytics.class) {
            try {
                List<Runnable> list = zzb;
                if (list != null) {
                    Iterator<Runnable> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().run();
                    }
                    zzb = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void dispatchLocalHits() {
        zzb().zzf().zzc();
    }

    @TargetApi(14)
    public void enableAutoActivityReports(@RecentlyNonNull Application application) {
        if (this.zze) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new zze(this));
        this.zze = true;
    }

    public boolean getAppOptOut() {
        return this.zzg;
    }

    @RecentlyNonNull
    @Deprecated
    public Logger getLogger() {
        return zzfa.zza();
    }

    public boolean isDryRunEnabled() {
        return this.zzf;
    }

    @RecentlyNonNull
    public Tracker newTracker(int i10) {
        Tracker tracker;
        zzfr zzfrVarZza;
        synchronized (this) {
            try {
                tracker = new Tracker(zzb(), null, null);
                if (i10 > 0 && (zzfrVarZza = new zzfq(zzb()).zza(i10)) != null) {
                    tracker.zzm(zzfrVarZza);
                }
                tracker.zzX();
            } catch (Throwable th) {
                throw th;
            }
        }
        return tracker;
    }

    public void reportActivityStart(@RecentlyNonNull Activity activity) {
        if (this.zze) {
            return;
        }
        zzh(activity);
    }

    public void reportActivityStop(@RecentlyNonNull Activity activity) {
        if (this.zze) {
            return;
        }
        zzi(activity);
    }

    public void setAppOptOut(boolean z10) {
        this.zzg = z10;
        if (this.zzg) {
            zzb().zzf().zzg();
        }
    }

    public void setDryRun(boolean z10) {
        this.zzf = z10;
    }

    public void setLocalDispatchPeriod(int i10) {
        zzb().zzf().zzl(i10);
    }

    @Deprecated
    public void setLogger(@RecentlyNonNull Logger logger) {
        zzfa.zzc(logger);
        if (this.zzh) {
            return;
        }
        zzet<String> zzetVar = zzeu.zzc;
        String strZzb = zzetVar.zzb();
        String strZzb2 = zzetVar.zzb();
        StringBuilder sb2 = new StringBuilder(strZzb2.length() + 112);
        sb2.append("GoogleAnalytics.setLogger() is deprecated. To enable debug logging, please run:\nadb shell setprop log.tag.");
        sb2.append(strZzb2);
        sb2.append(" DEBUG");
        Log.i(strZzb, sb2.toString());
        this.zzh = true;
    }

    public final void zzg() {
        zzft zzftVarZzq = zzb().zzq();
        zzftVarZzq.zzf();
        if (zzftVarZzq.zze()) {
            setDryRun(zzftVarZzq.zzc());
        }
        zzftVarZzq.zzf();
        this.zzc = true;
    }

    @VisibleForTesting
    final void zzh(Activity activity) {
        Iterator<zzv> it = this.zzd.iterator();
        while (it.hasNext()) {
            it.next().zza(activity);
        }
    }

    @VisibleForTesting
    final void zzi(Activity activity) {
        Iterator<zzv> it = this.zzd.iterator();
        while (it.hasNext()) {
            it.next().zzb(activity);
        }
    }

    public final boolean zzj() {
        return this.zzc;
    }

    final void zzk(zzv zzvVar) {
        this.zzd.add(zzvVar);
        Context contextZza = zzb().zza();
        if (contextZza instanceof Application) {
            enableAutoActivityReports((Application) contextZza);
        }
    }

    final void zzl(zzv zzvVar) {
        this.zzd.remove(zzvVar);
    }

    @RecentlyNonNull
    public Tracker newTracker(@RecentlyNonNull String str) {
        Tracker tracker;
        synchronized (this) {
            tracker = new Tracker(zzb(), str, null);
            tracker.zzX();
        }
        return tracker;
    }
}

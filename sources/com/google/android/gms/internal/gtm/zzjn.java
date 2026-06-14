package com.google.android.gms.internal.gtm;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: loaded from: classes6.dex */
@VisibleForTesting
public final class zzjn implements ServiceConnection {
    private final Context zza;
    private final ConnectionTracker zzb;
    private volatile boolean zzc = false;
    private volatile boolean zzd = false;
    private zzhj zze;

    @VisibleForTesting
    zzjn(Context context, ConnectionTracker connectionTracker) {
        this.zza = context;
        this.zzb = connectionTracker;
    }

    @WorkerThread
    private static final void zzf(@Nullable zzhg zzhgVar, String str) {
        try {
            zzhgVar.zze(false, str);
        } catch (RemoteException e10) {
            zzhl.zzb("Error - local callback should not throw RemoteException", e10);
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzhj zzhhVar;
        synchronized (this) {
            if (iBinder == null) {
                zzhhVar = null;
            } else {
                try {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.tagmanager.internal.ITagManagerService");
                    zzhhVar = iInterfaceQueryLocalInterface instanceof zzhj ? (zzhj) iInterfaceQueryLocalInterface : new zzhh(iBinder);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.zze = zzhhVar;
            this.zzc = true;
            this.zzd = false;
            notifyAll();
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this) {
            this.zze = null;
            this.zzc = false;
            this.zzd = false;
        }
    }

    @WorkerThread
    public final void zza() {
        if (zzd()) {
            try {
                this.zze.zze();
            } catch (RemoteException e10) {
                zzhl.zzf("Error calling service to dispatch pending events", e10);
            }
        }
    }

    @WorkerThread
    public final void zzb(String str, Bundle bundle, String str2, long j10, boolean z10) {
        if (zzd()) {
            try {
                this.zze.zzf(str, bundle, str2, j10, z10);
            } catch (RemoteException e10) {
                zzhl.zzf("Error calling service to emit event", e10);
            }
        }
    }

    @WorkerThread
    public final void zzc(String str, @Nullable String str2, @Nullable String str3, @Nullable zzhg zzhgVar) {
        if (!zzd()) {
            zzf(zzhgVar, str);
            return;
        }
        try {
            this.zze.zzh(str, str2, null, zzhgVar);
        } catch (RemoteException e10) {
            zzhl.zzf("Error calling service to load container", e10);
            zzf(zzhgVar, str);
        }
    }

    @WorkerThread
    public final boolean zzd() {
        if (this.zzc) {
            return true;
        }
        synchronized (this) {
            try {
                if (this.zzc) {
                    return true;
                }
                if (!this.zzd) {
                    Intent intent = new Intent("ignored");
                    intent.setAction(null);
                    intent.setClassName(this.zza.getPackageName(), "com.google.android.gms.tagmanager.TagManagerService");
                    if (!this.zzb.bindService(this.zza, intent, this, 1)) {
                        return false;
                    }
                    this.zzd = true;
                }
                while (this.zzd) {
                    try {
                        wait();
                        this.zzd = false;
                    } catch (InterruptedException e10) {
                        zzhl.zzf("Error connecting to TagManagerService", e10);
                        this.zzd = false;
                    }
                }
                return this.zzc;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @WorkerThread
    public final boolean zze() {
        if (!zzd()) {
            return false;
        }
        try {
            this.zze.zzi();
            return true;
        } catch (RemoteException e10) {
            zzhl.zzf("Error in resetting service", e10);
            return false;
        }
    }
}

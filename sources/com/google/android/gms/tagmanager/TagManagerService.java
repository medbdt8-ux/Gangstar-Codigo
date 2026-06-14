package com.google.android.gms.tagmanager;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Keep;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepName;

/* JADX INFO: loaded from: classes6.dex */
@KeepName
public class TagManagerService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f25673a = 0;

    @Keep
    @WorkerThread
    @KeepName
    public static void initialize(@RecentlyNonNull Context context) {
        zzbp.zze(context);
    }

    @Override // android.app.Service
    @RecentlyNonNull
    public IBinder onBind(@RecentlyNonNull Intent intent) {
        return zzbp.zza(this);
    }
}

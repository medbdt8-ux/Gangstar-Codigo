package com.google.android.gms.internal.games_v2;

import android.content.Context;
import android.os.RemoteException;
import androidx.annotation.RequiresApi;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(19)
final class zzo extends GoogleApi implements zzk {
    private static final Api.ClientKey zza;
    private static final Api.AbstractClientBuilder zzb;
    private static final Api zzc;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        zza = clientKey;
        zzm zzmVar = new zzm();
        zzb = zzmVar;
        zzc = new Api("GamesConnect.API", zzmVar, clientKey);
    }

    zzo(Context context, zzi zziVar) {
        super(context, (Api<zzi>) zzc, zziVar, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.android.gms.internal.games_v2.zzk
    public final Task zza(final zzq zzqVar, boolean z10) {
        TaskApiCall taskApiCallBuild = TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.games_v2.zzl
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final void accept(Object obj, Object obj2) throws RemoteException {
                ((zzw) ((zzp) obj).getService()).zzd(new zzn(this.zza, (TaskCompletionSource) obj2), zzqVar);
            }
        }).setMethodKey(6737).setAutoResolveMissingFeatures(z10).build();
        return z10 ? doWrite(taskApiCallBuild) : doBestEffortWrite(taskApiCallBuild);
    }
}

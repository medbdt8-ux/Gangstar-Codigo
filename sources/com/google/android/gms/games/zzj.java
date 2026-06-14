package com.google.android.gms.games;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.games.internal.zzaj;
import com.google.android.gms.games.internal.zzaq;

/* JADX INFO: loaded from: classes5.dex */
class zzj extends Api.AbstractClientBuilder {
    /* synthetic */ zzj(zzi zziVar) {
    }

    @Override // com.google.android.gms.common.api.Api.AbstractClientBuilder
    public final /* bridge */ /* synthetic */ Api.Client buildClient(Context context, Looper looper, ClientSettings clientSettings, Object obj, GoogleApiClient.ConnectionCallbacks connectionCallbacks, GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        zzn zznVarZze = (zzn) obj;
        if (zznVarZze == null) {
            zznVarZze = new zzl(null).zze();
        }
        zzaj zzajVar = new zzaj(context, looper, clientSettings, zznVarZze, connectionCallbacks, onConnectionFailedListener, zzaq.zza());
        if (zznVarZze.zzo.zzc()) {
            int i10 = com.google.android.gms.games.internal.zzg.zza;
            zzajVar.zzS(com.google.android.gms.games.internal.zzg.zzb((Application) context.getApplicationContext()));
        }
        return zzajVar;
    }

    @Override // com.google.android.gms.common.api.Api.BaseClientBuilder
    public final int getPriority() {
        return 1;
    }
}

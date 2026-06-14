package com.google.android.gms.games.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.games_v2.zzfg;

/* JADX INFO: loaded from: classes5.dex */
final class zzw extends com.google.android.gms.internal.games_v2.zzab {
    final /* synthetic */ zzaj zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzw(zzaj zzajVar) {
        super(zzajVar.getContext().getMainLooper(), 1000);
        this.zza = zzajVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.games_v2.zzab
    protected final void zza(String str, int i10) {
        try {
            if (this.zza.isConnected()) {
                ((zzao) this.zza.getService()).zzw(str, i10);
                return;
            }
            zzfg.zzc("GamesGmsClientImpl", "Unable to increment event " + str + " by " + i10 + " because the games client is no longer connected");
        } catch (RemoteException e10) {
            zzaj.zzU(e10);
        } catch (SecurityException e11) {
            int i11 = zzaj.zze;
            zzfg.zzd("GamesGmsClientImpl", "Is player signed out?", e11);
        }
    }
}

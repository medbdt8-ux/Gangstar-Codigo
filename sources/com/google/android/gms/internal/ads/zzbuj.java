package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
final class zzbuj implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbuk zza;

    zzbuj(zzbuk zzbukVar) {
        Objects.requireNonNull(zzbukVar);
        this.zza = zzbukVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.zza.zzg("User canceled the download.");
    }
}

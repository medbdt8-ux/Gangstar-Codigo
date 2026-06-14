package com.google.android.gms.internal.gtm;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: loaded from: classes6.dex */
final class zzhq implements DialogInterface.OnClickListener {
    final /* synthetic */ zzhr zza;

    zzhq(zzhr zzhrVar) {
        this.zza = zzhrVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        String packageName = this.zza.zza.getPackageName();
        Intent launchIntentForPackage = this.zza.zza.getPackageManager().getLaunchIntentForPackage(packageName);
        if (launchIntentForPackage == null) {
            String strValueOf = String.valueOf(packageName);
            zzhl.zze(strValueOf.length() != 0 ? "No launch activity found for package name: ".concat(strValueOf) : new String("No launch activity found for package name: "));
        } else {
            String strValueOf2 = String.valueOf(packageName);
            zzhl.zzc(strValueOf2.length() != 0 ? "Invoke the launch activity for package name: ".concat(strValueOf2) : new String("Invoke the launch activity for package name: "));
            this.zza.zza.startActivity(launchIntentForPackage);
        }
    }
}

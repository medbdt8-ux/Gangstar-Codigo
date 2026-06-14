package com.google.android.gms.internal.gtm;

import android.util.Log;
import com.google.android.gms.analytics.Logger;

/* JADX INFO: loaded from: classes6.dex */
final class zzcu implements Logger {
    private int zza = 2;
    private boolean zzb;

    zzcu() {
    }

    @Override // com.google.android.gms.analytics.Logger
    public final void error(Exception exc) {
    }

    @Override // com.google.android.gms.analytics.Logger
    public final int getLogLevel() {
        return this.zza;
    }

    @Override // com.google.android.gms.analytics.Logger
    public final void info(String str) {
    }

    @Override // com.google.android.gms.analytics.Logger
    public final void setLogLevel(int i10) {
        this.zza = i10;
        if (this.zzb) {
            return;
        }
        zzet<String> zzetVar = zzeu.zzc;
        String strZzb = zzetVar.zzb();
        String strZzb2 = zzetVar.zzb();
        StringBuilder sb2 = new StringBuilder(strZzb2.length() + 91);
        sb2.append("Logger is deprecated. To enable debug logging, please run:\nadb shell setprop log.tag.");
        sb2.append(strZzb2);
        sb2.append(" DEBUG");
        Log.i(strZzb, sb2.toString());
        this.zzb = true;
    }

    @Override // com.google.android.gms.analytics.Logger
    public final void verbose(String str) {
    }

    @Override // com.google.android.gms.analytics.Logger
    public final void warn(String str) {
    }

    @Override // com.google.android.gms.analytics.Logger
    public final void error(String str) {
    }
}

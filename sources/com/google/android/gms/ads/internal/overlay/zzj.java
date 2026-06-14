package com.google.android.gms.ads.internal.overlay;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.ads.zzcgy;

/* JADX INFO: loaded from: classes5.dex */
@VisibleForTesting
public final class zzj {
    public final int zza;
    public final ViewGroup.LayoutParams zzb;
    public final ViewGroup zzc;
    public final Context zzd;

    public zzj(zzcgy zzcgyVar) throws zzh {
        this.zzb = zzcgyVar.getLayoutParams();
        ViewParent parent = zzcgyVar.getParent();
        this.zzd = zzcgyVar.zzK();
        if (!(parent instanceof ViewGroup)) {
            throw new zzh("Could not get the parent of the WebView for an overlay.");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        this.zzc = viewGroup;
        this.zza = viewGroup.indexOfChild(zzcgyVar.zzE());
        viewGroup.removeView(zzcgyVar.zzE());
        zzcgyVar.zzag(true);
    }
}

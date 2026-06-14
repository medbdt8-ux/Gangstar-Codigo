package com.google.android.gms.internal.ads;

import androidx.media3.exoplayer.trackselection.AdaptiveTrackSelection;
import androidx.work.WorkRequest;
import com.ironsource.U2;

/* JADX INFO: loaded from: classes6.dex */
public final class zzxb {
    private final zzdc zza = zzdc.zza;

    protected final zzxc zza(zzbg zzbgVar, int[] iArr, int i10, zzza zzzaVar, zzgpe zzgpeVar) {
        return new zzxc(zzbgVar, iArr, 0, zzzaVar, WorkRequest.MIN_BACKOFF_MILLIS, U2.f35850h, U2.f35850h, AdaptiveTrackSelection.DEFAULT_MAX_WIDTH_TO_DISCARD, AdaptiveTrackSelection.DEFAULT_MAX_HEIGHT_TO_DISCARD, 0.7f, 0.75f, zzgpeVar, this.zza);
    }
}

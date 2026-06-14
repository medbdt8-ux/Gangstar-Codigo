package com.google.android.gms.internal.ads;

import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class zzaae extends zzsx {
    public zzaae(Throwable th, @Nullable zzsy zzsyVar, @Nullable Surface surface) {
        super(th, zzsyVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
    }
}

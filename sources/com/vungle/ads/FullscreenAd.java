package com.vungle.ads;

import android.content.Context;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface FullscreenAd extends Ad {

    public static final class DefaultImpls {
        public static /* synthetic */ void play$default(FullscreenAd fullscreenAd, Context context, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: play");
            }
            if ((i10 & 1) != 0) {
                context = null;
            }
            fullscreenAd.play(context);
        }
    }

    @Override // com.vungle.ads.Ad
    @Nullable
    /* synthetic */ Boolean canPlayAd();

    @Override // com.vungle.ads.Ad
    /* synthetic */ void load(@Nullable String str);

    void play(@Nullable Context context);
}

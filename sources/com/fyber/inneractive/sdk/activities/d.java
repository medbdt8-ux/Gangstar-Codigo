package com.fyber.inneractive.sdk.activities;

import android.view.View;
import androidx.media3.common.C;
import com.fyber.inneractive.sdk.util.r;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements View.OnSystemUiVisibilityChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InneractiveFullscreenAdActivity f15078a;

    public d(InneractiveFullscreenAdActivity inneractiveFullscreenAdActivity) {
        this.f15078a = inneractiveFullscreenAdActivity;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i10) {
        if ((i10 & 2) == 0) {
            r.f18828b.postDelayed(this.f15078a.mHideNavigationBarTask, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
    }
}

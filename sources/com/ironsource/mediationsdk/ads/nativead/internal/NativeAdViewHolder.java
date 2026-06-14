package com.ironsource.mediationsdk.ads.nativead.internal;

import android.view.View;
import com.ironsource.mediationsdk.ads.nativead.LevelPlayMediaView;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class NativeAdViewHolder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private View f37819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private View f37820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private View f37821c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private View f37822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private LevelPlayMediaView f37823e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private View f37824f;

    @Nullable
    public final View getAdvertiserView() {
        return this.f37820b;
    }

    @Nullable
    public final View getBodyView() {
        return this.f37822d;
    }

    @Nullable
    public final View getCallToActionView() {
        return this.f37824f;
    }

    @Nullable
    public final View getIconView() {
        return this.f37821c;
    }

    @Nullable
    public final LevelPlayMediaView getMediaView() {
        return this.f37823e;
    }

    @Nullable
    public final View getTitleView() {
        return this.f37819a;
    }

    public final void setAdvertiserView(@Nullable View view) {
        this.f37820b = view;
    }

    public final void setBodyView(@Nullable View view) {
        this.f37822d = view;
    }

    public final void setCallToActionView(@Nullable View view) {
        this.f37824f = view;
    }

    public final void setIconView(@Nullable View view) {
        this.f37821c = view;
    }

    public final void setMediaView(@Nullable LevelPlayMediaView levelPlayMediaView) {
        this.f37823e = levelPlayMediaView;
    }

    public final void setTitleView(@Nullable View view) {
        this.f37819a = view;
    }
}

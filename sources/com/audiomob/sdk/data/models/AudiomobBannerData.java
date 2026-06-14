package com.audiomob.sdk.data.models;

import android.graphics.Bitmap;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AudiomobBannerData {

    @Nullable
    private Boolean backupBanner;

    @Nullable
    private String clickThroughUrl;

    @Nullable
    private Bitmap image;

    public AudiomobBannerData() {
        this(null, null, null, 7, null);
    }

    @Nullable
    public final Boolean getBackupBanner() {
        return this.backupBanner;
    }

    @Nullable
    public final String getClickThroughUrl() {
        return this.clickThroughUrl;
    }

    @Nullable
    public final Bitmap getImage() {
        return this.image;
    }

    public final void setBackupBanner(@Nullable Boolean bool) {
        this.backupBanner = bool;
    }

    public final void setClickThroughUrl(@Nullable String str) {
        this.clickThroughUrl = str;
    }

    public final void setImage(@Nullable Bitmap bitmap) {
        this.image = bitmap;
    }

    public AudiomobBannerData(@Nullable Boolean bool, @Nullable Bitmap bitmap, @Nullable String str) {
        this.backupBanner = bool;
        this.image = bitmap;
        this.clickThroughUrl = str;
    }

    public /* synthetic */ AudiomobBannerData(Boolean bool, Bitmap bitmap, String str, int i10, l lVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bitmap, (i10 & 4) != 0 ? null : str);
    }
}

package com.ironsource.mediationsdk.ads.nativead.interfaces;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public interface NativeAdDataInterface {

    public static class Image {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final Drawable f37817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final Uri f37818b;

        public Image(@Nullable Drawable drawable, @Nullable Uri uri) {
            this.f37817a = drawable;
            this.f37818b = uri;
        }

        @Nullable
        public final Drawable getDrawable() {
            return this.f37817a;
        }

        @Nullable
        public final Uri getUri() {
            return this.f37818b;
        }
    }

    @Nullable
    String getAdvertiser();

    @Nullable
    String getBody();

    @Nullable
    String getCallToAction();

    @Nullable
    Image getIcon();

    @Nullable
    String getTitle();
}

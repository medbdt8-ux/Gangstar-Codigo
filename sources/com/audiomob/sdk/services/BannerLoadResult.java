package com.audiomob.sdk.services;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BannerLoadResult {

    public static final class Failed extends BannerLoadResult {

        @NotNull
        private final String error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failed(@NotNull String error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Failed copy$default(Failed failed, String str, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = failed.error;
            }
            return failed.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.error;
        }

        @NotNull
        public final Failed copy(@NotNull String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Failed(error);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Failed) && Intrinsics.areEqual(this.error, ((Failed) obj).error);
        }

        @NotNull
        public final String getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "Failed(error=" + this.error + ')';
        }
    }

    public static final class Fallback extends BannerLoadResult {

        @Nullable
        private final Bitmap fallbackBitmap;

        public Fallback(@Nullable Bitmap bitmap) {
            super(null);
            this.fallbackBitmap = bitmap;
        }

        public static /* synthetic */ Fallback copy$default(Fallback fallback, Bitmap bitmap, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bitmap = fallback.fallbackBitmap;
            }
            return fallback.copy(bitmap);
        }

        @Nullable
        public final Bitmap component1() {
            return this.fallbackBitmap;
        }

        @NotNull
        public final Fallback copy(@Nullable Bitmap bitmap) {
            return new Fallback(bitmap);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Fallback) && Intrinsics.areEqual(this.fallbackBitmap, ((Fallback) obj).fallbackBitmap);
        }

        @Nullable
        public final Bitmap getFallbackBitmap() {
            return this.fallbackBitmap;
        }

        public int hashCode() {
            Bitmap bitmap = this.fallbackBitmap;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.hashCode();
        }

        @NotNull
        public String toString() {
            return "Fallback(fallbackBitmap=" + this.fallbackBitmap + ')';
        }
    }

    public static final class Success extends BannerLoadResult {

        @Nullable
        private final Bitmap bitmap;

        public Success(@Nullable Bitmap bitmap) {
            super(null);
            this.bitmap = bitmap;
        }

        public static /* synthetic */ Success copy$default(Success success, Bitmap bitmap, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                bitmap = success.bitmap;
            }
            return success.copy(bitmap);
        }

        @Nullable
        public final Bitmap component1() {
            return this.bitmap;
        }

        @NotNull
        public final Success copy(@Nullable Bitmap bitmap) {
            return new Success(bitmap);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Success) && Intrinsics.areEqual(this.bitmap, ((Success) obj).bitmap);
        }

        @Nullable
        public final Bitmap getBitmap() {
            return this.bitmap;
        }

        public int hashCode() {
            Bitmap bitmap = this.bitmap;
            if (bitmap == null) {
                return 0;
            }
            return bitmap.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(bitmap=" + this.bitmap + ')';
        }
    }

    public /* synthetic */ BannerLoadResult(l lVar) {
        this();
    }

    private BannerLoadResult() {
    }
}

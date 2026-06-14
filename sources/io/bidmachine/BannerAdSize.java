package io.bidmachine;

import android.util.Size;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.gameloft.adsmanager.JavaUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class BannerAdSize {
    private final int height;
    private final boolean isAdaptive;
    private final int width;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final BannerAdSize Banner = new BannerAdSize(320, 50, false, 4, null);

    @NotNull
    public static final BannerAdSize Leaderboard = new BannerAdSize(JavaUtils.Constants.TABLET_WIDTH_DP, 90, false, 4, null);

    @NotNull
    public static final BannerAdSize MediumRectangle = new BannerAdSize(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, false, 4, null);

    @NotNull
    public static final BannerAdSize Undefined = new BannerAdSize(-1, -1, false, 4, null);

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final BannerAdSize adaptive(int i10, int i11) {
            return new BannerAdSize(i10, i11, true, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ BannerAdSize(int i10, int i11, boolean z10, kotlin.jvm.internal.l lVar) {
        this(i10, i11, z10);
    }

    @NotNull
    public static final BannerAdSize adaptive(int i10, int i11) {
        return Companion.adaptive(i10, i11);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(BannerAdSize.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.bidmachine.BannerAdSize");
        BannerAdSize bannerAdSize = (BannerAdSize) obj;
        return this.width == bannerAdSize.width && this.height == bannerAdSize.height && this.isAdaptive == bannerAdSize.isAdaptive;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((this.width * 31) + this.height) * 31) + Boolean.hashCode(this.isAdaptive);
    }

    public final boolean isAdaptive() {
        return this.isAdaptive;
    }

    public final boolean isSuitable(@NotNull BannerAdSize other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return isSuitable(other.width, other.height);
    }

    @NotNull
    public final Size toSize() {
        return new Size(this.width, this.height);
    }

    @NotNull
    public String toString() {
        return "BannerAdSize(width=" + this.width + ", height=" + this.height + ", isAdaptive=" + this.isAdaptive + ')';
    }

    private BannerAdSize(int i10, int i11, boolean z10) {
        this.width = i10;
        this.height = i11;
        this.isAdaptive = z10;
    }

    public final boolean isSuitable(int i10, int i11) {
        if (this.isAdaptive) {
            if (this.width < i10) {
                return false;
            }
            int i12 = this.height;
            if (i12 != 0 && i12 < i11) {
                return false;
            }
        } else if (this.width != i10 || this.height != i11) {
            return false;
        }
        return true;
    }

    /* synthetic */ BannerAdSize(int i10, int i11, boolean z10, int i12, kotlin.jvm.internal.l lVar) {
        this(i10, i11, (i12 & 4) != 0 ? false : z10);
    }
}

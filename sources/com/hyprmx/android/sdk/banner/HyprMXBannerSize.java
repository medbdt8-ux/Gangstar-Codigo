package com.hyprmx.android.sdk.banner;

import androidx.annotation.Keep;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.gameloft.adsmanager.JavaUtils;
import java.util.Map;
import kotlin.TuplesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Keep
public abstract class HyprMXBannerSize {
    private final int height;
    private final int width;

    @Keep
    public static final class HyprMXAdSizeBanner extends HyprMXBannerSize {

        @NotNull
        public static final HyprMXAdSizeBanner INSTANCE = new HyprMXAdSizeBanner();

        private HyprMXAdSizeBanner() {
            super(320, 50, null);
        }
    }

    @Keep
    public static final class HyprMXAdSizeCustom extends HyprMXBannerSize {
        public HyprMXAdSizeCustom(int i10, int i11) {
            super(i10, i11, null);
        }
    }

    @Keep
    public static final class HyprMXAdSizeLeaderboard extends HyprMXBannerSize {

        @NotNull
        public static final HyprMXAdSizeLeaderboard INSTANCE = new HyprMXAdSizeLeaderboard();

        private HyprMXAdSizeLeaderboard() {
            super(JavaUtils.Constants.TABLET_WIDTH_DP, 90, null);
        }
    }

    @Keep
    public static final class HyprMXAdSizeMediumRectangle extends HyprMXBannerSize {

        @NotNull
        public static final HyprMXAdSizeMediumRectangle INSTANCE = new HyprMXAdSizeMediumRectangle();

        private HyprMXAdSizeMediumRectangle() {
            super(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, null);
        }
    }

    @Keep
    public static final class HyprMXAdSizeShort extends HyprMXBannerSize {

        @NotNull
        public static final HyprMXAdSizeShort INSTANCE = new HyprMXAdSizeShort();

        private HyprMXAdSizeShort() {
            super(300, 50, null);
        }
    }

    @Keep
    public static final class HyprMXAdSizeSkyScraper extends HyprMXBannerSize {

        @NotNull
        public static final HyprMXAdSizeSkyScraper INSTANCE = new HyprMXAdSizeSkyScraper();

        private HyprMXAdSizeSkyScraper() {
            super(160, 600, null);
        }
    }

    private HyprMXBannerSize(int i10, int i11) {
        this.width = i10;
        this.height = i11;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    @NotNull
    public final Map<String, Number> toMap$HyprMX_Mobile_Android_SDK_release() {
        return kotlin.collections.o0.mapOf(TuplesKt.to("width", Integer.valueOf(this.width)), TuplesKt.to("height", Integer.valueOf(this.height)));
    }

    @NotNull
    public String toString() {
        return getClass().getSimpleName() + " (width = " + this.width + ", height = " + this.height + ')';
    }

    public /* synthetic */ HyprMXBannerSize(int i10, int i11, kotlin.jvm.internal.l lVar) {
        this(i10, i11);
    }
}

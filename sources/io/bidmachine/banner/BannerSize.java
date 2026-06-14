package io.bidmachine.banner;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.gameloft.adsmanager.JavaUtils;
import io.bidmachine.BannerAdSize;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated(since = "3.5.0")
public enum BannerSize {
    Size_320x50(320, 50),
    Size_300x250(300, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION),
    Size_728x90(JavaUtils.Constants.TABLET_WIDTH_DP, 90);

    public final int height;
    public final int width;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f56392a;

        static {
            int[] iArr = new int[BannerSize.values().length];
            f56392a = iArr;
            try {
                iArr[BannerSize.Size_300x250.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56392a[BannerSize.Size_728x90.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    BannerSize(int i10, int i11) {
        this.width = i10;
        this.height = i11;
    }

    @NonNull
    public static BannerSize fromBannerAdSize(@NonNull BannerAdSize bannerAdSize) {
        return bannerAdSize.equals(BannerAdSize.Leaderboard) ? Size_728x90 : bannerAdSize.equals(BannerAdSize.MediumRectangle) ? Size_300x250 : Size_320x50;
    }

    @NonNull
    public static BannerAdSize toBannerAdSize(@NonNull BannerSize bannerSize) {
        int i10 = a.f56392a[bannerSize.ordinal()];
        return i10 != 1 ? i10 != 2 ? BannerAdSize.Banner : BannerAdSize.Leaderboard : BannerAdSize.MediumRectangle;
    }
}

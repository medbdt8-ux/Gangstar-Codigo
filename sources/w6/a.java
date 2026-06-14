package w6;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import io.bidmachine.AdsFormat;
import io.bidmachine.ads.networks.gam_dynamic.InternalAd;
import io.bidmachine.ads.networks.gam_dynamic.d0;
import io.bidmachine.ads.networks.gam_dynamic.r0;
import io.bidmachine.ads.networks.gam_dynamic.t0;
import io.bidmachine.protobuf.Waterfall;
import io.bidmachine.utils.version.Version;

/* JADX INFO: loaded from: classes9.dex */
public class a extends v6.a {

    /* JADX INFO: renamed from: w6.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C1125a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f83054a;

        static {
            int[] iArr = new int[AdsFormat.values().length];
            f83054a = iArr;
            try {
                iArr[AdsFormat.Banner.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f83054a[AdsFormat.Banner_320x50.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f83054a[AdsFormat.Banner_728x90.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f83054a[AdsFormat.Banner_300x250.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f83054a[AdsFormat.Interstitial.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f83054a[AdsFormat.InterstitialStatic.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f83054a[AdsFormat.InterstitialVideo.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f83054a[AdsFormat.Rewarded.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f83054a[AdsFormat.RewardedStatic.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f83054a[AdsFormat.RewardedVideo.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public a() {
        super(19, new Version(21, 0, 0));
    }

    private boolean a() {
        try {
            int i10 = AdManagerAdView.f25663a;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean b(Context context) {
        try {
            if (context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData == null) {
                return false;
            }
            return !TextUtils.isEmpty(r4.getString("com.google.android.gms.ads.APPLICATION_ID"));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // v6.a, v6.b
    @Nullable
    public InternalAd createAd(@NonNull r0 r0Var, @NonNull t0 t0Var, @NonNull AdsFormat adsFormat, @NonNull Waterfall.Configuration.AdUnit adUnit, @NonNull d0 d0Var) {
        switch (C1125a.f83054a[adsFormat.ordinal()]) {
            case 1:
            case 2:
                return new b(r0Var, t0Var, adsFormat, adUnit, d0Var, AdSize.BANNER);
            case 3:
                return new b(r0Var, t0Var, adsFormat, adUnit, d0Var, AdSize.LEADERBOARD);
            case 4:
                return new b(r0Var, t0Var, adsFormat, adUnit, d0Var, AdSize.MEDIUM_RECTANGLE);
            case 5:
            case 6:
            case 7:
                return new g(r0Var, t0Var, adsFormat, adUnit, d0Var);
            case 8:
            case 9:
            case 10:
                return new k(r0Var, t0Var, adsFormat, adUnit, d0Var);
            default:
                return null;
        }
    }

    @Override // v6.a, v6.b
    @Nullable
    public Version getVersion() {
        VersionInfo version = MobileAds.getVersion();
        return new Version(version.getMajorVersion(), version.getMinorVersion(), version.getMicroVersion());
    }

    @Override // v6.a, v6.b
    @SuppressLint({"MissingPermission"})
    public void initialize(@NonNull Context context) {
        MobileAds.initialize(context);
    }

    @Override // v6.a, v6.b
    public boolean isGAMPresent(@NonNull Context context) {
        return b(context) && a();
    }
}

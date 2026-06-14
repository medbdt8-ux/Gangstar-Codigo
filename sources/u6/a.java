package u6;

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
import io.bidmachine.ads.networks.gam.InternalGAMAd;
import io.bidmachine.ads.networks.gam.j;
import io.bidmachine.ads.networks.gam.s;
import io.bidmachine.utils.version.Version;

/* JADX INFO: loaded from: classes9.dex */
public class a extends r6.a {

    /* JADX INFO: renamed from: u6.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C1121a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82735a;

        static {
            int[] iArr = new int[AdsFormat.values().length];
            f82735a = iArr;
            try {
                iArr[AdsFormat.Banner.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82735a[AdsFormat.Banner_320x50.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f82735a[AdsFormat.Banner_728x90.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f82735a[AdsFormat.Banner_300x250.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f82735a[AdsFormat.Interstitial.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f82735a[AdsFormat.InterstitialStatic.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f82735a[AdsFormat.InterstitialVideo.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f82735a[AdsFormat.Rewarded.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f82735a[AdsFormat.RewardedStatic.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f82735a[AdsFormat.RewardedVideo.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public a() {
        super(21, new Version(23, 0, 0));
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

    @Override // r6.a, r6.b
    @Nullable
    public InternalGAMAd createAd(@NonNull j jVar, @NonNull AdsFormat adsFormat, @NonNull s sVar) {
        switch (C1121a.f82735a[adsFormat.ordinal()]) {
            case 1:
            case 2:
                return new d(jVar, adsFormat, sVar, AdSize.BANNER);
            case 3:
                return new d(jVar, adsFormat, sVar, AdSize.LEADERBOARD);
            case 4:
                return new d(jVar, adsFormat, sVar, AdSize.MEDIUM_RECTANGLE);
            case 5:
            case 6:
            case 7:
                return new e(jVar, adsFormat, sVar);
            case 8:
            case 9:
            case 10:
                return new f(jVar, adsFormat, sVar);
            default:
                return null;
        }
    }

    @Override // r6.a, r6.b
    @Nullable
    public Version getVersion() {
        VersionInfo version = MobileAds.getVersion();
        return new Version(version.getMajorVersion(), version.getMinorVersion(), version.getMicroVersion());
    }

    @Override // r6.a, r6.b
    @SuppressLint({"MissingPermission"})
    public void initialize(@NonNull Context context) {
        MobileAds.initialize(context);
    }

    @Override // r6.a, r6.b
    public boolean isGAMPresent(@NonNull Context context) {
        return b(context) && a();
    }
}

package com.gameloft.odeeolib;

import android.util.Log;
import androidx.appcompat.app.AppCompatActivity;
import io.odeeo.sdk.AdPosition;
import io.odeeo.sdk.AdUnit;
import io.odeeo.sdk.OdeeoAdManager;
import io.odeeo.sdk.OdeeoSDK;
import io.odeeo.sdk.common.LogLevel;
import io.odeeo.sdk.common.SdkInitializationListener;
import io.odeeo.sdk.consent.ConsentType;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class OdeeoLib {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f20438c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f20439d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static OdeeoLib f20440e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ArrayList f20441a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList f20442b = new ArrayList();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f20443a;

        /* JADX INFO: renamed from: com.gameloft.odeeolib.OdeeoLib$a$a, reason: collision with other inner class name */
        class C0290a implements SdkInitializationListener {
            C0290a() {
            }

            @Override // io.odeeo.sdk.common.SdkInitializationListener
            public void onInitializationFailed(int i10, String str) {
                Log.e("OdeeoLib", String.format("onInitializationFailed errorCode %d, errorMessage %s", Integer.valueOf(i10), str));
                boolean unused = OdeeoLib.f20438c = true;
                try {
                    OdeeoLibEventListener.NativeOnInitializationFailed();
                } catch (Exception | UnsatisfiedLinkError unused2) {
                }
            }

            @Override // io.odeeo.sdk.common.SdkInitializationListener
            public void onInitializationSucceed() {
                Log.i("OdeeoLib", "onInitializationFinished");
                boolean unused = OdeeoLib.f20438c = true;
                try {
                    OdeeoLibEventListener.NativeOnInitializationSuccess();
                } catch (Exception | UnsatisfiedLinkError unused2) {
                }
            }
        }

        a(String str) {
            this.f20443a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                OdeeoLib.GetInstance();
                if (OdeeoLib.f20438c) {
                    return;
                }
                OdeeoSDK.addOnInitializationListener(new C0290a());
                OdeeoSDK.initialize(Utils.GetActivity(), this.f20443a);
            } catch (Exception unused) {
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (OdeeoLib.f20438c && !OdeeoLib.f20439d) {
                    boolean unused = OdeeoLib.f20439d = true;
                }
            } catch (Exception unused2) {
            }
        }
    }

    public static void CloseBannerAdUnit() {
        if (!f20438c || GetInstance().f20442b.isEmpty()) {
            return;
        }
        for (String str : GetInstance().f20442b) {
            if (OdeeoAdManager.isPlacementExist(str)) {
                Log.i("OdeeoLib", String.format("CloseBannerAdUnits adUnit %s, isInitialized %s", str, Boolean.valueOf(OdeeoSDK.isInitialized())));
                OdeeoAdManager.removeAd(str);
            }
        }
    }

    public static void CloseIconAdUnit() {
        if (!f20438c || GetInstance().f20441a.isEmpty()) {
            return;
        }
        for (String str : GetInstance().f20441a) {
            if (OdeeoAdManager.isPlacementExist(str)) {
                Log.i("OdeeoLib", String.format("CloseIconAdUnits adUnit %s, isInitialized %s", str, Boolean.valueOf(OdeeoSDK.isInitialized())));
                OdeeoAdManager.removeAd(str);
            }
        }
    }

    public static void CreateBannerAdUnit(String str) {
        if (f20438c) {
            try {
                if (OdeeoAdManager.isPlacementExist(str)) {
                    return;
                }
                OdeeoAdManager.createAudioBannerAd(Utils.GetActivity(), str);
                OdeeoAdManager.setAudioListener(str, OdeeoLibEventListener.createAdListener());
                OdeeoAdManager.setRewardedPopupType(str, AdUnit.PopUpType.IconPopUp);
                if (GetInstance().f20442b.isEmpty() || !GetInstance().f20442b.contains(str)) {
                    GetInstance().f20442b.add(str);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void CreateIconAdUnit(String str) {
        if (f20438c) {
            try {
                if (OdeeoAdManager.isPlacementExist(str)) {
                    return;
                }
                OdeeoAdManager.createAudioIconAd(Utils.GetActivity(), str);
                OdeeoAdManager.setAudioListener(str, OdeeoLibEventListener.createAdListener());
                OdeeoAdManager.setRewardedPopupType(str, AdUnit.PopUpType.IconPopUp);
                if (GetInstance().f20441a.isEmpty() || !GetInstance().f20441a.contains(str)) {
                    GetInstance().f20441a.add(str);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static OdeeoLib GetInstance() {
        if (f20440e == null) {
            f20440e = new OdeeoLib();
        }
        return f20440e;
    }

    public static boolean HasAdvertisingIdClient() {
        return Utils.ClassExists("com.google.android.gms.ads.identifier.AdvertisingIdClient");
    }

    public static void Initialize(String str) {
        Utils.RunOnMainThreadAsync(new a(str));
    }

    public static boolean IsInitialized() {
        try {
            return OdeeoSDK.isInitialized();
        } catch (Exception unused) {
            return false;
        }
    }

    public static void PauseAd() {
        Log.i("OdeeoLib", String.format("PauseAd isInitialized = %s", Boolean.valueOf(OdeeoSDK.isInitialized())));
        try {
            OdeeoSDK.onPause();
        } catch (Exception unused) {
        }
    }

    public static void ResetBannerAdUnit(String str) {
        if (!f20438c || GetInstance().f20442b.isEmpty()) {
            return;
        }
        try {
            for (String str2 : GetInstance().f20442b) {
                if (OdeeoAdManager.isPlacementExist(str2)) {
                    Log.i("OdeeoLib", String.format("ResetBannerAdUnit %s, isInitialized %s", str2, Boolean.valueOf(OdeeoSDK.isInitialized())));
                    OdeeoAdManager.removeAd(str2);
                }
            }
            Iterator it = GetInstance().f20442b.iterator();
            while (it.hasNext()) {
                CreateBannerAdUnit((String) it.next());
            }
        } catch (Exception unused) {
        }
    }

    public static void ResetIconAdUnit(String str) {
        if (!f20438c || GetInstance().f20441a.isEmpty()) {
            return;
        }
        try {
            for (String str2 : GetInstance().f20441a) {
                if (OdeeoAdManager.isPlacementExist(str2)) {
                    Log.i("OdeeoLib", String.format("Reset odeeo iconAdUnit %s, isInitialized %s", str2, Boolean.valueOf(OdeeoSDK.isInitialized())));
                    OdeeoAdManager.removeAd(str2);
                }
            }
            Iterator it = GetInstance().f20441a.iterator();
            while (it.hasNext()) {
                CreateIconAdUnit((String) it.next());
            }
        } catch (Exception unused) {
        }
    }

    public static void ResumeAd() {
        Log.i("OdeeoLib", String.format("ResumeAd isInitialized = %s", Boolean.valueOf(OdeeoSDK.isInitialized())));
        try {
            OdeeoSDK.onResume();
        } catch (Exception unused) {
        }
    }

    public static boolean SetActivity(Object obj) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) obj;
        Utils.SetActivity(appCompatActivity);
        return appCompatActivity != null;
    }

    public static void SetBannerAdUnitPossition(int i10) {
        if (!f20438c || GetInstance().f20442b.isEmpty()) {
            return;
        }
        for (String str : GetInstance().f20442b) {
            if (i10 == 0) {
                AdPosition.BannerPosition bannerPosition = AdPosition.BannerPosition.TopCenter;
                OdeeoAdManager.setBannerPosition(str, bannerPosition);
                OdeeoAdManager.setRewardedPopupBannerPosition(str, bannerPosition);
            } else if (i10 == 1) {
                AdPosition.BannerPosition bannerPosition2 = AdPosition.BannerPosition.BottomCenter;
                OdeeoAdManager.setBannerPosition(str, bannerPosition2);
                OdeeoAdManager.setRewardedPopupBannerPosition(str, bannerPosition2);
            }
        }
    }

    public static void SetConsentType(int i10) {
        try {
            if (i10 == 0) {
                OdeeoSDK.forceRegulationType(ConsentType.Gdpr);
            } else if (i10 != 1) {
            } else {
                OdeeoSDK.forceRegulationType(ConsentType.Ccpa);
            }
        } catch (Exception unused) {
        }
    }

    public static void SetGdprConsent(boolean z10, String str) {
        try {
            OdeeoSDK.setDoNotSell(z10, str);
        } catch (Exception unused) {
        }
    }

    public static void SetIconAdUnitPossition(int i10, int i11, int i12) {
        if (!f20438c || GetInstance().f20441a.isEmpty()) {
            return;
        }
        for (String str : GetInstance().f20441a) {
            switch (i10) {
                case 0:
                    AdPosition.IconPosition iconPosition = AdPosition.IconPosition.TopLeft;
                    OdeeoAdManager.setIconPosition(str, iconPosition, i11, i12);
                    OdeeoAdManager.setRewardedPopupIconPosition(str, iconPosition, i11, i12);
                    break;
                case 1:
                    AdPosition.IconPosition iconPosition2 = AdPosition.IconPosition.TopCenter;
                    OdeeoAdManager.setIconPosition(str, iconPosition2, i11, i12);
                    OdeeoAdManager.setRewardedPopupIconPosition(str, iconPosition2, i11, i12);
                    break;
                case 2:
                    AdPosition.IconPosition iconPosition3 = AdPosition.IconPosition.TopRight;
                    OdeeoAdManager.setIconPosition(str, iconPosition3, i11, i12);
                    OdeeoAdManager.setRewardedPopupIconPosition(str, iconPosition3, i11, i12);
                    break;
                case 3:
                    AdPosition.IconPosition iconPosition4 = AdPosition.IconPosition.CenterLeft;
                    OdeeoAdManager.setIconPosition(str, iconPosition4, i11, i12);
                    OdeeoAdManager.setRewardedPopupIconPosition(str, iconPosition4, i11, i12);
                    break;
                case 4:
                    AdPosition.IconPosition iconPosition5 = AdPosition.IconPosition.Centered;
                    OdeeoAdManager.setIconPosition(str, iconPosition5, i11, i12);
                    OdeeoAdManager.setRewardedPopupIconPosition(str, iconPosition5, i11, i12);
                    break;
                case 5:
                    AdPosition.IconPosition iconPosition6 = AdPosition.IconPosition.CenterRight;
                    OdeeoAdManager.setIconPosition(str, iconPosition6, i11, i12);
                    OdeeoAdManager.setRewardedPopupIconPosition(str, iconPosition6, i11, i12);
                    break;
                case 6:
                    AdPosition.IconPosition iconPosition7 = AdPosition.IconPosition.BottomLeft;
                    OdeeoAdManager.setIconPosition(str, iconPosition7, i11, i12);
                    OdeeoAdManager.setRewardedPopupIconPosition(str, iconPosition7, i11, i12);
                    break;
                case 7:
                    AdPosition.IconPosition iconPosition8 = AdPosition.IconPosition.BottomCenter;
                    OdeeoAdManager.setIconPosition(str, iconPosition8, i11, i12);
                    OdeeoAdManager.setRewardedPopupIconPosition(str, iconPosition8, i11, i12);
                    break;
                case 8:
                    AdPosition.IconPosition iconPosition9 = AdPosition.IconPosition.BottomRight;
                    OdeeoAdManager.setIconPosition(str, iconPosition9, i11, i12);
                    OdeeoAdManager.setRewardedPopupIconPosition(str, iconPosition9, i11, i12);
                    break;
            }
        }
    }

    public static void SetIconAdUnitSize(int i10) {
        if (!f20438c || GetInstance().f20441a.isEmpty()) {
            return;
        }
        Iterator it = GetInstance().f20441a.iterator();
        while (it.hasNext()) {
            OdeeoAdManager.setIconSize((String) it.next(), i10);
        }
    }

    public static void SetLogLevel(int i10) {
        LogLevel logLevel = LogLevel.None;
        if (i10 == 1) {
            logLevel = LogLevel.Info;
        } else if (i10 == 2) {
            logLevel = LogLevel.Debug;
        }
        OdeeoSDK.setLogLevel(logLevel);
    }

    public static void SetupUI() {
        Utils.RunOnMainThreadAsync(new b());
    }

    public static void ShowBannerAdUnit() {
        if (!f20438c || GetInstance().f20442b.isEmpty()) {
            return;
        }
        for (String str : GetInstance().f20442b) {
            if (OdeeoAdManager.isAdAvailable(str)) {
                Log.i("OdeeoLib", String.format("ShowBannerAdUnit adUnit %s, isInitialized %s", str, Boolean.valueOf(OdeeoSDK.isInitialized())));
                OdeeoAdManager.showAd(str);
                return;
            } else {
                Log.i("OdeeoLib", String.format("LoadBannerAdUnit adUnit %s, isInitialized %s", str, Boolean.valueOf(OdeeoSDK.isInitialized())));
                OdeeoAdManager.loadAd(str);
            }
        }
    }

    public static void ShowIconAdUnit() {
        if (!f20438c || GetInstance().f20441a.isEmpty()) {
            return;
        }
        for (String str : GetInstance().f20441a) {
            if (OdeeoAdManager.isAdAvailable(str)) {
                Log.i("OdeeoLib", String.format("ShowIconAdUnit adUnit %s, isInitialized %s", str, Boolean.valueOf(OdeeoSDK.isInitialized())));
                OdeeoAdManager.showAd(str);
                return;
            } else {
                Log.i("OdeeoLib", String.format("LoadIconAdUnit adUnit %s, isInitialized %s", str, Boolean.valueOf(OdeeoSDK.isInitialized())));
                OdeeoAdManager.loadAd(str);
            }
        }
    }
}

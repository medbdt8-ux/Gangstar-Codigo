package com.gameloft.adsmanager;

import com.gameloft.adsmanager.JavaUtils;
import com.tapjoy.TJActionRequest;
import com.tapjoy.TJConnectListener;
import com.tapjoy.TJError;
import com.tapjoy.TJGetCurrencyBalanceListener;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPrivacyPolicy;
import com.tapjoy.TJStatus;
import com.tapjoy.TapjoyConnectFlag;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes5.dex */
public class Tapjoy extends BaseAdsProvider {
    final int EXPECTED_CONFIG_SIZE;
    volatile boolean offerWallLoading;
    volatile boolean offerWallObjectCreated;
    String offerWallSdkLocation;
    TapjoyOfferWall onScreenOfferWall;
    TJPlacementListener tapjoyListener;
    TJPlacement tapjoyPlacement;

    class a extends TJConnectListener {

        /* JADX INFO: renamed from: com.gameloft.adsmanager.Tapjoy$a$a, reason: collision with other inner class name */
        class C0279a implements TJPlacementListener {
            C0279a() {
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onClick(TJPlacement tJPlacement) {
                synchronized (Tapjoy.this) {
                    try {
                        TapjoyOfferWall tapjoyOfferWall = Tapjoy.this.onScreenOfferWall;
                        if (tapjoyOfferWall != null) {
                            tapjoyOfferWall.OnClick(tapjoyOfferWall.sdkLocation);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onContentDismiss(TJPlacement tJPlacement) {
                synchronized (Tapjoy.this) {
                    try {
                        TapjoyOfferWall tapjoyOfferWall = Tapjoy.this.onScreenOfferWall;
                        if (tapjoyOfferWall != null) {
                            tapjoyOfferWall.OnClose(tapjoyOfferWall.sdkLocation);
                            Tapjoy.this.OnResumeGameAudio();
                        }
                        Tapjoy.this.offerWallObjectCreated = false;
                        Tapjoy.this.onScreenOfferWall = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onContentReady(TJPlacement tJPlacement) {
                synchronized (Tapjoy.this) {
                    try {
                        Tapjoy.this.offerWallLoading = false;
                        JavaUtils.AdsManagerLogInfo("Tapjoy.java", "Offerwall loaded", "");
                        if (!Tapjoy.this.offerWallObjectCreated) {
                            Tapjoy tapjoy = Tapjoy.this;
                            TapjoyOfferWall tapjoyOfferWall = new TapjoyOfferWall(tapjoy, tapjoy.offerWallSdkLocation);
                            Tapjoy.this.offerWallObjectCreated = true;
                            Tapjoy.this.OnOfferWallAvailable(tapjoyOfferWall);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onContentShow(TJPlacement tJPlacement) {
                synchronized (Tapjoy.this) {
                    try {
                        TapjoyOfferWall tapjoyOfferWall = Tapjoy.this.onScreenOfferWall;
                        if (tapjoyOfferWall != null) {
                            tapjoyOfferWall.OnDisplay(tapjoyOfferWall.sdkLocation);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onPurchaseRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str) {
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onRequestFailure(TJPlacement tJPlacement, TJError tJError) {
                synchronized (Tapjoy.this) {
                    try {
                        int i10 = 0;
                        Tapjoy.this.offerWallLoading = false;
                        String str = "";
                        if (tJError != null) {
                            i10 = tJError.code;
                            str = tJError.message;
                        }
                        JavaUtils.AdsManagerLogError("Tapjoy.java", "Offerwall failed to load with errorCode = (" + i10 + ") and errorMessage = (" + str + ")", "");
                        Tapjoy tapjoy = Tapjoy.this;
                        tapjoy.OnOfferWallLoadError(i10, tapjoy.offerWallSdkLocation);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onRequestSuccess(TJPlacement tJPlacement) {
                JavaUtils.AdsManagerLogInfo("Tapjoy.java", "onRequestSuccess", "");
            }

            @Override // com.tapjoy.TJPlacementListener
            public void onRewardRequest(TJPlacement tJPlacement, TJActionRequest tJActionRequest, String str, int i10) {
            }
        }

        a() {
        }

        @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
        public void onConnectFailure(int i10, String str) {
            JavaUtils.AdsManagerLogError("Tapjoy.java", "Configure", "OnConfigurationFailed. Initialization failed with error code: " + i10 + " and message: " + str);
            Tapjoy.this.OnConfigurationFailed();
        }

        @Override // com.tapjoy.TJConnectListener, com.tapjoy.TJConnectInterface
        public void onConnectSuccess() {
            JavaUtils.AdsManagerLogInfo("Tapjoy.java", "Configure", "OnConfigurationSucceeded");
            Tapjoy.this.OnConfigurationSucceeded();
            Tapjoy.this.tapjoyListener = new C0279a();
            Tapjoy tapjoy = Tapjoy.this;
            tapjoy.tapjoyPlacement = com.tapjoy.Tapjoy.getPlacement(tapjoy.offerWallSdkLocation, tapjoy.tapjoyListener);
        }
    }

    class b implements TJGetCurrencyBalanceListener {
        b() {
        }

        @Override // com.tapjoy.TJGetCurrencyBalanceListener
        public void onGetCurrencyBalanceResponse(String str, int i10) {
            Tapjoy.this.OnTapjoyCurrencyBalance(str, i10);
        }

        @Override // com.tapjoy.TJGetCurrencyBalanceListener
        public void onGetCurrencyBalanceResponseFailure(String str) {
            if (str != null) {
                JavaUtils.AdsManagerLogInfo("Tapjoy.java", "onGetCurrencyBalanceResponseFailure", str);
            } else {
                JavaUtils.AdsManagerLogInfo("Tapjoy.java", "onGetCurrencyBalanceResponseFailure", "");
            }
        }
    }

    public Tapjoy(long j10) {
        super(j10);
        this.EXPECTED_CONFIG_SIZE = 3;
        this.onScreenOfferWall = null;
        this.offerWallSdkLocation = "";
        this.offerWallObjectCreated = false;
        this.offerWallLoading = false;
    }

    @Override // com.gameloft.adsmanager.BaseAdsProvider, com.gameloft.adsmanager.AdsProviderInterface
    public void CheckTapjoyCurrencyBalance() {
        com.tapjoy.Tapjoy.getCurrencyBalance(new b());
    }

    public void Configure(String str, String str2, String[] strArr, int[] iArr, String str3) {
        if (AdsManager.mainActivity == null || AdsManager.parentViewGroup == null) {
            JavaUtils.AdsManagerLogError("Tapjoy.java", "Configure", "MainActivity or ParentViewGroup is null");
            OnConfigurationFailed();
            return;
        }
        if (iArr == null || iArr.length != 3) {
            JavaUtils.AdsManagerLogError("Tapjoy.java", "Configure", "Invalid configurationInfo");
            OnConfigurationFailed();
            return;
        }
        if (str == null || str.length() == 0) {
            JavaUtils.AdsManagerLogError("Tapjoy.java", "Configure", "Invalid appID");
            OnConfigurationFailed();
            return;
        }
        boolean z10 = iArr[0] == 1;
        boolean z11 = iArr[1] == 1;
        boolean z12 = iArr[2] == 1;
        JavaUtils.PlacementState placementState = new JavaUtils.PlacementState(strArr);
        Hashtable hashtable = new Hashtable();
        this.offerWallSdkLocation = placementState.PopValidPlacement();
        if (z10) {
            try {
                hashtable.put(TapjoyConnectFlag.ENABLE_LOGGING, "true");
            } catch (Exception unused) {
                return;
            }
        }
        hashtable.put(TapjoyConnectFlag.USER_ID, str2);
        com.tapjoy.Tapjoy.setActivity(AdsManager.mainActivity);
        TJPrivacyPolicy privacyPolicy = com.tapjoy.Tapjoy.getPrivacyPolicy();
        if (z12) {
            JavaUtils.AdsManagerLogInfo("Tapjoy.java", "Configure", "User consent set= (true)");
            privacyPolicy.setUserConsent(TJStatus.TRUE);
            com.tapjoy.Tapjoy.optOutAdvertisingID(AdsManager.mainActivity, false);
        } else {
            JavaUtils.AdsManagerLogInfo("Tapjoy.java", "Configure", "User consent set= (false)");
            privacyPolicy.setUserConsent(TJStatus.FALSE);
        }
        if (!z12) {
            JavaUtils.AdsManagerLogInfo("Tapjoy.java", "Configure", "set optOutAdvertisingID");
            com.tapjoy.Tapjoy.optOutAdvertisingID(AdsManager.mainActivity, true);
        }
        if (z11) {
            JavaUtils.AdsManagerLogInfo("Tapjoy.java", "Configure", "User set as COPPA");
            privacyPolicy.setBelowConsentAge(TJStatus.TRUE);
        } else {
            JavaUtils.AdsManagerLogInfo("Tapjoy.java", "Configure", "User set as non COPPA");
            privacyPolicy.setBelowConsentAge(TJStatus.FALSE);
        }
        JavaUtils.AdsManagerLogInfo("Tapjoy.java", "Configure", "setUSPrivacy =(" + str3 + ")");
        privacyPolicy.setUSPrivacy(str3);
        com.tapjoy.Tapjoy.connect(AdsManager.mainActivity, str, hashtable, new a());
    }

    @Override // com.gameloft.adsmanager.BaseAdsProvider, com.gameloft.adsmanager.AdsProviderInterface
    public void RequestOfferWall() {
        synchronized (this) {
            try {
                if (com.tapjoy.Tapjoy.isConnected() && !this.offerWallSdkLocation.isEmpty() && !this.offerWallObjectCreated && !this.offerWallLoading) {
                    this.offerWallLoading = true;
                    this.tapjoyPlacement.requestContent();
                    JavaUtils.AdsManagerLogInfo("Tapjoy.java", "Request content", "");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void ResetOfferWall() {
        synchronized (this) {
            this.offerWallObjectCreated = false;
            this.onScreenOfferWall = null;
        }
    }
}

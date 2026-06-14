package com.gameloft.olplatform;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import java.net.URI;

/* JADX INFO: loaded from: classes5.dex */
public class OLPInstallReferrer {
    static final String REFERRER_KEY = "referrer";
    static final String REQUIRE_SEND_REFERRER = "rsend_referrer";
    static InstallReferrerClient s_referrerClient;

    class a implements InstallReferrerStateListener {
        a() {
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int i10) {
            String str = "";
            if (i10 != 0) {
                if (i10 == 1) {
                    OLPInstallReferrer.NativeUpdateInstallReferrer("");
                    return;
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    OLPInstallReferrer.NativeUpdateInstallReferrer("");
                    return;
                }
            }
            try {
                ReferrerDetails installReferrer = OLPInstallReferrer.s_referrerClient.getInstallReferrer();
                if (installReferrer == null) {
                    OLPInstallReferrer.closeConnection();
                    OLPInstallReferrer.NativeUpdateInstallReferrer("");
                    return;
                }
                String strGetReferrerFromURL = OLPInstallReferrer.GetReferrerFromURL(installReferrer.getInstallReferrer());
                if (strGetReferrerFromURL == null || strGetReferrerFromURL == "") {
                    OLPJNIUtils.SavePreferenceString(OLPInstallReferrer.REFERRER_KEY, OLPInstallReferrer.REQUIRE_SEND_REFERRER, "");
                } else {
                    OLPJNIUtils.SavePreferenceString(OLPInstallReferrer.REFERRER_KEY, OLPInstallReferrer.REQUIRE_SEND_REFERRER, strGetReferrerFromURL);
                    str = strGetReferrerFromURL;
                }
                OLPInstallReferrer.closeConnection();
                OLPInstallReferrer.NativeUpdateInstallReferrer(str);
            } catch (RemoteException unused) {
                OLPInstallReferrer.closeConnection();
                OLPInstallReferrer.NativeUpdateInstallReferrer("");
            }
        }
    }

    public static void GetInstallReferrer(boolean z10) {
        String strReadSharedPreference = OLPJNIUtils.ReadSharedPreference(REFERRER_KEY, REQUIRE_SEND_REFERRER, "");
        if (strReadSharedPreference != "" && strReadSharedPreference.contains("utm_source")) {
            NativeUpdateInstallReferrer(strReadSharedPreference);
        } else {
            if (!z10) {
                NativeUpdateInstallReferrer("");
                return;
            }
            try {
                SetReferrer();
            } catch (Exception unused) {
                NativeUpdateInstallReferrer("");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String GetReferrerFromURL(String str) {
        String str2;
        if (str == null) {
            return "";
        }
        try {
            str2 = new URI(str).getQuery().split("referrer=")[1];
        } catch (Exception unused) {
            str2 = "";
        }
        return (!str2.equals("") || (!str.contains("utm_source") && str.indexOf("utm_source") <= -1)) ? str2 : str;
    }

    public static native void NativeUpdateInstallReferrer(String str);

    private static void SetReferrer() {
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(OLPJNIUtils.GetApplicationContext()).build();
        s_referrerClient = installReferrerClientBuild;
        installReferrerClientBuild.startConnection(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeConnection() {
        try {
            s_referrerClient.endConnection();
        } catch (Exception unused) {
        }
    }
}

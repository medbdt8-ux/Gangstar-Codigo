package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.text.TextUtils;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.InstallReferrerUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.ironsource.C3411b4;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public final class XPlayer implements b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static Device f19276i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f19277j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static String f19278k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f19279l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static String f19280m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static String f19281n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static String f19282o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static boolean f19283p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static String f19284q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected static c f19285r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static long f19286s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static a[] f19287t = new a[0];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static int f19288u;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f19291c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f19295h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19289a = "https://secure.gameloft.com/tryandbuy/notifications/";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19290b = "https://201205igp.gameloft.com/redir/hdloading.php";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19292e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f19293f = "https://secure.gameloft.com/android/3g_carrier.php";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19294g = -1;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f19296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f19297b;

        public a(int i10, int i11) {
            setErrorCode(i10);
            setErrorMessageId(i11);
        }

        public int getErrorCode() {
            return this.f19296a;
        }

        public int getErrorMessageId() {
            return this.f19297b;
        }

        public void setErrorCode(int i10) {
            this.f19296a = i10;
        }

        public void setErrorMessageId(int i10) {
            this.f19297b = i10;
        }
    }

    public XPlayer(Device device) {
        f19276i = device;
        b();
        f19285r = new c();
        String str = f19284q;
        if (str == null) {
            f19284q = "";
        } else {
            f19284q = str.trim();
        }
    }

    private String a() {
        String str;
        String referrer = InstallReferrerUtils.getReferrer(SUtils.getApplicationContext());
        if (TextUtils.isEmpty(referrer)) {
            str = "";
        } else {
            str = C3411b4.j.f36698c + referrer;
        }
        return "version=2&game=" + Device.getDemoCode() + "&network_country_ISO=" + Device.getNetworkCountryIso() + "&network_operator=" + Device.getNetworkOperator() + "&network_operator_name=" + Device.getNetworkOperatorName() + "&sim_country_iso=&sim_operator=&sim_operator_name=&is_network_roaming=" + Device.getIsRoaming() + "&android_build_device=" + Device.getDevice() + "&android_build_model=" + Device.getPhoneModel() + str + "&d=" + SUtils.GetSerialKey();
    }

    private String c(String str, int i10) {
        int iIndexOf = str.indexOf(124, 1);
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            if (i12 == -1) {
                return null;
            }
            i11--;
            i12 = iIndexOf;
            iIndexOf = str.indexOf(124, iIndexOf + 1);
        }
        if (i12 == -1) {
            return null;
        }
        if (iIndexOf == -1) {
            iIndexOf = str.length();
        }
        if (i10 > 0) {
            i12++;
        }
        if (i12 == iIndexOf) {
            return "";
        }
        if (i12 > iIndexOf) {
            return null;
        }
        try {
            char[] cArr = new char[iIndexOf - i12];
            str.getChars(i12, iIndexOf, cArr, 0);
            return new String(cArr);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static void clearLastEComTxId() {
        f19278k = null;
    }

    public static com.gameloft.android.ANMP.GloftGGHM.GLUtils.a getCarrier() {
        return Device.getCarrier();
    }

    public static Device getDevice() {
        return f19276i;
    }

    public static String getLastEComTxId() {
        String str = f19278k;
        if (str == null || str.equals("")) {
            return null;
        }
        return f19278k;
    }

    public static int getLastErrorCode() {
        return f19288u;
    }

    public static String getLastErrorCodeString() {
        String str = f19277j;
        return str != null ? str : "ERROR";
    }

    public static String getLastErrorMessage() {
        return "";
    }

    public static c getWHTTP() {
        return f19285r;
    }

    public static final String hmacSha1(String str, String str2) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            byte[] bArrDoFinal = mac.doFinal(str2.getBytes());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDoFinal) {
                String hexString = Integer.toHexString(b10 & 255);
                while (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static final String md5(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                String hexString = Integer.toHexString(b10 & 255);
                while (hexString.length() < 2) {
                    hexString = "0" + hexString;
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException unused) {
            return "";
        }
    }

    public static boolean needAnonCredentials() {
        return f19283p;
    }

    public static void setDataCenter(String str) {
        f19282o = str;
    }

    public static void setLastErrorMessage(int i10) {
        f19288u = i10;
    }

    public static void setNeedAnonCredentials(boolean z10) {
        f19283p = z10;
    }

    public static void setUserCreds(String str, String str2) {
        f19279l = str;
        f19280m = "53102";
        f19281n = str2;
    }

    void b() {
        c.f19303l = b.J8;
        f19284q = null;
        String str = this.f19295h;
        if (str == null || str.length() == 0) {
            return;
        }
        this.f19295h = this.f19295h.trim();
    }

    public void cancel() {
        f19286s = 0L;
        f19285r.cancel();
    }

    public void cleanup() {
        f19286s = 0L;
        f19285r.cleanup();
    }

    public boolean handleDataCenterRequest() {
        if (f19285r.isInProgress()) {
            if (System.currentTimeMillis() - f19286s <= 8000) {
                return false;
            }
            cancel();
            f19288u = -2;
            return true;
        }
        c cVar = f19285r;
        if (cVar.f19313k) {
            return true;
        }
        String str = cVar.f19311i;
        if (str == null || str == "") {
            f19288u = 40;
            return true;
        }
        if (str.contains(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)) {
            f19288u = 0;
            return true;
        }
        f19288u = 40;
        return true;
    }

    public boolean handleInstallerResourcesURLRequest() {
        if (f19285r.isInProgress()) {
            if (System.currentTimeMillis() - f19286s <= 8000) {
                return false;
            }
            cancel();
            f19288u = -2;
            return true;
        }
        c cVar = f19285r;
        if (cVar.f19313k) {
            return true;
        }
        String str = cVar.f19311i;
        if (str == null || str == "") {
            f19288u = 40;
            return true;
        }
        if (str.contains("status")) {
            f19288u = 0;
            return true;
        }
        f19288u = 40;
        return true;
    }

    public boolean handleInstallerTrackingInstallReferrer() {
        if (f19285r.isInProgress()) {
            if (System.currentTimeMillis() - f19286s <= 8000) {
                return false;
            }
            cancel();
            f19288u = -2;
            return true;
        }
        c cVar = f19285r;
        if (cVar.f19313k) {
            return true;
        }
        String str = cVar.f19311i;
        if (str != null && str != "") {
            String strC = c(str, 0);
            if (strC != null) {
                try {
                    if (Encrypter.crypt(strC).equals("RS4zxSt6TWQHptj38oDsSlD1ENkvNoVcrGXq7CvZ1Oo=")) {
                        f19288u = Integer.parseInt(c(f19285r.f19311i, 1));
                        return true;
                    }
                } catch (NumberFormatException unused) {
                    f19288u = 40;
                    c(f19285r.f19311i, 1);
                    return true;
                }
            }
            if (strC.equals("T7WxMl1MuYnllpIJnNJtoFD1ENkvNoVcrGXq7CvZ1Oo=")) {
                f19288u = 0;
                return true;
            }
        }
        f19288u = 40;
        return true;
    }

    public boolean handleInstallerTrackingOptionsRequest() {
        if (f19285r.isInProgress()) {
            if (System.currentTimeMillis() - f19286s <= 8000) {
                return false;
            }
            cancel();
            f19288u = -2;
            return true;
        }
        c cVar = f19285r;
        if (cVar.f19313k) {
            return true;
        }
        String str = cVar.f19311i;
        if (str != null && str != "") {
            String strC = c(str, 0);
            if (strC != null) {
                try {
                    if (Encrypter.crypt(strC).equals("RS4zxSt6TWQHptj38oDsSlD1ENkvNoVcrGXq7CvZ1Oo=")) {
                        f19288u = Integer.parseInt(c(f19285r.f19311i, 1));
                        return true;
                    }
                } catch (NumberFormatException unused) {
                    f19288u = 40;
                    c(f19285r.f19311i, 1);
                    return true;
                }
            }
            if (strC != null && Encrypter.crypt(strC).equals("T7WxMl1MuYnllpIJnNJtoFD1ENkvNoVcrGXq7CvZ1Oo=")) {
                f19288u = 0;
                return true;
            }
        }
        f19288u = 40;
        return true;
    }

    public boolean handleRequestNewVersion() {
        this.f19291c = null;
        if (f19285r.isInProgress()) {
            if (System.currentTimeMillis() - f19286s <= 15000) {
                return false;
            }
            cancel();
            f19288u = -2;
            return true;
        }
        c cVar = f19285r;
        if (cVar.f19313k) {
            return true;
        }
        String str = cVar.f19311i;
        String responseHeader = cVar.getResponseHeader("X-Mandatory");
        if (responseHeader != null && responseHeader.equals("1")) {
            this.f19292e = true;
        }
        if (str.contains("VERSION_AVAILABLE") && str.contains("DOWNLOAD_URL")) {
            this.f19291c = str;
            return true;
        }
        if (str.contains("Error: No live release") || str.contains("Error: No updates found")) {
            this.f19291c = str;
            return true;
        }
        if (str.contains("Error")) {
            return true;
        }
        f19288u = 40;
        return false;
    }

    public boolean handleWifiModeRequest() {
        if (f19285r.isInProgress()) {
            if (System.currentTimeMillis() - f19286s <= 8000) {
                return false;
            }
            cancel();
            f19288u = -2;
            return true;
        }
        c cVar = f19285r;
        if (cVar.f19313k) {
            return true;
        }
        String str = cVar.f19311i;
        if (str == null || str == "") {
            f19288u = 40;
            return true;
        }
        if (str.contains("WIFI_ONLY") || str.contains("WIFI_3G") || str.contains("WIFI_3G_ORANGE_IL")) {
            f19288u = 0;
            return true;
        }
        f19288u = 40;
        return true;
    }

    public void sendDataCenterRequest() {
        f19285r.cancel();
        String strA = a();
        this.f19295h = "https://eve.gameloft.com:443/config/1622:53102:9.7.0f:android:googleplay/datacenters";
        f19288u = -100;
        f19286s = System.currentTimeMillis();
        f19285r.sendByGet(this.f19295h, strA);
    }

    public void sendInstallerResourcesURLRequest(String str) {
        f19285r.cancel();
        String strA = a();
        this.f19295h = "https://eve.gameloft.com:443/config/1622:53102:9.7.0f:android:googleplay/datacenters/" + str + "/urls";
        f19288u = -100;
        f19286s = System.currentTimeMillis();
        f19285r.sendByGet(this.f19295h, strA);
    }

    public void sendInstallerTrackingInstallReferrer(String str) {
        f19285r.cancel();
        String str2 = a() + str;
        this.f19295h = "https://201205igp.gameloft.com/redir/hdloading.php";
        f19288u = -100;
        f19286s = System.currentTimeMillis();
        f19285r.sendByGet(this.f19295h, str2);
    }

    public void sendInstallerTrackingOptionsRequest(String str) {
        f19285r.cancel();
        String str2 = a() + str;
        this.f19295h = "https://secure.gameloft.com/tryandbuy/notifications/";
        f19288u = -100;
        f19286s = System.currentTimeMillis();
        f19285r.sendByGet(this.f19295h, str2);
    }

    public void sendRequestNewVersion(String str, String str2) {
        this.f19291c = null;
        f19285r.cancel();
        f19288u = -100;
        f19286s = System.currentTimeMillis();
        f19285r.sendByGet(str, str2);
    }

    public void sendWifiModeRequest() {
        f19285r.cancel();
        String str = (a() + "&return_allowed=1") + "&http=1_0";
        this.f19295h = "https://secure.gameloft.com/android/3g_carrier.php";
        f19288u = -100;
        f19286s = System.currentTimeMillis();
        f19285r.sendByGet(this.f19295h, str);
    }
}

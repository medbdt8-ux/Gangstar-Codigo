package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.annotation.TargetApi;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.autofill.HintConstants;
import com.facebook.internal.security.CertificateUtil;
import com.gameloft.android.ANMP.GloftGGHM.DataStorageWrapper;
import com.gameloft.android.hdidfv.HDIDFV;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.kpadplayer.general.utils.ConstantDef;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class Device {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static com.gameloft.android.ANMP.GloftGGHM.GLUtils.a f19193s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static WifiManager f19194t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f19196v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static String f19197w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19200a = ConstantDef.SDK_CONTENT_VERSION;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19201b = "1";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19202c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[][] f19178d = {new String[]{"eng", "en"}, new String[]{"fra", "fr"}, new String[]{"deu", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR}, new String[]{"esl", "es"}, new String[]{"spa", "es"}, new String[]{"ita", "it"}, new String[]{"jpn", "jp"}, new String[]{"por", "br"}, new String[]{"por", "pt"}};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static TelephonyManager f19179e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f19180f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f19181g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static String f19182h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static String f19183i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f19184j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f19185k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static String f19186l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f19187m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static boolean f19188n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f19189o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f19190p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static String f19191q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static int f19192r = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static ConnectivityManager f19195u = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static byte[] f19198x = {0};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Set f19199y = new HashSet(Arrays.asList(Locale.getISOCountries()));

    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(SUtils.getApplicationContext());
                if (advertisingIdInfo.isLimitAdTrackingEnabled()) {
                    int unused = Device.f19192r = 1;
                } else {
                    int unused2 = Device.f19192r = 0;
                }
                String unused3 = Device.f19191q = advertisingIdInfo.getId();
            } catch (GooglePlayServicesNotAvailableException unused4) {
                int unused5 = Device.f19192r = 2;
                String unused6 = Device.f19191q = "";
            } catch (Exception unused7) {
                int unused8 = Device.f19192r = 4;
                String unused9 = Device.f19191q = "";
            }
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                WebView webView = new WebView(SUtils.getApplicationContext());
                CrashlyticsUtils.SendLog("Device.java: Start getUserAgentString()");
                String unused = Device.f19181g = webView.getSettings().getUserAgentString();
                CrashlyticsUtils.SendLog("Device.java: Done getUserAgentString(): " + Device.f19181g);
            } catch (Exception e10) {
                CrashlyticsUtils.SendLog("Device.java: Exception throw while saving the user agent! Details: " + e10.toString());
            }
            Device.ensureUserAgentNonNull();
        }
    }

    public Device() {
        InitDeviceValues();
    }

    public static String GetDeviceSettingsCountryCode() {
        try {
            return SUtils.getApplicationContext().getResources().getConfiguration().locale.getCountry().toUpperCase();
        } catch (Exception unused) {
            return "";
        }
    }

    private static void InitDeviceValues() {
        initGoogleAdId();
        if (f19195u == null) {
            f19195u = (ConnectivityManager) SUtils.getApplicationContext().getSystemService("connectivity");
        }
        setDeviceInfo();
        if (f19180f == null) {
            f19180f = getDeviceId();
        }
        if (f19182h == null) {
            f19182h = getNetworkOperator();
        }
        String str = f19182h;
        if (str == null || str.trim().length() == 0) {
            f19182h = "SIM_ERROR_UNKNOWN";
        }
        if (f19183i == null) {
            f19183i = getNetworkOperatorName();
        }
        String str2 = f19183i;
        if (str2 == null || str2.trim().length() == 0) {
            f19183i = "SIM_ERROR_UNKNOWN";
        }
        String str3 = f19184j;
        if (str3 == null || str3.equals("00")) {
            f19184j = getLineNumber();
        }
        if (f19185k == null) {
            getNetworkCountryIso();
        }
        f19196v = createUniqueCode();
        f19197w = createUniqueCodeV2();
        f19193s = new com.gameloft.android.ANMP.GloftGGHM.GLUtils.a();
    }

    public static boolean IsWifiEnable() {
        WifiManager wifiManager = (WifiManager) SUtils.getApplicationContext().getSystemService("wifi");
        f19194t = wifiManager;
        return wifiManager.getWifiState() == 3;
    }

    public static String ValidateStringforURL(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception unused) {
            return str;
        }
    }

    public static byte[] a() {
        String str = f19180f;
        return str == null ? f19198x : str.getBytes();
    }

    public static byte[] b() {
        String str = f19183i;
        return str == null ? f19198x : str.getBytes();
    }

    public static byte[] c() {
        String str = f19184j;
        return str == null ? f19198x : str.getBytes();
    }

    public static int createUniqueCode() {
        return (int) ((new Random().nextDouble() * 8889.0d) + 1111.0d);
    }

    public static String createUniqueCodeV2() {
        char[] charArray = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".toCharArray();
        Random random = new Random();
        String str = "";
        for (int i10 = 0; i10 < 5; i10++) {
            str = str + charArray[random.nextInt(charArray.length)];
        }
        return str;
    }

    public static byte[] d() {
        return "9.7.0".getBytes();
    }

    public static synchronized String d1() {
        if (SUtils.getApplicationContext() == null) {
            return null;
        }
        String str = Build.SERIAL;
        if (str != null && str != "unknown") {
            return str;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str2 = (String) cls.getMethod("get", String.class).invoke(cls, "ro.serialno");
            if (str2 != null) {
                if (str2.length() > 0 && str2 != "unknown") {
                    return str2;
                }
            }
        } catch (Exception unused) {
        }
        String string = Settings.Secure.getString(SUtils.getApplicationContext().getContentResolver(), "android_id");
        if (string != null && string.length() > 0) {
            return string;
        }
        String str3 = SUtils.getPreferenceString("SDFolder", SUtils.getSDFolder(), "MainActivityPrefs") + "/.nomedia";
        String strReadFile = SUtils.ReadFile(str3);
        if (strReadFile == null || strReadFile.length() == 0) {
            strReadFile = UUID.randomUUID().toString().replaceAll("-", "");
            SUtils.WriteFile(str3, strReadFile);
            try {
                File file = new File(str3);
                if (file.exists()) {
                    file.setReadOnly();
                }
            } catch (Exception unused2) {
            }
        }
        return strReadFile;
    }

    public static void e(int i10) {
        f19196v = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ensureUserAgentNonNull() {
        if (f19181g == null) {
            f19181g = "GL_EMU_001";
        }
    }

    public static byte[] f() {
        return getUserAgent().getBytes();
    }

    public static String getAndroidId() {
        String string;
        return (SUtils.getApplicationContext() == null || (string = Settings.Secure.getString(SUtils.getApplicationContext().getContentResolver(), "android_id")) == null || string.equals("9774d56d682e549c") || string.length() < 15) ? "" : string;
    }

    public static String getCPUAbi() {
        int iMin = Math.min(Build.SUPPORTED_ABIS.length, 3);
        StringBuilder sb2 = new StringBuilder(5);
        for (int i10 = 0; i10 < iMin; i10++) {
            sb2.append(Build.SUPPORTED_ABIS[i10]);
            sb2.append(';');
        }
        return sb2.toString();
    }

    public static com.gameloft.android.ANMP.GloftGGHM.GLUtils.a getCarrier() {
        return f19193s;
    }

    @TargetApi(17)
    private static void getDefaultUserAgent() {
        try {
            CrashlyticsUtils.SendLog("Device.java: Start getUserAgentString() in " + Thread.currentThread().getName());
            f19181g = WebSettings.getDefaultUserAgent(SUtils.getApplicationContext());
            CrashlyticsUtils.SendLog("Device.java: Done getUserAgentString(): " + f19181g);
        } catch (Exception e10) {
            CrashlyticsUtils.SendLog("Device.java: Exception throw while saving the user agent! Details: " + e10.toString());
        }
        ensureUserAgentNonNull();
    }

    public static String getDemoCode() {
        return "GGHM";
    }

    public static String getDevice() {
        return ValidateStringforURL(Build.DEVICE);
    }

    public static int getDeviceAPILevel() {
        return Build.VERSION.SDK_INT;
    }

    public static String getDeviceFirmware() {
        return Build.VERSION.RELEASE;
    }

    public static String getDeviceHardware() {
        return Build.HARDWARE;
    }

    public static String getDeviceIMEI() {
        return "";
    }

    public static String getDeviceId() {
        return d1();
    }

    public static String getDeviceName() {
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public static String getGLDID() {
        return "hdidfv=" + getHDIDFV() + " ";
    }

    public static String getGoogleAdId() {
        return TextUtils.isEmpty(f19191q) ? "" : f19191q;
    }

    public static int getGoogleAdIdStatus() {
        return f19192r;
    }

    public static synchronized String getHDIDFV() {
        if (!TextUtils.isEmpty(f19189o)) {
            return f19189o;
        }
        f19189o = "";
        Pattern patternCompile = Pattern.compile("[a-fA-F0-9]{8}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{4}-[a-fA-F0-9]{12}");
        String sharedValue = DataStorageWrapper.getSharedValue("HDIDFV");
        f19189o = sharedValue;
        try {
            if (!TextUtils.isEmpty(sharedValue)) {
                f19189o = Encrypter.decrypt(f19189o).replaceAll(" ", "");
            }
        } catch (Exception unused) {
            f19189o = "";
        }
        if (!patternCompile.matcher(f19189o).find()) {
            f19189o = "";
        }
        if (!TextUtils.isEmpty(f19189o)) {
            f19190p = DataStorageWrapper.getSharedValue("HDIDFVVersion");
            return f19189o;
        }
        System.loadLibrary("generator");
        f19189o = HDIDFV.getHDIDFV();
        Log.d("HEI", "8200");
        f19190p = HDIDFV.getHDIDFVVersion();
        if (!TextUtils.isEmpty(f19189o)) {
            DataStorageWrapper.setSharedValue("HDIDFV", Encrypter.crypt(f19189o));
            DataStorageWrapper.setSharedValue("HDIDFVVersion", f19190p);
        }
        if (TextUtils.isEmpty(f19189o)) {
            return "";
        }
        if (!patternCompile.matcher(f19189o).find()) {
            f19189o = "00000000-0000-0000-0000-000000000000";
        }
        return f19189o;
    }

    public static String getHDIDFVVersion() {
        return !TextUtils.isEmpty(f19190p) ? f19190p : "";
    }

    public static byte[] getHostName() {
        return (Build.MODEL + "_" + Build.PRODUCT).getBytes();
    }

    public static boolean getIsRoaming() {
        return f19188n;
    }

    private static String getLanguage(String str) {
        int i10 = 0;
        while (true) {
            String[][] strArr = f19178d;
            if (i10 >= strArr.length) {
                return "en";
            }
            if (str.compareToIgnoreCase(strArr[i10][0]) == 0) {
                return strArr[i10][1];
            }
            i10++;
        }
    }

    public static String getLineNumber() {
        return "";
    }

    public static String getMacAddress() {
        return "02:00:00:00:00:00";
    }

    public static String getNetworkCountryIso() {
        if (f19185k == null) {
            try {
                setDeviceInfo();
                f19185k = f19179e.getNetworkCountryIso();
            } catch (Exception unused) {
                f19185k = null;
            }
        }
        return f19185k;
    }

    public static String getNetworkOperator() {
        if (f19182h == null) {
            try {
                setDeviceInfo();
                f19182h = f19179e.getNetworkOperator();
            } catch (Exception unused) {
                f19182h = null;
            }
        }
        String str = f19182h;
        if (str == null || str.trim().length() == 0) {
            f19182h = "SIM_ERROR_UNKNOWN";
        }
        return f19182h;
    }

    public static String getNetworkOperatorName() {
        if (f19183i == null) {
            try {
                setDeviceInfo();
                f19183i = ValidateStringforURL(f19179e.getNetworkOperatorName());
            } catch (Exception unused) {
                f19183i = null;
            }
        }
        String str = f19183i;
        if (str == null || str.trim().length() == 0) {
            f19183i = "SIM_ERROR_UNKNOWN";
        }
        return f19183i;
    }

    public static String getPhoneDevice() {
        return ValidateStringforURL(Build.DEVICE);
    }

    public static String getPhoneManufacturer() {
        return ValidateStringforURL(Build.MANUFACTURER);
    }

    public static String getPhoneModel() {
        return ValidateStringforURL(Build.MODEL);
    }

    public static String getPhoneProduct() {
        return ValidateStringforURL(Build.PRODUCT);
    }

    public static String getSerial() {
        return "";
    }

    public static String getSerialNo() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            String str = (String) cls.getMethod("get", String.class).invoke(cls, "ro.serialno");
            if (str != null && str.length() >= 5) {
                if (!str.equals("unknown")) {
                    return str;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static String getSimCountryIso() {
        return "";
    }

    public static String getSimOperator() {
        return "";
    }

    public static String getSimOperatorName() {
        return "";
    }

    public static long getSystemUpTimeMillis() {
        return SystemClock.elapsedRealtime();
    }

    public static int getUniqueCode() {
        return f19196v;
    }

    public static String getUniqueCodeV2() {
        return f19197w;
    }

    public static String getUserAgent() {
        lazyGetUserAgent();
        return f19181g;
    }

    private static void getUserAgentOnUIThread() {
        f19181g = "GL_EMU_001";
        SUtils.runOnUiThread(new b());
    }

    public static void init() {
        InitDeviceValues();
    }

    public static void initGoogleAdId() {
        if (f19192r == -1) {
            f19192r = 3;
            new a().start();
        }
    }

    public static boolean isSimReady() {
        return false;
    }

    public static boolean isValidISOCountry(String str) {
        return f19199y.contains(str);
    }

    private static void lazyGetUserAgent() {
        if (f19181g == null) {
            getDefaultUserAgent();
        }
    }

    public static void resetGoogleAdIdStatus() {
        f19192r = -1;
    }

    public static String retrieveCPUSerial() {
        String str = null;
        if (new File("/proc/cpuinfo").exists()) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/cpuinfo")));
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.toLowerCase().contains("serial")) {
                        String[] strArrSplit = line.split(CertificateUtil.DELIMITER);
                        if (strArrSplit.length == 2 && !strArrSplit[1].replace("0", "").trim().equals("")) {
                            str = strArrSplit[1];
                        }
                    }
                }
                bufferedReader.close();
            } catch (Exception unused) {
                str = "";
            }
        }
        return (TextUtils.isEmpty(str) ? "" : str).trim();
    }

    public static String retrieveDeviceCarrier() {
        return "";
    }

    public static String retrieveDeviceCountry() {
        String country;
        if (SUtils.getApplicationContext() != null) {
            country = getSimCountryIso();
            if (TextUtils.isEmpty(country)) {
                try {
                    country = SUtils.getApplicationContext().getResources().getConfiguration().locale.getCountry();
                } catch (Exception unused) {
                    country = "";
                }
            }
        } else {
            country = "";
        }
        if (TextUtils.isEmpty(country)) {
            try {
                country = Locale.getDefault().getCountry();
            } catch (Exception unused2) {
                country = "";
            }
        }
        return TextUtils.isEmpty(country) ? "" : country;
    }

    public static String retrieveDeviceLanguage() {
        String language = SUtils.getApplicationContext() != null ? SUtils.getApplicationContext().getResources().getConfiguration().locale.getLanguage() : "";
        if (TextUtils.isEmpty(language)) {
            try {
                language = Locale.getDefault().getLanguage();
            } catch (Exception unused) {
                language = "";
            }
        }
        return Locale.getDefault().toString().equals("pt_BR") ? "br" : TextUtils.isEmpty(language) ? "" : language;
    }

    public static String retrieveDeviceLocale() {
        try {
            return Locale.getDefault().toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static String retrieveDeviceRegion() {
        String str;
        if (SUtils.getApplicationContext() != null) {
            Locale locale = SUtils.getApplicationContext().getResources().getConfiguration().locale;
            str = locale.getLanguage() + "_" + locale.getCountry();
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            try {
                Locale locale2 = Locale.getDefault();
                str = locale2.getLanguage() + "_" + locale2.getCountry();
            } catch (Exception unused) {
                str = "";
            }
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public static void setDeviceInfo() {
        if (f19179e == null) {
            try {
                f19179e = (TelephonyManager) SUtils.getApplicationContext().getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
            } catch (Exception unused) {
                f19179e = null;
            }
        }
    }

    public void DisableWifi() {
        f19194t.setWifiEnabled(false);
    }

    public void EnableWifi() {
        f19194t.setWifiEnabled(true);
    }

    public boolean IsConnectionReady() {
        return f19195u.getNetworkInfo(0).getState() == NetworkInfo.State.CONNECTED;
    }

    public boolean IsWifiDisabling() {
        return f19194t.getWifiState() == 0;
    }

    public boolean IsWifiEnabling() {
        return f19194t.getWifiState() == 2;
    }

    public String getBillingVersion() {
        return "1";
    }

    public String getIMEI() {
        return f19180f;
    }

    public String getProfileType() {
        return ConstantDef.SDK_CONTENT_VERSION;
    }

    public String getUserID() {
        return this.f19202c;
    }

    public void setUserID(String str) {
        this.f19202c = str;
    }
}

package g4;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.telephony.TelephonyManager;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import androidx.autofill.HintConstants;
import com.applovin.sdk.AppLovinEventTypes;
import com.facebook.internal.AnalyticsEvents;
import com.facebook.internal.security.CertificateUtil;
import com.helpshift.AndroidOSUtil;
import com.helpshift.log.HSLogger;
import com.helpshift.util.ApplicationUtil;
import com.helpshift.util.AssetsUtil;
import com.helpshift.util.Utils;
import com.helpshift.util.ValuePair;
import java.util.UUID;
import r4.c;

/* JADX INFO: loaded from: classes7.dex */
public class a implements o4.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f54840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f54841b;

    public a(Context context, c cVar) {
        this.f54840a = context;
        this.f54841b = cVar;
    }

    @Override // o4.a
    public String decodeBase64(String str) {
        try {
            return new String(Base64.decode(str, 8));
        } catch (Exception e10) {
            HSLogger.d("Device", "Error in decoding string", e10);
            return "";
        }
    }

    @Override // o4.a
    public String decodeZlib(String str) {
        try {
            return Utils.decompressZlib(Base64.decode(str, 8));
        } catch (Exception e10) {
            HSLogger.e("Device", "Error is decoding gzip", e10);
            return "";
        }
    }

    @Override // o4.a
    public String encodeBase64(String str) {
        return Base64.encodeToString(str.getBytes(), 2);
    }

    @Override // o4.a
    public String getAppIdentifier() {
        return this.f54840a.getPackageName();
    }

    @Override // o4.a
    public String getAppName() {
        String string;
        try {
            string = this.f54840a.getPackageManager().getApplicationLabel(this.f54840a.getApplicationInfo()).toString();
        } catch (Exception e10) {
            HSLogger.d("Device", "Error getting application name", e10);
            string = null;
        }
        return string == null ? "Support" : string;
    }

    @Override // o4.a
    public String getAppVersion() {
        try {
            return this.f54840a.getPackageManager().getPackageInfo(getAppIdentifier(), 0).versionName;
        } catch (Exception e10) {
            HSLogger.d("Device", "Error getting app version", e10);
            return null;
        }
    }

    @Override // o4.a
    public String getBatteryLevel() {
        if (this.f54840a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) == null) {
            return "";
        }
        return ((int) ((r0.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) / r0.getIntExtra("scale", -1)) * 100.0f)) + "%";
    }

    @Override // o4.a
    public String getBatteryStatus() {
        Intent intentRegisterReceiver = this.f54840a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return "Not charging";
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return (intExtra == 2 || intExtra == 5) ? "Charging" : "Not charging";
    }

    @Override // o4.a
    public String getCarrierName() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f54840a.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        return telephonyManager == null ? "" : telephonyManager.getNetworkOperatorName();
    }

    @Override // o4.a
    public String getCountryCode() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f54840a.getSystemService(HintConstants.AUTOFILL_HINT_PHONE);
        return telephonyManager == null ? "" : telephonyManager.getSimCountryIso();
    }

    @Override // o4.a
    public String getDeviceId() {
        String hsDeviceId = this.f54841b.getHsDeviceId();
        if (!Utils.isEmpty(hsDeviceId)) {
            return hsDeviceId;
        }
        String string = UUID.randomUUID().toString();
        this.f54841b.setHsDeviceId(string);
        return string;
    }

    @Override // o4.a
    public String getDeviceModel() {
        return Build.MODEL;
    }

    @Override // o4.a
    public ValuePair<String, String> getDiskSpace() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return new ValuePair<>((Math.round(((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / 1.073741824E9d) * 100.0d) / 100.0d) + " GB", (Math.round(((statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / 1.073741824E9d) * 100.0d) / 100.0d) + " GB");
    }

    @Override // o4.a
    public String getLanguage() {
        return ApplicationUtil.getLanguage(this.f54840a);
    }

    @Override // o4.a
    public String getNetworkType() {
        NetworkInfo activeNetworkInfo;
        String typeName = null;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f54840a.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                typeName = activeNetworkInfo.getTypeName();
            }
        } catch (SecurityException unused) {
        }
        return typeName == null ? AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN : typeName;
    }

    @Override // o4.a
    public String getOSVersion() {
        return Build.VERSION.RELEASE;
    }

    @Override // o4.a
    public String getOsType() {
        return "android";
    }

    @Override // o4.a
    public String getPackageName() {
        return this.f54840a.getPackageName();
    }

    @Override // o4.a
    public int getResourceIdFromName(String str, String str2, String str3) {
        return ApplicationUtil.getResourceIdFromName(this.f54840a, str, str2, str3);
    }

    @Override // o4.a
    public String getRom() {
        return System.getProperty("os.version") + CertificateUtil.DELIMITER + Build.FINGERPRINT;
    }

    @Override // o4.a
    public String getSDKVersion() {
        return "10.5.0";
    }

    @Override // o4.a
    @RequiresApi(api = 23)
    public boolean isOnline() {
        NetworkCapabilities networkCapabilities;
        if (AndroidOSUtil.currentOSAPILevel() < 23) {
            return true;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f54840a.getSystemService("connectivity");
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasCapability(12);
        } catch (Exception e10) {
            HSLogger.e("Device", "Exception while getting system connectivity service", e10);
            return false;
        }
    }

    @Override // o4.a
    public String readAssetContent(String str) {
        return AssetsUtil.readAssetFileContents(this.f54840a, str);
    }
}

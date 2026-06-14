package o4;

import com.helpshift.util.ValuePair;

/* JADX INFO: loaded from: classes7.dex */
public interface a {
    String decodeBase64(String str);

    String decodeZlib(String str);

    String encodeBase64(String str);

    String getAppIdentifier();

    String getAppName();

    String getAppVersion();

    String getBatteryLevel();

    String getBatteryStatus();

    String getCarrierName();

    String getCountryCode();

    String getDeviceId();

    String getDeviceModel();

    ValuePair<String, String> getDiskSpace();

    String getLanguage();

    String getNetworkType();

    String getOSVersion();

    String getOsType();

    String getPackageName();

    int getResourceIdFromName(String str, String str2, String str3);

    String getRom();

    String getSDKVersion();

    boolean isOnline();

    String readAssetContent(String str);
}

package com.tapjoy;

import com.facebook.internal.security.CertificateUtil;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class TJVerifier {

    @NotNull
    public static final TJVerifier INSTANCE = new TJVerifier();

    public static String a(long j10, int i10, String str) {
        String androidID;
        try {
            TJApiDecoded tJApiDecoded = TJApiDecoded.INSTANCE;
            String appID = tJApiDecoded.getAppID();
            TJTracking tJTracking = TJTracking.INSTANCE;
            if (tJTracking.isAdvertisingIdPresent()) {
                androidID = tJTracking.getAdvertisingID();
            } else if ((tJTracking.isLegacyIdFallbackAllowed() || !tJTracking.isGooglePlayServiceIntegrated()) && tJTracking.isAndroidIdPresent()) {
                androidID = tJTracking.getAndroidID();
            } else {
                TapjoyLog.d("Error -- no valid device identifier");
                androidID = null;
            }
            String strSHA256 = TapjoyUtil.SHA256(appID + CertificateUtil.DELIMITER + androidID + CertificateUtil.DELIMITER + j10 + CertificateUtil.DELIMITER + tJApiDecoded.getSecretKey() + CertificateUtil.DELIMITER + i10 + CertificateUtil.DELIMITER + str);
            Intrinsics.checkNotNullExpressionValue(strSHA256, "SHA256(...)");
            return strSHA256;
        } catch (Exception e10) {
            TapjoyLog.d("Error in computing awardCurrencyVerifier -- " + e10);
            return "";
        }
    }

    @NotNull
    public final JSONObject getTapjoyAwardCurrencyVerifierAndTimeStampParams(int i10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis() / ((long) 1000);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        jSONObject.put(TJVerifierKt.TJC_GUID, string);
        jSONObject.put("timestamp", String.valueOf(jCurrentTimeMillis));
        jSONObject.put(TJVerifierKt.TJC_VERIFIER, a(jCurrentTimeMillis, i10, string));
        return jSONObject;
    }

    @NotNull
    public final String getVerifier(long j10) {
        String androidID;
        try {
            TJApiDecoded tJApiDecoded = TJApiDecoded.INSTANCE;
            String appID = tJApiDecoded.getAppID();
            TJTracking tJTracking = TJTracking.INSTANCE;
            if (tJTracking.isAdvertisingIdPresent()) {
                androidID = tJTracking.getAdvertisingID();
            } else if ((tJTracking.isLegacyIdFallbackAllowed() || !tJTracking.isGooglePlayServiceIntegrated()) && tJTracking.isAndroidIdPresent()) {
                androidID = tJTracking.getAndroidID();
            } else {
                TapjoyLog.d("Error -- no valid device identifier");
                androidID = null;
            }
            String strSHA256 = TapjoyUtil.SHA256(appID + CertificateUtil.DELIMITER + androidID + CertificateUtil.DELIMITER + j10 + CertificateUtil.DELIMITER + tJApiDecoded.getSecretKey());
            Intrinsics.checkNotNullExpressionValue(strSHA256, "SHA256(...)");
            return strSHA256;
        } catch (Exception e10) {
            TapjoyLog.d("Error in computing verifier value -- " + e10.getMessage());
            return "";
        }
    }
}

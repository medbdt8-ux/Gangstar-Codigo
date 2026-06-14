package com.helpshift.network;

import com.facebook.internal.security.CertificateUtil;
import com.helpshift.network.HSRequest;
import com.helpshift.network.exception.HSRootApiException;
import com.helpshift.network.exception.NetworkException;
import com.helpshift.user.t;
import com.helpshift.util.Utils;
import com.ironsource.C3411b4;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkUtils {
    public static Map<String, String> buildHeaderMap(o4.a aVar, String str) {
        HashMap map = new HashMap();
        map.put("Authorization", "Basic " + aVar.encodeBase64(str + CertificateUtil.DELIMITER));
        map.put("Accept", "application/vnd+hsapi-v2+json");
        return map;
    }

    public static Map<String, String> cleanDataForNetworkBody(Map<String, String> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && value != null) {
                map2.put(key, value);
            }
        }
        return map2;
    }

    public static String getAnalyticsAPIRoute(r4.c cVar) {
        return "https://api." + cVar.getHost() + "/events/v1/" + cVar.getDomain() + "/websdk/";
    }

    public static String getBodyForPostMethod(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                arrayList.add(URLEncoder.encode(entry.getKey(), "UTF-8") + C3411b4.j.f36696b + URLEncoder.encode(entry.getValue(), "UTF-8"));
            } catch (UnsupportedEncodingException e10) {
                throw HSRootApiException.wrap(e10, NetworkException.UNSUPPORTED_ENCODING_EXCEPTION);
            }
        }
        return Utils.join(C3411b4.j.f36698c, arrayList);
    }

    public static String getCrashLogsRoute(r4.c cVar) {
        return "https://api." + cVar.getHost() + "/events/v1/" + cVar.getDomain() + "/sdkx/crash-log";
    }

    public static String getLoginWithIdentityRoute(r4.c cVar) {
        return "https://api." + cVar.getHost() + "/websdk/" + cVar.getDomain() + "/identity";
    }

    public static String getLogoutRoute(r4.c cVar) {
        return "https://api." + cVar.getHost() + "/websdk/" + cVar.getDomain() + "/logout";
    }

    public static HSRequest getRequestBodyForRotatingToken(r4.c cVar, o4.a aVar, Map<String, String> map) {
        return new HSRequest(HSRequest.Method.POST, getRotateTokenRoute(cVar), buildHeaderMap(aVar, cVar.getPlatformId()), getBodyForPostMethod(cleanDataForNetworkBody(map)), 5000);
    }

    public static h getRequestDataForLogout(r4.c cVar, t tVar, o4.a aVar) {
        String currentPushToken = cVar.getCurrentPushToken();
        String refreshToken = tVar.getRefreshToken();
        String accessToken = tVar.getAccessToken();
        String platformId = cVar.getPlatformId();
        String deviceId = aVar.getDeviceId();
        Map<String, String> mapBuildHeaderMap = buildHeaderMap(aVar, platformId);
        mapBuildHeaderMap.put("x-hs-access-token", accessToken);
        HashMap map = new HashMap();
        map.put("did", deviceId);
        map.put("push_token", currentPushToken);
        map.put("refresh_token", refreshToken);
        return new h(mapBuildHeaderMap, map);
    }

    public static String getRotateTokenRoute(r4.c cVar) {
        return "https://api." + cVar.getHost() + "/websdk/" + cVar.getDomain() + "/rotate-tokens";
    }

    public static String getSdkVersionSyncRoute(r4.c cVar) {
        return "https://api." + cVar.getHost() + "/websdk/" + cVar.getDomain() + "/sdk-data";
    }

    public static String getSyncIdentitiesRoute(r4.c cVar) {
        return "https://api." + cVar.getHost() + "/websdk/" + cVar.getDomain() + "/identity";
    }
}

package com.singular.sdk.internal;

import com.ironsource.C3411b4;
import com.ironsource.D5;
import com.mbridge.msdk.foundation.download.Command;
import com.singular.sdk.internal.Api;
import com.singular.sdk.internal.Constants;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
class SingularRequestHandler {
    private static final SingularLog logger = SingularLog.getLogger(SingularRequestHandler.class.getSimpleName());
    static int counter = 0;
    private static final String[] POST_PAYLOAD_PARAMS_KEYS = {Constants.RequestBody.EXTRA_ATTRIBUTES_KEY, Constants.GLOBAL_PROPERTIES_KEY, Constants.RequestBody.INSTALL_REFERRER_KEY};

    SingularRequestHandler() {
    }

    private static String appendHash(String str, String str2) {
        if (str == null) {
            return "";
        }
        String strSha1Hash = Utils.sha1Hash(String.format("?%s", str), str2);
        logger.debug("hash = %s", strSha1Hash);
        if (Utils.isEmptyOrNull(strSha1Hash)) {
            return str;
        }
        return str + "&h=" + strSha1Hash;
    }

    static HttpURLConnection buildRequest(SingularInstance singularInstance, String str, Map<String, String> map, long j10) throws IOException {
        Map<String, String> postPayloadParams = getPostPayloadParams(map);
        String str2 = str + "?" + appendHash(getQueryString(singularInstance, map, j10), singularInstance.getSingularConfig().secret);
        URL url = new URL(str2);
        HttpURLConnection httpsConnection = url.getProtocol().equalsIgnoreCase("https") ? getHttpsConnection(url) : getHttpConnection(url);
        setDefaultConnectionProperties(httpsConnection);
        setPayloadForRequest(httpsConnection, postPayloadParams, singularInstance.getSingularConfig().secret);
        logger.debug("__API__ %s %s", httpsConnection.getRequestMethod(), str2);
        return httpsConnection;
    }

    public static HttpURLConnection getHttpConnection(URL url) throws IOException {
        if (url != null) {
            return (HttpURLConnection) url.openConnection();
        }
        return null;
    }

    public static HttpURLConnection getHttpsConnection(URL url) throws IOException {
        if (url == null) {
            return null;
        }
        return (HttpsURLConnection) url.openConnection();
    }

    private static Map<String, String> getPostPayloadParams(Map<String, String> map) {
        HashMap map2 = new HashMap();
        for (String str : POST_PAYLOAD_PARAMS_KEYS) {
            if (map.containsKey(str)) {
                map2.put(str, map.get(str));
                map.remove(str);
            }
        }
        return map2;
    }

    private static String getQueryString(SingularInstance singularInstance, Map<String, String> map, long j10) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        if (map == null) {
            map = new HashMap<>();
        }
        TreeMap treeMap = new TreeMap(map);
        treeMap.put("rt", "json");
        treeMap.put("lag", String.valueOf(Utils.lagSince(j10)));
        treeMap.put("c", Utils.getConnectionType(singularInstance.getContext()));
        if ((!treeMap.containsKey(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY) || Utils.isEmptyOrNull((String) treeMap.get(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY))) && !Utils.isEmptyOrNull(singularInstance.getDeviceInfo().oaid)) {
            treeMap.put(Constants.RequestParamsKeys.IDENTIFIER_UNIQUE_ID_KEY, singularInstance.getDeviceInfo().oaid);
            treeMap.put("k", Constants.DeviceIdentifierKeyspaceValues.OAID_KEYSPACE_VALUE);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strEncode = URLEncoder.encode((String) entry.getKey(), "UTF-8");
            String str = (String) entry.getValue();
            String strEncode2 = str != null ? URLEncoder.encode(str, "UTF-8") : "";
            if (sb2.length() > 0) {
                sb2.append(C3411b4.j.f36698c);
            }
            sb2.append(strEncode);
            sb2.append(C3411b4.j.f36696b);
            sb2.append(strEncode2);
        }
        return sb2.toString();
    }

    static boolean makeRequest(SingularInstance singularInstance, String str, Map<String, String> map, long j10, Api.OnApiCallback onApiCallback) throws IOException {
        long currentTimeMillis = Utils.getCurrentTimeMillis();
        int i10 = counter + 1;
        counter = i10;
        SingularLog singularLog = logger;
        singularLog.debug("---------------------------> /%d", Integer.valueOf(i10));
        singularLog.debug("url = %s", str);
        singularLog.debug("params = %s", map);
        HttpURLConnection httpURLConnectionBuildRequest = buildRequest(singularInstance, str, map, j10);
        try {
            try {
                return sendRequest(singularInstance, onApiCallback, currentTimeMillis, i10, httpURLConnectionBuildRequest);
            } catch (IOException e10) {
                throw e10;
            }
        } finally {
            if (httpURLConnectionBuildRequest != null) {
                httpURLConnectionBuildRequest.disconnect();
            }
        }
    }

    private static String readResponse(HttpURLConnection httpURLConnection) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        InputStream inputStream = httpURLConnection.getInputStream();
        BufferedReader bufferedReader = new BufferedReader((httpURLConnection.getContentEncoding() == null || !httpURLConnection.getContentEncoding().equals("gzip")) ? new InputStreamReader(inputStream) : new InputStreamReader(new GZIPInputStream(inputStream)));
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return stringBuffer.toString();
            }
            stringBuffer.append(line);
        }
    }

    static boolean sendRequest(SingularInstance singularInstance, Api.OnApiCallback onApiCallback, long j10, int i10, HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.connect();
        int responseCode = httpURLConnection.getResponseCode();
        String response = readResponse(httpURLConnection);
        httpURLConnection.disconnect();
        long currentTimeMillis = Utils.getCurrentTimeMillis() - j10;
        SingularLog singularLog = logger;
        singularLog.debug("%d %s", Integer.valueOf(responseCode), response);
        singularLog.debug("<--------------------------- /%d - took %dms", Integer.valueOf(i10), Long.valueOf(currentTimeMillis));
        return onApiCallback.handle(singularInstance, responseCode, response);
    }

    private static void setDefaultConnectionProperties(HttpURLConnection httpURLConnection) throws ProtocolException {
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoInput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, Constants.HTTP_USER_AGENT);
        httpURLConnection.setRequestProperty("Content-Type", D5.L);
    }

    private static void setPayloadForRequest(HttpURLConnection httpURLConnection, Map<String, String> map, String str) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (map != null && map.size() > 0) {
                String string = new JSONObject(map).toString();
                String strSha1Hash = Utils.sha1Hash(string, str);
                jSONObject.put("payload", string);
                jSONObject.put(InAppPurchaseMetaData.KEY_SIGNATURE, strSha1Hash);
            }
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream(), "UTF-8");
            outputStreamWriter.write(jSONObject.toString());
            outputStreamWriter.close();
        } catch (IOException e10) {
            e = e10;
            logger.error("Error in JSON parsing or I/O ", e);
        } catch (JSONException e11) {
            e = e11;
            logger.error("Error in JSON parsing or I/O ", e);
        }
    }
}

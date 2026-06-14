package com.helpshift.network;

import androidx.webkit.ProxyConfig;
import com.helpshift.log.HSLogger;
import com.helpshift.util.Utils;
import com.ironsource.D5;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f31028a;

    public d(n nVar) {
        this.f31028a = nVar;
    }

    private InputStream a(HttpsURLConnection httpsURLConnection, String str) throws IOException {
        InputStream inputStream = httpsURLConnection.getInputStream();
        return (inputStream != null && Utils.isNotEmpty(str) && str.contains("gzip")) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private String b(Map map) {
        List list = (List) map.get(DownloadModel.ETAG);
        return Utils.isNotEmpty(list) ? (String) list.get(0) : "";
    }

    private static String c(List list) {
        if (Utils.isEmpty(list)) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder((String) list.get(0));
        for (int i10 = 1; i10 < list.size(); i10++) {
            sb2.append(";");
            sb2.append((String) list.get(i10));
        }
        return sb2.toString();
    }

    private boolean d(int i10) {
        return i10 >= 200 && i10 <= 300;
    }

    private void e(Map map, JSONObject jSONObject) throws JSONException {
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null || entry.getValue() != null) {
                String str = entry.getKey() == null ? "" : (String) entry.getKey();
                jSONObject.put(str, c((List) entry.getValue()));
                if ("Access-Control-Allow-Origin".equalsIgnoreCase(str)) {
                    jSONObject.put(str, ProxyConfig.MATCH_ALL_SCHEMES);
                }
            }
        }
    }

    private void f(HttpsURLConnection httpsURLConnection, String str, File file, String str2) throws Exception {
        try {
            InputStream inputStreamA = a(httpsURLConnection, str2);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    g(inputStreamA, fileOutputStream);
                    fileOutputStream.close();
                    if (inputStreamA != null) {
                        inputStreamA.close();
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e10) {
            HSLogger.e("dwnldrNet", "Error reading stream for resource: " + str, e10);
            throw e10;
        }
    }

    private void g(InputStream inputStream, FileOutputStream fileOutputStream) {
        byte[] bArr = new byte[8192];
        while (true) {
            try {
                int i10 = inputStream.read(bArr);
                if (i10 == -1) {
                    return;
                } else {
                    fileOutputStream.write(bArr, 0, i10);
                }
            } catch (IOException e10) {
                HSLogger.e("dwnldrNet", "Error saving resource to file: ", e10);
                return;
            }
        }
    }

    public e downloadResource(String str, Map<String, String> map, File file) {
        String str2;
        String str3;
        String contentType;
        String strB = "";
        String contentEncoding = D5.N;
        JSONObject jSONObject = new JSONObject();
        boolean z10 = false;
        int responseCode = 404;
        try {
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) this.f31028a.a(str).openConnection();
            map.put("Accept-Encoding", "gzip");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                httpsURLConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
            responseCode = httpsURLConnection.getResponseCode();
            contentEncoding = httpsURLConnection.getContentEncoding();
            contentType = httpsURLConnection.getContentType();
            try {
                Map<String, List<String>> headerFields = httpsURLConnection.getHeaderFields();
                e(headerFields, jSONObject);
                strB = b(headerFields);
                if (d(responseCode)) {
                    f(httpsURLConnection, str, file, contentEncoding);
                }
                if (d(responseCode) || responseCode == 304) {
                    HSLogger.d("dwnldrNet", "Successfully downloaded the resource with Url: " + str + " headers: " + map);
                    z10 = true;
                }
                str3 = strB;
            } catch (UnknownHostException e10) {
                e = e10;
                str2 = strB;
                strB = contentType;
                HSLogger.e("dwnldrNet", "Error downloading resource: " + str + " \n " + e.getMessage());
                str3 = str2;
                contentType = strB;
            } catch (Exception e11) {
                e = e11;
                str2 = strB;
                strB = contentType;
                HSLogger.e("dwnldrNet", "Error downloading resource: " + str, e);
                str3 = str2;
                contentType = strB;
            }
        } catch (UnknownHostException e12) {
            e = e12;
            str2 = "";
        } catch (Exception e13) {
            e = e13;
            str2 = "";
        }
        return new e(responseCode, jSONObject, str3, contentType, contentEncoding, z10);
    }
}

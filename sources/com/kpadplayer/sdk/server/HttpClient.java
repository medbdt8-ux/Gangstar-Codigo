package com.kpadplayer.sdk.server;

import android.content.ContentValues;
import android.net.Uri;
import androidx.browser.trusted.sharing.ShareTarget;
import com.ironsource.C3411b4;
import com.kpadplayer.general.utils.KPLogger;
import com.kpadplayer.sdk.utils.TestUtils;
import com.mbridge.msdk.foundation.download.Command;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class HttpClient {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    private static volatile HttpClient instance;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @NotNull
        public final HttpClient getInstance() {
            HttpClient httpClient = HttpClient.instance;
            if (httpClient == null) {
                synchronized (this) {
                    httpClient = HttpClient.instance;
                    if (httpClient == null) {
                        httpClient = new HttpClient(null);
                        HttpClient.instance = httpClient;
                    }
                }
            }
            return httpClient;
        }

        private Companion() {
        }
    }

    public enum RequestType {
        GET,
        POST
    }

    public /* synthetic */ HttpClient(l lVar) {
        this();
    }

    private final String getPostDataString(ContentValues contentValues) throws UnsupportedEncodingException {
        StringBuilder sb2 = new StringBuilder();
        boolean z10 = true;
        for (String str : contentValues.keySet()) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(C3411b4.j.f36698c);
            }
            sb2.append(str);
            sb2.append(C3411b4.j.f36696b);
            sb2.append(contentValues.getAsString(str));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "result.toString()");
        return string;
    }

    @NotNull
    public final ResponseData makeGetConnection(@NotNull String url, @Nullable ContentValues contentValues, boolean z10) {
        URLConnection uRLConnectionOpenConnection;
        Map<String, List<String>> headerFields;
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(url, "url");
        ResponseData responseData = new ResponseData();
        if (!TestUtils.isMultiEnv() && j.startsWith$default(url, "http://", false, 2, (Object) null)) {
            responseData.setResponseCode(461);
            return responseData;
        }
        StringBuilder sb2 = new StringBuilder(url);
        if (contentValues != null && contentValues.size() > 0) {
            boolean z11 = j.indexOf$default((CharSequence) url, '?', 0, false, 6, (Object) null) <= 0;
            if (z11) {
                sb2.append("?");
            }
            Iterator<String> it = contentValues.keySet().iterator();
            if ((z11 || j.endsWith$default(url, C3411b4.j.f36698c, false, 2, (Object) null)) && it.hasNext()) {
                String next = it.next();
                sb2.append(next);
                sb2.append(C3411b4.j.f36696b);
                sb2.append(Uri.encode(contentValues.getAsString(next)));
            }
            while (it.hasNext()) {
                String next2 = it.next();
                sb2.append(C3411b4.j.f36698c);
                sb2.append(next2);
                sb2.append(C3411b4.j.f36696b);
                sb2.append(Uri.encode(contentValues.getAsString(next2)));
            }
        }
        try {
            uRLConnectionOpenConnection = new URL(sb2.toString()).openConnection();
        } catch (IOException e10) {
            KPLogger.e(" \n                    IO Exception GET request! \n                    " + e10.getMessage());
        }
        if (uRLConnectionOpenConnection == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setRequestProperty("Content-length", "0");
        httpURLConnection.setChunkedStreamingMode(0);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setAllowUserInteraction(false);
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setRequestProperty("Content-Type", ShareTarget.ENCODING_TYPE_URL_ENCODED);
        StringBuilder sb3 = new StringBuilder();
        sb3.append(contentValues != null ? contentValues.getAsString("publisher_id") : null);
        sb3.append("::");
        sb3.append(contentValues != null ? contentValues.getAsString("access_token") : null);
        httpURLConnection.setRequestProperty("Access-Key", sb3.toString());
        if (contentValues != null && contentValues.containsKey(Command.HTTP_HEADER_USER_AGENT)) {
            httpURLConnection.setRequestProperty(Command.HTTP_HEADER_USER_AGENT, contentValues.getAsString(Command.HTTP_HEADER_USER_AGENT));
        }
        httpURLConnection.connect();
        int responseCode = httpURLConnection.getResponseCode();
        responseData.setResponseCode(responseCode);
        if (responseCode == 200 || responseCode == 204) {
            if (z10 && (headerFields = httpURLConnection.getHeaderFields()) != null && (setKeySet = headerFields.keySet()) != null) {
                Iterator<T> it2 = setKeySet.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    String str = (String) it2.next();
                    if (j.equals(APIManager.GDPR_APPLIES_HEADER_KEY, str, true)) {
                        responseData.setForceGdprApplies(httpURLConnection.getHeaderFieldInt(str, 1));
                        break;
                    }
                }
            }
            responseData.setData(StreamToStringConverter.readStream(new BufferedInputStream(httpURLConnection.getInputStream()), null, false));
        } else {
            KPLogger.e("Server response " + responseCode + " for request:\n" + url);
        }
        httpURLConnection.disconnect();
        return responseData;
    }

    @NotNull
    public final ResponseData makePostConnection(@NotNull String url, @NotNull ContentValues contentValues) {
        URLConnection uRLConnectionOpenConnection;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(contentValues, "contentValues");
        ResponseData responseData = new ResponseData();
        if (!TestUtils.isMultiEnv() && j.startsWith$default(url, "http://", false, 2, (Object) null)) {
            responseData.setResponseCode(461);
            return responseData;
        }
        try {
            uRLConnectionOpenConnection = new URL(url).openConnection();
        } catch (IOException e10) {
            KPLogger.e(" \n                IO Exception POST request! \n                " + e10.getMessage());
        }
        if (uRLConnectionOpenConnection == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setChunkedStreamingMode(0);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setAllowUserInteraction(false);
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(10000);
        httpURLConnection.setRequestProperty("Content-Type", ShareTarget.ENCODING_TYPE_URL_ENCODED);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setDoOutput(true);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(bufferedOutputStream, "UTF-8"));
        bufferedWriter.write(getPostDataString(contentValues));
        bufferedWriter.flush();
        bufferedWriter.close();
        bufferedOutputStream.close();
        httpURLConnection.connect();
        int responseCode = httpURLConnection.getResponseCode();
        responseData.setResponseCode(responseCode);
        if (responseCode == 200) {
            responseData.setData(StreamToStringConverter.readStream(new BufferedInputStream(httpURLConnection.getInputStream()), null, false));
        }
        httpURLConnection.disconnect();
        return responseData;
    }

    private HttpClient() {
    }
}

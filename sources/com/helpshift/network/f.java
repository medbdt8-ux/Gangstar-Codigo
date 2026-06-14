package com.helpshift.network;

import com.helpshift.log.HSLogger;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.URL;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes7.dex */
public class f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f31050a = "Network error: ";

    private String b(HttpsURLConnection httpsURLConnection) {
        try {
            InputStream errorStream = httpsURLConnection.getErrorStream();
            try {
                String strD = d(errorStream);
                HSLogger.d("HttpTransprt", "Error response: " + strD);
                if (errorStream != null) {
                    errorStream.close();
                }
                return strD;
            } finally {
            }
        } catch (Exception e10) {
            HSLogger.e("HttpTransprt", "Error reading the errorStream", e10);
            return "";
        }
    }

    private String c(String str, HttpsURLConnection httpsURLConnection) throws Exception {
        try {
            InputStream gZIPInputStream = "gzip".equalsIgnoreCase(str) ? new GZIPInputStream(httpsURLConnection.getInputStream()) : new BufferedInputStream(httpsURLConnection.getInputStream());
            try {
                String strD = d(gZIPInputStream);
                gZIPInputStream.close();
                return strD;
            } finally {
            }
        } catch (Exception e10) {
            HSLogger.e("HttpTransprt", "Error reading network response stream", e10);
            throw e10;
        }
    }

    private String d(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        try {
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        inputStreamReader.close();
                        return sb2.toString();
                    }
                    sb2.append(line);
                } finally {
                }
            }
        } catch (Throwable th) {
            try {
                inputStreamReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private void e(HttpsURLConnection httpsURLConnection, HSRequest hSRequest) throws Exception {
        try {
            OutputStream outputStream = httpsURLConnection.getOutputStream();
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, "UTF-8"));
                try {
                    bufferedWriter.write(hSRequest.getBody());
                    bufferedWriter.flush();
                    outputStream.flush();
                    bufferedWriter.close();
                    outputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (Exception e10) {
            HSLogger.e("HttpTransprt", "Error in writing to connection", e10);
            throw e10;
        }
    }

    HttpsURLConnection a(String str) {
        return (HttpsURLConnection) new URL(str).openConnection();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x022e A[Catch: Exception -> 0x0229, TRY_LEAVE, TryCatch #2 {Exception -> 0x0229, blocks: (B:97:0x0205, B:101:0x022e), top: B:105:0x0205 }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[SYNTHETIC] */
    @Override // com.helpshift.network.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.helpshift.network.i makeRequest(com.helpshift.network.HSRequest r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.helpshift.network.f.makeRequest(com.helpshift.network.HSRequest):com.helpshift.network.i");
    }
}

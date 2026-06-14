package io.didomi.sdk;

import com.ironsource.C3411b4;
import com.ironsource.D5;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class z7 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f68580b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final wk f68581a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public z7(@NotNull wk userAgentRepository) {
        Intrinsics.checkNotNullParameter(userAgentRepository, "userAgentRepository");
        this.f68581a = userAgentRepository;
    }

    private final void b(b8 b8Var, String str) {
        if (b8Var instanceof c8) {
            ((c8) b8Var).a(str);
        } else if (b8Var instanceof a8) {
            b((a8) b8Var, str);
        }
    }

    public void a(@NotNull String urlString, @NotNull b8 listener, int i10, long j10) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Intrinsics.checkNotNullParameter(listener, "listener");
        a("GET", urlString, null, listener, i10, j10);
    }

    public static /* synthetic */ void a(z7 z7Var, String str, String str2, b8 b8Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doPostCall");
        }
        if ((i11 & 8) != 0) {
            i10 = 30000;
        }
        z7Var.a(str, str2, b8Var, i10);
    }

    private final void b(a8 a8Var, String str) {
        try {
            if (kotlin.text.j.isBlank(str)) {
                a8Var.a(new JSONObject());
            } else if (kotlin.text.j.startsWith$default(str, C3411b4.j.f36700d, false, 2, (Object) null) && kotlin.text.j.endsWith$default(str, C3411b4.j.f36702e, false, 2, (Object) null)) {
                JSONObject[] jSONObjectArrA = a9.a(new JSONArray(str));
                a8Var.a((JSONObject[]) Arrays.copyOf(jSONObjectArrA, jSONObjectArrA.length));
            } else {
                a8Var.a(new JSONObject(str));
            }
        } catch (Exception e10) {
            Log.e("Cannot parse JSON response", e10);
            a8Var.a(new JSONObject());
        }
    }

    public void a(@NotNull String urlString, @NotNull String content, @NotNull b8 listener, int i10) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(listener, "listener");
        byte[] bytes = content.getBytes(kotlin.text.c.f78271b);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        a(this, "POST", urlString, bytes, listener, i10, 0L, 32, null);
    }

    static /* synthetic */ void a(z7 z7Var, String str, String str2, byte[] bArr, b8 b8Var, int i10, long j10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doCall");
        }
        z7Var.a(str, str2, bArr, b8Var, (i11 & 16) != 0 ? 30000 : i10, (i11 & 32) != 0 ? 0L : j10);
    }

    private final void a(String str, String str2, byte[] bArr, b8 b8Var, int i10, long j10) {
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str2).openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                Log.e$default("Invalid connection type: " + uRLConnectionOpenConnection, null, 2, null);
                a(b8Var, (String) null);
                return;
            }
            ((HttpURLConnection) uRLConnectionOpenConnection).setConnectTimeout(i10);
            ((HttpURLConnection) uRLConnectionOpenConnection).setReadTimeout(i10);
            ((HttpURLConnection) uRLConnectionOpenConnection).setRequestMethod(str);
            uRLConnectionOpenConnection.setRequestProperty("User-agent", this.f68581a.a());
            uRLConnectionOpenConnection.setRequestProperty("Content-Type", D5.L);
            if (j10 > 0) {
                uRLConnectionOpenConnection.setRequestProperty("If-Modified-Since", d2.f65521a.a(j10));
            }
            if (Intrinsics.areEqual(str, "POST") && bArr != null) {
                a(uRLConnectionOpenConnection, bArr);
            }
            BufferedReader bufferedReaderA = a((HttpURLConnection) uRLConnectionOpenConnection);
            if (bufferedReaderA == null) {
                a(b8Var, (String) null);
                return;
            }
            try {
                String text = TextStreamsKt.readText(bufferedReaderA);
                CloseableKt.closeFinally(bufferedReaderA, null);
                int responseCode = ((HttpURLConnection) uRLConnectionOpenConnection).getResponseCode();
                if (200 <= responseCode && responseCode < 400) {
                    b(b8Var, text);
                } else {
                    a(b8Var, text);
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(bufferedReaderA, th);
                    throw th2;
                }
            }
        } catch (MalformedURLException e10) {
            Log.e("URL is malformed", e10);
            a(b8Var, (String) null);
        } catch (IOException e11) {
            Log.e("Error opening HTTP connection to " + str2 + " (timeout: " + i10 + ")", e11);
            a(b8Var, (String) null);
        } catch (Exception e12) {
            Log.e("Error sending the HTTP request", e12);
            a(b8Var, (String) null);
        }
    }

    private final void a(URLConnection uRLConnection, byte[] bArr) throws IOException {
        uRLConnection.setDoOutput(true);
        OutputStream outputStream = uRLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.flush();
        outputStream.close();
    }

    private final void a(b8 b8Var, String str) {
        if (!(b8Var instanceof c8)) {
            if (b8Var instanceof a8) {
                a((a8) b8Var, str);
            }
        } else {
            c8 c8Var = (c8) b8Var;
            if (str == null) {
                str = "Unknown error";
            }
            c8Var.b(str);
        }
    }

    private final void a(a8 a8Var, String str) {
        if (str != null && !kotlin.text.j.isBlank(str)) {
            try {
                a8Var.a(new JSONObject(str));
                return;
            } catch (Exception e10) {
                Log.e("Cannot parse JSON error response", e10);
                a8Var.a((JSONObject) null);
                return;
            }
        }
        a8Var.a((JSONObject) null);
    }

    private final BufferedReader a(HttpURLConnection httpURLConnection) {
        try {
            int responseCode = httpURLConnection.getResponseCode();
            if (200 <= responseCode && responseCode < 400) {
                InputStream inputStream = httpURLConnection.getInputStream();
                Intrinsics.checkNotNullExpressionValue(inputStream, "getInputStream(...)");
                return new BufferedReader(new InputStreamReader(inputStream, kotlin.text.c.f78271b), 8192);
            }
            InputStream errorStream = httpURLConnection.getErrorStream();
            Intrinsics.checkNotNullExpressionValue(errorStream, "getErrorStream(...)");
            return new BufferedReader(new InputStreamReader(errorStream, kotlin.text.c.f78271b), 8192);
        } catch (IOException e10) {
            Log.e("Error opening HTTP connection to " + httpURLConnection.getURL() + " (timeouts: " + httpURLConnection.getConnectTimeout() + " / " + httpURLConnection.getReadTimeout() + ")", e10);
            return null;
        }
    }
}

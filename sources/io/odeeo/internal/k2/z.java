package io.odeeo.internal.k2;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.io.BufferedInputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f72933a = new a(null);

    public static final class a {
        public a() {
        }

        public final void addHeaders(@NotNull HttpsURLConnection conn, @NotNull Map<String, String> headers) {
            Intrinsics.checkNotNullParameter(conn, "conn");
            Intrinsics.checkNotNullParameter(headers, "headers");
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                conn.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }

        @Nullable
        public final Drawable loadImage$odeeoSdk_release(@Nullable URL url) {
            if (url == null) {
                return null;
            }
            try {
                URLConnection uRLConnectionOpenConnection = url.openConnection();
                if (uRLConnectionOpenConnection == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setDoInput(true);
                httpURLConnection.connect();
                BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                bufferedInputStream.mark(8);
                byte[] bArr = new byte[3];
                bufferedInputStream.read(bArr, 0, 3);
                bufferedInputStream.reset();
                Drawable aVar = (bArr[0] == ((byte) 71) && bArr[1] == ((byte) 73) && bArr[2] == ((byte) 70)) ? new pl.droidsonroids.gif.a(bufferedInputStream) : new BitmapDrawable(BitmapFactory.decodeStream(bufferedInputStream));
                httpURLConnection.disconnect();
                return aVar;
            } catch (Exception e10) {
                e10.printStackTrace();
                return null;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }
}

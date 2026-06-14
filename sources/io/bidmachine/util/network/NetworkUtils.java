package io.bidmachine.util.network;

import android.net.Uri;
import androidx.annotation.WorkerThread;
import java.net.HttpURLConnection;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class NetworkUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NetworkUtils f64984a = new NetworkUtils();

    private NetworkUtils() {
    }

    @NotNull
    public static final String appendQueryParameters(@NotNull String url, @NotNull Map<String, String> queryParameters) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(queryParameters, "queryParameters");
        if (queryParameters.isEmpty()) {
            return url;
        }
        Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
        for (Map.Entry<String, String> entry : queryParameters.entrySet()) {
            builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "parse(url).buildUpon().a…     }.build().toString()");
        return string;
    }

    public static final void disconnectSafely(@Nullable HttpURLConnection httpURLConnection) {
        NetworkUtilsKt.disconnectSafely(httpURLConnection);
    }

    @WorkerThread
    @NotNull
    public static final String findEndpoint(@NotNull String urlString) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        return findEndpoint$default(urlString, 0, 2, null);
    }

    public static /* synthetic */ String findEndpoint$default(String str, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 500;
        }
        return findEndpoint(str, i10);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6 A[Catch: all -> 0x0036, Exception -> 0x00c8, TRY_LEAVE, TryCatch #2 {Exception -> 0x00c8, blocks: (B:23:0x006c, B:28:0x0089, B:35:0x009e, B:38:0x00a4, B:39:0x00a7, B:41:0x00b6), top: B:62:0x006c, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bd A[Catch: all -> 0x0036, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0036, blocks: (B:4:0x0022, B:7:0x002b, B:11:0x0039, B:13:0x0041, B:16:0x0049, B:18:0x0053, B:21:0x0061, B:23:0x006c, B:28:0x0089, B:35:0x009e, B:38:0x00a4, B:39:0x00a7, B:41:0x00b6, B:44:0x00bd, B:50:0x00cf, B:47:0x00c8, B:53:0x00d6), top: B:61:0x0022, inners: #2 }] */
    @androidx.annotation.WorkerThread
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String findEndpoint(@org.jetbrains.annotations.NotNull java.lang.String r12, int r13) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.util.network.NetworkUtils.findEndpoint(java.lang.String, int):java.lang.String");
    }
}

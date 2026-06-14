package io.bidmachine.rendering.utils;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import io.bidmachine.iab.mraid.j;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.rendering.internal.r;
import io.bidmachine.rendering.internal.w;
import io.bidmachine.rendering.utils.NetworkRequest;
import io.bidmachine.util.f;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import o9.a;
import o9.b;
import o9.c;
import o9.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class UrlHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UrlHandler f64710a = new UrlHandler();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final r f64711b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f64712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f64713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List f64714e;

    static {
        r rVar = new r();
        f64711b = rVar;
        j jVar = new j();
        w wVar = new w();
        c cVar = new c(jVar, rVar);
        f64712c = cVar;
        d dVar = new d(jVar, wVar);
        f64713d = dVar;
        f64714e = b0.listOf((Object[]) new b[]{cVar, dVar, new a()});
    }

    private UrlHandler() {
    }

    @VisibleForTesting
    public static /* synthetic */ void getSUPPORTED_DEEPLINK_PROCESSORS$annotations() {
    }

    public static final void openBrowser(@NotNull Context context, @NotNull Uri uri, @Nullable f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        f64711b.a(context, uri, fVar);
    }

    public static final void openCalendar(@NotNull Context context, @NotNull String url, @Nullable f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        f64712c.a(context, url, fVar);
    }

    public static final void openUrl(@NotNull Context context, @NotNull String url, @Nullable f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Uri url2 = parseUrl(url);
        for (b bVar : f64714e) {
            if (bVar.a(url2)) {
                bVar.a(context, url2, fVar);
                return;
            }
        }
        openBrowser(context, url2, fVar);
    }

    @NotNull
    public static final Uri parseUrl(@NotNull String url) {
        Uri validUri;
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        String scheme = uri.getScheme();
        if ((scheme == null || scheme.length() == 0) && !kotlin.text.j.startsWith$default(url, "/", false, 2, (Object) null) && (validUri = io.bidmachine.util.Utils.getValidUri(url)) != null) {
            String scheme2 = validUri.getScheme();
            if (scheme2 == null || scheme2.length() <= 0) {
                String string = validUri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "newUri.toString()");
                if (kotlin.text.j.startsWith$default(string, "/", false, 2, (Object) null)) {
                }
            }
            return validUri;
        }
        return uri;
    }

    public static final void storePicture(@NotNull Context context, @NotNull String url, @Nullable f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        f64713d.a(context, url, fVar);
    }

    public static final void track$bidmachine_android_sdk_bi_3_5_0(@Nullable String str) {
        String validUrl = io.bidmachine.util.Utils.getValidUrl(str);
        if (validUrl == null || validUrl.length() <= 0) {
            return;
        }
        new NetworkRequest.a(validUrl, NetworkRequest.Method.Get).setUserAgent(Rendering.getUserAgent()).send();
    }

    @NotNull
    public final List<b> getSUPPORTED_DEEPLINK_PROCESSORS() {
        return f64714e;
    }
}

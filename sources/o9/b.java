package o9;

import android.content.Context;
import android.net.Uri;
import io.bidmachine.rendering.utils.UrlHandler;
import io.bidmachine.util.f;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public interface b {
    void a(Context context, Uri uri, f fVar);

    default void a(Context context, String url, f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        a(context, UrlHandler.parseUrl(url), fVar);
    }

    boolean a(Uri uri);
}

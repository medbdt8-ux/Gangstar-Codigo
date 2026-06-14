package io.odeeo.internal.l1;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import androidx.webkit.ProxyConfig;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface b0 {

    public static final class a implements b0 {
        @Override // io.odeeo.internal.l1.b0
        public void launchUrl(@NotNull Activity activity, @NotNull String url) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(url, "url");
            if (url.length() > 0) {
                try {
                    Uri uri = Uri.parse(url);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                    boolean z10 = (uri.getScheme() == null || Intrinsics.areEqual(uri.getScheme(), ProxyConfig.MATCH_HTTP) || Intrinsics.areEqual(uri.getScheme(), "https")) ? false : true;
                    String scheme = uri.getScheme();
                    if (scheme == null || scheme.length() == 0) {
                        uri = Uri.parse(Intrinsics.stringPlus("http://", url));
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                    }
                    Intent intent = new Intent("android.intent.action.VIEW", uri);
                    if (!z10) {
                        intent.setFlags(268468224);
                    }
                    activity.startActivity(intent);
                } catch (ActivityNotFoundException unused) {
                }
            }
        }
    }

    void launchUrl(@NotNull Activity activity, @NotNull String str);
}

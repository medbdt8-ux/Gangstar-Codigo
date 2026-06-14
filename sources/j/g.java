package j;

import android.net.Uri;
import coil.request.Options;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements d {
    @Override // j.d
    @NotNull
    public Uri map(@NotNull String str, @NotNull Options options) {
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        return uri;
    }
}

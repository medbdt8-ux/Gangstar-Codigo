package i;

import android.net.Uri;
import coil.request.Options;
import coil.util.Utils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements b {
    @Override // i.b
    @NotNull
    public String key(@NotNull Uri uri, @NotNull Options options) {
        if (!Intrinsics.areEqual(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uri);
        sb2.append('-');
        sb2.append(Utils.getNightMode(options.getContext().getResources().getConfiguration()));
        return sb2.toString();
    }
}

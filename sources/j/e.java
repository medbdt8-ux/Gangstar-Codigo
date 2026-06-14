package j;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.annotation.DrawableRes;
import coil.request.Options;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements d {
    private final boolean a(int i10, Context context) {
        try {
            return context.getResources().getResourceEntryName(i10) != null;
        } catch (Resources.NotFoundException unused) {
            return false;
        }
    }

    @Override // j.d
    public /* bridge */ /* synthetic */ Object map(Object obj, Options options) {
        return map(((Number) obj).intValue(), options);
    }

    @Nullable
    public Uri map(@DrawableRes int i10, @NotNull Options options) {
        if (!a(i10, options.getContext())) {
            return null;
        }
        Uri uri = Uri.parse("android.resource://" + options.getContext().getPackageName() + '/' + i10);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        return uri;
    }
}

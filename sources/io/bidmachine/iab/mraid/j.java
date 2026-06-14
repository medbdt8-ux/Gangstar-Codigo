package io.bidmachine.iab.mraid;

import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f56647a = new w();

    @Nullable
    public e parseCalendarEvent(@NonNull String str) {
        try {
            return parseCalendarEvent(Uri.parse(str));
        } catch (Exception e10) {
            MraidLog.e("MraidNativeFeatureUrlParser", e10);
            return null;
        }
    }

    @Nullable
    public Uri parseStorePictureUri(@NonNull String str) {
        try {
            return parseStorePictureUri(Uri.parse(str));
        } catch (Exception e10) {
            MraidLog.e("MraidNativeFeatureUrlParser", e10);
            return null;
        }
    }

    @Nullable
    public e parseCalendarEvent(@NonNull Uri uri) {
        try {
            return this.f56647a.a(Uri.decode(uri.getQueryParameter("eventJson")));
        } catch (Exception e10) {
            MraidLog.e("MraidNativeFeatureUrlParser", e10);
            return null;
        }
    }

    @Nullable
    public Uri parseStorePictureUri(@NonNull Uri uri) {
        try {
            return Uri.parse(Uri.decode(uri.getQueryParameter("url")));
        } catch (Exception e10) {
            MraidLog.e("MraidNativeFeatureUrlParser", e10);
            return null;
        }
    }
}

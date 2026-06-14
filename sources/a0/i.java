package a0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.engine.s;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.util.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i implements s.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Option f3239b = Option.memory("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3240a;

    public i(Context context) {
        this.f3240a = context.getApplicationContext();
    }

    private Context a(Uri uri, String str) {
        if (str.equals(this.f3240a.getPackageName())) {
            return this.f3240a;
        }
        try {
            return this.f3240a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e10) {
            if (str.contains(this.f3240a.getPackageName())) {
                return this.f3240a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e10);
        }
    }

    private int b(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e10) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e10);
        }
    }

    private int c(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    private int d(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return c(context, uri);
        }
        if (pathSegments.size() == 1) {
            return b(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // s.e
    @Nullable
    public s decode(@NonNull Uri uri, int i10, int i11, @NonNull s.d dVar) {
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context contextA = a(uri, authority);
            int iD = d(contextA, uri);
            Resources.Theme theme = ((String) Preconditions.checkNotNull(authority)).equals(this.f3240a.getPackageName()) ? (Resources.Theme) dVar.get(f3239b) : null;
            return h.a(theme == null ? DrawableDecoderCompat.getDrawable(this.f3240a, contextA, iD) : DrawableDecoderCompat.getDrawable(this.f3240a, iD, theme));
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    @Override // s.e
    public boolean handles(@NonNull Uri uri, @NonNull s.d dVar) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }
}

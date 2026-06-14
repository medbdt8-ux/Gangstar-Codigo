package coil.fetch;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.fetch.h;
import coil.request.Options;
import coil.util.Contexts;
import coil.util.Utils;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f5570c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f5571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Options f5572b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements h.a {
        private final boolean a(Uri uri) {
            return Intrinsics.areEqual(uri.getScheme(), "android.resource");
        }

        @Override // coil.fetch.h.a
        @Nullable
        public h create(@NotNull Uri uri, @NotNull Options options, @NotNull ImageLoader imageLoader) {
            if (a(uri)) {
                return new j(uri, options);
            }
            return null;
        }
    }

    public j(@NotNull Uri uri, @NotNull Options options) {
        this.f5571a = uri;
        this.f5572b = options;
    }

    private final Void a(Uri uri) {
        throw new IllegalStateException("Invalid android.resource URI: " + uri);
    }

    @Override // coil.fetch.h
    @Nullable
    public Object fetch(@NotNull jc.c<? super g> cVar) {
        Integer intOrNull;
        String authority = this.f5571a.getAuthority();
        if (authority != null) {
            if (kotlin.text.j.isBlank(authority)) {
                authority = null;
            }
            if (authority != null) {
                String str = (String) b0.lastOrNull((List) this.f5571a.getPathSegments());
                if (str == null || (intOrNull = kotlin.text.j.toIntOrNull(str)) == null) {
                    a(this.f5571a);
                    throw new KotlinNothingValueException();
                }
                int iIntValue = intOrNull.intValue();
                Context context = this.f5572b.getContext();
                Resources resources = Intrinsics.areEqual(authority, context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String mimeTypeFromUrl = Utils.getMimeTypeFromUrl(MimeTypeMap.getSingleton(), charSequence.subSequence(kotlin.text.j.lastIndexOf$default(charSequence, '/', 0, false, 6, (Object) null), charSequence.length()).toString());
                if (!Intrinsics.areEqual(mimeTypeFromUrl, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    return new SourceResult(ImageSources.create(Okio.buffer(Okio.source(resources.openRawResource(iIntValue, typedValue2))), context, new coil.decode.i(authority, iIntValue, typedValue2.density)), mimeTypeFromUrl, DataSource.DISK);
                }
                Drawable drawableCompat = Intrinsics.areEqual(authority, context.getPackageName()) ? Contexts.getDrawableCompat(context, iIntValue) : Contexts.getXmlDrawableCompat(context, resources, iIntValue);
                boolean zIsVector = Utils.isVector(drawableCompat);
                if (zIsVector) {
                    drawableCompat = new BitmapDrawable(context.getResources(), coil.util.b.f5853a.convertToBitmap(drawableCompat, this.f5572b.getConfig(), this.f5572b.getSize(), this.f5572b.getScale(), this.f5572b.getAllowInexactSize()));
                }
                return new DrawableResult(drawableCompat, zIsVector, DataSource.DISK);
            }
        }
        a(this.f5571a);
        throw new KotlinNothingValueException();
    }
}

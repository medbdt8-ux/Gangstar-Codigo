package coil.fetch;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.VisibleForTesting;
import coil.ImageLoader;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.fetch.h;
import coil.request.Options;
import coil.size.a;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f5565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Options f5566b;

    public static final class a implements h.a {
        private final boolean a(Uri uri) {
            return Intrinsics.areEqual(uri.getScheme(), "content");
        }

        @Override // coil.fetch.h.a
        @Nullable
        public h create(@NotNull Uri uri, @NotNull Options options, @NotNull ImageLoader imageLoader) {
            if (a(uri)) {
                return new e(uri, options);
            }
            return null;
        }
    }

    public e(@NotNull Uri uri, @NotNull Options options) {
        this.f5565a = uri;
        this.f5566b = options;
    }

    private final Bundle a() {
        coil.size.a width = this.f5566b.getSize().getWidth();
        a.C0125a c0125a = width instanceof a.C0125a ? (a.C0125a) width : null;
        if (c0125a == null) {
            return null;
        }
        int i10 = c0125a.f5820a;
        coil.size.a height = this.f5566b.getSize().getHeight();
        a.C0125a c0125a2 = height instanceof a.C0125a ? (a.C0125a) height : null;
        if (c0125a2 == null) {
            return null;
        }
        int i11 = c0125a2.f5820a;
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("android.content.extra.SIZE", new Point(i10, i11));
        return bundle;
    }

    @Override // coil.fetch.h
    @Nullable
    public Object fetch(@NotNull jc.c<? super g> cVar) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        ContentResolver contentResolver = this.f5566b.getContext().getContentResolver();
        if (isContactPhotoUri$coil_base_release(this.f5565a)) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(this.f5565a, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor != null ? assetFileDescriptorOpenAssetFileDescriptor.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a contact photo associated with '" + this.f5565a + "'.").toString());
            }
        } else if (Build.VERSION.SDK_INT < 29 || !isMusicThumbnailUri$coil_base_release(this.f5565a)) {
            inputStreamOpenInputStream = contentResolver.openInputStream(this.f5565a);
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to open '" + this.f5565a + "'.").toString());
            }
        } else {
            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(this.f5565a, "image/*", a(), null);
            inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile != null ? assetFileDescriptorOpenTypedAssetFile.createInputStream() : null;
            if (inputStreamOpenInputStream == null) {
                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + this.f5565a + "'.").toString());
            }
        }
        return new SourceResult(ImageSources.create(Okio.buffer(Okio.source(inputStreamOpenInputStream)), this.f5566b.getContext(), new coil.decode.c(this.f5565a)), contentResolver.getType(this.f5565a), DataSource.DISK);
    }

    @VisibleForTesting
    public final boolean isContactPhotoUri$coil_base_release(@NotNull Uri uri) {
        return Intrinsics.areEqual(uri.getAuthority(), "com.android.contacts") && Intrinsics.areEqual(uri.getLastPathSegment(), "display_photo");
    }

    @VisibleForTesting
    public final boolean isMusicThumbnailUri$coil_base_release(@NotNull Uri uri) {
        List<String> pathSegments;
        int size;
        return Intrinsics.areEqual(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && Intrinsics.areEqual(pathSegments.get(size + (-3)), "audio") && Intrinsics.areEqual(pathSegments.get(size + (-2)), "albums");
    }
}

package coil.fetch;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import coil.ImageLoader;
import coil.decode.AssetMetadata;
import coil.decode.DataSource;
import coil.decode.ImageSources;
import coil.fetch.h;
import coil.request.Options;
import coil.util.Utils;
import kotlin.collections.b0;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f5559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Options f5560b;

    /* JADX INFO: renamed from: coil.fetch.a$a, reason: collision with other inner class name */
    public static final class C0123a implements h.a {
        @Override // coil.fetch.h.a
        @Nullable
        public h create(@NotNull Uri uri, @NotNull Options options, @NotNull ImageLoader imageLoader) {
            if (Utils.isAssetUri(uri)) {
                return new a(uri, options);
            }
            return null;
        }
    }

    public a(@NotNull Uri uri, @NotNull Options options) {
        this.f5559a = uri;
        this.f5560b = options;
    }

    @Override // coil.fetch.h
    @Nullable
    public Object fetch(@NotNull jc.c<? super g> cVar) {
        String strJoinToString$default = b0.joinToString$default(b0.drop(this.f5559a.getPathSegments(), 1), "/", null, null, 0, null, null, 62, null);
        return new SourceResult(ImageSources.create(Okio.buffer(Okio.source(this.f5560b.getContext().getAssets().open(strJoinToString$default))), this.f5560b.getContext(), new AssetMetadata(strJoinToString$default)), Utils.getMimeTypeFromUrl(MimeTypeMap.getSingleton(), strJoinToString$default), DataSource.DISK);
    }
}

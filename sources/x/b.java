package x;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.load.data.mediastore.ThumbFetcher;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.load.model.j;

/* JADX INFO: loaded from: classes.dex */
public class b implements com.bumptech.glide.load.model.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f83179a;

    public b(Context context) {
        this.f83179a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Uri uri, int i10, int i11, @NonNull s.d dVar) {
        if (MediaStoreUtil.isThumbnailSize(i10, i11)) {
            return new g.a(new i0.a(uri), ThumbFetcher.buildImageFetcher(this.f83179a, uri));
        }
        return null;
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Uri uri) {
        return MediaStoreUtil.isMediaStoreImageUri(uri);
    }

    public static class a implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f83180a;

        public a(Context context) {
            this.f83180a = context;
        }

        @Override // w.g
        @NonNull
        public com.bumptech.glide.load.model.g build(j jVar) {
            return new b(this.f83180a);
        }

        @Override // w.g
        public void teardown() {
        }
    }
}

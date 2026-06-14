package x;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.load.data.mediastore.ThumbFetcher;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.load.model.j;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.bumptech.glide.load.model.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f83181a;

    public c(Context context) {
        this.f83181a = context.getApplicationContext();
    }

    private boolean a(s.d dVar) {
        Long l10 = (Long) dVar.get(VideoDecoder.f10996d);
        return l10 != null && l10.longValue() == -1;
    }

    @Override // com.bumptech.glide.load.model.g
    @Nullable
    public g.a buildLoadData(@NonNull Uri uri, int i10, int i11, @NonNull s.d dVar) {
        if (MediaStoreUtil.isThumbnailSize(i10, i11) && a(dVar)) {
            return new g.a(new i0.a(uri), ThumbFetcher.buildVideoFetcher(this.f83181a, uri));
        }
        return null;
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Uri uri) {
        return MediaStoreUtil.isMediaStoreVideoUri(uri);
    }

    public static class a implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f83182a;

        public a(Context context) {
            this.f83182a = context;
        }

        @Override // w.g
        @NonNull
        public com.bumptech.glide.load.model.g build(j jVar) {
            return new c(this.f83182a);
        }

        @Override // w.g
        public void teardown() {
        }
    }
}

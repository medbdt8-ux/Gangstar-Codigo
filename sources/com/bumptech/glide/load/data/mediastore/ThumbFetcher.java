package com.bumptech.glide.load.data.mediastore;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.g;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class ThumbFetcher implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Uri f10592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f10593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f10594c;

    static class a implements com.bumptech.glide.load.data.mediastore.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f10595b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f10596a;

        a(ContentResolver contentResolver) {
            this.f10596a = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.b
        public Cursor query(Uri uri) {
            return this.f10596a.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f10595b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    static class b implements com.bumptech.glide.load.data.mediastore.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String[] f10597b = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContentResolver f10598a;

        b(ContentResolver contentResolver) {
            this.f10598a = contentResolver;
        }

        @Override // com.bumptech.glide.load.data.mediastore.b
        public Cursor query(Uri uri) {
            return this.f10598a.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f10597b, "kind = 1 AND video_id = ?", new String[]{uri.getLastPathSegment()}, null);
        }
    }

    ThumbFetcher(Uri uri, c cVar) {
        this.f10592a = uri;
        this.f10593b = cVar;
    }

    private static ThumbFetcher a(Context context, Uri uri, com.bumptech.glide.load.data.mediastore.b bVar) {
        return new ThumbFetcher(uri, new c(Glide.get(context).getRegistry().getImageHeaderParsers(), bVar, Glide.get(context).getArrayPool(), context.getContentResolver()));
    }

    private InputStream b() throws Throwable {
        InputStream inputStreamOpen = this.f10593b.open(this.f10592a);
        int iA = inputStreamOpen != null ? this.f10593b.a(this.f10592a) : -1;
        return iA != -1 ? new g(inputStreamOpen, iA) : inputStreamOpen;
    }

    public static ThumbFetcher buildImageFetcher(Context context, Uri uri) {
        return a(context, uri, new a(context.getContentResolver()));
    }

    public static ThumbFetcher buildVideoFetcher(Context context, Uri uri) {
        return a(context, uri, new b(context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
    }

    @Override // com.bumptech.glide.load.data.d
    public void cleanup() {
        InputStream inputStream = this.f10594c;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public Class<InputStream> getDataClass() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    @NonNull
    public DataSource getDataSource() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public void loadData(@NonNull Priority priority, @NonNull d.a aVar) throws Throwable {
        try {
            InputStream inputStreamB = b();
            this.f10594c = inputStreamB;
            aVar.onDataReady(inputStreamB);
        } catch (FileNotFoundException e10) {
            if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e10);
            }
            aVar.onLoadFailed(e10);
        }
    }
}

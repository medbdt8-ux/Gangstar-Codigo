package com.bumptech.glide.load.model;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.load.model.g;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10904a;

    public static final class a implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10905a;

        public a(Context context) {
            this.f10905a = context;
        }

        @Override // w.g
        @NonNull
        public g build(j jVar) {
            return new f(this.f10905a);
        }

        @Override // w.g
        public void teardown() {
        }
    }

    private static class b implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String[] f10906c = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f10907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Uri f10908b;

        b(Context context, Uri uri) {
            this.f10907a = context;
            this.f10908b = uri;
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cleanup() {
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<File> getDataClass() {
            return File.class;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void loadData(@NonNull Priority priority, @NonNull d.a aVar) {
            Cursor cursorQuery = this.f10907a.getContentResolver().query(this.f10908b, f10906c, null, null, null);
            if (cursorQuery != null) {
                try {
                    string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                } finally {
                    cursorQuery.close();
                }
            }
            if (!TextUtils.isEmpty(string)) {
                aVar.onDataReady(new File(string));
                return;
            }
            aVar.onLoadFailed(new FileNotFoundException("Failed to find file path for: " + this.f10908b));
        }
    }

    public f(Context context) {
        this.f10904a = context;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Uri uri, int i10, int i11, @NonNull s.d dVar) {
        return new g.a(new i0.a(uri), new b(this.f10904a, uri));
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Uri uri) {
        return MediaStoreUtil.isMediaStoreUri(uri);
    }
}

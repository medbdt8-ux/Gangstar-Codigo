package x;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.data.d;
import com.bumptech.glide.load.data.mediastore.MediaStoreUtil;
import com.bumptech.glide.load.model.g;
import com.bumptech.glide.load.model.j;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.bumptech.glide.load.model.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f83183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.model.g f83184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.load.model.g f83185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f83186d;

    public static final class b extends a {
        public b(Context context) {
            super(context, ParcelFileDescriptor.class);
        }
    }

    public static final class c extends a {
        public c(Context context) {
            super(context, InputStream.class);
        }
    }

    /* JADX INFO: renamed from: x.d$d, reason: collision with other inner class name */
    private static final class C1131d implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String[] f83189l = {"_data"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f83190a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.load.model.g f83191b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.bumptech.glide.load.model.g f83192c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Uri f83193e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f83194f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f83195g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final s.d f83196h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Class f83197i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private volatile boolean f83198j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private volatile com.bumptech.glide.load.data.d f83199k;

        C1131d(Context context, com.bumptech.glide.load.model.g gVar, com.bumptech.glide.load.model.g gVar2, Uri uri, int i10, int i11, s.d dVar, Class cls) {
            this.f83190a = context.getApplicationContext();
            this.f83191b = gVar;
            this.f83192c = gVar2;
            this.f83193e = uri;
            this.f83194f = i10;
            this.f83195g = i11;
            this.f83196h = dVar;
            this.f83197i = cls;
        }

        private g.a a() {
            if (Environment.isExternalStorageLegacy()) {
                return this.f83191b.buildLoadData(d(this.f83193e), this.f83194f, this.f83195g, this.f83196h);
            }
            return this.f83192c.buildLoadData(c() ? MediaStore.setRequireOriginal(this.f83193e) : this.f83193e, this.f83194f, this.f83195g, this.f83196h);
        }

        private com.bumptech.glide.load.data.d b() {
            g.a aVarA = a();
            if (aVarA != null) {
                return aVarA.f10911c;
            }
            return null;
        }

        private boolean c() {
            return this.f83190a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
        }

        private File d(Uri uri) {
            Cursor cursor = null;
            try {
                Cursor cursorQuery = this.f83190a.getContentResolver().query(uri, f83189l, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw new FileNotFoundException("Failed to media store entry for: " + uri);
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string)) {
                    File file = new File(string);
                    cursorQuery.close();
                    return file;
                }
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
            this.f83198j = true;
            com.bumptech.glide.load.data.d dVar = this.f83199k;
            if (dVar != null) {
                dVar.cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        public void cleanup() {
            com.bumptech.glide.load.data.d dVar = this.f83199k;
            if (dVar != null) {
                dVar.cleanup();
            }
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public Class<Object> getDataClass() {
            return this.f83197i;
        }

        @Override // com.bumptech.glide.load.data.d
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void loadData(@NonNull Priority priority, @NonNull d.a aVar) {
            try {
                com.bumptech.glide.load.data.d dVarB = b();
                if (dVarB == null) {
                    aVar.onLoadFailed(new IllegalArgumentException("Failed to build fetcher for: " + this.f83193e));
                    return;
                }
                this.f83199k = dVarB;
                if (this.f83198j) {
                    cancel();
                } else {
                    dVarB.loadData(priority, aVar);
                }
            } catch (FileNotFoundException e10) {
                aVar.onLoadFailed(e10);
            }
        }
    }

    d(Context context, com.bumptech.glide.load.model.g gVar, com.bumptech.glide.load.model.g gVar2, Class cls) {
        this.f83183a = context.getApplicationContext();
        this.f83184b = gVar;
        this.f83185c = gVar2;
        this.f83186d = cls;
    }

    @Override // com.bumptech.glide.load.model.g
    public g.a buildLoadData(@NonNull Uri uri, int i10, int i11, @NonNull s.d dVar) {
        return new g.a(new i0.a(uri), new C1131d(this.f83183a, this.f83184b, this.f83185c, uri, i10, i11, dVar, this.f83186d));
    }

    @Override // com.bumptech.glide.load.model.g
    public boolean handles(@NonNull Uri uri) {
        return Build.VERSION.SDK_INT >= 29 && MediaStoreUtil.isMediaStoreUri(uri);
    }

    private static abstract class a implements w.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f83187a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class f83188b;

        a(Context context, Class cls) {
            this.f83187a = context;
            this.f83188b = cls;
        }

        @Override // w.g
        @NonNull
        public final com.bumptech.glide.load.model.g build(@NonNull j jVar) {
            return new d(this.f83187a, jVar.build(File.class, this.f83188b), jVar.build(Uri.class, this.f83188b), this.f83188b);
        }

        @Override // w.g
        public final void teardown() {
        }
    }
}

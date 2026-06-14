package androidx.media3.datasource;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BitmapLoader;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.datasource.DataSource;
import androidx.media3.datasource.DefaultDataSource;
import com.google.common.base.Suppliers;
import com.google.common.base.k;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.k0;
import com.google.common.util.concurrent.m0;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class DataSourceBitmapLoader implements BitmapLoader {
    public static final k DEFAULT_EXECUTOR_SERVICE = Suppliers.memoize(new k() { // from class: androidx.media3.datasource.a
        @Override // com.google.common.base.k
        public final Object get() {
            return DataSourceBitmapLoader.lambda$static$0();
        }
    });
    private final DataSource.Factory dataSourceFactory;
    private final m0 listeningExecutorService;

    public DataSourceBitmapLoader(Context context) {
        this((m0) Assertions.checkStateNotNull((m0) DEFAULT_EXECUTOR_SERVICE.get()), new DefaultDataSource.Factory(context));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bitmap decode(byte[] bArr) {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        Assertions.checkArgument(bitmapDecodeByteArray != null, "Could not decode image data");
        return bitmapDecodeByteArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bitmap lambda$loadBitmap$2(Uri uri) throws Exception {
        return load(this.dataSourceFactory.createDataSource(), uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ m0 lambda$static$0() {
        return MoreExecutors.listeningDecorator(Executors.newSingleThreadExecutor());
    }

    private static Bitmap load(DataSource dataSource, Uri uri) throws IOException {
        dataSource.open(new DataSpec(uri));
        return decode(DataSourceUtil.readToEnd(dataSource));
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public k0 decodeBitmap(final byte[] bArr) {
        return this.listeningExecutorService.submit(new Callable() { // from class: androidx.media3.datasource.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return DataSourceBitmapLoader.decode(bArr);
            }
        });
    }

    @Override // androidx.media3.common.util.BitmapLoader
    public k0 loadBitmap(final Uri uri) {
        return this.listeningExecutorService.submit(new Callable() { // from class: androidx.media3.datasource.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f3899a.lambda$loadBitmap$2(uri);
            }
        });
    }

    public DataSourceBitmapLoader(m0 m0Var, DataSource.Factory factory) {
        this.listeningExecutorService = m0Var;
        this.dataSourceFactory = factory;
    }
}

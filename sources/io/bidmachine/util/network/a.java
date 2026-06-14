package io.bidmachine.util.network;

import android.content.Context;
import io.bidmachine.util.UtilsKt;
import io.bidmachine.util.file.FileUtilsKt;
import java.io.File;
import java.io.InputStream;
import java.net.URLConnection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f64989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f64990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f64991c;

    public a(@NotNull Context context, @NotNull File file, @Nullable File file2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
        this.f64989a = file;
        this.f64990b = file2;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f64991c = applicationContext;
    }

    @Override // io.bidmachine.util.network.f
    @NotNull
    public File process(@NotNull URLConnection urlConnection) throws Throwable {
        Intrinsics.checkNotNullParameter(urlConnection, "urlConnection");
        File cacheDir = this.f64990b;
        if (cacheDir == null) {
            cacheDir = this.f64991c.getCacheDir();
        }
        if (cacheDir == null) {
            throw new IllegalStateException("Can't create temp file, temp dir is null");
        }
        cacheDir.mkdirs();
        if (!cacheDir.exists()) {
            throw new IllegalStateException(("Can't create temp dir " + cacheDir.getPath()).toString());
        }
        File fileCreateTempFile$default = FileUtilsKt.createTempFile$default(cacheDir, null, 1, null);
        long contentLength = urlConnection.getContentLength();
        try {
            InputStream inputStream = urlConnection.getInputStream();
            Intrinsics.checkNotNullExpressionValue(inputStream, "urlConnection.getInputStream()");
            if (UtilsKt.readIntoFile(inputStream, fileCreateTempFile$default) != contentLength) {
                throw new IllegalStateException("The downloaded file size does not match the stated size");
            }
            File parentFile = this.f64989a.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            File parentFile2 = this.f64989a.getParentFile();
            if (parentFile2 != null && parentFile2.exists()) {
                if (!fileCreateTempFile$default.renameTo(this.f64989a) && !FileUtilsKt.hasContent(this.f64989a)) {
                    throw new IllegalStateException("Can't rename temp file");
                }
                return this.f64989a;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can't create target file dir ");
            File parentFile3 = this.f64989a.getParentFile();
            sb2.append(parentFile3 != null ? parentFile3.getPath() : null);
            throw new IllegalStateException(sb2.toString().toString());
        } catch (Throwable th) {
            FileUtilsKt.deleteFile(fileCreateTempFile$default);
            throw th;
        }
    }

    public /* synthetic */ a(Context context, File file, File file2, int i10, l lVar) {
        this(context, file, (i10 & 4) != 0 ? null : file2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(@NotNull Context context, @NotNull File file) {
        this(context, file, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(file, "file");
    }
}

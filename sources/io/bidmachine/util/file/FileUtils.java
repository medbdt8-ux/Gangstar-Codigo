package io.bidmachine.util.file;

import android.content.Context;
import android.net.Uri;
import com.ironsource.C3445d4;
import io.bidmachine.util.Utils;
import io.bidmachine.util.UtilsKt;
import java.io.File;
import java.math.BigInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class FileUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FileUtils f64922a = new FileUtils();

    private FileUtils() {
    }

    public static final boolean canUseExternalFilesDir() {
        return Utils.isExternalMemoryAvailable();
    }

    @NotNull
    public static final File createFile(@Nullable File file, @NotNull String childPathname) {
        Intrinsics.checkNotNullParameter(childPathname, "childPathname");
        return FileUtilsKt.createFile(file, childPathname);
    }

    @Nullable
    public static final File createFileByUrl(@Nullable File file, @NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return FileUtilsKt.createFileByUrl(file, url);
    }

    @Nullable
    public static final File createSubDir(@Nullable File file, @NotNull String childPathname) {
        Intrinsics.checkNotNullParameter(childPathname, "childPathname");
        return FileUtilsKt.createSubDir(file, childPathname);
    }

    @NotNull
    public static final File createTempFile(@Nullable File file) {
        return createTempFile(file, C3445d4.D);
    }

    public static /* synthetic */ File createTempFile$default(File file, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = C3445d4.D;
        }
        return createTempFile(file, str);
    }

    public static final boolean deleteFile(@Nullable File file) {
        return FileUtilsKt.deleteFile(file);
    }

    @Nullable
    public static final String generateFileName(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        byte[] bytes = url.getBytes(c.f78271b);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrApplyMD5 = UtilsKt.applyMD5(bytes);
        if (bArrApplyMD5 == null) {
            return null;
        }
        return new BigInteger(bArrApplyMD5).abs().toString(36);
    }

    @Nullable
    public static final File getExternalDir(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return FileUtilsKt.getExternalDir(context);
    }

    @Nullable
    public static final File getExternalDirDirty(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return FileUtilsKt.getExternalDirDirty(context);
    }

    public static final boolean hasContent(@Nullable File file) {
        return FileUtilsKt.hasContent(file);
    }

    @Nullable
    public static final String readSafely(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return FileUtilsKt.readSafely(file);
    }

    public static final boolean renameToSafely(@NotNull File from, @NotNull File to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        return FileUtilsKt.renameToSafely(from, to);
    }

    public static final boolean startWith(@NotNull File file, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return FileUtilsKt.startWith(file, prefix);
    }

    @NotNull
    public static final Uri toUri(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return FileUtilsKt.toUri(file);
    }

    @Nullable
    public static final Uri toUriSafely(@Nullable File file) {
        return FileUtilsKt.toUriSafely(file);
    }

    public static final boolean writeSafely(@NotNull File file, @NotNull String text) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(text, "text");
        return FileUtilsKt.writeSafely(file, text);
    }

    @NotNull
    public static final File createTempFile(@Nullable File file, @NotNull String tempFilePrefix) {
        Intrinsics.checkNotNullParameter(tempFilePrefix, "tempFilePrefix");
        return FileUtilsKt.createTempFile(file, tempFilePrefix);
    }
}

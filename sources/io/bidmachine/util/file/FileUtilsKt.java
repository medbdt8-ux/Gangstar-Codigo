package io.bidmachine.util.file;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import com.ironsource.C3445d4;
import java.io.File;
import kotlin.io.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class FileUtilsKt {
    @NotNull
    public static final File createFile(@Nullable File file, @NotNull String childPathname) {
        Intrinsics.checkNotNullParameter(childPathname, "childPathname");
        return new File(file, childPathname);
    }

    @Nullable
    public static final File createFileByUrl(@Nullable File file, @NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strGenerateFileName = FileUtils.generateFileName(url);
        if (strGenerateFileName != null) {
            return createFile(file, strGenerateFileName);
        }
        return null;
    }

    @Nullable
    public static final File createSubDir(@Nullable File file, @NotNull String childPathname) {
        Intrinsics.checkNotNullParameter(childPathname, "childPathname");
        File fileCreateFile = createFile(file, childPathname);
        if (existsSafely(fileCreateFile) || fileCreateFile.mkdirs()) {
            return fileCreateFile;
        }
        return null;
    }

    @NotNull
    public static final File createTempFile(@Nullable File file, @NotNull String tempFilePrefix) {
        Intrinsics.checkNotNullParameter(tempFilePrefix, "tempFilePrefix");
        return createFile(file, tempFilePrefix + System.nanoTime());
    }

    public static /* synthetic */ File createTempFile$default(File file, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = C3445d4.D;
        }
        return createTempFile(file, str);
    }

    public static final void deleteChildFiles(@Nullable File file, @NotNull l canDelete) {
        Intrinsics.checkNotNullParameter(canDelete, "canDelete");
        if (file == null || !existsSafely(file)) {
            return;
        }
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles()");
                for (File file2 : fileArrListFiles) {
                    if (file2 != null && ((Boolean) canDelete.invoke(file2)).booleanValue()) {
                        deleteFile(file2);
                    }
                }
                m mVar = m.f77947a;
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void deleteChildFiles$default(File file, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = new l() { // from class: io.bidmachine.util.file.FileUtilsKt.deleteChildFiles.1
                @Override // oc.l
                @NotNull
                public final Boolean invoke(@NotNull File it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return Boolean.TRUE;
                }
            };
        }
        deleteChildFiles(file, lVar);
    }

    public static final boolean deleteFile(@Nullable File file) {
        Boolean boolValueOf;
        File[] fileArrListFiles;
        if (file == null || !existsSafely(file)) {
            return true;
        }
        try {
            if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles()");
                for (File file2 : fileArrListFiles) {
                    FileUtils.deleteFile(file2);
                }
            }
            boolValueOf = Boolean.valueOf(file.delete());
        } catch (Throwable unused) {
            boolValueOf = null;
        }
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    public static final boolean existsSafely(@NotNull File file) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(file, "<this>");
        try {
            boolValueOf = Boolean.valueOf(file.exists());
        } catch (Throwable unused) {
            boolValueOf = null;
        }
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    @Nullable
    public static final File getExternalDir(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (FileUtils.canUseExternalFilesDir()) {
            return context.getExternalFilesDir(null);
        }
        return null;
    }

    @Nullable
    public static final File getExternalDirDirty(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return null;
            }
            Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "Environment.getExternalS…irectory() ?: return null");
            return new File(externalStorageDirectory, "/Android/data/" + context.getPackageName() + "/files");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean hasContent(@Nullable File file) {
        return file != null && existsSafely(file) && file.length() > 0;
    }

    @Nullable
    public static final String readSafely(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        try {
            return b.readText$default(file, null, 1, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean renameToSafely(@NotNull File file, @NotNull File to) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(to, "to");
        try {
            boolValueOf = Boolean.valueOf(file.renameTo(to));
        } catch (Throwable unused) {
            boolValueOf = null;
        }
        return Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
    }

    public static final boolean startWith(@NotNull File file, @NotNull String prefix) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "name");
        return j.startsWith$default(name, prefix, false, 2, (Object) null);
    }

    @NotNull
    public static final Uri toUri(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Uri uriFromFile = Uri.fromFile(file);
        Intrinsics.checkNotNullExpressionValue(uriFromFile, "fromFile(this)");
        return uriFromFile;
    }

    @Nullable
    public static final Uri toUriSafely(@Nullable File file) {
        if (file == null) {
            return null;
        }
        try {
            return toUri(file);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean writeSafely(@NotNull File file, @NotNull String text) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Boolean bool = null;
        try {
            b.writeText$default(file, text, null, 2, null);
            bool = Boolean.TRUE;
        } catch (Throwable unused) {
        }
        return Intrinsics.areEqual(bool, Boolean.TRUE);
    }
}

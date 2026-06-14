package com.google.firebase.crashlytics.internal.persistence;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.ProcessDetailsProvider;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FileStore {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f29473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f29474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f29475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final File f29476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f29477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final File f29478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final File f29479g;

    public FileStore(Context context) {
        String str;
        String processName = ProcessDetailsProvider.f28732a.getCurrentProcessDetails(context).getProcessName();
        this.f29473a = processName;
        File filesDir = context.getFilesDir();
        this.f29474b = filesDir;
        if (k()) {
            str = ".crashlytics.v3" + File.separator + j(processName);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileF = f(new File(filesDir, str));
        this.f29475c = fileF;
        this.f29476d = f(new File(fileF, "open-sessions"));
        this.f29477e = f(new File(fileF, "reports"));
        this.f29478f = f(new File(fileF, "priority-reports"));
        this.f29479g = f(new File(fileF, "native-reports"));
    }

    private void b(String str) {
        File file = new File(this.f29474b, str);
        if (file.exists() && h(file)) {
            Logger.getLogger().d("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    private void c(final String str) {
        String[] list;
        if (!this.f29474b.exists() || (list = this.f29474b.list(new FilenameFilter() { // from class: l3.e
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return FileStore.e(str, file, str2);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            b(str2);
        }
    }

    private File d(String str) {
        return g(new File(this.f29476d, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean e(String str, File file, String str2) {
        return str2.startsWith(str);
    }

    private static synchronized File f(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                Logger.getLogger().d("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                Logger.getLogger().e("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static File g(File file) {
        file.mkdirs();
        return file;
    }

    static boolean h(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                h(file2);
            }
        }
        return file.delete();
    }

    private static List i(Object[] objArr) {
        return objArr == null ? Collections.emptyList() : Arrays.asList(objArr);
    }

    static String j(String str) {
        return str.length() > 40 ? CommonUtils.sha1(str) : str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    private boolean k() {
        return !this.f29473a.isEmpty();
    }

    public void cleanupPreviousFileSystems() {
        b(".com.google.firebase.crashlytics");
        b(".com.google.firebase.crashlytics-ndk");
        if (k()) {
            b(".com.google.firebase.crashlytics.files.v1");
            c(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        }
    }

    @VisibleForTesting
    public void deleteAllCrashlyticsFiles() {
        h(this.f29475c);
    }

    public boolean deleteSessionFiles(String str) {
        return h(new File(this.f29476d, str));
    }

    public List<String> getAllOpenSessionIds() {
        return i(this.f29476d.list());
    }

    public File getCommonFile(String str) {
        return new File(this.f29475c, str);
    }

    public List<File> getCommonFiles(FilenameFilter filenameFilter) {
        return i(this.f29475c.listFiles(filenameFilter));
    }

    public File getNativeReport(String str) {
        return new File(this.f29479g, str);
    }

    public List<File> getNativeReports() {
        return i(this.f29479g.listFiles());
    }

    public File getNativeSessionDir(String str) {
        return g(new File(d(str), "native"));
    }

    public File getPriorityReport(String str) {
        return new File(this.f29478f, str);
    }

    public List<File> getPriorityReports() {
        return i(this.f29478f.listFiles());
    }

    public File getReport(String str) {
        return new File(this.f29477e, str);
    }

    public List<File> getReports() {
        return i(this.f29477e.listFiles());
    }

    public File getSessionFile(String str, String str2) {
        return new File(d(str), str2);
    }

    public List<File> getSessionFiles(String str, FilenameFilter filenameFilter) {
        return i(d(str).listFiles(filenameFilter));
    }
}

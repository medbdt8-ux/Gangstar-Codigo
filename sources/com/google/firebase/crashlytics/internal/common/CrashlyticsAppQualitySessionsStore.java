package com.google.firebase.crashlytics.internal.common;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
class CrashlyticsAppQualitySessionsStore {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final FilenameFilter f28785d = new FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.a
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return CrashlyticsAppQualitySessionsStore.c(file, str);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Comparator f28786e = new Comparator() { // from class: com.google.firebase.crashlytics.internal.common.b
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return CrashlyticsAppQualitySessionsStore.d((File) obj, (File) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileStore f28787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f28788b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f28789c = null;

    CrashlyticsAppQualitySessionsStore(FileStore fileStore) {
        this.f28787a = fileStore;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean c(File file, String str) {
        return str.startsWith("aqs.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int d(File file, File file2) {
        return Long.compare(file2.lastModified(), file.lastModified());
    }

    private static void e(FileStore fileStore, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            fileStore.getSessionFile(str, "aqs." + str2).createNewFile();
        } catch (IOException e10) {
            Logger.getLogger().w("Failed to persist App Quality Sessions session id.", e10);
        }
    }

    static String f(FileStore fileStore, String str) {
        List<File> sessionFiles = fileStore.getSessionFiles(str, f28785d);
        if (!sessionFiles.isEmpty()) {
            return ((File) Collections.min(sessionFiles, f28786e)).getName().substring(4);
        }
        Logger.getLogger().w("Unable to read App Quality Sessions session id.");
        return null;
    }

    @Nullable
    public synchronized String getAppQualitySessionId(@NonNull String str) {
        if (Objects.equals(this.f28788b, str)) {
            return this.f28789c;
        }
        return f(this.f28787a, str);
    }

    public synchronized void rotateAppQualitySessionId(@NonNull String str) {
        if (!Objects.equals(this.f28789c, str)) {
            e(this.f28787a, this.f28788b, str);
            this.f28789c = str;
        }
    }

    public synchronized void rotateSessionId(@Nullable String str) {
        if (!Objects.equals(this.f28788b, str)) {
            e(this.f28787a, str, this.f28789c);
            this.f28788b = str;
        }
    }
}

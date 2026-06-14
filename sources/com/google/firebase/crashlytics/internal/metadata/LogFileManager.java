package com.google.firebase.crashlytics.internal.metadata;

import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class LogFileManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final NoopLogStore f28977c = new NoopLogStore();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileStore f28978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileLogStore f28979b;

    private static final class NoopLogStore implements FileLogStore {
        private NoopLogStore() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        public void closeLogFile() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        public void deleteLogFile() {
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        public byte[] getLogAsBytes() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        public String getLogAsString() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
        public void writeToLog(long j10, String str) {
        }
    }

    public LogFileManager(FileStore fileStore) {
        this.f28978a = fileStore;
        this.f28979b = f28977c;
    }

    private File a(String str) {
        return this.f28978a.getSessionFile(str, "userlog");
    }

    void b(File file, int i10) {
        this.f28979b = new QueueFileLogStore(file, i10);
    }

    public void clearLog() {
        this.f28979b.deleteLogFile();
    }

    public byte[] getBytesForLog() {
        return this.f28979b.getLogAsBytes();
    }

    @Nullable
    public String getLogString() {
        return this.f28979b.getLogAsString();
    }

    public final void setCurrentSession(String str) {
        this.f28979b.closeLogFile();
        this.f28979b = f28977c;
        if (str == null) {
            return;
        }
        b(a(str), 65536);
    }

    public void writeToLog(long j10, String str) {
        this.f28979b.writeToLog(j10, str);
    }

    public LogFileManager(FileStore fileStore, String str) {
        this(fileStore);
        setCurrentSession(str);
    }
}

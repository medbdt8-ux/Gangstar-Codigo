package com.google.firebase.crashlytics.internal.metadata;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
class QueueFileLogStore implements FileLogStore {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f28999d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f29000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QueueFile f29002c;

    private static class LogBytes {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f29006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f29007b;

        LogBytes(byte[] bArr, int i10) {
            this.f29006a = bArr;
            this.f29007b = i10;
        }
    }

    QueueFileLogStore(File file, int i10) {
        this.f29000a = file;
        this.f29001b = i10;
    }

    private void a(long j10, String str) {
        if (this.f29002c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i10 = this.f29001b / 4;
            if (str.length() > i10) {
                str = "..." + str.substring(str.length() - i10);
            }
            this.f29002c.add(String.format(Locale.US, "%d %s%n", Long.valueOf(j10), str.replaceAll("\r", " ").replaceAll("\n", " ")).getBytes(f28999d));
            while (!this.f29002c.isEmpty() && this.f29002c.usedBytes() > this.f29001b) {
                this.f29002c.remove();
            }
        } catch (IOException e10) {
            Logger.getLogger().e("There was a problem writing to the Crashlytics log.", e10);
        }
    }

    private LogBytes b() {
        if (!this.f29000a.exists()) {
            return null;
        }
        c();
        QueueFile queueFile = this.f29002c;
        if (queueFile == null) {
            return null;
        }
        final int[] iArr = {0};
        final byte[] bArr = new byte[queueFile.usedBytes()];
        try {
            this.f29002c.forEach(new QueueFile.ElementReader() { // from class: com.google.firebase.crashlytics.internal.metadata.QueueFileLogStore.1
                @Override // com.google.firebase.crashlytics.internal.metadata.QueueFile.ElementReader
                public void read(InputStream inputStream, int i10) throws IOException {
                    try {
                        inputStream.read(bArr, iArr[0], i10);
                        int[] iArr2 = iArr;
                        iArr2[0] = iArr2[0] + i10;
                    } finally {
                        inputStream.close();
                    }
                }
            });
        } catch (IOException e10) {
            Logger.getLogger().e("A problem occurred while reading the Crashlytics log file.", e10);
        }
        return new LogBytes(bArr, iArr[0]);
    }

    private void c() {
        if (this.f29002c == null) {
            try {
                this.f29002c = new QueueFile(this.f29000a);
            } catch (IOException e10) {
                Logger.getLogger().e("Could not open log file: " + this.f29000a, e10);
            }
        }
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    public void closeLogFile() {
        CommonUtils.closeOrLog(this.f29002c, "There was a problem closing the Crashlytics log file.");
        this.f29002c = null;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    public void deleteLogFile() {
        closeLogFile();
        this.f29000a.delete();
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    public byte[] getLogAsBytes() {
        LogBytes logBytesB = b();
        if (logBytesB == null) {
            return null;
        }
        int i10 = logBytesB.f29007b;
        byte[] bArr = new byte[i10];
        System.arraycopy(logBytesB.f29006a, 0, bArr, 0, i10);
        return bArr;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    public String getLogAsString() {
        byte[] logAsBytes = getLogAsBytes();
        if (logAsBytes != null) {
            return new String(logAsBytes, f28999d);
        }
        return null;
    }

    @Override // com.google.firebase.crashlytics.internal.metadata.FileLogStore
    public void writeToLog(long j10, String str) {
        c();
        a(j10, str);
    }
}

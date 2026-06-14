package com.helpshift.log;

import com.helpshift.log.ILogger;
import java.io.File;
import java.io.FileOutputStream;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes7.dex */
public class LogCollector {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List f31003f = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f31004g = "helpshift" + File.separator + "debugLogs";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f31005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FileOutputStream f31006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f31007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f31008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f31009e;

    public LogCollector(File file, String str, long j10, ExecutorService executorService, boolean z10) {
        File file2 = new File(file, f31004g);
        file2.mkdirs();
        c(file2);
        this.f31007c = new File(file2, str + ".txt");
        this.f31008d = j10;
        this.f31005a = executorService;
        this.f31009e = z10;
    }

    private void b(String str, String str2) {
        if (this.f31009e) {
            f31003f.add(str + " " + str2);
        }
    }

    private void c(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length <= 5) {
            return;
        }
        Arrays.sort(fileArrListFiles);
        for (int i10 = 0; i10 < fileArrListFiles.length - 5; i10++) {
            if (!fileArrListFiles[i10].delete()) {
                HSPreInstallLogger.e("Heplshift_LogCollector", "File not deleted: " + fileArrListFiles[i10]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(long j10, long j11, ILogger.LEVEL level, String str, String str2, Throwable th) {
        try {
            String str3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(new Date(j10));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str3);
            sb2.append(" ");
            sb2.append(this.f31008d);
            sb2.append("-");
            sb2.append(j11);
            sb2.append(" ");
            sb2.append(level.name());
            sb2.append("/");
            sb2.append(str);
            sb2.append(" ");
            sb2.append(str2);
            String message = th instanceof UnknownHostException ? th.getMessage() : HSPreInstallLogger.getStackTrace(th);
            sb2.append("\n");
            sb2.append(message);
            sb2.append("\n");
            b(str3, str2);
            this.f31006b.write(sb2.toString().getBytes());
        } catch (Exception e10) {
            HSPreInstallLogger.e("Heplshift_LogCollector", "Error writing to debug log file", e10);
        }
    }

    public static List<String> getInternalLogs() {
        return f31003f;
    }

    public static String getLogFileName() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US).format(new Date(System.currentTimeMillis()));
    }

    public void collectLog(final String str, final String str2, final Throwable th, final ILogger.LEVEL level) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final long id2 = Thread.currentThread().getId();
        if (this.f31006b == null) {
            try {
                this.f31006b = new FileOutputStream(this.f31007c, true);
            } catch (Exception e10) {
                HSPreInstallLogger.e("Heplshift_LogCollector", "Error opening debug log file: " + this.f31007c.getAbsolutePath(), e10);
                return;
            }
        }
        try {
            this.f31005a.submit(new Runnable() { // from class: l4.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f79724a.d(jCurrentTimeMillis, id2, level, str, str2, th);
                }
            });
        } catch (Exception e11) {
            HSPreInstallLogger.e("Heplshift_LogCollector", "Error submitting to executor", e11);
        }
    }
}

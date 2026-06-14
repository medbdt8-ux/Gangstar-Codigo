package com.tiktok.appevents;

import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.HttpRequestUtil;
import com.tiktok.util.TTUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class TTCrashHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v5.b f53635a = new v5.b(TTCrashHandler.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static TTCrashReport f53636b = new TTCrashReport();

    static class TTCrashReport implements Serializable {
        List<Monitor> reports = new ArrayList();

        static class Monitor implements Serializable {
            public int attempt;
            public final String monitor;
            public long ts;

            public Monitor(String str, long j10, int i10) {
                this.monitor = str;
                this.ts = j10;
                this.attempt = i10;
            }
        }

        TTCrashReport() {
        }

        public void addReport(String str, long j10, int i10) {
            if (i10 < 2) {
                this.reports.add(new Monitor(str, j10, i10));
            }
        }
    }

    private static String a(Throwable th) {
        StringBuilder sb2 = new StringBuilder();
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            sb2.append(stackTraceElement.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    private static void b(Throwable th, int i10) {
        JSONObject healthMonitorBase;
        JSONObject jSONObject = null;
        try {
            healthMonitorBase = TTRequestBuilder.getHealthMonitorBase();
        } catch (Exception unused) {
        }
        try {
            healthMonitorBase.put("monitor", TTUtil.getMonitorException(th, null, i10));
            f53636b.addReport(healthMonitorBase.toString(), System.currentTimeMillis(), 0);
            e(f53636b);
            f53636b = new TTCrashReport();
        } catch (Exception unused2) {
            jSONObject = healthMonitorBase;
            if (jSONObject != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(jSONObject);
                JSONObject basePayloadWithTs = TTRequestBuilder.getBasePayloadWithTs();
                try {
                    basePayloadWithTs.put("batch", new JSONArray((Collection) arrayList));
                } catch (Exception unused3) {
                }
                TTRequest.reportMonitorEvent(basePayloadWithTs);
            }
        }
    }

    private static TTCrashReport c() {
        TTCrashReport tTCrashReport = new TTCrashReport();
        try {
            FileInputStream fileInputStreamOpenFileInput = TikTokBusinessSdk.getApplicationContext().openFileInput("tt_crash_log");
            tTCrashReport = TTSafeReadObjectUtil.safeReadTTCrashHandler(fileInputStreamOpenFileInput);
            fileInputStreamOpenFileInput.close();
            return tTCrashReport;
        } catch (Exception unused) {
            return tTCrashReport;
        }
    }

    private static TTCrashReport d(TTCrashReport tTCrashReport) {
        if (tTCrashReport.reports.size() == 0) {
            return tTCrashReport;
        }
        TTCrashReport tTCrashReport2 = new TTCrashReport();
        int i10 = 0;
        while (i10 < tTCrashReport.reports.size()) {
            int i11 = i10 + 5;
            List<TTCrashReport.Monitor> listSubList = tTCrashReport.reports.subList(i10, i11 > tTCrashReport.reports.size() ? tTCrashReport.reports.size() : i11);
            ArrayList arrayList = new ArrayList();
            Iterator<TTCrashReport.Monitor> it = listSubList.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(new JSONObject(it.next().monitor));
                } catch (Exception unused) {
                }
            }
            JSONObject basePayloadWithTs = TTRequestBuilder.getBasePayloadWithTs();
            try {
                basePayloadWithTs.put("batch", new JSONArray((Collection) arrayList));
            } catch (Exception unused2) {
            }
            if (HttpRequestUtil.getCodeFromApi(TTRequest.reportMonitorEvent(basePayloadWithTs)) != 0) {
                for (TTCrashReport.Monitor monitor : listSubList) {
                    tTCrashReport2.addReport(monitor.monitor, System.currentTimeMillis(), monitor.attempt + 1);
                }
            }
            i10 = i11;
        }
        return tTCrashReport2;
    }

    private static void e(TTCrashReport tTCrashReport) {
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = TikTokBusinessSdk.getApplicationContext().openFileOutput("tt_crash_log", 0);
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStreamOpenFileOutput);
            objectOutputStream.writeObject(tTCrashReport);
            objectOutputStream.close();
            fileOutputStreamOpenFileOutput.close();
        } catch (Throwable unused) {
            d(tTCrashReport);
        }
    }

    public static void handleCrash(String str, Throwable th, int i10) {
        f53635a.error(th, "Error caused by sdk at " + str + "\n" + th.getMessage() + "\n" + a(th), new Object[0]);
        b(th, i10);
    }

    public static void initCrashReporter() {
        TTCrashReport tTCrashReportC = c();
        if (tTCrashReportC != null) {
            f53636b.reports.addAll(tTCrashReportC.reports);
            try {
                File file = new File(TikTokBusinessSdk.getApplicationContext().getFilesDir(), "tt_crash_log");
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception unused) {
            }
        }
        TTCrashReport tTCrashReportD = d(f53636b);
        f53636b = tTCrashReportD;
        e(tTCrashReportD);
        f53636b = new TTCrashReport();
    }

    public static boolean isTTSDKRelatedException(Throwable th) {
        if (th == null) {
            return false;
        }
        Throwable th2 = null;
        while (th != null && th != th2) {
            if (isTTSDKRelatedException(th.getStackTrace())) {
                return true;
            }
            th2 = th;
            th = th.getCause();
        }
        return false;
    }

    public static void persistToFile() {
        Iterator<TTCrashReport.Monitor> it = f53636b.reports.iterator();
        while (it.hasNext()) {
            f53635a.info("persistToFile %s", it.next().monitor);
        }
        e(f53636b);
        f53636b = new TTCrashReport();
    }

    public static void retryLater(JSONObject jSONObject) {
        f53636b.addReport(jSONObject.toString(), System.currentTimeMillis(), 0);
    }

    public static boolean isTTSDKRelatedException(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return false;
        }
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            if (stackTraceElement.getClassName().startsWith("com.tiktok")) {
                return true;
            }
        }
        return false;
    }
}

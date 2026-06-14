package com.google.firebase.crashlytics.ndk;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.work.impl.utils.f;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.ndk.SessionFiles;
import j$.util.Base64;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class CrashpadController {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f29559d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f29560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NativeApi f29561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FileStore f29562c;

    CrashpadController(Context context, NativeApi nativeApi, FileStore fileStore) {
        this.f29560a = context;
        this.f29561b = nativeApi;
        this.f29562c = fileStore;
    }

    private static CrashlyticsReport.ApplicationExitInfo a(ApplicationExitInfo applicationExitInfo) {
        return CrashlyticsReport.ApplicationExitInfo.builder().setImportance(applicationExitInfo.getImportance()).setProcessName(applicationExitInfo.getProcessName()).setReasonCode(applicationExitInfo.getReason()).setTimestamp(applicationExitInfo.getTimestamp()).setPid(applicationExitInfo.getPid()).setPss(applicationExitInfo.getPss()).setRss(applicationExitInfo.getRss()).setTraceFile(g(applicationExitInfo)).build();
    }

    private CrashlyticsReport.ApplicationExitInfo b(String str) {
        if (Build.VERSION.SDK_INT >= 31) {
            return d(str);
        }
        return null;
    }

    private SessionFiles.NativeCore c(String str, File file) {
        return new SessionFiles.NativeCore(f(file, ".dmp"), b(str));
    }

    @RequiresApi(api = 31)
    @VisibleForTesting
    public static String convertInputStreamToString(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return j(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    private CrashlyticsReport.ApplicationExitInfo d(String str) {
        List historicalProcessExitReasons = ((ActivityManager) this.f29560a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        File sessionFile = this.f29562c.getSessionFile(str, "start-time");
        return e(sessionFile == null ? System.currentTimeMillis() : sessionFile.lastModified(), historicalProcessExitReasons);
    }

    private CrashlyticsReport.ApplicationExitInfo e(long j10, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = f.a(it.next());
            if (applicationExitInfoA.getReason() == 5 && applicationExitInfoA.getTimestamp() >= j10) {
                arrayList.add(applicationExitInfoA);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return a(f.a(arrayList.get(0)));
    }

    private static File f(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    private static String g(ApplicationExitInfo applicationExitInfo) {
        try {
            return convertInputStreamToString(applicationExitInfo.getTraceInputStream());
        } catch (IOException unused) {
            Logger.getLogger().w("Failed to get input stream from ApplicationExitInfo");
            return null;
        }
    }

    private static void h(FileStore fileStore, String str, String str2, String str3) throws Throwable {
        i(new File(fileStore.getNativeSessionDir(str), str3), str2);
    }

    private static void i(File file, String str) throws Throwable {
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), f29559d));
        } catch (IOException unused) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            bufferedWriter.write(str);
            CommonUtils.closeOrLog(bufferedWriter, "Failed to close " + file);
        } catch (IOException unused2) {
            bufferedWriter2 = bufferedWriter;
            CommonUtils.closeOrLog(bufferedWriter2, "Failed to close " + file);
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            CommonUtils.closeOrLog(bufferedWriter2, "Failed to close " + file);
            throw th;
        }
    }

    private static String j(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.finish();
                String strEncodeToString = Base64.getEncoder().encodeToString(byteArrayOutputStream.toByteArray());
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
                return strEncodeToString;
            } finally {
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @NonNull
    public SessionFiles getFilesForSession(String str) {
        File nativeSessionDir = this.f29562c.getNativeSessionDir(str);
        File file = new File(nativeSessionDir, "pending");
        Logger.getLogger().v("Minidump directory: " + file.getAbsolutePath());
        File fileF = f(file, ".dmp");
        Logger logger = Logger.getLogger();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Minidump file ");
        sb2.append((fileF == null || !fileF.exists()) ? "does not exist" : "exists");
        logger.v(sb2.toString());
        SessionFiles.Builder builder = new SessionFiles.Builder();
        if (nativeSessionDir != null && nativeSessionDir.exists() && file.exists()) {
            builder.l(c(str, file)).k(f(nativeSessionDir, ".device_info")).n(new File(nativeSessionDir, "session.json")).h(new File(nativeSessionDir, "app.json")).j(new File(nativeSessionDir, "device.json")).m(new File(nativeSessionDir, "os.json"));
        }
        return builder.i();
    }

    public boolean hasCrashDataForSession(String str) {
        SessionFiles.NativeCore nativeCore = getFilesForSession(str).f29571a;
        return nativeCore != null && nativeCore.a();
    }

    public boolean initialize(String str, String str2, long j10, StaticSessionData staticSessionData) throws Throwable {
        File nativeSessionDir = this.f29562c.getNativeSessionDir(str);
        if (nativeSessionDir == null) {
            return false;
        }
        try {
            if (!this.f29561b.initialize(nativeSessionDir.getCanonicalPath(), this.f29560a.getAssets())) {
                return false;
            }
            writeBeginSession(str, str2, j10);
            writeSessionApp(str, staticSessionData.appData());
            writeSessionOs(str, staticSessionData.osData());
            writeSessionDevice(str, staticSessionData.deviceData());
            return true;
        } catch (IOException e10) {
            Logger.getLogger().e("Error initializing Crashlytics NDK", e10);
            return false;
        }
    }

    public void writeBeginSession(String str, String str2, long j10) throws Throwable {
        h(this.f29562c, str, SessionMetadataJsonSerializer.b(str, str2, j10), "session.json");
    }

    public void writeSessionApp(String str, StaticSessionData.AppData appData) throws Throwable {
        h(this.f29562c, str, SessionMetadataJsonSerializer.c(appData.appIdentifier(), appData.versionCode(), appData.versionName(), appData.installUuid(), appData.deliveryMechanism(), appData.developmentPlatformProvider().getDevelopmentPlatform(), appData.developmentPlatformProvider().getDevelopmentPlatformVersion()), "app.json");
    }

    public void writeSessionDevice(String str, StaticSessionData.DeviceData deviceData) throws Throwable {
        h(this.f29562c, str, SessionMetadataJsonSerializer.d(deviceData.arch(), deviceData.model(), deviceData.availableProcessors(), deviceData.totalRam(), deviceData.diskSpace(), deviceData.isEmulator(), deviceData.state(), deviceData.manufacturer(), deviceData.modelClass()), "device.json");
    }

    public void writeSessionOs(String str, StaticSessionData.OsData osData) throws Throwable {
        h(this.f29562c, str, SessionMetadataJsonSerializer.e(osData.osRelease(), osData.osCodeName(), osData.isRooted()), "os.json");
    }
}

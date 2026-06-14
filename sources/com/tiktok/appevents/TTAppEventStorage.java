package com.tiktok.appevents;

import android.app.Application;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTUtil;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
class TTAppEventStorage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f53631a = "com.tiktok.appevents.TTAppEventStorage";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v5.b f53632b = new v5.b(TTAppEventStorage.class.getCanonicalName(), TikTokBusinessSdk.getLogLevel());

    private static void a(File file) {
        if (file.exists()) {
            file.delete();
        }
    }

    private static void b(TTAppEventPersist tTAppEventPersist, int i10) {
        int size;
        if (tTAppEventPersist == null || tTAppEventPersist.isEmpty() || (size = tTAppEventPersist.getAppEvents().size()) <= i10) {
            return;
        }
        f53632b.debug("Way too many events(%d), slim it!", Integer.valueOf(size));
        TTAppEventLogger.f53596o += size - i10;
        boolean z10 = TikTokBusinessSdk.f53544c;
        boolean z11 = TTAppEventLogger.f53597p;
        throw null;
    }

    static synchronized TTAppEventPersist c() {
        FileInputStream fileInputStreamOpenFileInput;
        long jCurrentTimeMillis = System.currentTimeMillis();
        TTUtil.checkThread(f53631a);
        Application applicationContext = TikTokBusinessSdk.getApplicationContext();
        File file = new File(applicationContext.getFilesDir(), "events_cache");
        if (!file.exists()) {
            return new TTAppEventPersist();
        }
        TTAppEventPersist tTAppEventPersist = new TTAppEventPersist();
        try {
            fileInputStreamOpenFileInput = applicationContext.openFileInput("events_cache");
        } catch (Exception e10) {
            a(file);
            TTCrashHandler.handleCrash(f53631a, e10, 2);
        }
        try {
            tTAppEventPersist = TTSafeReadObjectUtil.safeReadTTAppEventPersist(fileInputStreamOpenFileInput);
            f53632b.debug("disk read data: %s", tTAppEventPersist);
            a(file);
            if (fileInputStreamOpenFileInput != null) {
                fileInputStreamOpenFileInput.close();
            }
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                TikTokBusinessSdk.getAppEventLogger().monitorMetric("file_r", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis2)).put("latency", jCurrentTimeMillis2 - jCurrentTimeMillis).put(TJAdUnitConstants.String.SIZE, tTAppEventPersist.getAppEvents().size()), null);
            } catch (Exception unused) {
            }
            return tTAppEventPersist;
        } finally {
        }
    }

    public static synchronized void clearAll() {
        TTUtil.checkThread(f53631a);
        a(new File(TikTokBusinessSdk.getApplicationContext().getFilesDir(), "events_cache"));
    }

    private static boolean d(TTAppEventPersist tTAppEventPersist) {
        boolean z10 = false;
        if (tTAppEventPersist.isEmpty()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new BufferedOutputStream(TikTokBusinessSdk.getApplicationContext().openFileOutput("events_cache", 0)));
            try {
                objectOutputStream.writeObject(tTAppEventPersist);
                f53632b.debug("Saving %d events to disk", Integer.valueOf(tTAppEventPersist.getAppEvents().size()));
                z10 = true;
                objectOutputStream.close();
            } finally {
            }
        } catch (Exception e10) {
            TTCrashHandler.handleCrash(f53631a, e10, 2);
        }
        try {
            TikTokBusinessSdk.getAppEventLogger().monitorMetric("file_w", TTUtil.getMetaWithTS(Long.valueOf(jCurrentTimeMillis)).put("latency", System.currentTimeMillis() - jCurrentTimeMillis).put("success", z10).put(TJAdUnitConstants.String.SIZE, tTAppEventPersist.getAppEvents().size()), null);
        } catch (Exception unused) {
        }
        return z10;
    }

    public static synchronized void persist(List<TTAppEvent> list) {
        TTUtil.checkThread(f53631a);
        v5.b bVar = f53632b;
        bVar.debug("Tried to persist to disk", new Object[0]);
        if (!TikTokBusinessSdk.isSystemActivated()) {
            bVar.debug("Quit persisting to disk because global switch is turned off", new Object[0]);
            return;
        }
        List<TTAppEvent> listExportAllEvents = TTAppEventsQueue.exportAllEvents();
        TTAppEventPersist tTAppEventPersistC = c();
        if (listExportAllEvents.isEmpty() && tTAppEventPersistC.isEmpty() && (list == null || list.isEmpty())) {
            return;
        }
        TTAppEventPersist tTAppEventPersist = new TTAppEventPersist();
        if (list != null) {
            tTAppEventPersist.addEvents(list);
        }
        tTAppEventPersist.addEvents(tTAppEventPersistC.getAppEvents());
        tTAppEventPersist.addEvents(listExportAllEvents);
        b(tTAppEventPersist, 500);
        d(tTAppEventPersist);
    }
}

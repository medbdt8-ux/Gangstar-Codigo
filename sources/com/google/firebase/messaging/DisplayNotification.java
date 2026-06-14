package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.CommonNotificationBuilder;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
class DisplayNotification {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f29868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f29869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NotificationParams f29870c;

    public DisplayNotification(Context context, NotificationParams notificationParams, ExecutorService executorService) {
        this.f29868a = executorService;
        this.f29869b = context;
        this.f29870c = notificationParams;
    }

    private boolean b() {
        if (((KeyguardManager) this.f29869b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!PlatformVersion.isAtLeastLollipop()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f29869b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.importance == 100;
            }
        }
        return false;
    }

    private void c(CommonNotificationBuilder.DisplayNotificationInfo displayNotificationInfo) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f29869b.getSystemService("notification")).notify(displayNotificationInfo.f29865b, displayNotificationInfo.f29866c, displayNotificationInfo.f29864a.build());
    }

    private ImageDownload d() {
        ImageDownload imageDownloadCreate = ImageDownload.create(this.f29870c.getString("gcm.n.image"));
        if (imageDownloadCreate != null) {
            imageDownloadCreate.start(this.f29868a);
        }
        return imageDownloadCreate;
    }

    private void e(NotificationCompat.Builder builder, ImageDownload imageDownload) {
        if (imageDownload == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) Tasks.await(imageDownload.getTask(), 5L, TimeUnit.SECONDS);
            builder.setLargeIcon(bitmap);
            builder.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(bitmap).bigLargeIcon((Bitmap) null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            imageDownload.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e10) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e10.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            imageDownload.close();
        }
    }

    boolean a() {
        if (this.f29870c.getBoolean("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        ImageDownload imageDownloadD = d();
        CommonNotificationBuilder.DisplayNotificationInfo displayNotificationInfoD = CommonNotificationBuilder.d(this.f29869b, this.f29870c);
        e(displayNotificationInfoD.f29864a, imageDownloadD);
        c(displayNotificationInfoD);
        return true;
    }
}

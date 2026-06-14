package io.bidmachine.media3.exoplayer.offline;

import android.annotation.SuppressLint;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes9.dex */
@RequiresApi(31)
final class DownloadNotificationHelper$Api31 {
    @SuppressLint({"WrongConstant"})
    public static void setForegroundServiceBehavior(NotificationCompat.Builder builder) {
        builder.setForegroundServiceBehavior(1);
    }
}

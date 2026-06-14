package com.google.android.exoplayer2.ui;

import android.annotation.SuppressLint;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(31)
final class DownloadNotificationHelper$Api31 {
    @DoNotInline
    @SuppressLint({"WrongConstant"})
    public static void setForegroundServiceBehavior(NotificationCompat.Builder builder) {
        builder.setForegroundServiceBehavior(1);
    }
}

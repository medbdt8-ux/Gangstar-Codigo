package com.helpshift.notification;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import androidx.core.app.NotificationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.helpshift.HSPluginEventBridge;
import com.helpshift.log.HSLogger;
import com.helpshift.proactive.HSProactiveNotificationActivity;
import com.helpshift.util.ApplicationUtil;
import com.helpshift.util.AssetsUtil;
import com.helpshift.util.Utils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import q4.a0;
import q4.b0;
import q4.z;

/* JADX INFO: loaded from: classes7.dex */
class HSNotification {
    private static void a(Context context, NotificationCompat.Builder builder, int i10) {
        Uri notificationSoundUri = getNotificationSoundUri(context, i10);
        if (notificationSoundUri == null) {
            builder.setDefaults(-1);
        } else {
            builder.setSound(notificationSoundUri);
            builder.setDefaults(6);
        }
    }

    public static NotificationCompat.Builder createNotification(Context context, o4.a aVar, String str, String str2, int i10, int i11, int i12, Class<? extends Activity> cls) {
        String appName = aVar.getAppName();
        if (!Utils.isNotEmpty(str2)) {
            str2 = "";
        }
        HSLogger.d("SDKXNotif", "Creating Support notification :\n Title : " + appName);
        int logoResourceValue = ApplicationUtil.getLogoResourceValue(context);
        if (!AssetsUtil.resourceExists(context, i10)) {
            i10 = logoResourceValue;
        }
        Bitmap bitmapDecodeResource = AssetsUtil.resourceExists(context, i11) ? BitmapFactory.decodeResource(context.getResources(), i11) : null;
        Intent intent = new Intent(context, cls);
        intent.putExtra("SERVICE_MODE", "WEBCHAT_SERVICE_FLAG");
        intent.putExtra("source", "notification");
        intent.setFlags(268435456);
        PendingIntent pendingIntentForNotification = HSPluginEventBridge.getPendingIntentForNotification(context, PendingIntent.getActivity(context, 50, intent, 268435456 | AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL));
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, str);
        builder.setSmallIcon(i10);
        builder.setContentTitle(appName);
        builder.setContentText(str2);
        builder.setContentIntent(pendingIntentForNotification);
        builder.setAutoCancel(true);
        if (bitmapDecodeResource != null) {
            builder.setLargeIcon(bitmapDecodeResource);
        }
        a(context, builder, i12);
        return builder;
    }

    public static NotificationCompat.Builder createProactiveFallbackNotification(Context context, o4.a aVar, z zVar, String str) {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, str);
        int iCurrentTimeMillis = ((int) System.currentTimeMillis()) / 1000;
        int logoResourceValue = AssetsUtil.resourceExists(context, zVar.f81835s) ? zVar.f81835s : ApplicationUtil.getLogoResourceValue(context);
        Spanned spannedFromHtml = Html.fromHtml(Utils.isEmpty(zVar.f81833q) ? aVar.getAppName() : zVar.f81833q);
        Spanned spannedFromHtml2 = Html.fromHtml(Utils.isNotEmpty(zVar.f81834r) ? zVar.f81834r : "");
        Intent intent = new Intent(context, (Class<?>) HSProactiveNotificationActivity.class);
        intent.putExtra("notificationId", zVar.f81817a);
        intent.putExtra("analyticsId", zVar.f81818b);
        intent.putExtra("deliveryTime", zVar.f81830n);
        intent.putExtra("isFallbackNotification", true);
        intent.setFlags(268435456);
        PendingIntent activity = PendingIntent.getActivity(context, iCurrentTimeMillis + 1, intent, 268435456 | AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL);
        builder.setSmallIcon(logoResourceValue);
        builder.setContentTitle(spannedFromHtml);
        builder.setContentText(spannedFromHtml2);
        builder.setContentIntent(activity);
        builder.setVisibility(1);
        builder.setAutoCancel(true);
        a(context, builder, zVar.f81836t);
        return builder;
    }

    public static NotificationCompat.Builder createProactiveNotification(Context context, String str, String str2, b0 b0Var, File file) {
        Context context2 = context;
        b0 b0Var2 = b0Var;
        int iCurrentTimeMillis = ((int) System.currentTimeMillis()) / 1000;
        Spanned spannedFromHtml = Html.fromHtml(b0Var2.f81757d);
        Spanned spannedFromHtml2 = Html.fromHtml(Utils.isNotEmpty(b0Var2.f81758e) ? b0Var2.f81758e : "");
        Spanned spannedFromHtml3 = Html.fromHtml(Utils.isNotEmpty(b0Var2.f81759f) ? b0Var2.f81759f : "");
        HSLogger.d("SDKXNotif", "Creating Proactive notification :\n Title : " + b0Var2.f81757d);
        int logoResourceValue = AssetsUtil.resourceExists(context2, b0Var2.f81763j) ? b0Var2.f81763j : ApplicationUtil.getLogoResourceValue(context);
        Bitmap bitmapDecodeFile = (file != null && file.exists() && file.canRead()) ? BitmapFactory.decodeFile(file.getAbsolutePath()) : AssetsUtil.resourceExists(context2, b0Var2.f81764k) ? BitmapFactory.decodeResource(context.getResources(), b0Var2.f81764k) : null;
        Intent intent = new Intent(context2, (Class<?>) HSProactiveNotificationActivity.class);
        intent.putExtra("notificationId", b0Var2.f81754a);
        intent.putExtra("analyticsId", b0Var2.f81755b);
        Bitmap bitmap = bitmapDecodeFile;
        intent.putExtra("deliveryTime", b0Var2.f81756c);
        intent.putExtra("action", b0Var2.f81761h.f81801b.value);
        intent.putExtra("actionConfig", b0Var2.f81761h.f81800a);
        intent.putExtra("actionValue", b0Var2.f81761h.f81802c);
        intent.putExtra(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, b0Var2.f81761h.f81803d);
        intent.putExtra("encodedNotificationPayload", str);
        intent.setFlags(268435456);
        int i10 = 67108864 | 268435456;
        int i11 = iCurrentTimeMillis + 1;
        PendingIntent activity = PendingIntent.getActivity(context2, i11, intent, i10);
        int i12 = i11;
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context2, str2);
        builder.setSmallIcon(logoResourceValue);
        builder.setContentTitle(spannedFromHtml);
        builder.setContentText(spannedFromHtml2);
        builder.setContentIntent(activity);
        builder.setVisibility(1);
        builder.setAutoCancel(true);
        if (bitmap != null) {
            builder.setLargeIcon(bitmap);
            builder.setStyle(new NotificationCompat.BigPictureStyle().bigPicture(bitmap).bigLargeIcon((Bitmap) null));
        } else if (Utils.isNotEmpty(b0Var2.f81759f)) {
            builder.setStyle(new NotificationCompat.BigTextStyle().bigText(spannedFromHtml3));
        }
        a(context2, builder, b0Var2.f81765l);
        for (a0 a0Var : b0Var2.f81762i) {
            Intent intent2 = new Intent(context2, (Class<?>) HSProactiveNotificationActivity.class);
            intent2.putExtra("notificationId", b0Var2.f81754a);
            intent2.putExtra("analyticsId", b0Var2.f81755b);
            intent2.putExtra("deliveryTime", b0Var2.f81756c);
            intent2.putExtra("action", a0Var.f81746b.f81801b.value);
            intent2.putExtra("actionConfig", a0Var.f81746b.f81800a);
            intent2.putExtra("actionValue", a0Var.f81746b.f81802c);
            intent2.putExtra(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, a0Var.f81746b.f81803d);
            intent2.putExtra("encodedNotificationPayload", str);
            int i13 = i12 + 1;
            builder.addAction(0, a0Var.f81745a, PendingIntent.getActivity(context2, i13, intent2, i10));
            context2 = context;
            i12 = i13;
            b0Var2 = b0Var;
        }
        return builder;
    }

    public static Uri getNotificationSoundUri(Context context, int i10) {
        if (i10 == 0) {
            return null;
        }
        return Uri.parse("android.resource://" + context.getPackageName() + "/" + i10);
    }
}

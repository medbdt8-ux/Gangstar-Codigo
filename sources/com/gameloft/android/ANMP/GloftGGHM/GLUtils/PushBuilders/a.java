package com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.gameloft.android.ANMP.GloftGGHM.PushNotification.DontDisturbPolicy;
import com.gameloft.android.ANMP.GloftGGHM.PushNotification.RemoteImageManager;
import com.gameloft.android.ANMP.GloftGGHM.PushNotification.SimplifiedAndroidUtils;
import com.gameloft.android.ANMP.GloftGGHM.R;

/* JADX INFO: loaded from: classes5.dex */
public class a extends PushBuilder {
    public a(Context context) {
        super(context);
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders.PushBuilder
    public Notification build() {
        Notification.Builder builder = new Notification.Builder(this.f19218a);
        builder.setContentTitle(this.f19220c).setContentText(this.f19219b).setSmallIcon(R.drawable.f19560d).setWhen(this.f19224g).setContentIntent(this.f19221d).setTicker(this.f19220c).setAutoCancel(this.f19225h).setStyle(new Notification.BigTextStyle().bigText(this.f19219b));
        if (!SimplifiedAndroidUtils.f19537h || SimplifiedAndroidUtils.f19540k == null || RemoteImageManager.GetAsset() == null) {
            String[] strArr = this.f19227j;
            if (strArr != null && strArr.length > 1) {
                Notification.InboxStyle inboxStyle = new Notification.InboxStyle();
                inboxStyle.setBigContentTitle(this.f19220c);
                for (int length = this.f19227j.length - 1; length >= 0; length--) {
                    inboxStyle.addLine(this.f19227j[length]);
                }
                builder.setStyle(inboxStyle);
            }
        } else {
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
            bigPictureStyle.setBigContentTitle(this.f19220c);
            bigPictureStyle.setSummaryText(this.f19219b);
            bigPictureStyle.bigPicture(RemoteImageManager.GetAsset());
            builder.setStyle(bigPictureStyle);
        }
        if (!DontDisturbPolicy.isDontDisturbeTime(this.f19218a)) {
            if (SimplifiedAndroidUtils.f19536g && SimplifiedAndroidUtils.f19539j != null) {
                try {
                    if (this.f19218a.getResources().getIdentifier(SimplifiedAndroidUtils.f19539j, "raw", this.f19218a.getPackageName()) > 0) {
                        builder.setSound(Uri.parse("android.resource://" + this.f19218a.getPackageName() + "/raw/" + SimplifiedAndroidUtils.f19539j));
                        builder.setDefaults(6);
                    } else {
                        builder.setDefaults(-1);
                    }
                } catch (Exception unused) {
                    builder.setDefaults(-1);
                }
            } else if (!this.f19232o) {
                builder.setDefaults(-1);
            }
        }
        builder.setLargeIcon(BitmapFactory.decodeResource(this.f19218a.getResources(), PushTheme.getIcon()));
        int i10 = this.f19226i;
        if (i10 > 1) {
            builder.setNumber(i10);
        }
        PendingIntent pendingIntent = this.f19222e;
        if (pendingIntent != null) {
            builder.setDeleteIntent(pendingIntent);
        }
        if (this.f19231n) {
            builder.setProgress(this.f19228k, this.f19229l, this.f19230m);
        }
        return builder.build();
    }
}

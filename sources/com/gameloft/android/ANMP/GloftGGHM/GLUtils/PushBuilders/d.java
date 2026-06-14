package com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.BitmapFactory;
import com.gameloft.android.ANMP.GloftGGHM.PushNotification.RemoteImageManager;
import com.gameloft.android.ANMP.GloftGGHM.PushNotification.SimplifiedAndroidUtils;
import com.gameloft.android.ANMP.GloftGGHM.R;

/* JADX INFO: loaded from: classes5.dex */
public class d extends PushBuilder {
    public d(Context context) {
        super(context);
    }

    @Override // com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders.PushBuilder
    public Notification build() {
        c.a();
        Notification.Builder builderA = b.a(this.f19218a, this.f19233p);
        builderA.setContentTitle(this.f19220c).setContentText(this.f19219b).setSmallIcon(R.drawable.f19560d).setWhen(this.f19224g).setContentIntent(this.f19221d).setTicker(this.f19220c).setAutoCancel(this.f19225h).setChannelId(this.f19233p).setNumber(this.f19234q).setStyle(new Notification.BigTextStyle().bigText(this.f19219b));
        if (!SimplifiedAndroidUtils.f19537h || SimplifiedAndroidUtils.f19540k == null || RemoteImageManager.GetAsset() == null) {
            String[] strArr = this.f19227j;
            if (strArr != null && strArr.length > 1) {
                Notification.InboxStyle inboxStyle = new Notification.InboxStyle();
                inboxStyle.setBigContentTitle(this.f19220c);
                for (int length = this.f19227j.length - 1; length >= 0; length--) {
                    inboxStyle.addLine(this.f19227j[length]);
                }
                builderA.setStyle(inboxStyle);
            }
        } else {
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle();
            bigPictureStyle.setBigContentTitle(this.f19220c);
            bigPictureStyle.setSummaryText(this.f19219b);
            bigPictureStyle.bigPicture(RemoteImageManager.GetAsset());
            builderA.setStyle(bigPictureStyle);
        }
        if (!this.f19232o) {
            builderA.setDefaults(-1);
        }
        builderA.setLargeIcon(BitmapFactory.decodeResource(this.f19218a.getResources(), PushTheme.getIcon()));
        int i10 = this.f19226i;
        if (i10 > 1) {
            builderA.setNumber(i10);
        }
        PendingIntent pendingIntent = this.f19222e;
        if (pendingIntent != null) {
            builderA.setDeleteIntent(pendingIntent);
        }
        if (this.f19231n) {
            builderA.setProgress(this.f19228k, this.f19229l, this.f19230m);
        }
        return builderA.build();
    }
}

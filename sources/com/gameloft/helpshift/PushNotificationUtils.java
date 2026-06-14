package com.gameloft.helpshift;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.internal.NativeProtocol;
import com.gameloft.android.ANMP.GloftGGHM.PushNotification.SimplifiedAndroidUtils;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class PushNotificationUtils {

    class a implements OnSuccessListener {
        a() {
        }

        @Override // com.google.android.gms.tasks.OnSuccessListener
        public void onSuccess(String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    str = "unreg";
                }
                com.helpshift.Helpshift.registerPushToken(str);
            } catch (Exception unused) {
            }
        }
    }

    static void RegisterDeviceToken() {
        FirebaseMessaging.getInstance().getToken().addOnSuccessListener(new a());
    }

    static boolean onMessageReceived(Context context, Object obj) {
        try {
            Map<String, String> data = ((RemoteMessage) obj).getData();
            String str = data.get("origin");
            if (str == null || !str.equals("helpshift")) {
                return false;
            }
            Bundle bundle = new Bundle();
            SimplifiedAndroidUtils.generateNotification(context, data.get("alert"), data.get(NativeProtocol.BRIDGE_ARG_APP_NAME_STRING), "launch", SimplifiedAndroidUtils.getLaunchIntent(context, data.get("alert"), "launch", "", bundle), bundle);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}

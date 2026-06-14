package com.gameloft.android.ANMP.GloftGGHM.PushNotification;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.gameloft.android.ANMP.GloftGGHM.MainActivity;
import com.gameloft.android.ANMP.GloftGGHM.R;

/* JADX INFO: loaded from: classes5.dex */
public class PushNotificationPlugin implements u1.a {
    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        SimplifiedAndroidUtils.Init(activity);
    }

    @Override // u1.a
    public void onPostNativePause() {
    }

    @Override // u1.a
    public void onPostNativeResume() {
        MainActivity mainActivity = MainActivity.G;
        Intent intent = mainActivity.f19367y;
        int i10 = 1;
        if (!mainActivity.f19368z && intent != null && intent.getAction() != null && intent.getAction().equals("android.intent.action.VIEW") && intent.getDataString() != null && !intent.getDataString().isEmpty()) {
            MainActivity.G.f19368z = true;
            String dataString = intent.getDataString();
            SimplifiedAndroidUtils.nativeResetPNDataTracking();
            SimplifiedAndroidUtils.nativeSendPNDataToTracking(3, dataString);
        }
        try {
            Bundle bundle = SimplifiedAndroidUtils.f19543n;
            if (bundle == null) {
                return;
            }
            int i11 = -1;
            boolean z10 = false;
            String string = SUtils.getApplicationContext() != null ? SUtils.getApplicationContext().getString(R.string.F1) : "";
            for (String str : bundle.keySet()) {
                if (str.equals("subject") || str.equals("title")) {
                    string = SimplifiedAndroidUtils.f19543n.containsKey("subject_en") ? SimplifiedAndroidUtils.f19543n.get("subject_en").toString() : SimplifiedAndroidUtils.f19543n.get(str).toString();
                }
                if (str.equals("pn_launch_game")) {
                    i11 = Integer.parseInt(SimplifiedAndroidUtils.f19543n.get(str).toString());
                }
                if (str.equals("pn_group_ID")) {
                    z10 = true;
                }
            }
            if (i11 < 0 || !z10) {
                i10 = 2;
            }
            SimplifiedAndroidUtils.nativeSendPNDataToTracking(i10, string);
        } catch (Exception unused) {
        }
    }

    @Override // u1.a
    public void onPreNativePause() {
    }

    @Override // u1.a
    public void onPreNativeResume() {
        if (SimplifiedAndroidUtils.f19532c) {
            SimplifiedAndroidUtils.nativeResetPNDataTracking();
            SimplifiedAndroidUtils.f19532c = false;
        }
    }
}

package com.helpshift.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes7.dex */
public class ActivityUtil {
    public static Intent createIntent(Context context, Class<? extends Activity> cls) {
        return new Intent(context, cls);
    }

    public static void startLauncherActivityAndFinish(@NonNull Activity activity) {
        ApplicationUtil.startLauncherActivity(activity);
        activity.finish();
    }
}

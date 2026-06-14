package com.gameloft.android.ANMP.GloftGGHM.GLUtils.PushBuilders;

import android.content.Context;
import android.content.res.Resources;
import com.gameloft.android.ANMP.GloftGGHM.PushNotification.SimplifiedAndroidUtils;
import com.gameloft.android.ANMP.GloftGGHM.R;

/* JADX INFO: loaded from: classes5.dex */
public class PushTheme {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f19235a = R.drawable.f19559c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static int f19236b;

    public static int getIcon() {
        return f19235a;
    }

    public static void init(Context context) {
        initCustoms(context);
    }

    static void initCustoms(Context context) {
        Resources resources = context.getResources();
        if (SimplifiedAndroidUtils.f19535f) {
            String str = SimplifiedAndroidUtils.f19538i;
            if (str != null) {
                f19235a = resources.getIdentifier(str, "drawable", context.getPackageName());
            }
            if (f19235a == 0) {
                f19235a = resources.getIdentifier("pn_custom_icon", "drawable", context.getPackageName());
            }
        } else {
            f19235a = resources.getIdentifier("pn_icon", "drawable", context.getPackageName());
        }
        f19236b = resources.getIdentifier("custom_notification_layout", "layout", context.getPackageName());
        if (f19235a == 0) {
            f19235a = R.drawable.f19559c;
        }
    }
}

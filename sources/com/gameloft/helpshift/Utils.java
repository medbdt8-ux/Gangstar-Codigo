package com.gameloft.helpshift;

import android.app.Activity;
import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static Activity f20402a;

    static Activity GetActivity() {
        return f20402a;
    }

    static Context GetApplicationContext() {
        return f20402a.getApplicationContext();
    }

    static boolean SetActivity(Object obj) {
        try {
            if (!(obj instanceof Activity)) {
                return false;
            }
            f20402a = (Activity) obj;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}

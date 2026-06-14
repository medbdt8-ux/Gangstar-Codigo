package com.gameloft.ingamebrowser;

import android.app.Activity;
import android.content.Context;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes5.dex */
public class Utils {
    static Activity s_activity;

    static Activity GetActivity() {
        return s_activity;
    }

    public static Context GetApplicationContext() {
        return s_activity.getApplicationContext();
    }

    static native void IGBLogFn(String str);

    static void Log(String str, Object... objArr) {
        try {
            IGBLogFn(String.format(str, objArr));
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    static void LogException(Exception exc) {
        try {
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            IGBLogFn(stringWriter.toString());
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    static boolean SetActivity(Object obj) {
        try {
            if (!(obj instanceof Activity)) {
                return false;
            }
            s_activity = (Activity) obj;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}

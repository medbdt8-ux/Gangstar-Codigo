package com.kpadplayer.general.utils;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
public class KPLogger {
    private static final String EMPTY_LOG_MSG = "Empty log message";
    public static final String GENERAL_TAG = "[KPAdPlayer SDK]";
    protected static boolean IS_DEBUG_MODE = ConstantDef.DGM;

    public static void d(String str) {
        d(GENERAL_TAG, str);
    }

    public static void e(String str) {
        e(GENERAL_TAG, str);
    }

    public static void i(String str) {
        i(GENERAL_TAG, str);
    }

    public static void w(String str) {
        w(GENERAL_TAG, str);
    }

    public static void d(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = EMPTY_LOG_MSG;
        }
        if (IS_DEBUG_MODE) {
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = EMPTY_LOG_MSG;
        }
        if (IS_DEBUG_MODE) {
            Log.e(str, str2);
        }
    }

    public static void i(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = EMPTY_LOG_MSG;
        }
        if (IS_DEBUG_MODE) {
            Log.i(str, str2);
        }
    }

    public static void w(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = EMPTY_LOG_MSG;
        }
        if (IS_DEBUG_MODE) {
            Log.w(str, str2);
        }
    }
}

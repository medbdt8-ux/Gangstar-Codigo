package com.tapjoy;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class TapjoyAppSettings {

    @NotNull
    public static final TapjoyAppSettings INSTANCE = new TapjoyAppSettings();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SharedPreferences f53165a;

    @Nullable
    public final String getConnectResult(@NotNull String paramsHash, long j10) {
        Intrinsics.checkNotNullParameter(paramsHash, "paramsHash");
        SharedPreferences sharedPreferences = f53165a;
        String string = sharedPreferences != null ? sharedPreferences.getString(TapjoyConstants.PREF_LAST_CONNECT_RESULT, null) : null;
        if (string != null && string.length() != 0 && paramsHash.length() > 0) {
            SharedPreferences sharedPreferences2 = f53165a;
            if (Intrinsics.areEqual(paramsHash, sharedPreferences2 != null ? sharedPreferences2.getString(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH, null) : null)) {
                SharedPreferences sharedPreferences3 = f53165a;
                long j11 = sharedPreferences3 != null ? sharedPreferences3.getLong(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES, -1L) : -1L;
                if (j11 < 0 || j11 >= j10) {
                    return string;
                }
            }
        }
        return null;
    }

    @Nullable
    public final String getLoggingLevel() {
        SharedPreferences sharedPreferences = f53165a;
        if (sharedPreferences != null) {
            return sharedPreferences.getString(TapjoyConstants.PREF_LOG_LEVEL, null);
        }
        return null;
    }

    public final void initSettings(@NotNull Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        f53165a = applicationContext.getSharedPreferences(TapjoyConstants.TJC_PREFERENCE, 0);
    }

    public final void removeConnectResult() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences.Editor editorRemove2;
        SharedPreferences.Editor editorRemove3;
        SharedPreferences sharedPreferences = f53165a;
        if ((sharedPreferences != null ? sharedPreferences.getString(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH, null) : null) != null) {
            SharedPreferences sharedPreferences2 = f53165a;
            if (sharedPreferences2 != null && (editorEdit = sharedPreferences2.edit()) != null && (editorRemove = editorEdit.remove(TapjoyConstants.PREF_LAST_CONNECT_RESULT)) != null && (editorRemove2 = editorRemove.remove(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH)) != null && (editorRemove3 = editorRemove2.remove(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES)) != null) {
                editorRemove3.apply();
            }
            TapjoyLog.d("Removed connect result");
        }
    }

    public final void saveConnectResultAndParams(@NotNull String result, @Nullable String str, long j10) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result.length() == 0 || str == null || str.length() == 0) {
            return;
        }
        SharedPreferences sharedPreferences = f53165a;
        SharedPreferences.Editor editorEdit = sharedPreferences != null ? sharedPreferences.edit() : null;
        if (editorEdit != null) {
            editorEdit.putString(TapjoyConstants.PREF_LAST_CONNECT_RESULT, result);
        }
        if (editorEdit != null) {
            editorEdit.putString(TapjoyConstants.PREF_LAST_CONNECT_PARAMS_HASH, str);
        }
        if (j10 >= 0) {
            if (editorEdit != null) {
                editorEdit.putLong(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES, j10);
            }
        } else if (editorEdit != null) {
            editorEdit.remove(TapjoyConstants.PREF_LAST_CONNECT_RESULT_EXPIRES);
        }
        TapjoyLog.d("Stored connect result: " + result);
        if (editorEdit != null) {
            editorEdit.apply();
        }
    }

    public final void saveLoggingLevel(@Nullable String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorRemove;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorPutString;
        if (str == null || str.length() == 0) {
            SharedPreferences sharedPreferences = f53165a;
            if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null && (editorRemove = editorEdit.remove(TapjoyConstants.PREF_LOG_LEVEL)) != null) {
                editorRemove.apply();
            }
            if (Intrinsics.areEqual((Object) null, "internal")) {
                TapjoyLog.setLoggingLevel(TJLogLevel.DEBUG, true);
                return;
            }
            return;
        }
        SharedPreferences sharedPreferences2 = f53165a;
        if (sharedPreferences2 != null && (editorEdit2 = sharedPreferences2.edit()) != null && (editorPutString = editorEdit2.putString(TapjoyConstants.PREF_LOG_LEVEL, str)) != null) {
            editorPutString.apply();
        }
        if (Intrinsics.areEqual(str, "internal")) {
            TapjoyLog.setLoggingLevel(TJLogLevel.DEBUG, true);
        }
        TapjoyLog.i("Server-side logging enabled");
    }
}

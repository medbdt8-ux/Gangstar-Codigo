package com.gameloft.cmp;

import androidx.preference.PreferenceManager;

/* JADX INFO: loaded from: classes5.dex */
public class PrefManager {
    public static String Get(String str, String str2) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(CMPSDK.GetActivity()).getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    public static void Remove(String str) {
        try {
            PreferenceManager.getDefaultSharedPreferences(CMPSDK.GetActivity()).edit().remove(str).apply();
        } catch (Exception unused) {
        }
    }

    public static void Set(String str, String str2) {
        try {
            PreferenceManager.getDefaultSharedPreferences(CMPSDK.GetActivity()).edit().putString(str, str2).apply();
        } catch (Exception unused) {
        }
    }
}

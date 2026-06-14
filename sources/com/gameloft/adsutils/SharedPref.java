package com.gameloft.adsutils;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes5.dex */
public class SharedPref {
    public static String Read(String str, String str2, String str3) {
        try {
            return AdsUtils.GetApplicationContext().getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Exception unused) {
            return str3;
        }
    }

    public static boolean Remove(String str, String str2) {
        try {
            SharedPreferences sharedPreferences = AdsUtils.GetApplicationContext().getSharedPreferences(str, 0);
            if (!sharedPreferences.contains(str2)) {
                return true;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(str2);
            editorEdit.apply();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean Save(String str, String str2, String str3) {
        try {
            SharedPreferences.Editor editorEdit = AdsUtils.GetApplicationContext().getSharedPreferences(str, 0).edit();
            editorEdit.putString(str2, str3);
            editorEdit.apply();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}

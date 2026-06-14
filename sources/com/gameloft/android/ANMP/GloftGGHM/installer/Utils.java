package com.gameloft.android.ANMP.GloftGGHM.installer;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class Utils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static HashMap f20130a = new HashMap();

    public static void clearPreference(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    public static String getInstallerUUID(Context context) {
        String preferenceString = getPreferenceString(context, GameInstaller.mPreferencesName, "GameInstaller_UUID");
        if (!preferenceString.isEmpty()) {
            return preferenceString;
        }
        String string = UUID.randomUUID().toString();
        setPreference(context, GameInstaller.mPreferencesName, "GameInstaller_UUID", string);
        return string;
    }

    public static boolean getPreferenceBoolean(Context context, String str, String str2, boolean z10) {
        return context.getSharedPreferences(str, 0).getBoolean(str2, z10);
    }

    public static boolean getPreferenceExists(Context context, String str, String str2) {
        return context.getSharedPreferences(str, 0).contains(str2);
    }

    public static int getPreferenceInt(Context context, String str, String str2, int i10) {
        return context.getSharedPreferences(str, 0).getInt(str2, i10);
    }

    public static long getPreferenceLong(Context context, String str, String str2, long j10) {
        return context.getSharedPreferences(str, 0).getLong(str2, j10);
    }

    public static String getPreferenceString(Context context, String str, String str2) {
        return context.getSharedPreferences(str, 0).getString(str2, "");
    }

    public static String getSDFolder(boolean z10) {
        return GameInstaller.sd_folder + "/";
    }

    public static String getSplitName(String str) {
        if (!str.contains(".split_")) {
            return "";
        }
        try {
            return str.substring(0, str.lastIndexOf(46));
        } catch (Exception unused) {
            return "";
        }
    }

    public static int getSplitNumber(String str) {
        if (!str.contains(".split_")) {
            return -1;
        }
        try {
            return Integer.parseInt(str.substring(str.lastIndexOf(95) + 1));
        } catch (Exception unused) {
            return -1;
        }
    }

    public static synchronized boolean hasBeenDownloaded(com.gameloft.android.ANMP.GloftGGHM.installer.utils.e eVar, boolean z10) {
        try {
        } catch (Exception unused) {
            return false;
        }
        return e.f20134c.containsKey(eVar.getFolder() + eVar.getName());
    }

    public static synchronized void markAsNotDownloaded(com.gameloft.android.ANMP.GloftGGHM.installer.utils.e eVar) {
        try {
            e.f20134c.remove(eVar.getFolder() + eVar.getName());
        } catch (Exception unused) {
        }
        e.f20135d = true;
    }

    public static synchronized void markAsSaved(boolean z10, com.gameloft.android.ANMP.GloftGGHM.installer.utils.e eVar) {
        try {
            if (!hasBeenDownloaded(eVar, false)) {
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(getSDFolder(z10) + "d_o_w_n_l_o_a_d_e_d.txt", true));
                String str = eVar.getFolder() + eVar.getName();
                bufferedWriter.write(str + "\n");
                bufferedWriter.close();
                e.f20134c.put(str, str);
            }
        } catch (Exception unused) {
        }
    }

    public static synchronized void requestResetDownloadedFile(boolean z10) {
        try {
            if (e.f20135d) {
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(getSDFolder(z10) + "d_o_w_n_l_o_a_d_e_d.txt", false));
                    Iterator it = e.f20134c.entrySet().iterator();
                    while (it.hasNext()) {
                        bufferedWriter.write(((String) ((Map.Entry) it.next()).getKey()) + "\n");
                    }
                    bufferedWriter.close();
                } catch (Exception unused) {
                }
                e.f20135d = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void setPreference(Context context, String str, String str2, Object obj) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
        if (obj instanceof String) {
            editorEdit.putString(str2, (String) obj);
        } else if (obj instanceof Integer) {
            editorEdit.putInt(str2, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Long) {
            editorEdit.putLong(str2, ((Long) obj).longValue());
        }
        editorEdit.apply();
    }

    public static void showAllTimers(boolean z10) {
        Iterator it = f20130a.entrySet().iterator();
        while (it.hasNext()) {
        }
    }

    public static void showDialog(Context context, String str, int i10) {
        Toast.makeText(context, str, i10).show();
    }

    public static void showTimer(String str, boolean z10) {
        if (f20130a.containsKey(str)) {
        }
    }

    public static void triggerEndTimer(String str) {
        if (f20130a.containsKey(str)) {
            ((e) f20130a.get(str)).add(Long.valueOf(System.currentTimeMillis()));
        }
    }

    public static void triggerStartTimer(String str) {
        if (f20130a.containsKey(str)) {
            ((e) f20130a.get(str)).add(Long.valueOf(System.currentTimeMillis()));
        } else {
            f20130a.put(str, new e(Long.valueOf(System.currentTimeMillis())));
        }
    }

    public static void windowFullScreen(Activity activity) {
        if (activity != null) {
            activity.getWindow().setFlags(1024, 1024);
            activity.requestWindowFeature(1);
        }
    }

    public static void showDialog(Context context, String str) {
        Toast.makeText(context, str, 0).show();
    }

    public static void showTimer(String str, int i10, int i11) {
        if (f20130a.containsKey(str)) {
        }
    }
}

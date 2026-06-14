package com.gameloft.android.ANMP.GloftGGHM.PushNotification;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.ironsource.C3411b4;
import io.didomi.sdk.config.app.SyncConfiguration;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class LocalPushManager {
    public static void CancelAlarm(Context context, String str) {
        ((AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntent.getBroadcast(context, Integer.parseInt(str.substring(7)), new Intent(context, (Class<?>) LocalPushReceiver.class), 201326592));
        SharedPreferences.Editor editorEdit = Prefs.get(context).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static void CancelAll() {
        Context applicationContext = SUtils.getApplicationContext();
        SharedPreferences sharedPreferences = Prefs.get(applicationContext);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Intent intent = new Intent(applicationContext, (Class<?>) LocalPushReceiver.class);
        for (int i10 = 100; i10 >= 0; i10--) {
            String str = "PN_LID_" + i10;
            if (sharedPreferences.contains(str)) {
                ((AlarmManager) applicationContext.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntent.getBroadcast(SUtils.getActivity(), i10, intent, 201326592));
                editorEdit.remove(str);
            }
        }
        editorEdit.putInt("PN_AID", 0);
        editorEdit.apply();
    }

    static void Init() {
        Context applicationContext = SUtils.getApplicationContext();
        if (applicationContext != null) {
            Prefs.get(applicationContext);
        }
    }

    public static void LoadAlarmInfo(Context context) {
        SharedPreferences sharedPreferences = Prefs.get(context);
        String str = "";
        int iIndexOf = 0;
        String str2 = "";
        for (int i10 = sharedPreferences.getInt("PN_AID", 0); i10 >= 0; i10--) {
            if (sharedPreferences.contains("PN_LID_" + i10)) {
                String string = sharedPreferences.getString("PN_LID_" + i10, null);
                Bundle bundle = new Bundle();
                int i11 = 0;
                while (iIndexOf < string.length()) {
                    int iIndexOf2 = string.indexOf("|key|");
                    int iIndexOf3 = string.indexOf(C3411b4.j.f36696b, iIndexOf2);
                    String strSubstring = string.substring(iIndexOf2 + 5, iIndexOf3);
                    string = string.substring(iIndexOf3 + 1);
                    iIndexOf = string.contains("|key|") ? string.indexOf("|key|") : string.length();
                    String strSubstring2 = string.substring(0, iIndexOf);
                    if ("delay".equals(strSubstring)) {
                        i11 = Integer.parseInt(strSubstring2);
                    } else if ("schedule_time".equals(strSubstring)) {
                        str = strSubstring2;
                    } else if ("lID".equals(strSubstring)) {
                        str2 = strSubstring2;
                    }
                    bundle.putString(strSubstring, strSubstring2);
                }
                if (!isExpired(str)) {
                    SetRestoredAlarm(context, str2, i10, bundle, i11);
                }
            }
        }
    }

    public static void SaveAlarmInfo(String str, String str2, Bundle bundle) {
        String str3 = "";
        for (String str4 : bundle.keySet()) {
            if (str4 != null && bundle.getString(str4) != null && bundle.getString(str4).length() > 0) {
                str3 = str3 + "|key|" + str4 + C3411b4.j.f36696b + bundle.getString(str4);
            }
        }
        SharedPreferences.Editor editorEdit = Prefs.get(SUtils.getApplicationContext()).edit();
        editorEdit.putString(str, str3 + "|key|delay=" + str2);
        editorEdit.apply();
    }

    static String SecondsToHours(int i10) {
        long j10 = i10 / SyncConfiguration.DEFAULT_FREQUENCY;
        long j11 = i10 % SyncConfiguration.DEFAULT_FREQUENCY;
        long j12 = j11 / 3600;
        long j13 = j11 % 3600;
        return j10 + " Days " + j12 + " Hours " + (j13 / 60) + " Minutes " + (j13 % 60) + " Seconds";
    }

    static String SetAlarm(Bundle bundle, int i10) {
        int slot = getSlot();
        Context applicationContext = SUtils.getApplicationContext();
        SharedPreferences.Editor editorEdit = Prefs.get(applicationContext).edit();
        editorEdit.putInt("PN_AID", slot);
        editorEdit.apply();
        Calendar.getInstance().add(13, i10);
        String packageName = applicationContext.getPackageName();
        bundle.putString("lID", "PN_LID_" + slot);
        Intent intent = new Intent(applicationContext, (Class<?>) LocalPushReceiver.class);
        intent.putExtra(packageName + ".alarm_content", bundle);
        PendingIntent broadcast = PendingIntent.getBroadcast(SUtils.getActivity(), slot, intent, 201326592);
        AlarmManager alarmManager = (AlarmManager) applicationContext.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (canScheduleExactAlarms(alarmManager)) {
            alarmManager.setExact(2, SystemClock.elapsedRealtime() + ((long) (i10 * 1000)), broadcast);
        } else {
            alarmManager.set(2, SystemClock.elapsedRealtime() + ((long) (i10 * 1000)), broadcast);
        }
        SaveAlarmInfo("PN_LID_" + slot, Integer.toString(i10), bundle);
        return "PN_LID_" + slot;
    }

    static void SetRestoredAlarm(Context context, String str, int i10, Bundle bundle, int i11) {
        getSlot();
        Calendar.getInstance().add(13, i11);
        String packageName = context.getPackageName();
        bundle.putString("lID", str);
        Intent intent = new Intent(context, (Class<?>) LocalPushReceiver.class);
        intent.putExtra(packageName + ".alarm_content", bundle);
        PendingIntent broadcast = PendingIntent.getBroadcast(context, i10, intent, 201326592);
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        if (canScheduleExactAlarms(alarmManager)) {
            alarmManager.setExact(2, SystemClock.elapsedRealtime() + ((long) (i11 * 1000)), broadcast);
        } else {
            alarmManager.set(2, SystemClock.elapsedRealtime() + ((long) (i11 * 1000)), broadcast);
        }
        SaveAlarmInfo(str, Integer.toString(i11), bundle);
    }

    public static void TriggerAlarm(Context context, String str) {
        if (context != null) {
            try {
                SharedPreferences sharedPreferences = Prefs.get(context);
                String str2 = "";
                if (sharedPreferences.contains(str)) {
                    String string = sharedPreferences.getString(str, null);
                    Bundle bundle = new Bundle();
                    int i10 = 0;
                    while (i10 < string.length()) {
                        int iIndexOf = string.indexOf("|key|");
                        int iIndexOf2 = string.indexOf(C3411b4.j.f36696b, iIndexOf);
                        String strSubstring = string.substring(iIndexOf + 5, iIndexOf2);
                        string = string.substring(iIndexOf2 + 1);
                        int iIndexOf3 = string.contains("|key|") ? string.indexOf("|key|") : string.length();
                        String strSubstring2 = string.substring(0, iIndexOf3);
                        if ("schedule_time".equals(strSubstring)) {
                            str2 = strSubstring2;
                        } else {
                            "lID".equals(strSubstring);
                        }
                        bundle.putString(strSubstring, strSubstring2);
                        i10 = iIndexOf3;
                    }
                    if (isExpired(str2)) {
                        CancelAlarm(context, str);
                        if (SimplifiedAndroidUtils.f19542m == null) {
                            a aVar = new a(context);
                            SimplifiedAndroidUtils.f19542m = aVar;
                            aVar.open();
                        }
                        SimplifiedAndroidUtils.f19542m.deletePNRecord("pn_alarm_id", str);
                        SimplifiedAndroidUtils.BackupDatabase();
                        return;
                    }
                    String packageName = context.getPackageName();
                    int i11 = Integer.parseInt(str.substring(7));
                    Intent intent = new Intent(context, (Class<?>) LocalPushReceiver.class);
                    intent.putExtra(packageName + ".alarm_content", bundle);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, i11, intent, 201326592);
                    AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
                    if (canScheduleExactAlarms(alarmManager)) {
                        alarmManager.setExact(2, SystemClock.elapsedRealtime(), broadcast);
                    } else {
                        alarmManager.set(2, SystemClock.elapsedRealtime(), broadcast);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    static boolean canScheduleExactAlarms(AlarmManager alarmManager) {
        int i10 = Build.VERSION.SDK_INT;
        return i10 >= 31 ? alarmManager.canScheduleExactAlarms() : i10 < 31;
    }

    static int getSlot() {
        int i10 = 0;
        while (true) {
            if (!Prefs.get(SUtils.getApplicationContext()).contains("PN_LID_" + i10)) {
                return i10;
            }
            i10++;
        }
    }

    static boolean isExpired(String str) {
        try {
            return new SimpleDateFormat("EEE MMM dd kk:mm:ss yyyy", Locale.US).parse(str).before(new Date());
        } catch (Exception unused) {
            return true;
        }
    }
}

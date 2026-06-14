package com.gameloft.android.ANMP.GloftGGHM.iab.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.provider.Settings;
import com.gameloft.android.ANMP.GloftGGHM.R;
import com.ironsource.C3411b4;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Random;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public class SUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f19949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Activity f19950b;

    public static String GetSerialKey() {
        try {
            String line = new BufferedReader(new InputStreamReader(getContext().getResources().openRawResource(R.raw.f19602d), Charset.forName("UTF-8"))).readLine();
            return line == null ? "null" : line;
        } catch (Exception unused) {
            return "null";
        }
    }

    public static String ReadFile(String str) {
        try {
            File file = new File(str);
            byte[] bArr = new byte[(int) file.length()];
            FileInputStream fileInputStream = new FileInputStream(file);
            fileInputStream.read(bArr);
            fileInputStream.close();
            return new String(bArr);
        } catch (Exception e10) {
            dbg_exception(e10);
            return null;
        }
    }

    public static byte[] ReadFileByte(String str) {
        try {
            File file = new File(str);
            byte[] bArr = new byte[(int) file.length()];
            FileInputStream fileInputStream = new FileInputStream(file);
            fileInputStream.read(bArr);
            fileInputStream.close();
            return bArr;
        } catch (Exception e10) {
            dbg_exception(e10);
            return null;
        }
    }

    public static boolean WriteFile(String str, String str2) {
        try {
            dbg("SUtils", "WriteFile(), File = " + str);
            File file = new File(str);
            if (!file.exists()) {
                new File(file.getParent()).mkdirs();
                file.createNewFile();
            }
        } catch (Exception unused) {
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream);
            outputStreamWriter.append((CharSequence) str2);
            outputStreamWriter.flush();
            outputStreamWriter.close();
            fileOutputStream.close();
            return true;
        } catch (Exception e10) {
            dbg_exception(e10);
            return true;
        }
    }

    private static void dbg(String str, String str2) {
    }

    private static void dbg_exception(Exception exc) {
    }

    private static void err(String str, String str2) {
    }

    public static Activity getActivity() {
        return f19950b;
    }

    public static Context getContext() {
        if (f19949a == null) {
            err("SUtils", "getContext currentContext NOT PREVIOUSLY SET!!!");
        }
        return f19949a;
    }

    public static String getOverriddenSetting(String str, String str2) {
        String line;
        try {
            FileReader fileReader = new FileReader(str);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (line.startsWith(str2)) {
                    line = line.substring(line.indexOf(C3411b4.j.f36696b) + 1).trim();
                    break;
                }
            }
            bufferedReader.close();
            fileReader.close();
            return line;
        } catch (Exception unused) {
            dbg("SUtils", "Testing configuration file not found.It's path: " + str);
            return null;
        }
    }

    public static boolean getOverriddenSettingBoolean(String str, String str2) {
        String overriddenSetting = getOverriddenSetting(str, str2);
        if (overriddenSetting == null || overriddenSetting.length() <= 0) {
            return false;
        }
        return Boolean.valueOf(overriddenSetting).booleanValue();
    }

    public static boolean getPreferenceBoolean(String str, boolean z10, String str2) {
        try {
            boolean z11 = getContext().getSharedPreferences(str2, 0).getBoolean(str, z10);
            dbg("SUtils", "getPreferenceBoolean(" + str + ", " + z10 + " " + z11 + ", " + str2 + ")");
            return z11;
        } catch (Exception unused) {
            dbg("SUtils", "getPreferenceBoolean(" + str + ", " + z10 + " false, " + str2 + ")");
            return false;
        }
    }

    public static int getPreferenceInt(String str, int i10, String str2) {
        int i11 = getContext().getSharedPreferences(str2, 0).getInt(str, i10);
        dbg("SUtils", "getPreferenceInt(" + str + ", " + i10 + " " + i11 + ", " + str2 + ")");
        return i11;
    }

    public static long getPreferenceLong(String str, long j10, String str2) {
        long j11 = getContext().getSharedPreferences(str2, 0).getLong(str, j10);
        dbg("SUtils", "getPreferenceLong(" + str + ", " + j10 + " " + Long.valueOf(j11) + ", " + str2 + ")");
        return j11;
    }

    public static String getPreferenceString(String str, String str2) {
        String string = getContext().getSharedPreferences(str2, 0).getString(str, "");
        dbg("SUtils", "getPreferenceString(" + str + ", " + string + ", " + str2 + ")");
        return string;
    }

    public static InputStream getResourceAsStream(String str) {
        try {
            return f19949a.getAssets().open(str);
        } catch (IOException e10) {
            dbg_exception(e10);
            return null;
        }
    }

    protected static int getUniqueCode(int i10, int i11) {
        return (int) ((((double) ((i11 - i10) + 1)) * new Random().nextDouble()) + ((double) i10));
    }

    private static void info(String str, String str2) {
    }

    public static boolean isAirplaneModeOn() {
        return Settings.System.getInt(f19949a.getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    protected static String[] readTextFile(String str, String str2) {
        String str3;
        InputStream resourceAsStream = getResourceAsStream(str);
        try {
            byte[] bArr = new byte[resourceAsStream.available()];
            resourceAsStream.read(bArr);
            str3 = new String(bArr, str2);
            try {
                resourceAsStream.close();
            } catch (IOException e10) {
                e = e10;
                dbg_exception(e);
            } catch (Exception e11) {
                e = e11;
                dbg_exception(e);
            }
        } catch (IOException e12) {
            e = e12;
            str3 = null;
        } catch (Exception e13) {
            e = e13;
            str3 = null;
        }
        if (str3 == null) {
            return null;
        }
        Vector vector = new Vector();
        String str4 = "";
        for (int i10 = 0; i10 < str3.length(); i10++) {
            char cCharAt = str3.charAt(i10);
            if (cCharAt == '\n') {
                vector.addElement(str4);
                str4 = "";
            } else {
                str4 = str4 + cCharAt;
            }
        }
        String[] strArr = new String[vector.size()];
        vector.copyInto(strArr);
        return strArr;
    }

    public static void release() {
        dbg("SUtils", "Release context");
        f19949a = null;
    }

    public static void removePreference(String str, String str2) {
        dbg("SUtils", "removePreference(" + str + ", " + str2 + ")");
        SharedPreferences.Editor editorEdit = getContext().getSharedPreferences(str2, 0).edit();
        editorEdit.remove(str);
        editorEdit.commit();
    }

    public static void runOnUiThread(Runnable runnable) {
        try {
            ((Activity) getContext()).runOnUiThread(runnable);
        } catch (Exception unused) {
        }
    }

    public static void setActivity(Activity activity) {
        dbg("SUtils", "Set activity");
        f19950b = activity;
    }

    public static void setAirplaneMode(boolean z10) {
        boolean zIsAirplaneModeOn = isAirplaneModeOn();
        if (zIsAirplaneModeOn && z10) {
            return;
        }
        if (zIsAirplaneModeOn || z10) {
            if (zIsAirplaneModeOn && !z10) {
                Settings.System.putInt(f19949a.getContentResolver(), "airplane_mode_on", 0);
                Intent intent = new Intent("android.intent.action.AIRPLANE_MODE");
                intent.putExtra("state", 0);
                f19949a.sendBroadcast(intent);
                return;
            }
            if (zIsAirplaneModeOn || !z10) {
                return;
            }
            Settings.System.putInt(f19949a.getContentResolver(), "airplane_mode_on", 1);
            Intent intent2 = new Intent("android.intent.action.AIRPLANE_MODE");
            intent2.putExtra("state", 1);
            f19949a.sendBroadcast(intent2);
        }
    }

    public static void setContext(Context context) {
        dbg("SUtils", "Set context");
        f19949a = context;
    }

    public static void setOverriddenSetting(String str, String str2, String str3) {
        String line;
        int i10;
        FileWriter fileWriter;
        BufferedWriter bufferedWriter;
        try {
            FileReader fileReader = new FileReader(str);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                line = bufferedReader.readLine();
                i10 = 0;
                if (line == null) {
                    break;
                }
                if (line.startsWith(str2)) {
                    dbg("SUtils", "Data read:" + line);
                    line = line.substring(0, line.indexOf(C3411b4.j.f36696b) + 1).trim();
                    dbg("SUtils", "Data read:" + line);
                    i10 = 1;
                    break;
                }
            }
            bufferedReader.close();
            fileReader.close();
            dbg("SUtils", "now writting...");
            if (line != null) {
                fileWriter = new FileWriter(str);
                bufferedWriter = new BufferedWriter(fileWriter);
            } else {
                fileWriter = new FileWriter(str, true);
                bufferedWriter = new BufferedWriter(fileWriter);
            }
            while (i10 >= 0) {
                bufferedWriter.newLine();
                i10--;
            }
            bufferedWriter.write(str2 + C3411b4.j.f36696b + str3);
            dbg("SUtils", "done writting");
            bufferedWriter.close();
            fileWriter.close();
        } catch (Exception e10) {
            dbg_exception(e10);
            dbg("SUtils", "Exception" + e10.getMessage());
        }
    }

    public static void setPreference(String str, Object obj, String str2) {
        dbg("SUtils", "setPreferences(" + str + ", " + obj + ", " + str2 + ")");
        SharedPreferences.Editor editorEdit = getContext().getSharedPreferences(str2, 0).edit();
        if (obj instanceof String) {
            editorEdit.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            editorEdit.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Long) {
            editorEdit.putLong(str, ((Long) obj).longValue());
        }
        editorEdit.commit();
    }

    public static String getPreferenceString(String str, String str2, String str3) {
        String string = getContext().getSharedPreferences(str3, 0).getString(str, str2);
        dbg("SUtils", "getPreferenceString(" + str + ", " + str2 + " " + string + ", " + str3 + ")");
        return string;
    }

    public static byte[] ReadFileByte(int i10) {
        InputStream inputStreamOpenRawResource = f19949a.getResources().openRawResource(i10);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            for (int i11 = inputStreamOpenRawResource.read(); i11 != -1; i11 = inputStreamOpenRawResource.read()) {
                byteArrayOutputStream.write(i11);
            }
            inputStreamOpenRawResource.close();
        } catch (IOException e10) {
            dbg_exception(e10);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String ReadFile(int i10) {
        InputStream inputStreamOpenRawResource = f19949a.getResources().openRawResource(i10);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            for (int i11 = inputStreamOpenRawResource.read(); i11 != -1; i11 = inputStreamOpenRawResource.read()) {
                byteArrayOutputStream.write(i11);
            }
            inputStreamOpenRawResource.close();
        } catch (IOException e10) {
            dbg_exception(e10);
        }
        return byteArrayOutputStream.toString();
    }

    public static boolean WriteFile(String str, byte[] bArr) {
        try {
            dbg("SUtils", "WriteFile(), File = " + str);
            File file = new File(str);
            if (!file.exists()) {
                new File(file.getParent()).mkdirs();
                file.createNewFile();
            }
        } catch (Exception unused) {
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            DataOutputStream dataOutputStream = new DataOutputStream(fileOutputStream);
            dataOutputStream.write(bArr, 0, bArr.length);
            dataOutputStream.flush();
            dataOutputStream.close();
            fileOutputStream.close();
            return true;
        } catch (Exception e10) {
            dbg_exception(e10);
            return true;
        }
    }
}

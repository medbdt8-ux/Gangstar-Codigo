package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.Toast;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.common.C;
import androidx.webkit.internal.AssetHelper;
import com.gameloft.android.ANMP.GloftGGHM.FrameworkApplication;
import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.CheckNetworkConnection;
import com.gameloft.android.ANMP.GloftGGHM.R;
import com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller;
import com.ironsource.C3411b4;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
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
import java.security.MessageDigest;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class SUtils implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Activity f19237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static Context f19238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f19239c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f19240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Toast f19241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int[] f19242g = new int[4];

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f19243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f19244b;

        /* JADX INFO: renamed from: com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils$a$a, reason: collision with other inner class name */
        class RunnableC0280a implements Runnable {
            RunnableC0280a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (SUtils.f19241f == null) {
                        Context applicationContext = SUtils.getApplicationContext();
                        a aVar = a.this;
                        Toast unused = SUtils.f19241f = Toast.makeText(applicationContext, aVar.f19243a, aVar.f19244b);
                    }
                    SUtils.f19241f.setText(a.this.f19243a);
                    SUtils.f19241f.setDuration(a.this.f19244b);
                    View view = SUtils.f19241f.getView();
                    if (view == null || !view.isShown()) {
                        SUtils.f19241f.show();
                    }
                } catch (Exception unused2) {
                }
            }
        }

        a(String str, int i10) {
            this.f19243a = str;
            this.f19244b = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SUtils.runOnUiThread(new RunnableC0280a());
        }
    }

    public static String GenerateUUID() {
        return UUID.randomUUID().toString();
    }

    public static String GetSerialKey() {
        try {
            String line = new BufferedReader(new InputStreamReader(getApplicationContext().getResources().openRawResource(R.raw.f19602d), Charset.forName("UTF-8"))).readLine();
            return line == null ? "null" : line;
        } catch (Exception unused) {
            return "null";
        }
    }

    public static Signature[] GetSignatures() throws PackageManager.NameNotFoundException {
        Context applicationContext = getApplicationContext();
        if (Build.VERSION.SDK_INT < 28) {
            return applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), 64).signatures;
        }
        SigningInfo signingInfo = applicationContext.getPackageManager().getPackageInfo(applicationContext.getPackageName(), C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
        return signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
    }

    public static String ReadFile(String str) {
        try {
            File file = new File(str);
            byte[] bArr = new byte[(int) file.length()];
            FileInputStream fileInputStream = new FileInputStream(file);
            fileInputStream.read(bArr);
            fileInputStream.close();
            return new String(bArr);
        } catch (Exception unused) {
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
        } catch (Exception unused) {
            return null;
        }
    }

    public static void ShowMessageFromID(String str, int i10) {
        int identifier = getApplicationContext().getResources().getIdentifier(str, TypedValues.Custom.S_STRING, getApplicationContext().getPackageName());
        if (identifier != 0) {
            ShowToastMessage(getApplicationContext().getResources().getString(identifier), i10);
        }
    }

    public static void ShowToastMessage(String str, int i10) {
        if (getApplicationContext() == null) {
            return;
        }
        new Thread(new a(str, i10)).start();
    }

    public static boolean WriteFile(String str, String str2) {
        try {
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
        } catch (Exception unused2) {
            return true;
        }
    }

    public static boolean canCheckInjectedIGP(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("injectedIGP");
        sb2.append(getGameName());
        return getPreferenceInt(context, "retryNumIGP", 0, sb2.toString()) <= 1;
    }

    public static boolean canCheckInjectedSerialKey(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("injectedIGP");
        sb2.append(getGameName());
        return getPreferenceInt(context, "retryNumSerialKey", 0, sb2.toString()) <= 1;
    }

    public static void checkNewVersionInstalled(Context context) {
        String preferenceString = getPreferenceString(context, "versionInstalled", "", "injectedIGP" + getGameName());
        if (TextUtils.isEmpty(preferenceString)) {
            setPreference("versionInstalled", "97031", "injectedIGP" + getGameName());
            return;
        }
        if (preferenceString.equals("97031")) {
            return;
        }
        setPreference(context, "retryNumIGP", 0, "injectedIGP" + getGameName());
        setPreference(context, "retryNumSerialKey", 0, "injectedIGP" + getGameName());
        setPreference(context, "versionInstalled", "97031", "injectedIGP" + getGameName());
    }

    public static void createNoMedia(String str) {
        if (str == null) {
            return;
        }
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(str + "/.nomedia");
            if (file2.exists()) {
                return;
            }
            file2.createNewFile();
        } catch (Exception unused) {
        }
    }

    public static void deleteFile(String str) {
        File file = new File(str);
        if (file.exists()) {
            file.delete();
        }
    }

    public static boolean doesZipContains(String str, String str2) {
        try {
            java.util.zip.ZipFile zipFile = new java.util.zip.ZipFile(str2);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (!zipEntryNextElement.isDirectory() && zipEntryNextElement.getName().endsWith(str)) {
                    return true;
                }
            }
            zipFile.close();
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String extractSOFile(Pair<String, String> pair) {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream((String) pair.second));
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                if (!nextEntry.isDirectory() && nextEntry.getName().endsWith((String) pair.first)) {
                    byte[] bArr = new byte[1024];
                    new File(GameInstaller.LIBS_PATH).mkdirs();
                    FileOutputStream fileOutputStream = new FileOutputStream(GameInstaller.LIBS_PATH + "/" + ((String) pair.first));
                    while (true) {
                        int i10 = zipInputStream.read(bArr, 0, 1024);
                        if (i10 <= -1) {
                            GameInstaller.makeLibExecutable(GameInstaller.LIBS_PATH + "/" + ((String) pair.first));
                            return (String) pair.first;
                        }
                        fileOutputStream.write(bArr, 0, i10);
                    }
                }
            }
            zipInputStream.close();
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean genericUnzipArchive(String str, String str2) {
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(new FileInputStream(str)));
            byte[] bArr = new byte[4096];
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return true;
                }
                String strValidateFilename = validateFilename(nextEntry.getName(), str2);
                if (nextEntry.isDirectory()) {
                    File file = new File(strValidateFilename);
                    if (!file.isDirectory() && !file.mkdirs()) {
                        throw new IOException("Failed to create directory: " + file);
                    }
                } else {
                    FileOutputStream fileOutputStream = new FileOutputStream(strValidateFilename);
                    while (true) {
                        int i10 = zipInputStream.read(bArr);
                        if (i10 == -1) {
                            break;
                        }
                        fileOutputStream.write(bArr, 0, i10);
                    }
                    fileOutputStream.close();
                }
                zipInputStream.closeEntry();
            }
        } catch (IOException unused) {
            return false;
        }
    }

    public static Activity getActivity() {
        return f19237a;
    }

    public static Vector<Pair<String, String>> getAllSoFilesPairs() {
        Iterator it = ((HashMap) getApplicationContext().getSharedPreferences("FilesLocation", 0).getAll()).entrySet().iterator();
        Vector<Pair<String, String>> vector = new Vector<>();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair<String, String> pair = new Pair<>(entry.getKey(), entry.getValue());
            if (((String) pair.first).endsWith(".so")) {
                vector.add(pair);
            }
            it.remove();
        }
        return vector;
    }

    public static Context getApplicationContext() {
        if (f19238b == null) {
            f19238b = FrameworkApplication.getContext();
        }
        return f19238b;
    }

    public static byte[] getAssetAsString(String str) {
        try {
            if (str.startsWith(".")) {
                str = str.substring(1);
            }
            DataInputStream dataInputStream = new DataInputStream(getApplicationContext().getAssets().open(str, 2));
            byte[] bArr = new byte[dataInputStream.available()];
            dataInputStream.readFully(bArr);
            dataInputStream.close();
            return bArr;
        } catch (IOException unused) {
            return null;
        }
    }

    public static long getFreeSpace(String str) {
        try {
            File file = str.contains(getApplicationContext().getPackageName()) ? new File(str.substring(0, str.indexOf(getApplicationContext().getPackageName()))) : str == getSDFolder() ? new File("/sdcard/") : new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            return new StatFs(file.getAbsolutePath()).getAvailableBytes();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static int[] getGLUID(String str) {
        int[] iArr = new int[4];
        try {
            String str2 = str + SUtils.class.getPackage().getName().replace(".GLUtils", "");
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(str2.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            iArr[0] = getInt(bArrDigest, 0);
            iArr[1] = getInt(bArrDigest, 4);
            iArr[2] = getInt(bArrDigest, 8);
            iArr[3] = getInt(bArrDigest, 12);
        } catch (Exception unused) {
        }
        return iArr;
    }

    public static String getGameName() {
        try {
            String str = getPackage();
            return str.indexOf("com.gameloft.android.") == -1 ? str : str.substring(21);
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getInjectedIGP(Context context) {
        if (context == null) {
            return "";
        }
        if (f19240e == null) {
            String strRetrieveSavedInjectedIGP = retrieveSavedInjectedIGP(context);
            if (!TextUtils.isEmpty(strRetrieveSavedInjectedIGP)) {
                try {
                    f19240e = DefReader.getInstance().getPlainDef(strRetrieveSavedInjectedIGP, "GGHM");
                } catch (Exception unused) {
                    f19240e = "";
                }
            }
        }
        if (TextUtils.isEmpty(f19240e)) {
            f19240e = "";
        }
        return f19240e;
    }

    public static String getInjectedOverriddenSettings(String str, String str2) {
        String line;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getApplicationContext().getAssets().open(str)));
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
            return line;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0 A[Catch: Exception -> 0x0225, TRY_LEAVE, TryCatch #0 {Exception -> 0x0225, blocks: (B:6:0x001f, B:8:0x0029, B:10:0x002f, B:12:0x003b, B:14:0x0045, B:18:0x0060, B:20:0x0063, B:22:0x006b, B:23:0x0072, B:25:0x0075, B:27:0x007d, B:30:0x009a, B:32:0x00a0, B:28:0x0095, B:45:0x0129, B:47:0x012f, B:50:0x013d, B:52:0x0140, B:54:0x0148, B:55:0x014f, B:57:0x0152, B:59:0x015a, B:62:0x0177, B:64:0x017d, B:60:0x0172, B:81:0x021d, B:80:0x0207, B:82:0x0220), top: B:95:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1 A[Catch: Exception -> 0x0124, TryCatch #1 {Exception -> 0x0124, blocks: (B:33:0x00bb, B:35:0x00c1, B:36:0x00c5, B:38:0x00e4, B:40:0x0103, B:42:0x010d), top: B:97:0x00bb }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e4 A[Catch: Exception -> 0x0124, TryCatch #1 {Exception -> 0x0124, blocks: (B:33:0x00bb, B:35:0x00c1, B:36:0x00c5, B:38:0x00e4, B:40:0x0103, B:42:0x010d), top: B:97:0x00bb }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017d A[Catch: Exception -> 0x0225, TRY_LEAVE, TryCatch #0 {Exception -> 0x0225, blocks: (B:6:0x001f, B:8:0x0029, B:10:0x002f, B:12:0x003b, B:14:0x0045, B:18:0x0060, B:20:0x0063, B:22:0x006b, B:23:0x0072, B:25:0x0075, B:27:0x007d, B:30:0x009a, B:32:0x00a0, B:28:0x0095, B:45:0x0129, B:47:0x012f, B:50:0x013d, B:52:0x0140, B:54:0x0148, B:55:0x014f, B:57:0x0152, B:59:0x015a, B:62:0x0177, B:64:0x017d, B:60:0x0172, B:81:0x021d, B:80:0x0207, B:82:0x0220), top: B:95:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019e A[Catch: Exception -> 0x0202, TryCatch #4 {Exception -> 0x0202, blocks: (B:65:0x0198, B:67:0x019e, B:68:0x01a2, B:70:0x01c2), top: B:103:0x0198 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01c2 A[Catch: Exception -> 0x0202, TRY_LEAVE, TryCatch #4 {Exception -> 0x0202, blocks: (B:65:0x0198, B:67:0x019e, B:68:0x01a2, B:70:0x01c2), top: B:103:0x0198 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getInjectedSerialKey(android.content.Context r16) {
        /*
            Method dump skipped, instruction units count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils.getInjectedSerialKey(android.content.Context):java.lang.String");
    }

    public static int getInt(byte[] bArr, int i10) {
        return ((((((bArr[i10] & 255) << 8) + (bArr[i10 + 1] & 255)) << 8) + (bArr[i10 + 2] & 255)) << 8) + (bArr[i10 + 3] & 255);
    }

    public static String getMetaDataValue(String str) {
        try {
            Object obj = getApplicationContext().getPackageManager().getApplicationInfo(getApplicationContext().getPackageName(), 128).metaData.get(str);
            String string = obj != null ? obj.toString() : "";
            return TextUtils.isEmpty(string) ? "" : string;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getOBBFolder() {
        return Environment.getExternalStorageDirectory() + "/Android/obb/" + getApplicationContext().getPackageName();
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

    public static String getPackage() {
        return getApplicationContext().getPackageName();
    }

    public static boolean getPreferenceBoolean(String str, boolean z10, String str2) {
        return getPreferenceBoolean(getApplicationContext(), str, z10, str2);
    }

    public static int getPreferenceInt(String str, int i10, String str2) {
        return getPreferenceInt(getApplicationContext(), str, i10, str2);
    }

    public static long getPreferenceLong(String str, long j10, String str2) {
        return getPreferenceLong(getApplicationContext(), str, j10, str2);
    }

    public static String getPreferenceString(String str, String str2) {
        return getPreferenceString(getApplicationContext(), str, str2);
    }

    public static InputStream getResourceAsStream(String str) {
        try {
            return getApplicationContext().getAssets().open(str);
        } catch (IOException unused) {
            return null;
        }
    }

    public static String getSDFolder() {
        String preferenceString = getPreferenceString(getApplicationContext(), "SDFolder", GameInstaller.mPreferencesName);
        if (preferenceString != "") {
            return preferenceString;
        }
        File externalFilesDir = getApplicationContext().getExternalFilesDir(null);
        if (externalFilesDir != null) {
            preferenceString = externalFilesDir.getAbsolutePath();
        }
        return preferenceString != "" ? preferenceString : "/sdcard/Android/obb/com.gameloft.android.ANMP.GloftGGHM";
    }

    public static String getSaveFolder() {
        try {
            return getApplicationContext().getFilesDir().toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public static int getTotalSpace() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            int blockCountLong = (int) ((statFs.getBlockCountLong() * statFs.getBlockSizeLong()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            if (blockCountLong < 0) {
                return 0;
            }
            return blockCountLong;
        } catch (Exception unused) {
            return 0;
        }
    }

    protected static int getUniqueCode(int i10, int i11) {
        return (int) ((((double) ((i11 - i10) + 1)) * new Random().nextDouble()) + ((double) i10));
    }

    public static String getVersionInstalled() {
        try {
            return getApplicationContext().getPackageManager().getPackageInfo(getApplicationContext().getPackageName(), 128).versionName;
        } catch (Exception unused) {
            return "9.7.0";
        }
    }

    public static String getZipPathForFile(String str) {
        String string = getApplicationContext().getSharedPreferences("FilesLocation", 0).getString(str, "");
        if (string == "") {
            return null;
        }
        return string;
    }

    public static int hasConnectivity() {
        int iDetectConnectionType = CheckNetworkConnection.DetectConnectionType(getApplicationContext());
        return (iDetectConnectionType <= 0 || iDetectConnectionType >= 9) ? 0 : 1;
    }

    public static void inGameVideoSetSkipEnabled(boolean z10) {
    }

    public static void increaseRetryCountIGP(Context context) {
        int preferenceInt = getPreferenceInt(context, "retryNumIGP", 0, "injectedIGP" + getGameName()) + 1;
        if (preferenceInt < 3) {
            setPreference(context, "retryNumIGP", Integer.valueOf(preferenceInt), "injectedIGP" + getGameName());
        }
    }

    public static void increaseRetryCountSerialKey(Context context) {
        int preferenceInt = getPreferenceInt(context, "retryNumSerialKey", 0, "injectedIGP" + getGameName()) + 1;
        if (preferenceInt < 3) {
            setPreference(context, "retryNumSerialKey", Integer.valueOf(preferenceInt), "injectedIGP" + getGameName());
        }
    }

    public static void init() {
    }

    public static void initializeTheFilesList() {
        SharedPreferences.Editor editorEdit = getApplicationContext().getSharedPreferences("FilesLocation", 0).edit();
        editorEdit.clear();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getPreferenceString("SDFolder", getSDFolder(), GameInstaller.mPreferencesName));
        String str = File.separator;
        sb2.append(str);
        sb2.append(getPreferenceString("ExtraFile", "", GameInstaller.mPreferencesName));
        String string = sb2.toString();
        String str2 = Environment.getExternalStorageDirectory() + "/Android/obb/" + getApplicationContext().getPackageName() + str + getPreferenceString("PatchFileName", "", "ExpansionPrefs");
        String str3 = Environment.getExternalStorageDirectory() + "/Android/obb/" + getApplicationContext().getPackageName() + str + getPreferenceString("MainFileName", "", "ExpansionPrefs");
        File file = new File(str3);
        if (file.exists() && !file.isDirectory()) {
            saveLocation(editorEdit, str3);
        }
        File file2 = new File(str2);
        if (file2.exists() && !file2.isDirectory()) {
            saveLocation(editorEdit, str2);
        }
        File file3 = new File(string);
        if (file3.exists() && !file3.isDirectory()) {
            saveLocation(editorEdit, string);
        }
        editorEdit.apply();
    }

    private static String inputStreamToString(InputStream inputStream, String str) throws IOException {
        return new String(inputStreamToString(inputStream), str);
    }

    public static boolean isAirplaneModeOn() {
        return Settings.System.getInt(getApplicationContext().getContentResolver(), "airplane_mode_on", 0) != 0;
    }

    protected static void logWindowMessage(Context context, String str) {
    }

    public static Bundle nativeGetPreference(Bundle bundle) {
        int i10 = bundle.getInt("npDataType");
        String string = bundle.getString("npKey");
        String string2 = bundle.getString("npPrefName");
        if (i10 == 0) {
            bundle.putInt("npResult", getPreferenceInt(getApplicationContext(), string, bundle.getInt("npDefaultValue"), string2));
        } else if (i10 == 1) {
            bundle.putLong("npResult", getPreferenceLong(getApplicationContext(), string, bundle.getLong("npDefaultValue"), string2));
        } else if (i10 == 2) {
            bundle.putBoolean("npResult", getPreferenceBoolean(getApplicationContext(), string, bundle.getBoolean("npDefaultValue"), string2));
        } else if (i10 == 3) {
            bundle.putString("npResult", getPreferenceString(getApplicationContext(), string, bundle.getString("npDefaultValue"), string2));
        }
        return bundle;
    }

    public static void nativeSetPreference(Bundle bundle) {
        Object num;
        Object obj;
        int i10 = bundle.getInt("npDataType");
        String string = bundle.getString("npKey");
        String string2 = bundle.getString("npPrefName");
        if (i10 == 0) {
            num = new Integer(bundle.getInt("npData"));
        } else if (i10 == 1) {
            num = new Long(bundle.getLong("npData"));
        } else if (i10 == 2) {
            num = new Boolean(bundle.getBoolean("npData"));
        } else {
            if (i10 != 3) {
                obj = null;
                setPreference(getApplicationContext(), string, obj, string2);
            }
            num = new String(bundle.getString("npData"));
        }
        obj = num;
        setPreference(getApplicationContext(), string, obj, string2);
    }

    protected static String[] objectArrayToStringArray(Object[] objArr) {
        int length = objArr.length;
        String[] strArr = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            strArr[i10] = objArr[i10].toString();
        }
        return strArr;
    }

    public static native void onVideoFinished();

    private static void putKeyValue(SharedPreferences.Editor editor, String str, Object obj) {
        if (obj instanceof String) {
            editor.putString(str, (String) obj);
            return;
        }
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
        } else if (obj instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
        }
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
            } catch (IOException | Exception unused) {
            }
        } catch (IOException | Exception unused2) {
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

    public static boolean removeDirectoryRecursively(String str) {
        return removeFileDirectoryRecursively(new File(str));
    }

    public static boolean removeFileDirectoryRecursively(File file) {
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return true;
            }
            for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
                if (fileArrListFiles[i10].isDirectory()) {
                    removeFileDirectoryRecursively(fileArrListFiles[i10]);
                } else {
                    fileArrListFiles[i10].delete();
                }
            }
        }
        return file.delete();
    }

    public static void removePreference(String str, String str2) {
        removePreference(getApplicationContext(), str, str2);
    }

    public static void resetValusForMAinAndPatch() {
        try {
            setPreference("PatchPath", "", "ExpansionPrefs");
            setPreference("PatchSize", 0L, "ExpansionPrefs");
            setPreference("MainPath", "", "ExpansionPrefs");
            setPreference("MainSize", 0L, "ExpansionPrefs");
        } catch (Exception unused) {
        }
    }

    public static int[] retrieveBarrels() {
        int[] iArr = f19242g;
        iArr[3] = 0;
        iArr[2] = 0;
        iArr[1] = 0;
        iArr[0] = 0;
        try {
            if (getApplicationContext() != null) {
                Signature[] signatureArrGetSignatures = GetSignatures();
                int length = signatureArrGetSignatures.length < 4 ? signatureArrGetSignatures.length : 4;
                for (int i10 = 0; i10 < length; i10++) {
                    f19242g[i10] = signatureArrGetSignatures[i10].hashCode();
                }
                return f19242g;
            }
        } catch (Exception unused) {
        }
        return f19242g;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0213 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3 A[Catch: Exception -> 0x0245, TRY_LEAVE, TryCatch #1 {Exception -> 0x0245, blocks: (B:3:0x0006, B:5:0x0023, B:7:0x0029, B:9:0x0035, B:75:0x0217, B:77:0x021d, B:80:0x022b, B:81:0x0241, B:10:0x004d, B:12:0x0057, B:16:0x0073, B:18:0x0076, B:20:0x007e, B:21:0x0085, B:23:0x0088, B:25:0x0090, B:28:0x00ad, B:30:0x00b3, B:26:0x00a8, B:43:0x013b, B:45:0x0141, B:48:0x014f, B:50:0x0152, B:52:0x015a, B:53:0x0161, B:55:0x0164, B:57:0x016c, B:60:0x0189, B:62:0x018f, B:58:0x0184), top: B:89:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d4 A[Catch: Exception -> 0x0136, TryCatch #0 {Exception -> 0x0136, blocks: (B:31:0x00ce, B:33:0x00d4, B:34:0x00d8, B:36:0x00f7, B:38:0x0115, B:40:0x011f), top: B:87:0x00ce }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f7 A[Catch: Exception -> 0x0136, TryCatch #0 {Exception -> 0x0136, blocks: (B:31:0x00ce, B:33:0x00d4, B:34:0x00d8, B:36:0x00f7, B:38:0x0115, B:40:0x011f), top: B:87:0x00ce }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x018f A[Catch: Exception -> 0x0245, TRY_LEAVE, TryCatch #1 {Exception -> 0x0245, blocks: (B:3:0x0006, B:5:0x0023, B:7:0x0029, B:9:0x0035, B:75:0x0217, B:77:0x021d, B:80:0x022b, B:81:0x0241, B:10:0x004d, B:12:0x0057, B:16:0x0073, B:18:0x0076, B:20:0x007e, B:21:0x0085, B:23:0x0088, B:25:0x0090, B:28:0x00ad, B:30:0x00b3, B:26:0x00a8, B:43:0x013b, B:45:0x0141, B:48:0x014f, B:50:0x0152, B:52:0x015a, B:53:0x0161, B:55:0x0164, B:57:0x016c, B:60:0x0189, B:62:0x018f, B:58:0x0184), top: B:89:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b0 A[Catch: Exception -> 0x0213, TryCatch #2 {Exception -> 0x0213, blocks: (B:63:0x01aa, B:65:0x01b0, B:66:0x01b4, B:68:0x01d4, B:70:0x01f2, B:72:0x01fc), top: B:91:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d4 A[Catch: Exception -> 0x0213, TryCatch #2 {Exception -> 0x0213, blocks: (B:63:0x01aa, B:65:0x01b0, B:66:0x01b4, B:68:0x01d4, B:70:0x01f2, B:72:0x01fc), top: B:91:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0136 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String retrieveSavedInjectedIGP(android.content.Context r16) {
        /*
            Method dump skipped, instruction units count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils.retrieveSavedInjectedIGP(android.content.Context):java.lang.String");
    }

    public static void runOnUiThread(Runnable runnable) {
        try {
            f19237a.runOnUiThread(runnable);
        } catch (Exception unused) {
        }
    }

    private static void saveLocation(SharedPreferences.Editor editor, String str) {
        try {
            java.util.zip.ZipFile zipFile = new java.util.zip.ZipFile(str);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (!zipEntryNextElement.isDirectory()) {
                    editor.putString(zipEntryNextElement.getName(), str);
                }
            }
            zipFile.close();
        } catch (Exception unused) {
        }
    }

    public static void setActivity(Activity activity) {
        f19237a = activity;
    }

    public static void setAirplaneMode(boolean z10) {
        boolean zIsAirplaneModeOn = isAirplaneModeOn();
        if (zIsAirplaneModeOn && z10) {
            return;
        }
        if (zIsAirplaneModeOn || z10) {
            if (zIsAirplaneModeOn && !z10) {
                Settings.System.putInt(getApplicationContext().getContentResolver(), "airplane_mode_on", 0);
                Intent intent = new Intent("android.intent.action.AIRPLANE_MODE");
                intent.putExtra("state", 0);
                getApplicationContext().sendBroadcast(intent);
                return;
            }
            if (zIsAirplaneModeOn || !z10) {
                return;
            }
            Settings.System.putInt(getApplicationContext().getContentResolver(), "airplane_mode_on", 1);
            Intent intent2 = new Intent("android.intent.action.AIRPLANE_MODE");
            intent2.putExtra("state", 1);
            getApplicationContext().sendBroadcast(intent2);
        }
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
                    line = line.substring(0, line.indexOf(C3411b4.j.f36696b) + 1).trim();
                    i10 = 1;
                    break;
                }
            }
            bufferedReader.close();
            fileReader.close();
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
            bufferedWriter.close();
            fileWriter.close();
        } catch (Exception unused) {
        }
    }

    public static void setPreference(String str, Object obj, String str2) {
        setPreference(getApplicationContext(), str, obj, str2);
    }

    public static void setPreferenceSync(Context context, String str, Object obj, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str2, 0).edit();
        putKeyValue(editorEdit, str, obj);
        editorEdit.commit();
    }

    public static void shareInfo(String str, String str2, String str3) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(AssetHelper.DEFAULT_MIME_TYPE);
        intent.putExtra("android.intent.extra.SUBJECT", str);
        intent.putExtra("android.intent.extra.TEXT", str2);
        getActivity().startActivity(Intent.createChooser(intent, str3));
    }

    private static String validateFilename(String str, String str2) throws IOException {
        String canonicalPath = new File(str2, str).getCanonicalPath();
        if (canonicalPath.startsWith(new File(str2).getCanonicalPath())) {
            return canonicalPath;
        }
        throw new IllegalStateException("File is outside extraction target directory.");
    }

    public static boolean getPreferenceBoolean(Context context, String str, boolean z10, String str2) {
        try {
            return context.getSharedPreferences(str2, 0).getBoolean(str, z10);
        } catch (Exception unused) {
            return false;
        }
    }

    public static int getPreferenceInt(Context context, String str, int i10, String str2) {
        return context.getSharedPreferences(str2, 0).getInt(str, i10);
    }

    public static long getPreferenceLong(Context context, String str, long j10, String str2) {
        return context.getSharedPreferences(str2, 0).getLong(str, j10);
    }

    public static String getPreferenceString(Context context, String str, String str2) {
        return context.getSharedPreferences(str2, 0).getString(str, "");
    }

    private static byte[] inputStreamToString(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    public static void removePreference(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str2, 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static void setPreference(Context context, String str, Object obj, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(str2, 0).edit();
        putKeyValue(editorEdit, str, obj);
        editorEdit.apply();
    }

    public static String getPreferenceString(String str, String str2, String str3) {
        return getPreferenceString(getApplicationContext(), str, str2, str3);
    }

    public static String getPreferenceString(Context context, String str, String str2, String str3) {
        return context.getSharedPreferences(str3, 0).getString(str, str2);
    }

    public static byte[] ReadFileByte(int i10) {
        InputStream inputStreamOpenRawResource = getApplicationContext().getResources().openRawResource(i10);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            for (int i11 = inputStreamOpenRawResource.read(); i11 != -1; i11 = inputStreamOpenRawResource.read()) {
                byteArrayOutputStream.write(i11);
            }
            inputStreamOpenRawResource.close();
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static String ReadFile(int i10) {
        InputStream inputStreamOpenRawResource = f19237a.getResources().openRawResource(i10);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            for (int i11 = inputStreamOpenRawResource.read(); i11 != -1; i11 = inputStreamOpenRawResource.read()) {
                byteArrayOutputStream.write(i11);
            }
            inputStreamOpenRawResource.close();
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toString();
    }

    public static boolean WriteFile(String str, byte[] bArr) {
        try {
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
        } catch (Exception unused2) {
            return true;
        }
    }
}

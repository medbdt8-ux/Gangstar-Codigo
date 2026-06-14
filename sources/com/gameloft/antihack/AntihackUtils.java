package com.gameloft.antihack;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class AntihackUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakReference f20300a;

    public static boolean DeleteSoTemp(String str) {
        File file = new File(((Context) f20300a.get()).getCacheDir().toString() + "/" + str);
        if (file.exists()) {
            return file.delete();
        }
        return false;
    }

    public static String GetApkPath() {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = ((Context) f20300a.get()).getPackageManager().getApplicationInfo(((Context) f20300a.get()).getPackageName(), 0);
        } catch (Exception unused) {
            applicationInfo = null;
        }
        return applicationInfo.sourceDir;
    }

    public static String[] GetApkPaths() {
        ApplicationInfo applicationInfo;
        String[] strArr;
        try {
            applicationInfo = ((Context) f20300a.get()).getPackageManager().getApplicationInfo(((Context) f20300a.get()).getPackageName(), 0);
        } catch (Exception unused) {
            applicationInfo = null;
        }
        return (applicationInfo == null || (strArr = applicationInfo.splitSourceDirs) == null) ? new String[0] : strArr;
    }

    public static String GetApkPathsSingleString() {
        StringBuilder sb2 = new StringBuilder();
        for (String str : GetApkPaths()) {
            sb2.append(str);
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public static long GetNumFiles(String str) {
        try {
            ZipFile zipFile = new ZipFile(str);
            try {
                long size = zipFile.size();
                zipFile.close();
                return size;
            } finally {
            }
        } catch (IOException unused) {
            return 0L;
        }
    }

    private static long GetPreferenceLong(String str, String str2, long j10) {
        return ((Context) f20300a.get()).getSharedPreferences(str2, 0).getLong(str, j10);
    }

    public static String GetSignature(int i10) {
        return SignatureChecker.getCertificate((Context) f20300a.get(), i10);
    }

    public static long GetSize(String str, String str2) {
        try {
            ZipFile zipFile = new ZipFile(str);
            try {
                ZipEntry entry = zipFile.getEntry(str2);
                if (entry == null) {
                    zipFile.close();
                    return 0L;
                }
                long size = entry.getSize();
                zipFile.close();
                return size;
            } finally {
            }
        } catch (IOException unused) {
            return 0L;
        }
        return 0L;
    }

    public static String GetSoPath(String str, String str2) {
        ZipEntry nextEntry;
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
            do {
                nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    return "";
                }
            } while (!nextEntry.getName().contains(str2));
            String str3 = ((Context) f20300a.get()).getCacheDir().toString() + "/" + str2;
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(str3));
            byte[] bArr = new byte[1024];
            while (true) {
                int i10 = zipInputStream.read(bArr);
                if (i10 == -1) {
                    zipInputStream.close();
                    bufferedOutputStream.close();
                    return str3;
                }
                bufferedOutputStream.write(bArr, 0, i10);
            }
        } catch (IOException unused) {
            return "";
        }
    }

    public static void Initialize(Activity activity) {
        f20300a = new WeakReference(activity.getApplicationContext());
        SetClassLoader(activity);
    }

    public static boolean IsAppLaunchedAfterInstall() {
        long jLastModified = new File(GetApkPath()).lastModified();
        if (GetPreferenceLong("lastInstallTime", "lastInstallTime", 0L) == jLastModified) {
            return false;
        }
        SavePreferenceLong("lastInstallTime", "lastInstallTime", jLastModified);
        return true;
    }

    private static native void NativeSetClassLoader(Object obj);

    public static String RetrieveNativeLibraryPath() {
        return ((Context) f20300a.get()).getApplicationInfo().nativeLibraryDir;
    }

    private static void SavePreferenceLong(String str, String str2, long j10) {
        SharedPreferences.Editor editorEdit = ((Context) f20300a.get()).getSharedPreferences(str2, 0).edit();
        editorEdit.putLong(str, j10);
        editorEdit.apply();
    }

    private static void SetClassLoader(Activity activity) {
        try {
            NativeSetClassLoader(activity.getClassLoader());
        } catch (Exception e10) {
            e10.printStackTrace();
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
        }
    }
}

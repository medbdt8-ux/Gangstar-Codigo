package com.helpshift.util;

import com.helpshift.log.HSLogger;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes7.dex */
public class FileUtil {
    public static void deleteDir(String str) {
        File file = new File(str);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                if (file.delete()) {
                    return;
                }
                HSLogger.d("fileutil", "Failed to delete directory : " + str);
                return;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    deleteDir(file2.getAbsolutePath());
                }
                if (!file2.delete()) {
                    HSLogger.d("fileutil", "Failed to delete file : " + file2.getPath());
                }
            }
            if (file.delete()) {
                return;
            }
            HSLogger.d("fileutil", "Failed to delete directory : " + str);
        }
    }

    public static void deleteOlderCachedFiles(String str, String str2, long j10) {
        File file = new File(Utils.getResourceCacheDirPath(str, str2));
        File[] fileArrListFiles = file.listFiles();
        if (!file.exists() || fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (File file2 : fileArrListFiles) {
            long jLastModified = file2.lastModified();
            if (jLastModified != 0 && jCurrentTimeMillis - jLastModified > j10 && !file2.delete()) {
                HSLogger.d("fileutil", "Failed to delete file : " + file2.getPath());
            }
        }
    }

    public static String readFileToString(String str) {
        File file = new File(str);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                int length = (int) file.length();
                byte[] bArr = new byte[length];
                fileInputStream.read(bArr, 0, length);
                String str2 = new String(bArr);
                fileInputStream.close();
                return str2;
            } finally {
            }
        } catch (Exception e10) {
            HSLogger.e("fileutil", "Error reading file: " + str, e10);
            return "";
        }
    }
}

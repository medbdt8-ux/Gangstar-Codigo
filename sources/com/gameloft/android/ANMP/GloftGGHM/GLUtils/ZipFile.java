package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import com.gameloft.android.ANMP.GloftGGHM.installer.GameInstaller;
import com.gameloft.android.ANMP.GloftGGHM.installer.utils.e;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class ZipFile {
    public static void extract(String str, String str2) {
        try {
            byte[] bArr = new byte[1024];
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                String strValidateFilename = validateFilename(nextEntry.getName(), str2);
                File file = new File(strValidateFilename);
                String parent = file.getParent();
                if (!nextEntry.isDirectory()) {
                    if (parent == null && file.isDirectory()) {
                        break;
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(strValidateFilename);
                    while (true) {
                        int i10 = zipInputStream.read(bArr, 0, 1024);
                        if (i10 <= -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i10);
                        }
                    }
                    fileOutputStream.close();
                } else if (!file.isDirectory() && !file.mkdirs()) {
                    throw new IOException("Failed to create directory: " + file);
                }
                zipInputStream.closeEntry();
            }
            zipInputStream.close();
        } catch (Exception unused) {
        }
    }

    public static boolean unZip(e eVar, String str) {
        String str2;
        String zipName = eVar.getZipName();
        String str3 = str + "/" + eVar.getFolder().replace(".\\\\", "").replace(".\\", "").replace("\\", "/") + "/";
        try {
            java.util.zip.ZipFile zipFile = new java.util.zip.ZipFile(str3 + zipName);
            Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                if (zipEntryNextElement.getName().endsWith(".so")) {
                    str2 = GameInstaller.LIBS_PATH + zipEntryNextElement.getName();
                    GameInstaller.addNativeLib(zipEntryNextElement.getName());
                } else {
                    str2 = str3 + zipEntryNextElement.getName();
                }
                File file = new File(str2);
                new File(file.getParent()).mkdirs();
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                if (str2.endsWith(".so")) {
                    GameInstaller.makeLibExecutable(str2);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntryNextElement));
                byte[] bArr = new byte[16384];
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 16384);
                while (true) {
                    int i10 = bufferedInputStream.read(bArr, 0, 16384);
                    if (i10 != -1) {
                        bufferedOutputStream.write(bArr, 0, i10);
                    }
                }
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                fileOutputStream.close();
                bufferedInputStream.close();
            }
            new File(str3 + zipName).delete();
            return true;
        } catch (IOException | Exception unused) {
            return false;
        }
    }

    private static String validateFilename(String str, String str2) throws IOException {
        String canonicalPath = new File(str2, str).getCanonicalPath();
        if (canonicalPath.startsWith(new File(str2).getCanonicalPath())) {
            return canonicalPath;
        }
        throw new IllegalStateException("File is outside extraction target directory.");
    }
}

package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class JoinFiles {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static long f20174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static int f20175b;

    public static void join(String str, e eVar, long j10, int i10) {
        FileOutputStream fileOutputStream;
        boolean z10;
        String str2 = eVar == null ? str + "/joinedFile.zip" : str + "/" + eVar.getFolder().replace(".\\\\", "").replace(".\\", "").replace("\\", "/") + "/" + eVar.getZipName();
        byte[][] bArr = new byte[2][];
        bArr[0] = new byte[524288];
        try {
            f20174a = j10;
            f20175b = i10;
            File file = new File(str2);
            file.getParentFile().mkdirs();
            if (i10 > 0) {
                file.createNewFile();
                fileOutputStream = new FileOutputStream(str2);
            } else {
                fileOutputStream = null;
            }
            for (int i11 = 0; i11 < i10; i11++) {
                File file2 = new File(str + "/section." + i11);
                if (i10 == 1) {
                    file2.renameTo(file);
                    return;
                }
                FileInputStream fileInputStream = new FileInputStream(file2);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
                DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
                long jAvailable = dataInputStream.available();
                long j11 = 0;
                while (j11 < jAvailable) {
                    FileInputStream fileInputStream2 = fileInputStream;
                    int i12 = (int) (jAvailable - j11);
                    if (i12 > 524288) {
                        i12 = 524288;
                    }
                    if (i12 == 524288) {
                        dataInputStream.readFully(bArr[0]);
                        fileOutputStream.write(bArr[0]);
                        z10 = true;
                    } else {
                        byte[] bArr2 = new byte[i12];
                        z10 = true;
                        bArr[1] = bArr2;
                        dataInputStream.readFully(bArr2);
                        fileOutputStream.write(bArr[1]);
                    }
                    j11 += (long) i12;
                    fileInputStream = fileInputStream2;
                }
                fileInputStream.close();
                bufferedInputStream.close();
                dataInputStream.close();
                file2.delete();
            }
            fileOutputStream.close();
            System.gc();
        } catch (Exception unused) {
        }
    }

    public static void join(String str, long j10, int i10) {
        join(str, null, j10, i10);
    }
}

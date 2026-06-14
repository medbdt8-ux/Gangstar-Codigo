package com.gameloft.android.ANMP.GloftGGHM.installer.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;

/* JADX INFO: loaded from: classes5.dex */
public class CRC {
    public static long calcChecksum(String str) {
        try {
            CheckedInputStream checkedInputStream = new CheckedInputStream(new FileInputStream(str), new CRC32());
            while (checkedInputStream.read(new byte[128]) >= 0) {
            }
            long value = checkedInputStream.getChecksum().getValue();
            checkedInputStream.close();
            return value;
        } catch (FileNotFoundException | IOException unused) {
            return 0L;
        }
    }

    public static boolean isValidChecksum(String str, long j10) {
        long jCalcChecksum = calcChecksum(str);
        if (jCalcChecksum != j10) {
            new File(str).delete();
        }
        return jCalcChecksum == j10;
    }

    public static boolean isValidChecksum(String str, long j10, int i10) {
        long jCalcChecksum = calcChecksum(str, i10);
        if (i10 <= 0 && jCalcChecksum != j10) {
            new File(str).delete();
        }
        return jCalcChecksum == j10;
    }

    public static long calcChecksum(String str, int i10) {
        try {
            CRC32 crc32 = new CRC32();
            CheckedInputStream checkedInputStream = new CheckedInputStream(new FileInputStream(str), crc32);
            crc32.reset();
            if (i10 > 1) {
                checkedInputStream.skip((i10 - 1) * 2097152);
            }
            crc32.reset();
            if (i10 > 0) {
                checkedInputStream.skip(2097152L);
            } else {
                byte[] bArr = new byte[128];
                long j10 = 0;
                while (true) {
                    if ((i10 != 0 && j10 >= 2097152) || checkedInputStream.read(bArr) < 0) {
                        break;
                    }
                    j10 += 128;
                }
            }
            long value = checkedInputStream.getChecksum().getValue();
            checkedInputStream.close();
            return value;
        } catch (FileNotFoundException | IOException unused) {
            return 0L;
        }
    }
}

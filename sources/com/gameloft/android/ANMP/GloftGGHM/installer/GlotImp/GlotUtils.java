package com.gameloft.android.ANMP.GloftGGHM.installer.GlotImp;

import com.gameloft.android.ANMP.GloftGGHM.PackageUtils.AndroidUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class GlotUtils {
    private static int checkConnectionType() {
        return AndroidUtils.DetectConnectionType();
    }

    protected static int getConnectivityType() {
        int iCheckConnectionType = checkConnectionType();
        if (iCheckConnectionType == 0) {
            return 152141;
        }
        if (iCheckConnectionType == 1) {
            return 152142;
        }
        if (iCheckConnectionType == 2) {
            return 393649;
        }
        if (iCheckConnectionType == 3) {
            return 152143;
        }
        if (iCheckConnectionType == 6) {
            return 152142;
        }
        if (iCheckConnectionType != 7) {
            return iCheckConnectionType != 8 ? 152148 : 152143;
        }
        return 393649;
    }

    protected static String getSHA1(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(str.getBytes());
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                stringBuffer.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    protected static long getTS() {
        return System.currentTimeMillis() / 1000;
    }

    protected static long getTSLocal() {
        return (System.currentTimeMillis() + ((long) TimeZone.getDefault().getRawOffset())) / 1000;
    }

    private static boolean isNetworkAlive() {
        int iCheckConnectionType = checkConnectionType();
        return iCheckConnectionType > 0 && iCheckConnectionType < 9;
    }

    protected static String getSHA1(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                stringBuffer.append(Integer.toString((b10 & 255) + 256, 16).substring(1));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}

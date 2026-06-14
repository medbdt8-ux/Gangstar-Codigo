package com.gameloft.antihack;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import androidx.media3.common.C;
import com.facebook.internal.security.CertificateUtil;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes5.dex */
public class SignatureChecker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakReference f20301a;

    private static String byte2HexFormatted(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            String hexString = Integer.toHexString(bArr[i10]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0" + hexString;
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb2.append(hexString.toUpperCase());
            if (i10 < bArr.length - 1) {
                sb2.append(':');
            }
        }
        return sb2.toString().replaceAll(CertificateUtil.DELIMITER, "");
    }

    public static String getCertificate(Context context, int i10) {
        f20301a = new WeakReference(context);
        return i10 != 2 ? i10 != 4 ? "" : getInstallerPackage() : getCertificateFingerprint("SHA256");
    }

    public static String getCertificateFingerprint(String str) {
        String strByte2HexFormatted = null;
        try {
            strByte2HexFormatted = byte2HexFormatted(MessageDigest.getInstance(str).digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(getSigningCertificates((Context) f20301a.get())[0].toByteArray()))).getEncoded()));
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException | CertificateException unused) {
        }
        return strByte2HexFormatted == null ? "null" : strByte2HexFormatted;
    }

    public static String getInstallerPackage() {
        String installingPackageName;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                installingPackageName = ((Context) f20301a.get()).getPackageManager().getInstallSourceInfo(((Context) f20301a.get()).getPackageName()).getInstallingPackageName();
            } catch (PackageManager.NameNotFoundException unused) {
                installingPackageName = null;
            }
        } else {
            installingPackageName = ((Context) f20301a.get()).getPackageManager().getInstallerPackageName(((Context) f20301a.get()).getPackageName());
        }
        return installingPackageName == null ? "null" : installingPackageName;
    }

    private static Signature[] getSigningCertificates(Context context) throws PackageManager.NameNotFoundException {
        if (Build.VERSION.SDK_INT < 28) {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
        }
        SigningInfo signingInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), C.BUFFER_FLAG_FIRST_SAMPLE).signingInfo;
        return signingInfo.hasMultipleSigners() ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
    }
}

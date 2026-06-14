package com.gameloft.android.ANMP.GloftGGHM;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.internal.security.CertificateUtil;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.Base64Coder;
import com.gameloft.android.ANMP.GloftGGHM.GLUtils.SUtils;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes5.dex */
public class SignatureChecker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f19715a;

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
        f19715a = context;
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "" : getInstallerPackage() : getPemCertificate() : getCertificateFingerprint("SHA256") : getCertificateFingerprint("SHA1") : getCertificateFingerprint(SameMD5.TAG);
    }

    public static String getCertificateFingerprint(String str) {
        CertificateFactory certificateFactory;
        X509Certificate x509Certificate;
        String strByte2HexFormatted = null;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(SUtils.GetSignatures()[0].toByteArray());
            try {
                certificateFactory = CertificateFactory.getInstance("X509");
            } catch (CertificateException unused) {
                certificateFactory = null;
            }
            try {
                x509Certificate = (X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream);
            } catch (CertificateException unused2) {
                x509Certificate = null;
            }
            strByte2HexFormatted = byte2HexFormatted(MessageDigest.getInstance(str).digest(x509Certificate.getEncoded()));
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException | CertificateEncodingException unused3) {
        }
        return strByte2HexFormatted == null ? "null" : strByte2HexFormatted;
    }

    public static String getInstallerPackage() {
        String installingPackageName;
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                installingPackageName = f19715a.getPackageManager().getInstallSourceInfo(SUtils.getApplicationContext().getPackageName()).getInstallingPackageName();
            } catch (PackageManager.NameNotFoundException unused) {
                installingPackageName = null;
            }
        } else {
            installingPackageName = f19715a.getPackageManager().getInstallerPackageName(SUtils.getApplicationContext().getPackageName());
        }
        return installingPackageName == null ? "null" : installingPackageName;
    }

    public static String getPemCertificate() {
        String str;
        try {
            str = new String(Base64Coder.encode(SUtils.GetSignatures()[0].toByteArray()));
        } catch (PackageManager.NameNotFoundException unused) {
            str = null;
        }
        return str == null ? "null" : str;
    }
}

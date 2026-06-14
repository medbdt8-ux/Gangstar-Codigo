package com.gameloft.android.ANMP.GloftGGHM.iab.common;

import android.content.Context;
import android.text.TextUtils;
import com.gameloft.android.ANMP.GloftGGHM.R;
import com.gameloft.android.ANMP.GloftGGHM.iab.utils.SUtils;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class StringEncrypter {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static StringEncrypter f19931o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f19932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f19934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    SecretKeySpec f19935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Cipher f19936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Cipher f19937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    byte[] f19938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final int f19939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f19940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final int f19941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int[] f19942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String[] f19943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f19944m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f19945n;

    public StringEncrypter() {
        this.f19932a = "AES";
        this.f19933b = "InAppBilling";
        this.f19938g = null;
        this.f19939h = 1000;
        this.f19940i = 32;
        this.f19941j = 256;
        this.f19942k = new int[10];
        this.f19943l = new String[10];
    }

    private byte[] a(char[] cArr) {
        if (this.f19938g == null) {
            b();
        }
        return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(cArr, this.f19938g, 1000, 256)).getEncoded();
    }

    private static final void dbg_exception(Exception exc) {
    }

    static String decryptBase64(int i10) {
        Context context = SUtils.getContext();
        try {
            return new String(Base64.decode(context.getString(i10).getBytes()));
        } catch (Exception e10) {
            dbg_exception(e10);
            try {
                return new String(f19931o.f19937f.doFinal(context.getString(i10).getBytes()));
            } catch (Exception unused) {
                return "";
            }
        }
    }

    public static String getString(int i10) {
        Context context = SUtils.getContext();
        if (f19931o == null) {
            f19931o = new StringEncrypter();
        }
        context.getString(i10);
        return decryptBase64(i10);
    }

    void b() {
        try {
            SecureRandom secureRandom = new SecureRandom();
            String preferenceString = SUtils.getPreferenceString(getString(R.string.D), getString(R.string.C));
            if (TextUtils.isEmpty(preferenceString)) {
                byte[] bArr = new byte[32];
                this.f19938g = bArr;
                secureRandom.nextBytes(bArr);
                SUtils.setPreference(getString(R.string.D), Base64.encode(this.f19938g), getString(R.string.C));
            } else {
                this.f19938g = Base64.decode(preferenceString);
            }
        } catch (Exception e10) {
            dbg_exception(e10);
        }
    }

    public String decrypt(String str) {
        try {
            int i10 = this.f19945n - 1;
            this.f19945n = i10;
            if (i10 <= 0) {
                this.f19945n = this.f19943l.length;
            }
            String str2 = new String(this.f19937f.doFinal(Base64.decode(str)));
            this.f19943l[this.f19945n - 1] = new String(str2);
            return str2;
        } catch (Exception unused) {
            return null;
        }
    }

    public String encrypt(String str) {
        try {
            this.f19945n++;
            String strEncode = Base64.encode(this.f19936e.doFinal(str.getBytes()));
            this.f19943l[this.f19945n - 1] = new String(str);
            return strEncode;
        } catch (Exception unused) {
            return "";
        }
    }

    public String getValue() {
        int i10 = this.f19945n % 6;
        String str = new String(this.f19942k[i10] + "");
        int i11 = (i10 + 1) % 10;
        return new String((str + i11) + ((i11 + 1) % 8));
    }

    public StringEncrypter(String str) {
        this.f19932a = "AES";
        this.f19933b = "InAppBilling";
        this.f19938g = null;
        this.f19939h = 1000;
        this.f19940i = 32;
        this.f19941j = 256;
        this.f19942k = new int[]{-1, -1, -1, -1, -1, -1, 0, 0, 0, 0};
        this.f19943l = new String[10];
        this.f19934c = str;
        try {
            this.f19935d = new SecretKeySpec(a(this.f19934c.toCharArray()), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            this.f19936e = cipher;
            cipher.init(1, this.f19935d);
            Cipher cipher2 = Cipher.getInstance("AES");
            this.f19937f = cipher2;
            cipher2.init(2, this.f19935d);
        } catch (Exception e10) {
            dbg_exception(e10);
        }
        int[] iArr = this.f19942k;
        iArr[6] = -1;
        iArr[7] = -1;
        iArr[8] = -1;
        iArr[9] = -1;
    }

    public StringEncrypter(String str, String str2) {
        this.f19932a = "AES";
        this.f19933b = "InAppBilling";
        this.f19938g = null;
        this.f19939h = 1000;
        this.f19940i = 32;
        this.f19941j = 256;
        int[] iArr = new int[10];
        this.f19942k = iArr;
        this.f19943l = new String[10];
        this.f19934c = str;
        this.f19944m = str2;
        iArr[0] = Integer.parseInt(new String(str2.charAt(2) + ""));
        this.f19942k[1] = Integer.parseInt(new String(str2.charAt(3) + ""));
        this.f19942k[2] = Integer.parseInt(new String(str2.charAt(4) + ""));
        this.f19942k[3] = Integer.parseInt(new String(str2.charAt(5) + ""));
        this.f19942k[4] = Integer.parseInt(new String(str2.charAt(6) + ""));
        this.f19942k[5] = Integer.parseInt(new String(str2.charAt(7) + ""));
        try {
            this.f19935d = new SecretKeySpec(a(this.f19934c.toCharArray()), "AES");
            Cipher cipher = Cipher.getInstance("AES");
            this.f19936e = cipher;
            cipher.init(1, this.f19935d);
            Cipher cipher2 = Cipher.getInstance("AES");
            this.f19937f = cipher2;
            cipher2.init(2, this.f19935d);
        } catch (Exception e10) {
            dbg_exception(e10);
        }
        this.f19942k[6] = Integer.parseInt(new String(str2.charAt(0) + ""));
        this.f19942k[7] = Integer.parseInt(new String(str2.charAt(1) + ""));
        int[] iArr2 = this.f19942k;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new String(str2.charAt(2) + ""));
        sb2.append(new String(str2.charAt(5) + ""));
        iArr2[8] = Integer.parseInt(sb2.toString());
        int[] iArr3 = this.f19942k;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(new String(str2.charAt(3) + ""));
        sb3.append(new String(str2.charAt(7) + ""));
        iArr3[9] = Integer.parseInt(sb3.toString());
    }
}

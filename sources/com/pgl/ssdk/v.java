package com.pgl.ssdk;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.facebook.internal.security.CertificateUtil;
import com.ironsource.C3740ua;
import com.ironsource.N6;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String f52925a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile String f52926b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile boolean f52927c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f52928d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f52929e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String f52930f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static int f52931g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static long f52932h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static long f52933i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static volatile long f52934j = -1;

    public static void a(File file, boolean z10) throws Throwable {
        RandomAccessFile randomAccessFile;
        e eVarA;
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
            } catch (IOException unused) {
                return;
            }
        } catch (FileNotFoundException unused2) {
        } catch (IOException unused3) {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (TextUtils.isEmpty(f52925a) && (eVarA = a(file)) != null) {
                f52925a = a(eVarA.a());
                f52928d = eVarA.b();
                if (z10) {
                    a();
                    try {
                        randomAccessFile.close();
                        return;
                    } catch (IOException unused4) {
                        return;
                    }
                }
            }
            if (TextUtils.isEmpty(f52929e)) {
                f52929e = a(randomAccessFile);
            }
            if (f52932h == 0) {
                f52932h = randomAccessFile.length() / 1024;
            }
            if (f52933i == 0) {
                f52933i = b(file);
            }
            randomAccessFile.close();
        } catch (FileNotFoundException unused5) {
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
        } catch (IOException unused6) {
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            if (randomAccessFile2 != null) {
                try {
                    randomAccessFile2.close();
                } catch (IOException unused7) {
                }
            }
            throw th;
        }
    }

    public static String b() throws Throwable {
        String string;
        String string2;
        String string3;
        String string4;
        int i10;
        long j10;
        long j11;
        if (TextUtils.isEmpty(f52925a) || TextUtils.isEmpty(f52929e) || f52931g == -1) {
            SharedPreferences sharedPreferencesA = ax.a(z.a());
            long j12 = -1;
            if (sharedPreferencesA != null) {
                j12 = sharedPreferencesA.getLong(N6.f35381a1, -1L);
                string2 = sharedPreferencesA.getString("sa", null);
                string3 = sharedPreferencesA.getString("sj", null);
                string4 = sharedPreferencesA.getString("md5", null);
                j10 = sharedPreferencesA.getLong("as", 0L);
                j11 = sharedPreferencesA.getLong("ds", 0L);
                i10 = sharedPreferencesA.getInt("cpc", -1);
                string = sharedPreferencesA.getString(C3740ua.f39572c, null);
            } else {
                string = null;
                string2 = null;
                string3 = null;
                string4 = null;
                i10 = 0;
                j10 = 0;
                j11 = 0;
            }
            String strC = c();
            if (strC == null) {
                return null;
            }
            File file = new File(strC);
            Object[] objArr = (Object[]) com.pgl.ssdk.ces.a.meta(158, z.a(), strC);
            Integer num = (Integer) objArr[0];
            String str = (String) objArr[1];
            long jLastModified = file.lastModified();
            if (jLastModified != j12 || string2 == null || i10 == -1) {
                f52934j = jLastModified;
                if (str != null) {
                    f52930f = str;
                }
                if (num != null) {
                    f52931g = num.intValue();
                }
                a(file, false);
                a();
            } else {
                f52925a = string2;
                f52928d = string3;
                f52932h = j10;
                f52933i = j11;
                f52929e = string4;
                f52931g = i10;
                f52930f = string;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(f52925a)) {
                jSONObject.put("sign", f52925a);
            }
            if (!TextUtils.isEmpty(f52928d)) {
                jSONObject.put("subject", f52928d);
            }
            if (!TextUtils.isEmpty(f52929e)) {
                jSONObject.put("md5", f52929e);
            }
            if (!TextUtils.isEmpty(f52930f)) {
                jSONObject.put("path", f52930f);
            }
            long j13 = f52932h;
            if (j13 != 0) {
                jSONObject.put("apkSize", j13);
            }
            long j14 = f52933i;
            if (j14 != 0) {
                jSONObject.put("dexSize", j14);
            }
            int i11 = f52931g;
            if (i11 != -1) {
                jSONObject.put("code", i11);
            }
            e();
            jSONObject.put("signpm", f52926b);
            if (!TextUtils.isEmpty(f52926b) && !TextUtils.isEmpty(f52925a)) {
                if (!f52926b.equals(f52925a)) {
                    f52927c = true;
                }
                jSONObject.put("rebud", f52927c);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public static String c() {
        if (z.a() == null) {
            return null;
        }
        String packageCodePath = z.a().getPackageCodePath();
        if (TextUtils.isEmpty(packageCodePath)) {
            return null;
        }
        File file = new File(packageCodePath);
        if (file.exists() && file.canRead()) {
            return packageCodePath;
        }
        return null;
    }

    public static void d() throws Throwable {
        if (TextUtils.isEmpty(f52925a)) {
            SharedPreferences sharedPreferencesA = ax.a(z.a());
            String string = null;
            long j10 = -1;
            if (sharedPreferencesA != null) {
                j10 = sharedPreferencesA.getLong(N6.f35381a1, -1L);
                string = sharedPreferencesA.getString("sa", null);
            }
            String strC = c();
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            File file = new File(strC);
            long jLastModified = file.lastModified();
            if (jLastModified != j10 || string == null) {
                f52934j = jLastModified;
                a(file, true);
                a();
            } else {
                f52925a = string;
            }
        }
        e();
        if (TextUtils.isEmpty(f52926b) || TextUtils.isEmpty(f52925a) || f52926b.equals(f52925a)) {
            return;
        }
        f52927c = true;
    }

    public static String e() {
        if (!TextUtils.isEmpty(f52926b)) {
            return f52926b;
        }
        try {
            String strA = a(z.a().getPackageManager().getPackageInfo(z.a().getPackageName(), 64).signatures[0].toByteArray());
            f52926b = strA;
            return strA;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean f() throws Throwable {
        d();
        return f52927c;
    }

    public static void a() {
        SharedPreferences sharedPreferencesA = ax.a(z.a());
        if (sharedPreferencesA != null) {
            if (!TextUtils.isEmpty(f52925a)) {
                sharedPreferencesA.edit().putString("sa", f52925a).apply();
            }
            if (!TextUtils.isEmpty(f52929e)) {
                sharedPreferencesA.edit().putString("md5", f52929e).apply();
            }
            if (!TextUtils.isEmpty(f52928d)) {
                sharedPreferencesA.edit().putString("sj", f52928d).apply();
            }
            if (f52932h != 0) {
                sharedPreferencesA.edit().putLong("as", f52932h).apply();
            }
            if (f52933i != 0) {
                sharedPreferencesA.edit().putLong("ds", f52933i).apply();
            }
            if (f52934j != -1) {
                sharedPreferencesA.edit().putLong(N6.f35381a1, f52934j).apply();
            }
            if (f52931g != -1) {
                sharedPreferencesA.edit().putInt("cpc", f52931g).apply();
            }
            if (TextUtils.isEmpty(f52930f)) {
                return;
            }
            sharedPreferencesA.edit().putString(C3740ua.f39572c, f52930f).apply();
        }
    }

    public static String a(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuilder sb2 = new StringBuilder();
            for (byte b10 : bArrDigest) {
                sb2.append(Integer.toHexString((b10 & 255) | 256).substring(1, 3).toUpperCase());
                sb2.append(CertificateUtil.DELIMITER);
            }
            return sb2.substring(0, sb2.length() - 1);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    @com.pgl.ssdk.ces.out.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.pgl.ssdk.e a(java.io.File r6) throws java.lang.Throwable {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L1e com.pgl.ssdk.g.a -> L25
            java.lang.String r2 = "r"
            r1.<init>(r6, r2)     // Catch: java.lang.Throwable -> L1e com.pgl.ssdk.g.a -> L25
            long r2 = r1.length()     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.g.a -> L26
            r4 = 0
            com.pgl.ssdk.q r2 = com.pgl.ssdk.r.a(r1, r4, r2)     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.g.a -> L26
            com.pgl.ssdk.c$a r3 = com.pgl.ssdk.c.a(r2)     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.g.a -> L26
            java.util.List r2 = com.pgl.ssdk.l.a(r2, r3)     // Catch: java.lang.Throwable -> L1f com.pgl.ssdk.g.a -> L26
            r1.close()     // Catch: java.io.IOException -> L2c
            goto L2c
        L1e:
            r1 = r0
        L1f:
            if (r1 == 0) goto L2b
            r1.close()     // Catch: java.io.IOException -> L2b
            goto L2b
        L25:
            r1 = r0
        L26:
            if (r1 == 0) goto L2b
            r1.close()     // Catch: java.io.IOException -> L2b
        L2b:
            r2 = r0
        L2c:
            if (r2 == 0) goto L34
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L38
        L34:
            java.util.List r2 = com.pgl.ssdk.k.a(r6)
        L38:
            if (r2 == 0) goto L48
            boolean r6 = r2.isEmpty()
            if (r6 != 0) goto L48
            r6 = 0
            java.lang.Object r6 = r2.get(r6)
            com.pgl.ssdk.e r6 = (com.pgl.ssdk.e) r6
            return r6
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.v.a(java.io.File):com.pgl.ssdk.e");
    }

    public static long b(File file) throws Throwable {
        String str;
        ZipFile zipFile = null;
        try {
            try {
                ZipFile zipFile2 = new ZipFile(file);
                int i10 = 0;
                int size = 0;
                while (true) {
                    if (i10 == 0) {
                        str = "classes.dex";
                    } else {
                        str = String.format(Locale.getDefault(), "classes%d.dex", Integer.valueOf(i10));
                    }
                    ZipEntry entry = zipFile2.getEntry(str);
                    if (entry == null) {
                        break;
                    }
                    try {
                        size = (int) (((long) size) + entry.getSize());
                        i10++;
                    } catch (ZipException unused) {
                        zipFile = zipFile2;
                        if (zipFile == null) {
                            return 0L;
                        }
                        zipFile.close();
                        return 0L;
                    } catch (IOException unused2) {
                        zipFile = zipFile2;
                        if (zipFile == null) {
                            return 0L;
                        }
                        zipFile.close();
                        return 0L;
                    } catch (Throwable th) {
                        th = th;
                        zipFile = zipFile2;
                        if (zipFile != null) {
                            try {
                                zipFile.close();
                            } catch (IOException unused3) {
                            }
                        }
                        throw th;
                    }
                }
                long j10 = size / 1000;
                try {
                    zipFile2.close();
                } catch (IOException unused4) {
                }
                return j10;
            } catch (IOException unused5) {
                return 0L;
            }
        } catch (ZipException unused6) {
        } catch (IOException unused7) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String a(RandomAccessFile randomAccessFile) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            byte[] bArr = new byte[1048576];
            while (true) {
                int i10 = randomAccessFile.read(bArr);
                if (i10 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i10);
            }
            String string = new BigInteger(1, messageDigest.digest()).toString(16);
            while (string.length() < 32) {
                string = "0".concat(string);
            }
            return string;
        } catch (FileNotFoundException | IOException | NoSuchAlgorithmException unused) {
            return "";
        }
    }
}

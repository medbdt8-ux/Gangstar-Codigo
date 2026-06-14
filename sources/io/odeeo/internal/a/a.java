package io.odeeo.internal.a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import io.odeeo.internal.a.c;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes10.dex */
public class a implements c.a {

    /* JADX INFO: renamed from: io.odeeo.internal.a.a$a, reason: collision with other inner class name */
    public static class C0939a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ZipFile f70259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ZipEntry f70260b;

        public C0939a(ZipFile zipFile, ZipEntry zipEntry) {
            this.f70259a = zipFile;
            this.f70260b = zipEntry;
        }
    }

    public final String[] a(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    @Override // io.odeeo.internal.a.c.a
    @SuppressLint({"SetWorldReadable"})
    public void installLibrary(Context context, String[] strArr, String str, File file, d dVar) throws Throwable {
        String[] strArrA;
        InputStream inputStream;
        FileOutputStream fileOutputStream;
        C0939a c0939a = null;
        closeable = null;
        Closeable closeable = null;
        try {
            C0939a c0939aA = a(context, strArr, str, dVar);
            try {
                if (c0939aA == null) {
                    try {
                        strArrA = a(context, str);
                    } catch (Exception e10) {
                        strArrA = new String[]{e10.toString()};
                    }
                    throw new b(str, strArr, strArrA);
                }
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    if (i10 >= 5) {
                        dVar.log("FATAL! Couldn't extract the library from the APK!");
                        try {
                            ZipFile zipFile = c0939aA.f70259a;
                            if (zipFile != null) {
                                zipFile.close();
                                return;
                            }
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    dVar.log("Found %s! Extracting...", str);
                    try {
                        if (file.exists() || file.createNewFile()) {
                            try {
                                inputStream = c0939aA.f70259a.getInputStream(c0939aA.f70260b);
                                try {
                                    fileOutputStream = new FileOutputStream(file);
                                } catch (FileNotFoundException unused2) {
                                    fileOutputStream = null;
                                    a(inputStream);
                                    a(fileOutputStream);
                                    i10 = i11;
                                } catch (IOException unused3) {
                                    fileOutputStream = null;
                                    a(inputStream);
                                    a(fileOutputStream);
                                    i10 = i11;
                                } catch (Throwable th) {
                                    th = th;
                                }
                                try {
                                    long jA = a(inputStream, fileOutputStream);
                                    fileOutputStream.getFD().sync();
                                    if (jA == file.length()) {
                                        a(inputStream);
                                        a(fileOutputStream);
                                        file.setReadable(true, false);
                                        file.setExecutable(true, false);
                                        file.setWritable(true);
                                        try {
                                            ZipFile zipFile2 = c0939aA.f70259a;
                                            if (zipFile2 != null) {
                                                zipFile2.close();
                                                return;
                                            }
                                            return;
                                        } catch (IOException unused4) {
                                            return;
                                        }
                                    }
                                    a(inputStream);
                                    a(fileOutputStream);
                                } catch (FileNotFoundException unused5) {
                                    a(inputStream);
                                    a(fileOutputStream);
                                } catch (IOException unused6) {
                                    a(inputStream);
                                    a(fileOutputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                    closeable = fileOutputStream;
                                    a(inputStream);
                                    a(closeable);
                                    throw th;
                                }
                            } catch (FileNotFoundException unused7) {
                                inputStream = null;
                            } catch (IOException unused8) {
                                inputStream = null;
                            } catch (Throwable th3) {
                                th = th3;
                                inputStream = null;
                            }
                        }
                    } catch (IOException unused9) {
                    }
                    i10 = i11;
                }
            } catch (Throwable th4) {
                th = th4;
                c0939a = c0939aA;
                if (c0939a != null) {
                    try {
                        ZipFile zipFile3 = c0939a.f70259a;
                        if (zipFile3 != null) {
                            zipFile3.close();
                        }
                    } catch (IOException unused10) {
                    }
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final C0939a a(Context context, String[] strArr, String str, d dVar) {
        String[] strArrA = a(context);
        int length = strArrA.length;
        int i10 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i10 >= length) {
                return null;
            }
            String str2 = strArrA[i10];
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i11 = i12;
                }
            }
            if (zipFile != null) {
                int i13 = 0;
                while (true) {
                    int i14 = i13 + 1;
                    if (i13 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("lib");
                            char c10 = File.separatorChar;
                            sb2.append(c10);
                            sb2.append(str3);
                            sb2.append(c10);
                            sb2.append(str);
                            String string = sb2.toString();
                            dVar.log("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                return new C0939a(zipFile, entry);
                            }
                        }
                        i13 = i14;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i10++;
        }
    }

    public final String[] a(Context context, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("lib");
        char c10 = File.separatorChar;
        sb2.append(c10);
        sb2.append("([^\\");
        sb2.append(c10);
        sb2.append("]*)");
        sb2.append(c10);
        sb2.append(str);
        Pattern patternCompile = Pattern.compile(sb2.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : a(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public final long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j10 = 0;
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                outputStream.flush();
                return j10;
            }
            outputStream.write(bArr, 0, i10);
            j10 += (long) i10;
        }
    }

    public final void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}

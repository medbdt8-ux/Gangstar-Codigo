package com.fyber.inneractive.sdk.player.cache;

import com.fyber.inneractive.sdk.util.IAlog;
import com.ironsource.C3411b4;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements Closeable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Pattern f16380p = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final b f16381q = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f16382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f16383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f16384c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f16385d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f16387f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedWriter f16390i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f16392k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public f f16393l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f16389h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f16391j = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f16394m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ThreadPoolExecutor f16395n = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final a f16396o = new a(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16386e = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16388g = 1;

    public g(File file, long j10) {
        this.f16382a = file;
        this.f16383b = new File(file, "journal");
        this.f16384c = new File(file, "journal.tmp");
        this.f16385d = new File(file, "journal.bkp");
        this.f16387f = j10;
    }

    public static void a(g gVar, d dVar, boolean z10) {
        int i10;
        synchronized (gVar) {
            e eVar = dVar.f16371a;
            if (eVar.f16378d != dVar) {
                throw new IllegalStateException();
            }
            if (z10 && !eVar.f16377c) {
                for (int i11 = 0; i11 < gVar.f16388g; i11++) {
                    if (!dVar.f16372b[i11]) {
                        a(dVar.f16374d, dVar, false);
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                    }
                    if (!eVar.b(i11).exists()) {
                        a(dVar.f16374d, dVar, false);
                        return;
                    }
                }
            }
            for (int i12 = 0; i12 < gVar.f16388g; i12++) {
                File fileB = eVar.b(i12);
                if (!z10) {
                    a(fileB);
                } else if (fileB.exists()) {
                    File fileA = eVar.a(i12);
                    fileB.renameTo(fileA);
                    long j10 = eVar.f16376b[i12];
                    long length = fileA.length();
                    eVar.f16376b[i12] = length;
                    gVar.f16389h = (gVar.f16389h - j10) + length;
                }
            }
            gVar.f16392k++;
            eVar.f16378d = null;
            if (eVar.f16377c || z10) {
                eVar.f16377c = true;
                BufferedWriter bufferedWriter = gVar.f16390i;
                StringBuilder sb2 = new StringBuilder("CLEAN ");
                sb2.append(eVar.f16375a);
                StringBuilder sb3 = new StringBuilder();
                for (long j11 : eVar.f16376b) {
                    sb3.append(' ');
                    sb3.append(j11);
                }
                sb2.append(sb3.toString());
                sb2.append('\n');
                bufferedWriter.write(sb2.toString());
                if (z10) {
                    gVar.f16394m++;
                }
            } else {
                gVar.f16391j.remove(eVar.f16375a);
                gVar.f16390i.write("REMOVE " + eVar.f16375a + '\n');
            }
            gVar.f16390i.flush();
            if (gVar.f16389h > gVar.f16387f || ((i10 = gVar.f16392k) >= 2000 && i10 >= gVar.f16391j.size())) {
                gVar.f16395n.submit(gVar.f16396o);
            }
        }
    }

    public final void b() {
        FileInputStream fileInputStream = new FileInputStream(this.f16383b);
        Charset charset = l.f16404a;
        k kVar = new k(fileInputStream);
        try {
            String strA = kVar.a();
            String strA2 = kVar.a();
            String strA3 = kVar.a();
            String strA4 = kVar.a();
            String strA5 = kVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f16386e).equals(strA3) || !Integer.toString(this.f16388g).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + C3411b4.j.f36702e);
            }
            int i10 = 0;
            while (true) {
                try {
                    b(kVar.a());
                    i10++;
                } catch (EOFException unused) {
                    this.f16392k = i10 - this.f16391j.size();
                    if (kVar.f16403e == -1) {
                        c();
                    } else {
                        this.f16390i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f16383b, true), l.f16404a));
                    }
                    try {
                        kVar.close();
                        return;
                    } catch (RuntimeException e10) {
                        throw e10;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                kVar.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final synchronized void c() {
        try {
            BufferedWriter bufferedWriter = this.f16390i;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f16384c), l.f16404a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f16386e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f16388g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (e eVar : this.f16391j.values()) {
                    if (eVar.f16378d != null) {
                        bufferedWriter2.write("DIRTY " + eVar.f16375a + '\n');
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("CLEAN ");
                        sb2.append(eVar.f16375a);
                        StringBuilder sb3 = new StringBuilder();
                        for (long j10 : eVar.f16376b) {
                            sb3.append(' ');
                            sb3.append(j10);
                        }
                        sb2.append(sb3.toString());
                        sb2.append('\n');
                        bufferedWriter2.write(sb2.toString());
                    }
                }
                bufferedWriter2.close();
                if (this.f16383b.exists()) {
                    File file = this.f16383b;
                    File file2 = this.f16385d;
                    a(file2);
                    if (!file.renameTo(file2)) {
                        throw new IOException();
                    }
                }
                if (!this.f16384c.renameTo(this.f16383b)) {
                    throw new IOException();
                }
                this.f16385d.delete();
                this.f16390i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f16383b, true), l.f16404a));
            } catch (Throwable th) {
                bufferedWriter2.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f16390i == null) {
                return;
            }
            Iterator it = new ArrayList(this.f16391j.values()).iterator();
            while (it.hasNext()) {
                d dVar = ((e) it.next()).f16378d;
                if (dVar != null) {
                    a(dVar.f16374d, dVar, false);
                }
            }
            d();
            this.f16390i.close();
            this.f16390i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void d() {
        while (this.f16389h > this.f16387f) {
            String str = (String) ((Map.Entry) this.f16391j.entrySet().iterator().next()).getKey();
            f fVar = this.f16393l;
            if (fVar == null) {
                c(str);
            } else if (fVar.a(str)) {
                c(str);
            } else {
                boolean zC = false;
                for (String str2 : this.f16391j.keySet()) {
                    if (this.f16393l.a(str2)) {
                        zC |= c(str2);
                    }
                }
                if (!zC) {
                    return;
                }
            }
        }
    }

    public final void b(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf != -1) {
            int i10 = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(32, i10);
            if (iIndexOf2 == -1) {
                strSubstring = str.substring(i10);
                if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                    this.f16391j.remove(strSubstring);
                    return;
                }
            } else {
                strSubstring = str.substring(i10, iIndexOf2);
            }
            e eVar = (e) this.f16391j.get(strSubstring);
            if (eVar == null) {
                eVar = new e(this, strSubstring);
                this.f16391j.put(strSubstring, eVar);
            }
            if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
                String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
                eVar.f16377c = true;
                eVar.f16378d = null;
                if (strArrSplit.length == eVar.f16379e.f16388g) {
                    for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                        try {
                            eVar.f16376b[i11] = Long.parseLong(strArrSplit[i11]);
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                eVar.f16378d = new d(this, eVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    public final synchronized boolean c(String str) {
        try {
            IAlog.e("DiskLruCache remove %s", str);
            if (this.f16390i != null) {
                if (f16380p.matcher(str).matches()) {
                    e eVar = (e) this.f16391j.get(str);
                    if (eVar != null && eVar.f16378d == null) {
                        for (int i10 = 0; i10 < this.f16388g; i10++) {
                            File fileA = eVar.a(i10);
                            if (fileA.exists() && !fileA.delete()) {
                                throw new IOException("failed to delete " + fileA);
                            }
                            long j10 = this.f16389h;
                            long[] jArr = eVar.f16376b;
                            this.f16389h = j10 - jArr[i10];
                            jArr[i10] = 0;
                        }
                        this.f16392k++;
                        this.f16390i.append((CharSequence) ("REMOVE " + str + '\n'));
                        this.f16391j.remove(str);
                        int i11 = this.f16392k;
                        if (i11 >= 2000 && i11 >= this.f16391j.size()) {
                            this.f16395n.submit(this.f16396o);
                        }
                        return true;
                    }
                    return false;
                }
                throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
            }
            throw new IllegalStateException("cache is closed");
        } finally {
        }
    }

    public static g a(File file, long j10) throws IOException {
        if (j10 > 0) {
            File file2 = new File(file, "journal.bkp");
            if (file2.exists()) {
                File file3 = new File(file, "journal");
                if (file3.exists()) {
                    file2.delete();
                } else if (!file2.renameTo(file3)) {
                    throw new IOException();
                }
            }
            g gVar = new g(file, j10);
            if (gVar.f16383b.exists()) {
                try {
                    gVar.b();
                    gVar.a();
                    return gVar;
                } catch (IOException e10) {
                    System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                    IAlog.e("DiskLruCache delete cache", new Object[0]);
                    gVar.close();
                    l.a(gVar.f16382a);
                }
            }
            file.mkdirs();
            g gVar2 = new g(file, j10);
            gVar2.c();
            return gVar2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    public final void a() throws IOException {
        a(this.f16384c);
        Iterator it = this.f16391j.values().iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            int i10 = 0;
            if (eVar.f16378d == null) {
                while (i10 < this.f16388g) {
                    this.f16389h += eVar.f16376b[i10];
                    i10++;
                }
            } else {
                eVar.f16378d = null;
                while (i10 < this.f16388g) {
                    a(eVar.a(i10));
                    a(eVar.b(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    public static void a(File file) throws IOException {
        IAlog.e("DiskLruCache deleteIfExists - %s", file);
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public final d a(String str) {
        synchronized (this) {
            try {
                if (this.f16390i != null) {
                    if (f16380p.matcher(str).matches()) {
                        e eVar = (e) this.f16391j.get(str);
                        if (eVar == null) {
                            eVar = new e(this, str);
                            this.f16391j.put(str, eVar);
                        } else if (eVar.f16378d != null) {
                            return null;
                        }
                        d dVar = new d(this, eVar);
                        eVar.f16378d = dVar;
                        this.f16390i.write("DIRTY " + str + '\n');
                        this.f16390i.flush();
                        return dVar;
                    }
                    throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
                }
                throw new IllegalStateException("cache is closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

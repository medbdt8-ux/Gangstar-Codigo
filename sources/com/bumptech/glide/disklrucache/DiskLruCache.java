package com.bumptech.glide.disklrucache;

import android.os.Build;
import android.os.StrictMode;
import com.ironsource.C3411b4;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class DiskLruCache implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f10466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f10467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f10468c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final File f10469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f10470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f10471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f10472h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Writer f10474j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f10476l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f10473i = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LinkedHashMap f10475k = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f10477m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final ThreadPoolExecutor f10478n = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b(null));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Callable f10479o = new a();

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (DiskLruCache.this) {
                try {
                    if (DiskLruCache.this.f10474j == null) {
                        return null;
                    }
                    DiskLruCache.this.x();
                    if (DiskLruCache.this.r()) {
                        DiskLruCache.this.v();
                        DiskLruCache.this.f10476l = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static final class b implements ThreadFactory {
        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f10481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f10482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10483c;

        /* synthetic */ c(DiskLruCache diskLruCache, d dVar, a aVar) {
            this(dVar);
        }

        private InputStream c(int i10) {
            synchronized (DiskLruCache.this) {
                if (this.f10481a.f10490f != this) {
                    throw new IllegalStateException();
                }
                if (!this.f10481a.f10489e) {
                    return null;
                }
                try {
                    return new FileInputStream(this.f10481a.getCleanFile(i10));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        public void abort() throws IOException {
            DiskLruCache.this.m(this, false);
        }

        public void abortUnlessCommitted() {
            if (this.f10483c) {
                return;
            }
            try {
                abort();
            } catch (IOException unused) {
            }
        }

        public void commit() throws IOException {
            DiskLruCache.this.m(this, true);
            this.f10483c = true;
        }

        public File getFile(int i10) throws IOException {
            File dirtyFile;
            synchronized (DiskLruCache.this) {
                try {
                    if (this.f10481a.f10490f != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f10481a.f10489e) {
                        this.f10482b[i10] = true;
                    }
                    dirtyFile = this.f10481a.getDirtyFile(i10);
                    DiskLruCache.this.f10466a.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return dirtyFile;
        }

        public String getString(int i10) throws IOException {
            InputStream inputStreamC = c(i10);
            if (inputStreamC != null) {
                return DiskLruCache.q(inputStreamC);
            }
            return null;
        }

        public void set(int i10, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(getFile(i10)), com.bumptech.glide.disklrucache.b.f10505b);
                try {
                    outputStreamWriter2.write(str);
                    com.bumptech.glide.disklrucache.b.a(outputStreamWriter2);
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    com.bumptech.glide.disklrucache.b.a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private c(d dVar) {
            this.f10481a = dVar;
            this.f10482b = dVar.f10489e ? null : new boolean[DiskLruCache.this.f10472h];
        }
    }

    private final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10485a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f10486b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        File[] f10487c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        File[] f10488d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f10489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private c f10490f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f10491g;

        /* synthetic */ d(DiskLruCache diskLruCache, String str, a aVar) {
            this(str);
        }

        private IOException j(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void k(String[] strArr) throws IOException {
            if (strArr.length != DiskLruCache.this.f10472h) {
                throw j(strArr);
            }
            for (int i10 = 0; i10 < strArr.length; i10++) {
                try {
                    this.f10486b[i10] = Long.parseLong(strArr[i10]);
                } catch (NumberFormatException unused) {
                    throw j(strArr);
                }
            }
        }

        public File getCleanFile(int i10) {
            return this.f10487c[i10];
        }

        public File getDirtyFile(int i10) {
            return this.f10488d[i10];
        }

        public String getLengths() throws IOException {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f10486b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }

        private d(String str) {
            this.f10485a = str;
            this.f10486b = new long[DiskLruCache.this.f10472h];
            this.f10487c = new File[DiskLruCache.this.f10472h];
            this.f10488d = new File[DiskLruCache.this.f10472h];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i10 = 0; i10 < DiskLruCache.this.f10472h; i10++) {
                sb2.append(i10);
                this.f10487c[i10] = new File(DiskLruCache.this.f10466a, sb2.toString());
                sb2.append(".tmp");
                this.f10488d[i10] = new File(DiskLruCache.this.f10466a, sb2.toString());
                sb2.setLength(length);
            }
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10493a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f10494b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long[] f10495c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final File[] f10496d;

        /* synthetic */ e(DiskLruCache diskLruCache, String str, long j10, File[] fileArr, long[] jArr, a aVar) {
            this(str, j10, fileArr, jArr);
        }

        public c edit() throws IOException {
            return DiskLruCache.this.o(this.f10493a, this.f10494b);
        }

        public File getFile(int i10) {
            return this.f10496d[i10];
        }

        public long getLength(int i10) {
            return this.f10495c[i10];
        }

        public String getString(int i10) throws IOException {
            return DiskLruCache.q(new FileInputStream(this.f10496d[i10]));
        }

        private e(String str, long j10, File[] fileArr, long[] jArr) {
            this.f10493a = str;
            this.f10494b = j10;
            this.f10496d = fileArr;
            this.f10495c = jArr;
        }
    }

    private DiskLruCache(File file, int i10, int i11, long j10) {
        this.f10466a = file;
        this.f10470f = i10;
        this.f10467b = new File(file, "journal");
        this.f10468c = new File(file, "journal.tmp");
        this.f10469e = new File(file, "journal.bkp");
        this.f10472h = i11;
        this.f10471g = j10;
    }

    private void k() {
        if (this.f10474j == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    private static void l(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void m(c cVar, boolean z10) {
        d dVar = cVar.f10481a;
        if (dVar.f10490f != cVar) {
            throw new IllegalStateException();
        }
        if (z10 && !dVar.f10489e) {
            for (int i10 = 0; i10 < this.f10472h; i10++) {
                if (!cVar.f10482b[i10]) {
                    cVar.abort();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                }
                if (!dVar.getDirtyFile(i10).exists()) {
                    cVar.abort();
                    return;
                }
            }
        }
        for (int i11 = 0; i11 < this.f10472h; i11++) {
            File dirtyFile = dVar.getDirtyFile(i11);
            if (!z10) {
                n(dirtyFile);
            } else if (dirtyFile.exists()) {
                File cleanFile = dVar.getCleanFile(i11);
                dirtyFile.renameTo(cleanFile);
                long j10 = dVar.f10486b[i11];
                long length = cleanFile.length();
                dVar.f10486b[i11] = length;
                this.f10473i = (this.f10473i - j10) + length;
            }
        }
        this.f10476l++;
        dVar.f10490f = null;
        if (dVar.f10489e || z10) {
            dVar.f10489e = true;
            this.f10474j.append((CharSequence) "CLEAN");
            this.f10474j.append(' ');
            this.f10474j.append((CharSequence) dVar.f10485a);
            this.f10474j.append((CharSequence) dVar.getLengths());
            this.f10474j.append('\n');
            if (z10) {
                long j11 = this.f10477m;
                this.f10477m = 1 + j11;
                dVar.f10491g = j11;
            }
        } else {
            this.f10475k.remove(dVar.f10485a);
            this.f10474j.append((CharSequence) "REMOVE");
            this.f10474j.append(' ');
            this.f10474j.append((CharSequence) dVar.f10485a);
            this.f10474j.append('\n');
        }
        p(this.f10474j);
        if (this.f10473i > this.f10471g || r()) {
            this.f10478n.submit(this.f10479o);
        }
    }

    private static void n(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized c o(String str, long j10) {
        k();
        d dVar = (d) this.f10475k.get(str);
        a aVar = null;
        if (j10 != -1 && (dVar == null || dVar.f10491g != j10)) {
            return null;
        }
        if (dVar == null) {
            dVar = new d(this, str, aVar);
            this.f10475k.put(str, dVar);
        } else if (dVar.f10490f != null) {
            return null;
        }
        c cVar = new c(this, dVar, aVar);
        dVar.f10490f = cVar;
        this.f10474j.append((CharSequence) "DIRTY");
        this.f10474j.append(' ');
        this.f10474j.append((CharSequence) str);
        this.f10474j.append('\n');
        p(this.f10474j);
        return cVar;
    }

    public static DiskLruCache open(File file, int i10, int i11, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                w(file2, file3, false);
            }
        }
        DiskLruCache diskLruCache = new DiskLruCache(file, i10, i11, j10);
        if (diskLruCache.f10467b.exists()) {
            try {
                diskLruCache.t();
                diskLruCache.s();
                return diskLruCache;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                diskLruCache.delete();
            }
        }
        file.mkdirs();
        DiskLruCache diskLruCache2 = new DiskLruCache(file, i10, i11, j10);
        diskLruCache2.v();
        return diskLruCache2;
    }

    private static void p(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String q(InputStream inputStream) {
        return com.bumptech.glide.disklrucache.b.c(new InputStreamReader(inputStream, com.bumptech.glide.disklrucache.b.f10505b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r() {
        int i10 = this.f10476l;
        return i10 >= 2000 && i10 >= this.f10475k.size();
    }

    private void s() throws IOException {
        n(this.f10468c);
        Iterator it = this.f10475k.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            int i10 = 0;
            if (dVar.f10490f == null) {
                while (i10 < this.f10472h) {
                    this.f10473i += dVar.f10486b[i10];
                    i10++;
                }
            } else {
                dVar.f10490f = null;
                while (i10 < this.f10472h) {
                    n(dVar.getCleanFile(i10));
                    n(dVar.getDirtyFile(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    private void t() {
        com.bumptech.glide.disklrucache.a aVar = new com.bumptech.glide.disklrucache.a(new FileInputStream(this.f10467b), com.bumptech.glide.disklrucache.b.f10504a);
        try {
            String line = aVar.readLine();
            String line2 = aVar.readLine();
            String line3 = aVar.readLine();
            String line4 = aVar.readLine();
            String line5 = aVar.readLine();
            if (!"libcore.io.DiskLruCache".equals(line) || !"1".equals(line2) || !Integer.toString(this.f10470f).equals(line3) || !Integer.toString(this.f10472h).equals(line4) || !"".equals(line5)) {
                throw new IOException("unexpected journal header: [" + line + ", " + line2 + ", " + line4 + ", " + line5 + C3411b4.j.f36702e);
            }
            int i10 = 0;
            while (true) {
                try {
                    u(aVar.readLine());
                    i10++;
                } catch (EOFException unused) {
                    this.f10476l = i10 - this.f10475k.size();
                    if (aVar.hasUnterminatedLine()) {
                        v();
                    } else {
                        this.f10474j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f10467b, true), com.bumptech.glide.disklrucache.b.f10504a));
                    }
                    com.bumptech.glide.disklrucache.b.a(aVar);
                    return;
                }
            }
        } catch (Throwable th) {
            com.bumptech.glide.disklrucache.b.a(aVar);
            throw th;
        }
    }

    private void u(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f10475k.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = (d) this.f10475k.get(strSubstring);
        a aVar = null;
        if (dVar == null) {
            dVar = new d(this, strSubstring, aVar);
            this.f10475k.put(strSubstring, dVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            dVar.f10489e = true;
            dVar.f10490f = null;
            dVar.k(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            dVar.f10490f = new c(this, dVar, aVar);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void v() {
        try {
            Writer writer = this.f10474j;
            if (writer != null) {
                l(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f10468c), com.bumptech.glide.disklrucache.b.f10504a));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f10470f));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f10472h));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (d dVar : this.f10475k.values()) {
                    if (dVar.f10490f != null) {
                        bufferedWriter.write("DIRTY " + dVar.f10485a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + dVar.f10485a + dVar.getLengths() + '\n');
                    }
                }
                l(bufferedWriter);
                if (this.f10467b.exists()) {
                    w(this.f10467b, this.f10469e, true);
                }
                w(this.f10468c, this.f10467b, false);
                this.f10469e.delete();
                this.f10474j = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f10467b, true), com.bumptech.glide.disklrucache.b.f10504a));
            } catch (Throwable th) {
                l(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static void w(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            n(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() throws IOException {
        while (this.f10473i > this.f10471g) {
            remove((String) ((Map.Entry) this.f10475k.entrySet().iterator().next()).getKey());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f10474j == null) {
                return;
            }
            for (d dVar : new ArrayList(this.f10475k.values())) {
                if (dVar.f10490f != null) {
                    dVar.f10490f.abort();
                }
            }
            x();
            l(this.f10474j);
            this.f10474j = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void delete() throws IOException {
        close();
        com.bumptech.glide.disklrucache.b.b(this.f10466a);
    }

    public c edit(String str) throws IOException {
        return o(str, -1L);
    }

    public synchronized void flush() throws IOException {
        k();
        x();
        p(this.f10474j);
    }

    public synchronized e get(String str) throws IOException {
        k();
        d dVar = (d) this.f10475k.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f10489e) {
            return null;
        }
        for (File file : dVar.f10487c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f10476l++;
        this.f10474j.append((CharSequence) "READ");
        this.f10474j.append(' ');
        this.f10474j.append((CharSequence) str);
        this.f10474j.append('\n');
        if (r()) {
            this.f10478n.submit(this.f10479o);
        }
        return new e(this, str, dVar.f10491g, dVar.f10487c, dVar.f10486b, null);
    }

    public File getDirectory() {
        return this.f10466a;
    }

    public synchronized long getMaxSize() {
        return this.f10471g;
    }

    public synchronized boolean isClosed() {
        return this.f10474j == null;
    }

    public synchronized boolean remove(String str) throws IOException {
        try {
            k();
            d dVar = (d) this.f10475k.get(str);
            if (dVar != null && dVar.f10490f == null) {
                for (int i10 = 0; i10 < this.f10472h; i10++) {
                    File cleanFile = dVar.getCleanFile(i10);
                    if (cleanFile.exists() && !cleanFile.delete()) {
                        throw new IOException("failed to delete " + cleanFile);
                    }
                    this.f10473i -= dVar.f10486b[i10];
                    dVar.f10486b[i10] = 0;
                }
                this.f10476l++;
                this.f10474j.append((CharSequence) "REMOVE");
                this.f10474j.append(' ');
                this.f10474j.append((CharSequence) str);
                this.f10474j.append('\n');
                this.f10475k.remove(str);
                if (r()) {
                    this.f10478n.submit(this.f10479o);
                }
                return true;
            }
            return false;
        } finally {
        }
    }

    public synchronized void setMaxSize(long j10) {
        this.f10471g = j10;
        this.f10478n.submit(this.f10479o);
    }

    public synchronized long size() {
        return this.f10473i;
    }
}

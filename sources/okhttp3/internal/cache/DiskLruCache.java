package okhttp3.internal.cache;

import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.KotlinNothingValueException;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.text.Regex;
import oc.l;
import okhttp3.internal.Util;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.platform.Platform;
import okio.Okio;
import okio.j;
import okio.x;
import okio.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class DiskLruCache implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final md.a f80530a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f80531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f80532c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f80533e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f80534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final File f80535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final File f80536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final File f80537i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f80538j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private okio.d f80539k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final LinkedHashMap f80540l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f80541m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f80542n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f80543o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f80544p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f80545q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f80546r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f80547s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f80548t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final TaskQueue f80549u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final d f80550v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f80526w = new a(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f80527x = "journal";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f80528y = "journal.tmp";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f80529z = "journal.bkp";
    public static final String A = "libcore.io.DiskLruCache";
    public static final String B = "1";
    public static final long C = -1;
    public static final Regex D = new Regex("[a-z0-9_-]{1,120}");
    public static final String E = "CLEAN";
    public static final String F = "DIRTY";
    public static final String G = "REMOVE";
    public static final String H = "READ";

    public final class Editor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f80551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean[] f80552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f80553c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DiskLruCache f80554d;

        public Editor(@NotNull DiskLruCache this$0, b entry) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(entry, "entry");
            this.f80554d = this$0;
            this.f80551a = entry;
            this.f80552b = entry.getReadable$okhttp() ? null : new boolean[this$0.getValueCount$okhttp()];
        }

        public final void abort() throws IOException {
            DiskLruCache diskLruCache = this.f80554d;
            synchronized (diskLruCache) {
                try {
                    if (this.f80553c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (Intrinsics.areEqual(getEntry$okhttp().getCurrentEditor$okhttp(), this)) {
                        diskLruCache.completeEdit$okhttp(this, false);
                    }
                    this.f80553c = true;
                    m mVar = m.f77947a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void commit() throws IOException {
            DiskLruCache diskLruCache = this.f80554d;
            synchronized (diskLruCache) {
                try {
                    if (this.f80553c) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (Intrinsics.areEqual(getEntry$okhttp().getCurrentEditor$okhttp(), this)) {
                        diskLruCache.completeEdit$okhttp(this, true);
                    }
                    this.f80553c = true;
                    m mVar = m.f77947a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void detach$okhttp() throws IOException {
            if (Intrinsics.areEqual(this.f80551a.getCurrentEditor$okhttp(), this)) {
                if (this.f80554d.f80543o) {
                    this.f80554d.completeEdit$okhttp(this, false);
                } else {
                    this.f80551a.setZombie$okhttp(true);
                }
            }
        }

        @NotNull
        public final b getEntry$okhttp() {
            return this.f80551a;
        }

        @Nullable
        public final boolean[] getWritten$okhttp() {
            return this.f80552b;
        }

        @NotNull
        public final x newSink(int i10) {
            final DiskLruCache diskLruCache = this.f80554d;
            synchronized (diskLruCache) {
                if (this.f80553c) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!Intrinsics.areEqual(getEntry$okhttp().getCurrentEditor$okhttp(), this)) {
                    return Okio.blackhole();
                }
                if (!getEntry$okhttp().getReadable$okhttp()) {
                    boolean[] written$okhttp = getWritten$okhttp();
                    Intrinsics.checkNotNull(written$okhttp);
                    written$okhttp[i10] = true;
                }
                try {
                    return new okhttp3.internal.cache.c(diskLruCache.getFileSystem$okhttp().sink(getEntry$okhttp().getDirtyFiles$okhttp().get(i10)), new l() { // from class: okhttp3.internal.cache.DiskLruCache$Editor$newSink$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // oc.l
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((IOException) obj);
                            return m.f77947a;
                        }

                        public final void invoke(@NotNull IOException it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            DiskLruCache diskLruCache2 = diskLruCache;
                            DiskLruCache.Editor editor = this;
                            synchronized (diskLruCache2) {
                                editor.detach$okhttp();
                                m mVar = m.f77947a;
                            }
                        }
                    });
                } catch (FileNotFoundException unused) {
                    return Okio.blackhole();
                }
            }
        }

        @Nullable
        public final z newSource(int i10) {
            DiskLruCache diskLruCache = this.f80554d;
            synchronized (diskLruCache) {
                if (this.f80553c) {
                    throw new IllegalStateException("Check failed.");
                }
                z zVarSource = null;
                if (!getEntry$okhttp().getReadable$okhttp() || !Intrinsics.areEqual(getEntry$okhttp().getCurrentEditor$okhttp(), this) || getEntry$okhttp().getZombie$okhttp()) {
                    return null;
                }
                try {
                    zVarSource = diskLruCache.getFileSystem$okhttp().source(getEntry$okhttp().getCleanFiles$okhttp().get(i10));
                } catch (FileNotFoundException unused) {
                }
                return zVarSource;
            }
        }
    }

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f80555a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f80556b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f80557c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List f80558d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f80559e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f80560f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Editor f80561g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f80562h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f80563i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ DiskLruCache f80564j;

        public static final class a extends j {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f80565b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ z f80566c;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ DiskLruCache f80567e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ b f80568f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(z zVar, DiskLruCache diskLruCache, b bVar) {
                super(zVar);
                this.f80566c = zVar;
                this.f80567e = diskLruCache;
                this.f80568f = bVar;
            }

            @Override // okio.j, okio.z, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                super.close();
                if (this.f80565b) {
                    return;
                }
                this.f80565b = true;
                DiskLruCache diskLruCache = this.f80567e;
                b bVar = this.f80568f;
                synchronized (diskLruCache) {
                    try {
                        bVar.setLockingSourceCount$okhttp(bVar.getLockingSourceCount$okhttp() - 1);
                        if (bVar.getLockingSourceCount$okhttp() == 0 && bVar.getZombie$okhttp()) {
                            diskLruCache.removeEntry$okhttp(bVar);
                        }
                        m mVar = m.f77947a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public b(@NotNull DiskLruCache this$0, String key) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(key, "key");
            this.f80564j = this$0;
            this.f80555a = key;
            this.f80556b = new long[this$0.getValueCount$okhttp()];
            this.f80557c = new ArrayList();
            this.f80558d = new ArrayList();
            StringBuilder sb2 = new StringBuilder(key);
            sb2.append('.');
            int length = sb2.length();
            int valueCount$okhttp = this$0.getValueCount$okhttp();
            for (int i10 = 0; i10 < valueCount$okhttp; i10++) {
                sb2.append(i10);
                this.f80557c.add(new File(this.f80564j.getDirectory(), sb2.toString()));
                sb2.append(".tmp");
                this.f80558d.add(new File(this.f80564j.getDirectory(), sb2.toString()));
                sb2.setLength(length);
            }
        }

        private final Void a(List list) throws IOException {
            throw new IOException(Intrinsics.stringPlus("unexpected journal line: ", list));
        }

        private final z b(int i10) throws FileNotFoundException {
            z zVarSource = this.f80564j.getFileSystem$okhttp().source((File) this.f80557c.get(i10));
            if (this.f80564j.f80543o) {
                return zVarSource;
            }
            this.f80562h++;
            return new a(zVarSource, this.f80564j, this);
        }

        @NotNull
        public final List<File> getCleanFiles$okhttp() {
            return this.f80557c;
        }

        @Nullable
        public final Editor getCurrentEditor$okhttp() {
            return this.f80561g;
        }

        @NotNull
        public final List<File> getDirtyFiles$okhttp() {
            return this.f80558d;
        }

        @NotNull
        public final String getKey$okhttp() {
            return this.f80555a;
        }

        @NotNull
        public final long[] getLengths$okhttp() {
            return this.f80556b;
        }

        public final int getLockingSourceCount$okhttp() {
            return this.f80562h;
        }

        public final boolean getReadable$okhttp() {
            return this.f80559e;
        }

        public final long getSequenceNumber$okhttp() {
            return this.f80563i;
        }

        public final boolean getZombie$okhttp() {
            return this.f80560f;
        }

        public final void setCurrentEditor$okhttp(@Nullable Editor editor) {
            this.f80561g = editor;
        }

        public final void setLengths$okhttp(@NotNull List<String> strings) throws IOException {
            Intrinsics.checkNotNullParameter(strings, "strings");
            if (strings.size() != this.f80564j.getValueCount$okhttp()) {
                a(strings);
                throw new KotlinNothingValueException();
            }
            try {
                int size = strings.size();
                int i10 = 0;
                while (i10 < size) {
                    int i11 = i10 + 1;
                    this.f80556b[i10] = Long.parseLong(strings.get(i10));
                    i10 = i11;
                }
            } catch (NumberFormatException unused) {
                a(strings);
                throw new KotlinNothingValueException();
            }
        }

        public final void setLockingSourceCount$okhttp(int i10) {
            this.f80562h = i10;
        }

        public final void setReadable$okhttp(boolean z10) {
            this.f80559e = z10;
        }

        public final void setSequenceNumber$okhttp(long j10) {
            this.f80563i = j10;
        }

        public final void setZombie$okhttp(boolean z10) {
            this.f80560f = z10;
        }

        @Nullable
        public final c snapshot$okhttp() {
            DiskLruCache diskLruCache = this.f80564j;
            if (Util.f80518h && !Thread.holdsLock(diskLruCache)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + diskLruCache);
            }
            if (!this.f80559e) {
                return null;
            }
            if (!this.f80564j.f80543o && (this.f80561g != null || this.f80560f)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f80556b.clone();
            try {
                int valueCount$okhttp = this.f80564j.getValueCount$okhttp();
                for (int i10 = 0; i10 < valueCount$okhttp; i10++) {
                    arrayList.add(b(i10));
                }
                return new c(this.f80564j, this.f80555a, this.f80563i, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Util.closeQuietly((z) it.next());
                }
                try {
                    this.f80564j.removeEntry$okhttp(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void writeLengths$okhttp(@NotNull okio.d writer) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            long[] jArr = this.f80556b;
            int length = jArr.length;
            int i10 = 0;
            while (i10 < length) {
                long j10 = jArr[i10];
                i10++;
                writer.writeByte(32).writeDecimalLong(j10);
            }
        }
    }

    public final class c implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f80569a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f80570b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f80571c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final long[] f80572e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DiskLruCache f80573f;

        public c(@NotNull DiskLruCache this$0, String key, @NotNull long j10, @NotNull List<? extends z> sources, long[] lengths) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(lengths, "lengths");
            this.f80573f = this$0;
            this.f80569a = key;
            this.f80570b = j10;
            this.f80571c = sources;
            this.f80572e = lengths;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            Iterator it = this.f80571c.iterator();
            while (it.hasNext()) {
                Util.closeQuietly((z) it.next());
            }
        }

        @Nullable
        public final Editor edit() throws IOException {
            return this.f80573f.edit(this.f80569a, this.f80570b);
        }

        public final long getLength(int i10) {
            return this.f80572e[i10];
        }

        @NotNull
        public final z getSource(int i10) {
            return (z) this.f80571c.get(i10);
        }

        @NotNull
        public final String key() {
            return this.f80569a;
        }
    }

    public static final class d extends id.a {
        d(String str) {
            super(str, false, 2, null);
        }

        @Override // id.a
        public long runOnce() {
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                if (!diskLruCache.f80544p || diskLruCache.getClosed$okhttp()) {
                    return -1L;
                }
                try {
                    diskLruCache.trimToSize();
                } catch (IOException unused) {
                    diskLruCache.f80546r = true;
                }
                try {
                    if (diskLruCache.h()) {
                        diskLruCache.rebuildJournal$okhttp();
                        diskLruCache.f80541m = 0;
                    }
                } catch (IOException unused2) {
                    diskLruCache.f80547s = true;
                    diskLruCache.f80539k = Okio.buffer(Okio.blackhole());
                }
                return -1L;
            }
        }
    }

    public static final class e implements Iterator, pc.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f80575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c f80576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f80577c;

        e() {
            Iterator it = new ArrayList(DiskLruCache.this.getLruEntries$okhttp().values()).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "ArrayList(lruEntries.values).iterator()");
            this.f80575a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f80576b != null) {
                return true;
            }
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                if (diskLruCache.getClosed$okhttp()) {
                    return false;
                }
                while (this.f80575a.hasNext()) {
                    b bVar = (b) this.f80575a.next();
                    c cVarSnapshot$okhttp = bVar == null ? null : bVar.snapshot$okhttp();
                    if (cVarSnapshot$okhttp != null) {
                        this.f80576b = cVarSnapshot$okhttp;
                        return true;
                    }
                }
                m mVar = m.f77947a;
                return false;
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            c cVar = this.f80577c;
            if (cVar == null) {
                throw new IllegalStateException("remove() before next()");
            }
            try {
                DiskLruCache.this.remove(cVar.key());
            } catch (IOException unused) {
            } catch (Throwable th) {
                this.f80577c = null;
                throw th;
            }
            this.f80577c = null;
        }

        @Override // java.util.Iterator
        @NotNull
        public c next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            c cVar = this.f80576b;
            this.f80577c = cVar;
            this.f80576b = null;
            Intrinsics.checkNotNull(cVar);
            return cVar;
        }
    }

    public DiskLruCache(@NotNull md.a fileSystem, @NotNull File directory, int i10, int i11, long j10, @NotNull TaskRunner taskRunner) {
        Intrinsics.checkNotNullParameter(fileSystem, "fileSystem");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(taskRunner, "taskRunner");
        this.f80530a = fileSystem;
        this.f80531b = directory;
        this.f80532c = i10;
        this.f80533e = i11;
        this.f80534f = j10;
        this.f80540l = new LinkedHashMap(0, 0.75f, true);
        this.f80549u = taskRunner.newQueue();
        this.f80550v = new d(Intrinsics.stringPlus(Util.f80519i, " Cache"));
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f80535g = new File(directory, f80527x);
        this.f80536h = new File(directory, f80528y);
        this.f80537i = new File(directory, f80529z);
    }

    private final synchronized void d() {
        if (this.f80545q) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public static /* synthetic */ Editor edit$default(DiskLruCache diskLruCache, String str, long j10, int i10, Object obj) throws IOException {
        if ((i10 & 2) != 0) {
            j10 = C;
        }
        return diskLruCache.edit(str, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h() {
        int i10 = this.f80541m;
        return i10 >= 2000 && i10 >= this.f80540l.size();
    }

    private final okio.d k() {
        return Okio.buffer(new okhttp3.internal.cache.c(this.f80530a.appendingSink(this.f80535g), new l() { // from class: okhttp3.internal.cache.DiskLruCache$newJournalWriter$faultHidingSink$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((IOException) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull IOException it) {
                Intrinsics.checkNotNullParameter(it, "it");
                DiskLruCache diskLruCache = this.this$0;
                if (!Util.f80518h || Thread.holdsLock(diskLruCache)) {
                    this.this$0.f80542n = true;
                    return;
                }
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + diskLruCache);
            }
        }));
    }

    private final void l() throws IOException {
        this.f80530a.delete(this.f80536h);
        Iterator it = this.f80540l.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "i.next()");
            b bVar = (b) next;
            int i10 = 0;
            if (bVar.getCurrentEditor$okhttp() == null) {
                int i11 = this.f80533e;
                while (i10 < i11) {
                    this.f80538j += bVar.getLengths$okhttp()[i10];
                    i10++;
                }
            } else {
                bVar.setCurrentEditor$okhttp(null);
                int i12 = this.f80533e;
                while (i10 < i12) {
                    this.f80530a.delete(bVar.getCleanFiles$okhttp().get(i10));
                    this.f80530a.delete(bVar.getDirtyFiles$okhttp().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
    }

    private final void m() {
        okio.e eVarBuffer = Okio.buffer(this.f80530a.source(this.f80535g));
        try {
            String utf8LineStrict = eVarBuffer.readUtf8LineStrict();
            String utf8LineStrict2 = eVarBuffer.readUtf8LineStrict();
            String utf8LineStrict3 = eVarBuffer.readUtf8LineStrict();
            String utf8LineStrict4 = eVarBuffer.readUtf8LineStrict();
            String utf8LineStrict5 = eVarBuffer.readUtf8LineStrict();
            if (!Intrinsics.areEqual(A, utf8LineStrict) || !Intrinsics.areEqual(B, utf8LineStrict2) || !Intrinsics.areEqual(String.valueOf(this.f80532c), utf8LineStrict3) || !Intrinsics.areEqual(String.valueOf(getValueCount$okhttp()), utf8LineStrict4) || utf8LineStrict5.length() > 0) {
                throw new IOException("unexpected journal header: [" + utf8LineStrict + ", " + utf8LineStrict2 + ", " + utf8LineStrict4 + ", " + utf8LineStrict5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    n(eVarBuffer.readUtf8LineStrict());
                    i10++;
                } catch (EOFException unused) {
                    this.f80541m = i10 - getLruEntries$okhttp().size();
                    if (eVarBuffer.exhausted()) {
                        this.f80539k = k();
                    } else {
                        rebuildJournal$okhttp();
                    }
                    m mVar = m.f77947a;
                    CloseableKt.closeFinally(eVarBuffer, null);
                    return;
                }
            }
        } finally {
        }
    }

    private final void n(String str) throws IOException {
        String strSubstring;
        int iIndexOf$default = kotlin.text.j.indexOf$default((CharSequence) str, ' ', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IOException(Intrinsics.stringPlus("unexpected journal line: ", str));
        }
        int i10 = iIndexOf$default + 1;
        int iIndexOf$default2 = kotlin.text.j.indexOf$default((CharSequence) str, ' ', i10, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            strSubstring = str.substring(i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            String str2 = G;
            if (iIndexOf$default == str2.length() && kotlin.text.j.startsWith$default(str, str2, false, 2, (Object) null)) {
                this.f80540l.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        b bVar = (b) this.f80540l.get(strSubstring);
        if (bVar == null) {
            bVar = new b(this, strSubstring);
            this.f80540l.put(strSubstring, bVar);
        }
        if (iIndexOf$default2 != -1) {
            String str3 = E;
            if (iIndexOf$default == str3.length() && kotlin.text.j.startsWith$default(str, str3, false, 2, (Object) null)) {
                String strSubstring2 = str.substring(iIndexOf$default2 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                List<String> listSplit$default = kotlin.text.j.split$default((CharSequence) strSubstring2, new char[]{' '}, false, 0, 6, (Object) null);
                bVar.setReadable$okhttp(true);
                bVar.setCurrentEditor$okhttp(null);
                bVar.setLengths$okhttp(listSplit$default);
                return;
            }
        }
        if (iIndexOf$default2 == -1) {
            String str4 = F;
            if (iIndexOf$default == str4.length() && kotlin.text.j.startsWith$default(str, str4, false, 2, (Object) null)) {
                bVar.setCurrentEditor$okhttp(new Editor(this, bVar));
                return;
            }
        }
        if (iIndexOf$default2 == -1) {
            String str5 = H;
            if (iIndexOf$default == str5.length() && kotlin.text.j.startsWith$default(str, str5, false, 2, (Object) null)) {
                return;
            }
        }
        throw new IOException(Intrinsics.stringPlus("unexpected journal line: ", str));
    }

    private final boolean o() throws IOException {
        for (b toEvict : this.f80540l.values()) {
            if (!toEvict.getZombie$okhttp()) {
                Intrinsics.checkNotNullExpressionValue(toEvict, "toEvict");
                removeEntry$okhttp(toEvict);
                return true;
            }
        }
        return false;
    }

    private final void p(String str) {
        if (D.matches(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        Editor currentEditor$okhttp;
        try {
            if (this.f80544p && !this.f80545q) {
                Collection collectionValues = this.f80540l.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "lruEntries.values");
                int i10 = 0;
                Object[] array = collectionValues.toArray(new b[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                b[] bVarArr = (b[]) array;
                int length = bVarArr.length;
                while (i10 < length) {
                    b bVar = bVarArr[i10];
                    i10++;
                    if (bVar.getCurrentEditor$okhttp() != null && (currentEditor$okhttp = bVar.getCurrentEditor$okhttp()) != null) {
                        currentEditor$okhttp.detach$okhttp();
                    }
                }
                trimToSize();
                okio.d dVar = this.f80539k;
                Intrinsics.checkNotNull(dVar);
                dVar.close();
                this.f80539k = null;
                this.f80545q = true;
                return;
            }
            this.f80545q = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void completeEdit$okhttp(@NotNull Editor editor, boolean z10) throws IOException {
        Intrinsics.checkNotNullParameter(editor, "editor");
        b entry$okhttp = editor.getEntry$okhttp();
        if (!Intrinsics.areEqual(entry$okhttp.getCurrentEditor$okhttp(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        int i10 = 0;
        if (z10 && !entry$okhttp.getReadable$okhttp()) {
            int i11 = this.f80533e;
            int i12 = 0;
            while (i12 < i11) {
                int i13 = i12 + 1;
                boolean[] written$okhttp = editor.getWritten$okhttp();
                Intrinsics.checkNotNull(written$okhttp);
                if (!written$okhttp[i12]) {
                    editor.abort();
                    throw new IllegalStateException(Intrinsics.stringPlus("Newly created entry didn't create value for index ", Integer.valueOf(i12)));
                }
                if (!this.f80530a.exists(entry$okhttp.getDirtyFiles$okhttp().get(i12))) {
                    editor.abort();
                    return;
                }
                i12 = i13;
            }
        }
        int i14 = this.f80533e;
        while (i10 < i14) {
            int i15 = i10 + 1;
            File file = entry$okhttp.getDirtyFiles$okhttp().get(i10);
            if (!z10 || entry$okhttp.getZombie$okhttp()) {
                this.f80530a.delete(file);
            } else if (this.f80530a.exists(file)) {
                File file2 = entry$okhttp.getCleanFiles$okhttp().get(i10);
                this.f80530a.rename(file, file2);
                long j10 = entry$okhttp.getLengths$okhttp()[i10];
                long size = this.f80530a.size(file2);
                entry$okhttp.getLengths$okhttp()[i10] = size;
                this.f80538j = (this.f80538j - j10) + size;
            }
            i10 = i15;
        }
        entry$okhttp.setCurrentEditor$okhttp(null);
        if (entry$okhttp.getZombie$okhttp()) {
            removeEntry$okhttp(entry$okhttp);
            return;
        }
        this.f80541m++;
        okio.d dVar = this.f80539k;
        Intrinsics.checkNotNull(dVar);
        if (entry$okhttp.getReadable$okhttp() || z10) {
            entry$okhttp.setReadable$okhttp(true);
            dVar.writeUtf8(E).writeByte(32);
            dVar.writeUtf8(entry$okhttp.getKey$okhttp());
            entry$okhttp.writeLengths$okhttp(dVar);
            dVar.writeByte(10);
            if (z10) {
                long j11 = this.f80548t;
                this.f80548t = 1 + j11;
                entry$okhttp.setSequenceNumber$okhttp(j11);
            }
        } else {
            getLruEntries$okhttp().remove(entry$okhttp.getKey$okhttp());
            dVar.writeUtf8(G).writeByte(32);
            dVar.writeUtf8(entry$okhttp.getKey$okhttp());
            dVar.writeByte(10);
        }
        dVar.flush();
        if (this.f80538j > this.f80534f || h()) {
            TaskQueue.schedule$default(this.f80549u, this.f80550v, 0L, 2, null);
        }
    }

    public final void delete() throws IOException {
        close();
        this.f80530a.deleteContents(this.f80531b);
    }

    @Nullable
    public final Editor edit(@NotNull String key) throws IOException {
        Intrinsics.checkNotNullParameter(key, "key");
        return edit$default(this, key, 0L, 2, null);
    }

    public final synchronized void evictAll() throws IOException {
        try {
            initialize();
            Collection collectionValues = this.f80540l.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "lruEntries.values");
            Object[] array = collectionValues.toArray(new b[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            b[] bVarArr = (b[]) array;
            int length = bVarArr.length;
            int i10 = 0;
            while (i10 < length) {
                b entry = bVarArr[i10];
                i10++;
                Intrinsics.checkNotNullExpressionValue(entry, "entry");
                removeEntry$okhttp(entry);
            }
            this.f80546r = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.f80544p) {
            d();
            trimToSize();
            okio.d dVar = this.f80539k;
            Intrinsics.checkNotNull(dVar);
            dVar.flush();
        }
    }

    @Nullable
    public final synchronized c get(@NotNull String key) throws IOException {
        Intrinsics.checkNotNullParameter(key, "key");
        initialize();
        d();
        p(key);
        b bVar = (b) this.f80540l.get(key);
        if (bVar == null) {
            return null;
        }
        c cVarSnapshot$okhttp = bVar.snapshot$okhttp();
        if (cVarSnapshot$okhttp == null) {
            return null;
        }
        this.f80541m++;
        okio.d dVar = this.f80539k;
        Intrinsics.checkNotNull(dVar);
        dVar.writeUtf8(H).writeByte(32).writeUtf8(key).writeByte(10);
        if (h()) {
            TaskQueue.schedule$default(this.f80549u, this.f80550v, 0L, 2, null);
        }
        return cVarSnapshot$okhttp;
    }

    public final boolean getClosed$okhttp() {
        return this.f80545q;
    }

    @NotNull
    public final File getDirectory() {
        return this.f80531b;
    }

    @NotNull
    public final md.a getFileSystem$okhttp() {
        return this.f80530a;
    }

    @NotNull
    public final LinkedHashMap<String, b> getLruEntries$okhttp() {
        return this.f80540l;
    }

    public final synchronized long getMaxSize() {
        return this.f80534f;
    }

    public final int getValueCount$okhttp() {
        return this.f80533e;
    }

    public final synchronized void initialize() throws IOException {
        try {
            if (Util.f80518h && !Thread.holdsLock(this)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + this);
            }
            if (this.f80544p) {
                return;
            }
            if (this.f80530a.exists(this.f80537i)) {
                if (this.f80530a.exists(this.f80535g)) {
                    this.f80530a.delete(this.f80537i);
                } else {
                    this.f80530a.rename(this.f80537i, this.f80535g);
                }
            }
            this.f80543o = Util.isCivilized(this.f80530a, this.f80537i);
            if (this.f80530a.exists(this.f80535g)) {
                try {
                    m();
                    l();
                    this.f80544p = true;
                    return;
                } catch (IOException e10) {
                    Platform.f80935a.get().log("DiskLruCache " + this.f80531b + " is corrupt: " + ((Object) e10.getMessage()) + ", removing", 5, e10);
                    try {
                        delete();
                        this.f80545q = false;
                        rebuildJournal$okhttp();
                        this.f80544p = true;
                    } catch (Throwable th) {
                        this.f80545q = false;
                        throw th;
                    }
                }
            }
            rebuildJournal$okhttp();
            this.f80544p = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean isClosed() {
        return this.f80545q;
    }

    public final synchronized void rebuildJournal$okhttp() throws IOException {
        try {
            okio.d dVar = this.f80539k;
            if (dVar != null) {
                dVar.close();
            }
            okio.d dVarBuffer = Okio.buffer(this.f80530a.sink(this.f80536h));
            try {
                dVarBuffer.writeUtf8(A).writeByte(10);
                dVarBuffer.writeUtf8(B).writeByte(10);
                dVarBuffer.writeDecimalLong(this.f80532c).writeByte(10);
                dVarBuffer.writeDecimalLong(getValueCount$okhttp()).writeByte(10);
                dVarBuffer.writeByte(10);
                for (b bVar : getLruEntries$okhttp().values()) {
                    if (bVar.getCurrentEditor$okhttp() != null) {
                        dVarBuffer.writeUtf8(F).writeByte(32);
                        dVarBuffer.writeUtf8(bVar.getKey$okhttp());
                        dVarBuffer.writeByte(10);
                    } else {
                        dVarBuffer.writeUtf8(E).writeByte(32);
                        dVarBuffer.writeUtf8(bVar.getKey$okhttp());
                        bVar.writeLengths$okhttp(dVarBuffer);
                        dVarBuffer.writeByte(10);
                    }
                }
                m mVar = m.f77947a;
                CloseableKt.closeFinally(dVarBuffer, null);
                if (this.f80530a.exists(this.f80535g)) {
                    this.f80530a.rename(this.f80535g, this.f80537i);
                }
                this.f80530a.rename(this.f80536h, this.f80535g);
                this.f80530a.delete(this.f80537i);
                this.f80539k = k();
                this.f80542n = false;
                this.f80547s = false;
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean remove(@NotNull String key) throws IOException {
        Intrinsics.checkNotNullParameter(key, "key");
        initialize();
        d();
        p(key);
        b bVar = (b) this.f80540l.get(key);
        if (bVar == null) {
            return false;
        }
        boolean zRemoveEntry$okhttp = removeEntry$okhttp(bVar);
        if (zRemoveEntry$okhttp && this.f80538j <= this.f80534f) {
            this.f80546r = false;
        }
        return zRemoveEntry$okhttp;
    }

    public final boolean removeEntry$okhttp(@NotNull b entry) throws IOException {
        okio.d dVar;
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!this.f80543o) {
            if (entry.getLockingSourceCount$okhttp() > 0 && (dVar = this.f80539k) != null) {
                dVar.writeUtf8(F);
                dVar.writeByte(32);
                dVar.writeUtf8(entry.getKey$okhttp());
                dVar.writeByte(10);
                dVar.flush();
            }
            if (entry.getLockingSourceCount$okhttp() > 0 || entry.getCurrentEditor$okhttp() != null) {
                entry.setZombie$okhttp(true);
                return true;
            }
        }
        Editor currentEditor$okhttp = entry.getCurrentEditor$okhttp();
        if (currentEditor$okhttp != null) {
            currentEditor$okhttp.detach$okhttp();
        }
        int i10 = this.f80533e;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f80530a.delete(entry.getCleanFiles$okhttp().get(i11));
            this.f80538j -= entry.getLengths$okhttp()[i11];
            entry.getLengths$okhttp()[i11] = 0;
        }
        this.f80541m++;
        okio.d dVar2 = this.f80539k;
        if (dVar2 != null) {
            dVar2.writeUtf8(G);
            dVar2.writeByte(32);
            dVar2.writeUtf8(entry.getKey$okhttp());
            dVar2.writeByte(10);
        }
        this.f80540l.remove(entry.getKey$okhttp());
        if (h()) {
            TaskQueue.schedule$default(this.f80549u, this.f80550v, 0L, 2, null);
        }
        return true;
    }

    public final void setClosed$okhttp(boolean z10) {
        this.f80545q = z10;
    }

    public final synchronized void setMaxSize(long j10) {
        this.f80534f = j10;
        if (this.f80544p) {
            TaskQueue.schedule$default(this.f80549u, this.f80550v, 0L, 2, null);
        }
    }

    public final synchronized long size() throws IOException {
        initialize();
        return this.f80538j;
    }

    @NotNull
    public final synchronized Iterator<c> snapshots() throws IOException {
        initialize();
        return new e();
    }

    public final void trimToSize() throws IOException {
        while (this.f80538j > this.f80534f) {
            if (!o()) {
                return;
            }
        }
        this.f80546r = false;
    }

    @Nullable
    public final synchronized Editor edit(@NotNull String key, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(key, "key");
        initialize();
        d();
        p(key);
        b bVar = (b) this.f80540l.get(key);
        if (j10 != C && (bVar == null || bVar.getSequenceNumber$okhttp() != j10)) {
            return null;
        }
        if ((bVar == null ? null : bVar.getCurrentEditor$okhttp()) != null) {
            return null;
        }
        if (bVar != null && bVar.getLockingSourceCount$okhttp() != 0) {
            return null;
        }
        if (!this.f80546r && !this.f80547s) {
            okio.d dVar = this.f80539k;
            Intrinsics.checkNotNull(dVar);
            dVar.writeUtf8(F).writeByte(32).writeUtf8(key).writeByte(10);
            dVar.flush();
            if (this.f80542n) {
                return null;
            }
            if (bVar == null) {
                bVar = new b(this, key);
                this.f80540l.put(key, bVar);
            }
            Editor editor = new Editor(this, bVar);
            bVar.setCurrentEditor$okhttp(editor);
            return editor;
        }
        TaskQueue.schedule$default(this.f80549u, this.f80550v, 0L, 2, null);
        return null;
    }
}

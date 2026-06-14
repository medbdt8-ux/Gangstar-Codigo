package coil.disk;

import androidx.annotation.VisibleForTesting;
import coil.util.FileSystems;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.m;
import kotlin.text.Regex;
import kotlin.text.j;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.s;
import okio.FileSystem;
import okio.ForwardingFileSystem;
import okio.Okio;
import okio.Path;
import okio.e;
import okio.x;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class DiskLruCache implements Closeable, Flushable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Companion f5497t = new Companion(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Regex f5498u = new Regex("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Path f5499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f5501c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f5503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f5504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Path f5505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final LinkedHashMap f5506i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final s f5507j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f5508k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5509l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private okio.d f5510m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5511n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5512o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f5513p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f5514q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f5515r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final d f5516s;

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getJOURNAL_FILE$coil_base_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getJOURNAL_FILE_BACKUP$coil_base_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getJOURNAL_FILE_TMP$coil_base_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getMAGIC$coil_base_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getVERSION$coil_base_release$annotations() {
        }

        private Companion() {
        }
    }

    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f5517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean[] f5519c;

        public a(@NotNull b bVar) {
            this.f5517a = bVar;
            this.f5519c = new boolean[DiskLruCache.this.f5502e];
        }

        private final void a(boolean z10) {
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                try {
                    if (this.f5518b) {
                        throw new IllegalStateException("editor is closed");
                    }
                    if (Intrinsics.areEqual(this.f5517a.getCurrentEditor(), this)) {
                        diskLruCache.e(this, z10);
                    }
                    this.f5518b = true;
                    m mVar = m.f77947a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void abort() {
            a(false);
        }

        public final void commit() {
            a(true);
        }

        @Nullable
        public final c commitAndGet() {
            c cVar;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                commit();
                cVar = diskLruCache.get(this.f5517a.getKey());
            }
            return cVar;
        }

        public final void detach() {
            if (Intrinsics.areEqual(this.f5517a.getCurrentEditor(), this)) {
                this.f5517a.setZombie(true);
            }
        }

        @NotNull
        public final Path file(int i10) {
            Path path;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                if (this.f5518b) {
                    throw new IllegalStateException("editor is closed");
                }
                this.f5519c[i10] = true;
                Path path2 = this.f5517a.getDirtyFiles().get(i10);
                FileSystems.createFile(diskLruCache.f5516s, path2);
                path = path2;
            }
            return path;
        }

        @NotNull
        public final b getEntry() {
            return this.f5517a;
        }

        @NotNull
        public final boolean[] getWritten() {
            return this.f5519c;
        }
    }

    public final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f5521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long[] f5522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList f5523c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ArrayList f5524d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f5525e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f5526f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private a f5527g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f5528h;

        public b(@NotNull String str) {
            this.f5521a = str;
            this.f5522b = new long[DiskLruCache.this.f5502e];
            this.f5523c = new ArrayList(DiskLruCache.this.f5502e);
            this.f5524d = new ArrayList(DiskLruCache.this.f5502e);
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            int i10 = DiskLruCache.this.f5502e;
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append(i11);
                this.f5523c.add(DiskLruCache.this.f5499a.resolve(sb2.toString()));
                sb2.append(".tmp");
                this.f5524d.add(DiskLruCache.this.f5499a.resolve(sb2.toString()));
                sb2.setLength(length);
            }
        }

        @NotNull
        public final ArrayList<Path> getCleanFiles() {
            return this.f5523c;
        }

        @Nullable
        public final a getCurrentEditor() {
            return this.f5527g;
        }

        @NotNull
        public final ArrayList<Path> getDirtyFiles() {
            return this.f5524d;
        }

        @NotNull
        public final String getKey() {
            return this.f5521a;
        }

        @NotNull
        public final long[] getLengths() {
            return this.f5522b;
        }

        public final int getLockingSnapshotCount() {
            return this.f5528h;
        }

        public final boolean getReadable() {
            return this.f5525e;
        }

        public final boolean getZombie() {
            return this.f5526f;
        }

        public final void setCurrentEditor(@Nullable a aVar) {
            this.f5527g = aVar;
        }

        public final void setLengths(@NotNull List<String> list) throws IOException {
            if (list.size() != DiskLruCache.this.f5502e) {
                throw new IOException("unexpected journal line: " + list);
            }
            try {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f5522b[i10] = Long.parseLong(list.get(i10));
                }
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + list);
            }
        }

        public final void setLockingSnapshotCount(int i10) {
            this.f5528h = i10;
        }

        public final void setReadable(boolean z10) {
            this.f5525e = z10;
        }

        public final void setZombie(boolean z10) {
            this.f5526f = z10;
        }

        @Nullable
        public final c snapshot() {
            if (!this.f5525e || this.f5527g != null || this.f5526f) {
                return null;
            }
            ArrayList arrayList = this.f5523c;
            DiskLruCache diskLruCache = DiskLruCache.this;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (!diskLruCache.f5516s.exists((Path) arrayList.get(i10))) {
                    try {
                        diskLruCache.q(this);
                    } catch (IOException unused) {
                    }
                    return null;
                }
            }
            this.f5528h++;
            return DiskLruCache.this.new c(this);
        }

        public final void writeLengths(@NotNull okio.d dVar) throws IOException {
            for (long j10 : this.f5522b) {
                dVar.writeByte(32).writeDecimalLong(j10);
            }
        }
    }

    public final class c implements Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f5530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f5531b;

        public c(@NotNull b bVar) {
            this.f5530a = bVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f5531b) {
                return;
            }
            this.f5531b = true;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                try {
                    this.f5530a.setLockingSnapshotCount(r1.getLockingSnapshotCount() - 1);
                    if (this.f5530a.getLockingSnapshotCount() == 0 && this.f5530a.getZombie()) {
                        diskLruCache.q(this.f5530a);
                    }
                    m mVar = m.f77947a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Nullable
        public final a closeAndEdit() {
            a aVarEdit;
            DiskLruCache diskLruCache = DiskLruCache.this;
            synchronized (diskLruCache) {
                close();
                aVarEdit = diskLruCache.edit(this.f5530a.getKey());
            }
            return aVarEdit;
        }

        @NotNull
        public final Path file(int i10) {
            if (this.f5531b) {
                throw new IllegalStateException("snapshot is closed");
            }
            return this.f5530a.getCleanFiles().get(i10);
        }

        @NotNull
        public final b getEntry() {
            return this.f5530a;
        }
    }

    public static final class d extends ForwardingFileSystem {
        d(FileSystem fileSystem) {
            super(fileSystem);
        }

        @Override // okio.ForwardingFileSystem, okio.FileSystem
        @NotNull
        public x sink(@NotNull Path path, boolean z10) throws IOException {
            Path pathParent = path.parent();
            if (pathParent != null) {
                createDirectories(pathParent);
            }
            return super.sink(path, z10);
        }
    }

    public DiskLruCache(@NotNull FileSystem fileSystem, @NotNull Path path, @NotNull CoroutineDispatcher coroutineDispatcher, long j10, int i10, int i11) {
        this.f5499a = path;
        this.f5500b = j10;
        this.f5501c = i10;
        this.f5502e = i11;
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i11 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f5503f = path.resolve("journal");
        this.f5504g = path.resolve("journal.tmp");
        this.f5505h = path.resolve("journal.bkp");
        this.f5506i = new LinkedHashMap(0, 0.75f, true);
        this.f5507j = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(coroutineDispatcher.limitedParallelism(1)));
        this.f5516s = new d(fileSystem);
    }

    private final void d() {
        if (this.f5513p) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void e(a aVar, boolean z10) {
        b entry = aVar.getEntry();
        if (!Intrinsics.areEqual(entry.getCurrentEditor(), aVar)) {
            throw new IllegalStateException("Check failed.");
        }
        int i10 = 0;
        if (!z10 || entry.getZombie()) {
            int i11 = this.f5502e;
            while (i10 < i11) {
                this.f5516s.delete(entry.getDirtyFiles().get(i10));
                i10++;
            }
        } else {
            int i12 = this.f5502e;
            for (int i13 = 0; i13 < i12; i13++) {
                if (aVar.getWritten()[i13] && !this.f5516s.exists(entry.getDirtyFiles().get(i13))) {
                    aVar.abort();
                    return;
                }
            }
            int i14 = this.f5502e;
            while (i10 < i14) {
                Path path = entry.getDirtyFiles().get(i10);
                Path path2 = entry.getCleanFiles().get(i10);
                if (this.f5516s.exists(path)) {
                    this.f5516s.atomicMove(path, path2);
                } else {
                    FileSystems.createFile(this.f5516s, entry.getCleanFiles().get(i10));
                }
                long j10 = entry.getLengths()[i10];
                Long size = this.f5516s.metadata(path2).getSize();
                long jLongValue = size != null ? size.longValue() : 0L;
                entry.getLengths()[i10] = jLongValue;
                this.f5508k = (this.f5508k - j10) + jLongValue;
                i10++;
            }
        }
        entry.setCurrentEditor(null);
        if (entry.getZombie()) {
            q(entry);
            return;
        }
        this.f5509l++;
        okio.d dVar = this.f5510m;
        Intrinsics.checkNotNull(dVar);
        if (z10 || entry.getReadable()) {
            entry.setReadable(true);
            dVar.writeUtf8("CLEAN");
            dVar.writeByte(32);
            dVar.writeUtf8(entry.getKey());
            entry.writeLengths(dVar);
            dVar.writeByte(10);
        } else {
            this.f5506i.remove(entry.getKey());
            dVar.writeUtf8("REMOVE");
            dVar.writeByte(32);
            dVar.writeUtf8(entry.getKey());
            dVar.writeByte(10);
        }
        dVar.flush();
        if (this.f5508k > this.f5500b || k()) {
            l();
        }
    }

    private final void h() throws IOException {
        close();
        FileSystems.deleteContents(this.f5516s, this.f5499a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean k() {
        return this.f5509l >= 2000;
    }

    private final void l() {
        BuildersKt__Builders_commonKt.launch$default(this.f5507j, null, null, new DiskLruCache$launchCleanup$1(this, null), 3, null);
    }

    private final okio.d m() {
        return Okio.buffer(new coil.disk.a(this.f5516s.appendingSink(this.f5503f), new oc.l() { // from class: coil.disk.DiskLruCache$newJournalWriter$faultHidingSink$1
            {
                super(1);
            }

            @Override // oc.l
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((IOException) obj);
                return m.f77947a;
            }

            public final void invoke(@NotNull IOException iOException) {
                this.this$0.f5511n = true;
            }
        }));
    }

    private final void n() throws IOException {
        Iterator it = this.f5506i.values().iterator();
        long j10 = 0;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            int i10 = 0;
            if (bVar.getCurrentEditor() == null) {
                int i11 = this.f5502e;
                while (i10 < i11) {
                    j10 += bVar.getLengths()[i10];
                    i10++;
                }
            } else {
                bVar.setCurrentEditor(null);
                int i12 = this.f5502e;
                while (i10 < i12) {
                    this.f5516s.delete(bVar.getCleanFiles().get(i10));
                    this.f5516s.delete(bVar.getDirtyFiles().get(i10));
                    i10++;
                }
                it.remove();
            }
        }
        this.f5508k = j10;
    }

    private final void o() throws Throwable {
        m mVar;
        e eVarBuffer = Okio.buffer(this.f5516s.source(this.f5503f));
        Throwable th = null;
        try {
            String utf8LineStrict = eVarBuffer.readUtf8LineStrict();
            String utf8LineStrict2 = eVarBuffer.readUtf8LineStrict();
            String utf8LineStrict3 = eVarBuffer.readUtf8LineStrict();
            String utf8LineStrict4 = eVarBuffer.readUtf8LineStrict();
            String utf8LineStrict5 = eVarBuffer.readUtf8LineStrict();
            if (!Intrinsics.areEqual("libcore.io.DiskLruCache", utf8LineStrict) || !Intrinsics.areEqual("1", utf8LineStrict2) || !Intrinsics.areEqual(String.valueOf(this.f5501c), utf8LineStrict3) || !Intrinsics.areEqual(String.valueOf(this.f5502e), utf8LineStrict4) || utf8LineStrict5.length() > 0) {
                throw new IOException("unexpected journal header: [" + utf8LineStrict + ", " + utf8LineStrict2 + ", " + utf8LineStrict3 + ", " + utf8LineStrict4 + ", " + utf8LineStrict5 + ']');
            }
            int i10 = 0;
            while (true) {
                try {
                    p(eVarBuffer.readUtf8LineStrict());
                    i10++;
                } catch (EOFException unused) {
                    this.f5509l = i10 - this.f5506i.size();
                    if (eVarBuffer.exhausted()) {
                        this.f5510m = m();
                    } else {
                        u();
                    }
                    mVar = m.f77947a;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            mVar = null;
        }
        if (eVarBuffer != null) {
            try {
                eVarBuffer.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                } else {
                    kotlin.c.addSuppressed(th, th3);
                }
            }
        }
        if (th != null) {
            throw th;
        }
        Intrinsics.checkNotNull(mVar);
    }

    private final void p(String str) throws IOException {
        String strSubstring;
        int iIndexOf$default = j.indexOf$default((CharSequence) str, ' ', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i10 = iIndexOf$default + 1;
        int iIndexOf$default2 = j.indexOf$default((CharSequence) str, ' ', i10, false, 4, (Object) null);
        if (iIndexOf$default2 == -1) {
            strSubstring = str.substring(i10);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (iIndexOf$default == 6 && j.startsWith$default(str, "REMOVE", false, 2, (Object) null)) {
                this.f5506i.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf$default2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        LinkedHashMap linkedHashMap = this.f5506i;
        Object bVar = linkedHashMap.get(strSubstring);
        if (bVar == null) {
            bVar = new b(strSubstring);
            linkedHashMap.put(strSubstring, bVar);
        }
        b bVar2 = (b) bVar;
        if (iIndexOf$default2 != -1 && iIndexOf$default == 5 && j.startsWith$default(str, "CLEAN", false, 2, (Object) null)) {
            String strSubstring2 = str.substring(iIndexOf$default2 + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            List<String> listSplit$default = j.split$default((CharSequence) strSubstring2, new char[]{' '}, false, 0, 6, (Object) null);
            bVar2.setReadable(true);
            bVar2.setCurrentEditor(null);
            bVar2.setLengths(listSplit$default);
            return;
        }
        if (iIndexOf$default2 == -1 && iIndexOf$default == 5 && j.startsWith$default(str, "DIRTY", false, 2, (Object) null)) {
            bVar2.setCurrentEditor(new a(bVar2));
            return;
        }
        if (iIndexOf$default2 == -1 && iIndexOf$default == 4 && j.startsWith$default(str, "READ", false, 2, (Object) null)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(b bVar) throws IOException {
        okio.d dVar;
        if (bVar.getLockingSnapshotCount() > 0 && (dVar = this.f5510m) != null) {
            dVar.writeUtf8("DIRTY");
            dVar.writeByte(32);
            dVar.writeUtf8(bVar.getKey());
            dVar.writeByte(10);
            dVar.flush();
        }
        if (bVar.getLockingSnapshotCount() > 0 || bVar.getCurrentEditor() != null) {
            bVar.setZombie(true);
            return true;
        }
        int i10 = this.f5502e;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f5516s.delete(bVar.getCleanFiles().get(i11));
            this.f5508k -= bVar.getLengths()[i11];
            bVar.getLengths()[i11] = 0;
        }
        this.f5509l++;
        okio.d dVar2 = this.f5510m;
        if (dVar2 != null) {
            dVar2.writeUtf8("REMOVE");
            dVar2.writeByte(32);
            dVar2.writeUtf8(bVar.getKey());
            dVar2.writeByte(10);
        }
        this.f5506i.remove(bVar.getKey());
        if (k()) {
            l();
        }
        return true;
    }

    private final boolean r() throws IOException {
        for (b bVar : this.f5506i.values()) {
            if (!bVar.getZombie()) {
                q(bVar);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        while (this.f5508k > this.f5500b) {
            if (!r()) {
                return;
            }
        }
        this.f5514q = false;
    }

    private final void t(String str) {
        if (f5498u.matches(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void u() {
        m mVar;
        try {
            okio.d dVar = this.f5510m;
            if (dVar != null) {
                dVar.close();
            }
            okio.d dVarBuffer = Okio.buffer(this.f5516s.sink(this.f5504g, false));
            Throwable th = null;
            try {
                dVarBuffer.writeUtf8("libcore.io.DiskLruCache").writeByte(10);
                dVarBuffer.writeUtf8("1").writeByte(10);
                dVarBuffer.writeDecimalLong(this.f5501c).writeByte(10);
                dVarBuffer.writeDecimalLong(this.f5502e).writeByte(10);
                dVarBuffer.writeByte(10);
                for (b bVar : this.f5506i.values()) {
                    if (bVar.getCurrentEditor() != null) {
                        dVarBuffer.writeUtf8("DIRTY");
                        dVarBuffer.writeByte(32);
                        dVarBuffer.writeUtf8(bVar.getKey());
                        dVarBuffer.writeByte(10);
                    } else {
                        dVarBuffer.writeUtf8("CLEAN");
                        dVarBuffer.writeByte(32);
                        dVarBuffer.writeUtf8(bVar.getKey());
                        bVar.writeLengths(dVarBuffer);
                        dVarBuffer.writeByte(10);
                    }
                }
                mVar = m.f77947a;
            } catch (Throwable th2) {
                mVar = null;
                th = th2;
            }
            if (dVarBuffer != null) {
                try {
                    dVarBuffer.close();
                } catch (Throwable th3) {
                    if (th == null) {
                        th = th3;
                    } else {
                        kotlin.c.addSuppressed(th, th3);
                    }
                }
            }
            if (th != null) {
                throw th;
            }
            Intrinsics.checkNotNull(mVar);
            if (this.f5516s.exists(this.f5503f)) {
                this.f5516s.atomicMove(this.f5503f, this.f5505h);
                this.f5516s.atomicMove(this.f5504g, this.f5503f);
                this.f5516s.delete(this.f5505h);
            } else {
                this.f5516s.atomicMove(this.f5504g, this.f5503f);
            }
            this.f5510m = m();
            this.f5509l = 0;
            this.f5511n = false;
            this.f5515r = false;
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        try {
            if (this.f5512o && !this.f5513p) {
                Object[] array = this.f5506i.values().toArray(new b[0]);
                Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                for (b bVar : (b[]) array) {
                    a currentEditor = bVar.getCurrentEditor();
                    if (currentEditor != null) {
                        currentEditor.detach();
                    }
                }
                s();
                CoroutineScopeKt.cancel$default(this.f5507j, null, 1, null);
                okio.d dVar = this.f5510m;
                Intrinsics.checkNotNull(dVar);
                dVar.close();
                this.f5510m = null;
                this.f5513p = true;
                return;
            }
            this.f5513p = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Nullable
    public final synchronized a edit(@NotNull String str) {
        d();
        t(str);
        initialize();
        b bVar = (b) this.f5506i.get(str);
        if ((bVar != null ? bVar.getCurrentEditor() : null) != null) {
            return null;
        }
        if (bVar != null && bVar.getLockingSnapshotCount() != 0) {
            return null;
        }
        if (!this.f5514q && !this.f5515r) {
            okio.d dVar = this.f5510m;
            Intrinsics.checkNotNull(dVar);
            dVar.writeUtf8("DIRTY");
            dVar.writeByte(32);
            dVar.writeUtf8(str);
            dVar.writeByte(10);
            dVar.flush();
            if (this.f5511n) {
                return null;
            }
            if (bVar == null) {
                bVar = new b(str);
                this.f5506i.put(str, bVar);
            }
            a aVar = new a(bVar);
            bVar.setCurrentEditor(aVar);
            return aVar;
        }
        l();
        return null;
    }

    public final synchronized void evictAll() {
        try {
            initialize();
            Object[] array = this.f5506i.values().toArray(new b[0]);
            Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            for (b bVar : (b[]) array) {
                q(bVar);
            }
            this.f5514q = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.f5512o) {
            d();
            s();
            okio.d dVar = this.f5510m;
            Intrinsics.checkNotNull(dVar);
            dVar.flush();
        }
    }

    @Nullable
    public final synchronized c get(@NotNull String str) {
        c cVarSnapshot;
        d();
        t(str);
        initialize();
        b bVar = (b) this.f5506i.get(str);
        if (bVar != null && (cVarSnapshot = bVar.snapshot()) != null) {
            this.f5509l++;
            okio.d dVar = this.f5510m;
            Intrinsics.checkNotNull(dVar);
            dVar.writeUtf8("READ");
            dVar.writeByte(32);
            dVar.writeUtf8(str);
            dVar.writeByte(10);
            if (k()) {
                l();
            }
            return cVarSnapshot;
        }
        return null;
    }

    public final synchronized void initialize() {
        try {
            if (this.f5512o) {
                return;
            }
            this.f5516s.delete(this.f5504g);
            if (this.f5516s.exists(this.f5505h)) {
                if (this.f5516s.exists(this.f5503f)) {
                    this.f5516s.delete(this.f5505h);
                } else {
                    this.f5516s.atomicMove(this.f5505h, this.f5503f);
                }
            }
            if (this.f5516s.exists(this.f5503f)) {
                try {
                    o();
                    n();
                    this.f5512o = true;
                    return;
                } catch (IOException unused) {
                    try {
                        h();
                        this.f5513p = false;
                        u();
                        this.f5512o = true;
                    } catch (Throwable th) {
                        this.f5513p = false;
                        throw th;
                    }
                }
            }
            u();
            this.f5512o = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized boolean remove(@NotNull String str) {
        d();
        t(str);
        initialize();
        b bVar = (b) this.f5506i.get(str);
        if (bVar == null) {
            return false;
        }
        boolean zQ = q(bVar);
        if (zQ && this.f5508k <= this.f5500b) {
            this.f5514q = false;
        }
        return zQ;
    }

    public final synchronized long size() {
        initialize();
        return this.f5508k;
    }
}

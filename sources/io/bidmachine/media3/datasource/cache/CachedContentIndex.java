package io.bidmachine.media3.datasource.cache;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.z5;
import io.bidmachine.media3.common.util.Assertions;
import io.bidmachine.media3.common.util.Util;
import io.bidmachine.media3.database.DatabaseIOException;
import io.bidmachine.media3.database.VersionTable;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes9.dex */
class CachedContentIndex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f58356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f58357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f58358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseBooleanArray f58359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f58360e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f58361f;

    private static final class DatabaseStorage implements b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String[] f58362d = {"id", "key", "metadata"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f58363a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f58364b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f58365c;

        public DatabaseStorage(o7.a aVar) {
        }

        private static void a(o7.a aVar, String str) throws DatabaseIOException {
            try {
                String strC = c(str);
                SQLiteDatabase writableDatabase = aVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    VersionTable.removeVersion(writableDatabase, 1, str);
                    b(writableDatabase, strC);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e10) {
                throw new DatabaseIOException(e10);
            }
        }

        private static void b(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        private static String c(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        public static void delete(o7.a aVar, long j10) throws DatabaseIOException {
            a(aVar, Long.toHexString(j10));
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public boolean exists() throws DatabaseIOException {
            throw null;
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void initialize(long j10) {
            String hexString = Long.toHexString(j10);
            this.f58364b = hexString;
            this.f58365c = c(hexString);
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void load(HashMap<String, h> map, SparseArray<String> sparseArray) throws IOException {
            Assertions.checkState(this.f58363a.size() == 0);
            throw null;
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void onRemove(h hVar, boolean z10) {
            if (z10) {
                this.f58363a.delete(hVar.f58439a);
            } else {
                this.f58363a.put(hVar.f58439a, null);
            }
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void onUpdate(h hVar) {
            this.f58363a.put(hVar.f58439a, hVar);
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void storeFully(HashMap<String, h> map) throws IOException {
            throw null;
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void storeIncremental(HashMap<String, h> map) throws IOException {
            if (this.f58363a.size() != 0) {
                throw null;
            }
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void delete() throws DatabaseIOException {
            a(null, (String) Assertions.checkNotNull(this.f58364b));
        }
    }

    private static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f58366a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f58367b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SecretKeySpec f58368c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SecureRandom f58369d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final io.bidmachine.media3.common.util.a f58370e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f58371f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private j f58372g;

        public a(File file, @Nullable byte[] bArr, boolean z10) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            Assertions.checkState((bArr == null && z10) ? false : true);
            if (bArr != null) {
                Assertions.checkArgument(bArr.length == 16);
                try {
                    cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e10) {
                    throw new IllegalStateException(e10);
                }
            } else {
                Assertions.checkArgument(!z10);
                cipher = null;
                secretKeySpec = null;
            }
            this.f58366a = z10;
            this.f58367b = cipher;
            this.f58368c = secretKeySpec;
            this.f58369d = z10 ? new SecureRandom() : null;
            this.f58370e = new io.bidmachine.media3.common.util.a(file);
        }

        private int a(h hVar, int i10) {
            int i11;
            int iHashCode;
            int iHashCode2 = (hVar.f58439a * 31) + hVar.f58440b.hashCode();
            if (i10 < 2) {
                long contentLength = ContentMetadata.getContentLength(hVar.getMetadata());
                i11 = iHashCode2 * 31;
                iHashCode = (int) (contentLength ^ (contentLength >>> 32));
            } else {
                i11 = iHashCode2 * 31;
                iHashCode = hVar.getMetadata().hashCode();
            }
            return i11 + iHashCode;
        }

        private h b(int i10, DataInputStream dataInputStream) throws IOException {
            i iVarE;
            int i11 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i10 < 2) {
                long j10 = dataInputStream.readLong();
                ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
                ContentMetadataMutations.setContentLength(contentMetadataMutations, j10);
                iVarE = i.f58446c.copyWithMutationsApplied(contentMetadataMutations);
            } else {
                iVarE = CachedContentIndex.e(dataInputStream);
            }
            return new h(i11, utf, iVarE);
        }

        private boolean c(HashMap map, SparseArray sparseArray) throws Throwable {
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            if (!this.f58370e.exists()) {
                return true;
            }
            DataInputStream dataInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(this.f58370e.openRead());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int i10 = dataInputStream.readInt();
                if (i10 >= 0 && i10 <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f58367b == null) {
                            Util.closeQuietly(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f58367b.init(2, (Key) Util.castNonNull(this.f58368c), new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f58367b));
                        } catch (InvalidAlgorithmParameterException e10) {
                            e = e10;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e11) {
                            e = e11;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f58366a) {
                        this.f58371f = true;
                    }
                    int i11 = dataInputStream.readInt();
                    int iA = 0;
                    for (int i12 = 0; i12 < i11; i12++) {
                        h hVarB = b(i10, dataInputStream);
                        map.put(hVarB.f58440b, hVarB);
                        sparseArray.put(hVarB.f58439a, hVarB.f58440b);
                        iA += a(hVarB, i10);
                    }
                    int i13 = dataInputStream.readInt();
                    boolean z10 = dataInputStream.read() == -1;
                    if (i13 == iA && z10) {
                        Util.closeQuietly(dataInputStream);
                        return true;
                    }
                    Util.closeQuietly(dataInputStream);
                    return false;
                }
                Util.closeQuietly(dataInputStream);
                return false;
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    Util.closeQuietly(dataInputStream2);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    Util.closeQuietly(dataInputStream2);
                }
                throw th;
            }
        }

        private void d(h hVar, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(hVar.f58439a);
            dataOutputStream.writeUTF(hVar.f58440b);
            CachedContentIndex.f(hVar.getMetadata(), dataOutputStream);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        private void e(HashMap map) throws Throwable {
            j jVar;
            DataOutputStream dataOutputStream;
            DataOutputStream dataOutputStream2 = null;
            try {
                OutputStream outputStreamStartWrite = this.f58370e.startWrite();
                j jVar2 = this.f58372g;
                if (jVar2 == null) {
                    this.f58372g = new j(outputStreamStartWrite);
                } else {
                    jVar2.reset(outputStreamStartWrite);
                }
                jVar = this.f58372g;
                dataOutputStream = new DataOutputStream(jVar);
            } catch (Throwable th) {
                th = th;
            }
            try {
                dataOutputStream.writeInt(2);
                int iA = 0;
                dataOutputStream.writeInt(this.f58366a ? 1 : 0);
                if (this.f58366a) {
                    byte[] bArr = new byte[16];
                    ((SecureRandom) Util.castNonNull(this.f58369d)).nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        ((Cipher) Util.castNonNull(this.f58367b)).init(1, (Key) Util.castNonNull(this.f58368c), new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(jVar, this.f58367b));
                    } catch (InvalidAlgorithmParameterException e10) {
                        e = e10;
                        throw new IllegalStateException(e);
                    } catch (InvalidKeyException e11) {
                        e = e11;
                        throw new IllegalStateException(e);
                    }
                }
                dataOutputStream.writeInt(map.size());
                for (h hVar : map.values()) {
                    d(hVar, dataOutputStream);
                    iA += a(hVar, 2);
                }
                dataOutputStream.writeInt(iA);
                this.f58370e.endWrite(dataOutputStream);
                Util.closeQuietly(null);
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream2 = dataOutputStream;
                Util.closeQuietly(dataOutputStream2);
                throw th;
            }
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void delete() {
            this.f58370e.delete();
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public boolean exists() {
            return this.f58370e.exists();
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void initialize(long j10) {
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void load(HashMap<String, h> map, SparseArray<String> sparseArray) {
            Assertions.checkState(!this.f58371f);
            if (c(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f58370e.delete();
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void onRemove(h hVar, boolean z10) {
            this.f58371f = true;
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void onUpdate(h hVar) {
            this.f58371f = true;
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void storeFully(HashMap<String, h> map) throws Throwable {
            e(map);
            this.f58371f = false;
        }

        @Override // io.bidmachine.media3.datasource.cache.CachedContentIndex.b
        public void storeIncremental(HashMap<String, h> map) throws Throwable {
            if (this.f58371f) {
                storeFully(map);
            }
        }
    }

    private interface b {
        void delete() throws IOException;

        boolean exists() throws IOException;

        void initialize(long j10);

        void load(HashMap<String, h> map, SparseArray<String> sparseArray) throws IOException;

        void onRemove(h hVar, boolean z10);

        void onUpdate(h hVar);

        void storeFully(HashMap<String, h> map) throws IOException;

        void storeIncremental(HashMap<String, h> map) throws IOException;
    }

    public CachedContentIndex(o7.a aVar) {
        this(aVar, null, null, false, false);
    }

    private h c(String str) {
        int iD = d(this.f58357b);
        h hVar = new h(iD, str);
        this.f58356a.put(str, hVar);
        this.f58357b.put(iD, str);
        this.f58359d.put(iD, true);
        this.f58360e.onUpdate(hVar);
        return hVar;
    }

    static int d(SparseArray sparseArray) {
        int size = sparseArray.size();
        int i10 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i10 < size && i10 == sparseArray.keyAt(i10)) {
            i10++;
        }
        return i10;
    }

    @WorkerThread
    public static void delete(o7.a aVar, long j10) throws DatabaseIOException {
        DatabaseStorage.delete(aVar, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static i e(DataInputStream dataInputStream) throws IOException {
        int i10 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            String utf = dataInputStream.readUTF();
            int i12 = dataInputStream.readInt();
            if (i12 < 0) {
                throw new IOException("Invalid value size: " + i12);
            }
            int iMin = Math.min(i12, 10485760);
            byte[] bArrCopyOf = Util.f58031f;
            int i13 = 0;
            while (i13 != i12) {
                int i14 = i13 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i14);
                dataInputStream.readFully(bArrCopyOf, i13, iMin);
                iMin = Math.min(i12 - i14, 10485760);
                i13 = i14;
            }
            map.put(utf, bArrCopyOf);
        }
        return new i(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(i iVar, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setEntrySet = iVar.entrySet();
        dataOutputStream.writeInt(setEntrySet.size());
        for (Map.Entry<String, byte[]> entry : setEntrySet) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    public static boolean isIndexFile(String str) {
        return str.startsWith(com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex.FILE_NAME);
    }

    public void applyContentMetadataMutations(String str, ContentMetadataMutations contentMetadataMutations) {
        h orAdd = getOrAdd(str);
        if (orAdd.applyMetadataMutations(contentMetadataMutations)) {
            this.f58360e.onUpdate(orAdd);
        }
    }

    public int assignIdForKey(String str) {
        return getOrAdd(str).f58439a;
    }

    @Nullable
    public h get(String str) {
        return (h) this.f58356a.get(str);
    }

    public Collection<h> getAll() {
        return Collections.unmodifiableCollection(this.f58356a.values());
    }

    public ContentMetadata getContentMetadata(String str) {
        h hVar = get(str);
        return hVar != null ? hVar.getMetadata() : i.f58446c;
    }

    @Nullable
    public String getKeyForId(int i10) {
        return (String) this.f58357b.get(i10);
    }

    public Set<String> getKeys() {
        return this.f58356a.keySet();
    }

    public h getOrAdd(String str) {
        h hVar = (h) this.f58356a.get(str);
        return hVar == null ? c(str) : hVar;
    }

    @WorkerThread
    public void initialize(long j10) throws IOException {
        b bVar;
        this.f58360e.initialize(j10);
        b bVar2 = this.f58361f;
        if (bVar2 != null) {
            bVar2.initialize(j10);
        }
        if (this.f58360e.exists() || (bVar = this.f58361f) == null || !bVar.exists()) {
            this.f58360e.load(this.f58356a, this.f58357b);
        } else {
            this.f58361f.load(this.f58356a, this.f58357b);
            this.f58360e.storeFully(this.f58356a);
        }
        b bVar3 = this.f58361f;
        if (bVar3 != null) {
            bVar3.delete();
            this.f58361f = null;
        }
    }

    public void maybeRemove(String str) {
        h hVar = (h) this.f58356a.get(str);
        if (hVar != null && hVar.isEmpty() && hVar.isFullyUnlocked()) {
            this.f58356a.remove(str);
            int i10 = hVar.f58439a;
            boolean z10 = this.f58359d.get(i10);
            this.f58360e.onRemove(hVar, z10);
            if (z10) {
                this.f58357b.remove(i10);
                this.f58359d.delete(i10);
            } else {
                this.f58357b.put(i10, null);
                this.f58358c.put(i10, true);
            }
        }
    }

    public void removeEmpty() {
        z5 it = ImmutableSet.copyOf((Collection) this.f58356a.keySet()).iterator();
        while (it.hasNext()) {
            maybeRemove((String) it.next());
        }
    }

    @WorkerThread
    public void store() throws IOException {
        this.f58360e.storeIncremental(this.f58356a);
        int size = this.f58358c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f58357b.remove(this.f58358c.keyAt(i10));
        }
        this.f58358c.clear();
        this.f58359d.clear();
    }

    public CachedContentIndex(@Nullable o7.a aVar, @Nullable File file, @Nullable byte[] bArr, boolean z10, boolean z11) {
        Assertions.checkState((aVar == null && file == null) ? false : true);
        this.f58356a = new HashMap();
        this.f58357b = new SparseArray();
        this.f58358c = new SparseBooleanArray();
        this.f58359d = new SparseBooleanArray();
        DatabaseStorage databaseStorage = aVar != null ? new DatabaseStorage(aVar) : null;
        a aVar2 = file != null ? new a(new File(file, com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex.FILE_NAME), bArr, z10) : null;
        if (databaseStorage == null || (aVar2 != null && z11)) {
            this.f58360e = (b) Util.castNonNull(aVar2);
            this.f58361f = databaseStorage;
        } else {
            this.f58360e = databaseStorage;
            this.f58361f = aVar2;
        }
    }
}

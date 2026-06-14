package com.google.android.exoplayer2.upstream.cache;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.database.VersionTable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.z5;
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

/* JADX INFO: loaded from: classes5.dex */
class CachedContentIndex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap f25052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f25053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f25054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseBooleanArray f25055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f25056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f25057f;

    private static final class DatabaseStorage implements b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final String[] f25058d = {"id", "key", "metadata"};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseArray f25059a = new SparseArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f25060b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f25061c;

        public DatabaseStorage(j2.a aVar) {
        }

        private static void a(j2.a aVar, String str) throws DatabaseIOException {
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

        public static void delete(j2.a aVar, long j10) throws DatabaseIOException {
            a(aVar, Long.toHexString(j10));
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public boolean exists() throws DatabaseIOException {
            throw null;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void initialize(long j10) {
            String hexString = Long.toHexString(j10);
            this.f25060b = hexString;
            this.f25061c = c(hexString);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void load(HashMap<String, h> map, SparseArray<String> sparseArray) throws IOException {
            Assertions.checkState(this.f25059a.size() == 0);
            throw null;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void onRemove(h hVar, boolean z10) {
            if (z10) {
                this.f25059a.delete(hVar.f25135a);
            } else {
                this.f25059a.put(hVar.f25135a, null);
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void onUpdate(h hVar) {
            this.f25059a.put(hVar.f25135a, hVar);
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void storeFully(HashMap<String, h> map) throws IOException {
            throw null;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void storeIncremental(HashMap<String, h> map) throws IOException {
            if (this.f25059a.size() != 0) {
                throw null;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void delete() throws DatabaseIOException {
            a(null, (String) Assertions.checkNotNull(this.f25060b));
        }
    }

    private static class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f25062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Cipher f25063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SecretKeySpec f25064c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final SecureRandom f25065d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.a f25066e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f25067f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private j f25068g;

        public a(File file, @Nullable byte[] bArr, boolean z10) {
            Cipher cipherE;
            SecretKeySpec secretKeySpec;
            Assertions.checkState((bArr == null && z10) ? false : true);
            if (bArr != null) {
                Assertions.checkArgument(bArr.length == 16);
                try {
                    cipherE = CachedContentIndex.e();
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e10) {
                    throw new IllegalStateException(e10);
                }
            } else {
                Assertions.checkArgument(!z10);
                cipherE = null;
                secretKeySpec = null;
            }
            this.f25062a = z10;
            this.f25063b = cipherE;
            this.f25064c = secretKeySpec;
            this.f25065d = z10 ? new SecureRandom() : null;
            this.f25066e = new com.google.android.exoplayer2.util.a(file);
        }

        private int a(h hVar, int i10) {
            int i11;
            int iHashCode;
            int iHashCode2 = (hVar.f25135a * 31) + hVar.f25136b.hashCode();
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
            i iVarG;
            int i11 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i10 < 2) {
                long j10 = dataInputStream.readLong();
                ContentMetadataMutations contentMetadataMutations = new ContentMetadataMutations();
                ContentMetadataMutations.setContentLength(contentMetadataMutations, j10);
                iVarG = i.f25142c.copyWithMutationsApplied(contentMetadataMutations);
            } else {
                iVarG = CachedContentIndex.g(dataInputStream);
            }
            return new h(i11, utf, iVarG);
        }

        private boolean c(HashMap map, SparseArray sparseArray) throws Throwable {
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            if (!this.f25066e.exists()) {
                return true;
            }
            DataInputStream dataInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(this.f25066e.openRead());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int i10 = dataInputStream.readInt();
                if (i10 >= 0 && i10 <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f25063b == null) {
                            Util.closeQuietly(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f25063b.init(2, (Key) Util.castNonNull(this.f25064c), new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f25063b));
                        } catch (InvalidAlgorithmParameterException e10) {
                            e = e10;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e11) {
                            e = e11;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.f25062a) {
                        this.f25067f = true;
                    }
                    int i11 = dataInputStream.readInt();
                    int iA = 0;
                    for (int i12 = 0; i12 < i11; i12++) {
                        h hVarB = b(i10, dataInputStream);
                        map.put(hVarB.f25136b, hVarB);
                        sparseArray.put(hVarB.f25135a, hVarB.f25136b);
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
            dataOutputStream.writeInt(hVar.f25135a);
            dataOutputStream.writeUTF(hVar.f25136b);
            CachedContentIndex.h(hVar.getMetadata(), dataOutputStream);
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
                OutputStream outputStreamStartWrite = this.f25066e.startWrite();
                j jVar2 = this.f25068g;
                if (jVar2 == null) {
                    this.f25068g = new j(outputStreamStartWrite);
                } else {
                    jVar2.reset(outputStreamStartWrite);
                }
                jVar = this.f25068g;
                dataOutputStream = new DataOutputStream(jVar);
            } catch (Throwable th) {
                th = th;
            }
            try {
                dataOutputStream.writeInt(2);
                int iA = 0;
                dataOutputStream.writeInt(this.f25062a ? 1 : 0);
                if (this.f25062a) {
                    byte[] bArr = new byte[16];
                    ((SecureRandom) Util.castNonNull(this.f25065d)).nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        ((Cipher) Util.castNonNull(this.f25063b)).init(1, (Key) Util.castNonNull(this.f25064c), new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(jVar, this.f25063b));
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
                this.f25066e.endWrite(dataOutputStream);
                Util.closeQuietly(null);
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream2 = dataOutputStream;
                Util.closeQuietly(dataOutputStream2);
                throw th;
            }
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void delete() {
            this.f25066e.delete();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public boolean exists() {
            return this.f25066e.exists();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void initialize(long j10) {
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void load(HashMap<String, h> map, SparseArray<String> sparseArray) {
            Assertions.checkState(!this.f25067f);
            if (c(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f25066e.delete();
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void onRemove(h hVar, boolean z10) {
            this.f25067f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void onUpdate(h hVar) {
            this.f25067f = true;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void storeFully(HashMap<String, h> map) throws Throwable {
            e(map);
            this.f25067f = false;
        }

        @Override // com.google.android.exoplayer2.upstream.cache.CachedContentIndex.b
        public void storeIncremental(HashMap<String, h> map) throws Throwable {
            if (this.f25067f) {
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

    public CachedContentIndex(j2.a aVar) {
        this(aVar, null, null, false, false);
    }

    private h d(String str) {
        int iF = f(this.f25053b);
        h hVar = new h(iF, str);
        this.f25052a.put(str, hVar);
        this.f25053b.put(iF, str);
        this.f25055d.put(iF, true);
        this.f25056e.onUpdate(hVar);
        return hVar;
    }

    @WorkerThread
    public static void delete(j2.a aVar, long j10) throws DatabaseIOException {
        DatabaseStorage.delete(aVar, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Cipher e() {
        if (Util.f25287a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    static int f(SparseArray sparseArray) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public static i g(DataInputStream dataInputStream) throws IOException {
        int i10 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i11 = 0; i11 < i10; i11++) {
            String utf = dataInputStream.readUTF();
            int i12 = dataInputStream.readInt();
            if (i12 < 0) {
                throw new IOException("Invalid value size: " + i12);
            }
            int iMin = Math.min(i12, 10485760);
            byte[] bArrCopyOf = Util.f25292f;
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
    public static void h(i iVar, DataOutputStream dataOutputStream) throws IOException {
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
            this.f25056e.onUpdate(orAdd);
        }
    }

    public int assignIdForKey(String str) {
        return getOrAdd(str).f25135a;
    }

    @Nullable
    public h get(String str) {
        return (h) this.f25052a.get(str);
    }

    public Collection<h> getAll() {
        return Collections.unmodifiableCollection(this.f25052a.values());
    }

    public ContentMetadata getContentMetadata(String str) {
        h hVar = get(str);
        return hVar != null ? hVar.getMetadata() : i.f25142c;
    }

    @Nullable
    public String getKeyForId(int i10) {
        return (String) this.f25053b.get(i10);
    }

    public Set<String> getKeys() {
        return this.f25052a.keySet();
    }

    public h getOrAdd(String str) {
        h hVar = (h) this.f25052a.get(str);
        return hVar == null ? d(str) : hVar;
    }

    @WorkerThread
    public void initialize(long j10) throws IOException {
        b bVar;
        this.f25056e.initialize(j10);
        b bVar2 = this.f25057f;
        if (bVar2 != null) {
            bVar2.initialize(j10);
        }
        if (this.f25056e.exists() || (bVar = this.f25057f) == null || !bVar.exists()) {
            this.f25056e.load(this.f25052a, this.f25053b);
        } else {
            this.f25057f.load(this.f25052a, this.f25053b);
            this.f25056e.storeFully(this.f25052a);
        }
        b bVar3 = this.f25057f;
        if (bVar3 != null) {
            bVar3.delete();
            this.f25057f = null;
        }
    }

    public void maybeRemove(String str) {
        h hVar = (h) this.f25052a.get(str);
        if (hVar != null && hVar.isEmpty() && hVar.isFullyUnlocked()) {
            this.f25052a.remove(str);
            int i10 = hVar.f25135a;
            boolean z10 = this.f25055d.get(i10);
            this.f25056e.onRemove(hVar, z10);
            if (z10) {
                this.f25053b.remove(i10);
                this.f25055d.delete(i10);
            } else {
                this.f25053b.put(i10, null);
                this.f25054c.put(i10, true);
            }
        }
    }

    public void removeEmpty() {
        z5 it = ImmutableSet.copyOf((Collection) this.f25052a.keySet()).iterator();
        while (it.hasNext()) {
            maybeRemove((String) it.next());
        }
    }

    @WorkerThread
    public void store() throws IOException {
        this.f25056e.storeIncremental(this.f25052a);
        int size = this.f25054c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f25053b.remove(this.f25054c.keyAt(i10));
        }
        this.f25054c.clear();
        this.f25055d.clear();
    }

    public CachedContentIndex(@Nullable j2.a aVar, @Nullable File file, @Nullable byte[] bArr, boolean z10, boolean z11) {
        Assertions.checkState((aVar == null && file == null) ? false : true);
        this.f25052a = new HashMap();
        this.f25053b = new SparseArray();
        this.f25054c = new SparseBooleanArray();
        this.f25055d = new SparseBooleanArray();
        DatabaseStorage databaseStorage = aVar != null ? new DatabaseStorage(aVar) : null;
        a aVar2 = file != null ? new a(new File(file, com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CachedContentIndex.FILE_NAME), bArr, z10) : null;
        if (databaseStorage == null || (aVar2 != null && z11)) {
            this.f25056e = (b) Util.castNonNull(aVar2);
            this.f25057f = databaseStorage;
        } else {
            this.f25056e = databaseStorage;
            this.f25057f = aVar2;
        }
    }
}

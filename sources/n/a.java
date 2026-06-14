package n;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collection;
import java.util.HashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f79952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f79953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f79954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RandomAccessFile f79955d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MappedByteBuffer f79957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f79958g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private HashMap f79956e = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap f79959h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ByteBuffer f79960i = ByteBuffer.allocate(4);

    /* JADX INFO: renamed from: n.a$a, reason: collision with other inner class name */
    public final class C1089a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f79961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f79962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f79963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f79964d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f79965e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f79966f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f79967g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f79968h = -1;

        public C1089a(String str) {
            this.f79961a = str;
        }

        public AssetFileDescriptor getAssetFileDescriptor() {
            if (this.f79963c != 0) {
                return null;
            }
            try {
                return new AssetFileDescriptor(ParcelFileDescriptor.open(a.this.f79954c, 268435456), getOffset(), this.f79967g);
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
                return null;
            }
        }

        public long getOffset() {
            if (this.f79968h == -1) {
                try {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(30);
                    byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                    setOffsetFromFile(a.this.f79955d, byteBufferAllocate);
                } catch (FileNotFoundException e10) {
                    e10.printStackTrace();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            }
            return this.f79968h;
        }

        public File getZipFile() {
            return a.this.f79954c;
        }

        public String getZipFileName() {
            return a.this.f79953b;
        }

        public boolean isUncompressed() {
            return this.f79963c == 0;
        }

        public void setOffsetFromFile(RandomAccessFile randomAccessFile, ByteBuffer byteBuffer) throws IOException {
            long j10 = this.f79962b;
            try {
                randomAccessFile.seek(j10);
                randomAccessFile.readFully(byteBuffer.array());
                if (byteBuffer.getInt(0) != 67324752) {
                    Log.w("zipro", "didn't find signature at start of lfh");
                    throw new IOException();
                }
                this.f79968h = j10 + 30 + ((long) (byteBuffer.getShort(26) & 65535)) + ((long) (byteBuffer.getShort(28) & 65535));
            } catch (FileNotFoundException e10) {
                e10.printStackTrace();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    public a(String str) throws IOException {
        e(str, null);
    }

    private void f(boolean z10) throws IOException {
        int i10 = this.f79958g;
        byte[] bArr = new byte[65535];
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(30);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (this.f79957f.getInt(i11) != 33639248) {
                Log.w("zipro", "Missed a central dir sig (at " + i11 + ")");
                throw new IOException();
            }
            int i13 = this.f79957f.getShort(i11 + 28) & 65535;
            int i14 = this.f79957f.getShort(i11 + 30) & 65535;
            int i15 = this.f79957f.getShort(i11 + 32) & 65535;
            this.f79957f.position(i11 + 46);
            this.f79957f.get(bArr, 0, i13);
            this.f79957f.position(0);
            String str = new String(bArr, 0, i13);
            C1089a c1089a = new C1089a(str);
            c1089a.f79963c = this.f79957f.getShort(i11 + 10) & 65535;
            c1089a.f79964d = ((long) this.f79957f.getInt(i11 + 12)) & 4294967295L;
            c1089a.f79965e = this.f79957f.getLong(i11 + 16) & 4294967295L;
            c1089a.f79966f = this.f79957f.getLong(i11 + 20) & 4294967295L;
            c1089a.f79967g = this.f79957f.getLong(i11 + 24) & 4294967295L;
            c1089a.f79962b = ((long) this.f79957f.getInt(i11 + 42)) & 4294967295L;
            if (z10) {
                byteBufferAllocate.clear();
                c1089a.setOffsetFromFile(this.f79955d, byteBufferAllocate);
            }
            this.f79956e.put(str, c1089a);
            i11 += i13 + 46 + i14 + i15;
        }
    }

    private int g() {
        return h(this.f79955d.readInt());
    }

    void d() throws IOException {
        long j10 = this.f79952a;
        if (65557 <= j10) {
            j10 = 65557;
        }
        this.f79955d.seek(0L);
        int iG = g();
        if (iG == 101010256) {
            Log.i("zipro", "Found Zip archive, but it looks empty");
            throw new IOException();
        }
        if (iG != 67324752) {
            Log.v("zipro", "Not a Zip archive");
            throw new IOException();
        }
        this.f79955d.seek(this.f79952a - j10);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) j10);
        byte[] bArrArray = byteBufferAllocate.array();
        this.f79955d.readFully(bArrArray);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        int length = bArrArray.length - 22;
        while (length >= 0 && (bArrArray[length] != 80 || byteBufferAllocate.getInt(length) != 101010256)) {
            length--;
        }
        if (length < 0) {
            Log.d("zipro", "Zip: EOCD not found, " + this.f79953b + " is not zip");
        }
        short s10 = byteBufferAllocate.getShort(length + 8);
        long j11 = ((long) byteBufferAllocate.getInt(length + 12)) & 4294967295L;
        long j12 = ((long) byteBufferAllocate.getInt(length + 16)) & 4294967295L;
        if (j12 + j11 <= this.f79952a) {
            if (s10 == 0) {
                Log.w("zipro", "empty archive?");
                throw new IOException();
            }
            MappedByteBuffer map = this.f79955d.getChannel().map(FileChannel.MapMode.READ_ONLY, j12, j11);
            this.f79957f = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
            this.f79958g = s10;
            return;
        }
        Log.w("zipro", "bad offsets (dir " + j12 + ", size " + j11 + ", eocd " + length + ")");
        throw new IOException();
    }

    void e(String str, a aVar) throws IOException {
        this.f79954c = new File(str);
        RandomAccessFile randomAccessFile = new RandomAccessFile(this.f79954c, "r");
        long length = randomAccessFile.length();
        this.f79952a = length;
        if (length < 22) {
            throw new IOException();
        }
        this.f79953b = str;
        this.f79955d = randomAccessFile;
        if (aVar != null) {
            this.f79956e = aVar.f79956e;
        } else {
            this.f79956e.clear();
        }
        d();
        f(true);
    }

    public C1089a[] getAllEntries() {
        Collection collectionValues = this.f79956e.values();
        return (C1089a[]) collectionValues.toArray(new C1089a[collectionValues.size()]);
    }

    public AssetFileDescriptor getAssetFileDescriptor(String str) {
        C1089a c1089a = (C1089a) this.f79956e.get(str);
        if (c1089a != null) {
            return c1089a.getAssetFileDescriptor();
        }
        return null;
    }

    public InputStream getInputStream(String str) throws IOException {
        C1089a c1089a = (C1089a) this.f79956e.get(str);
        if (c1089a == null) {
            return null;
        }
        if (c1089a.isUncompressed()) {
            return c1089a.getAssetFileDescriptor().createInputStream();
        }
        ZipFile zipFile = (ZipFile) this.f79959h.get(c1089a.getZipFile());
        if (zipFile == null) {
            zipFile = new ZipFile(c1089a.getZipFile(), 1);
            this.f79959h.put(c1089a.getZipFile(), zipFile);
        }
        ZipEntry entry = zipFile.getEntry(str);
        if (entry != null) {
            return zipFile.getInputStream(entry);
        }
        return null;
    }

    int h(int i10) {
        return ((i10 & 255) << 24) + ((65280 & i10) << 8) + ((16711680 & i10) >>> 8) + ((i10 >>> 24) & 255);
    }

    public a(String str, a aVar) throws IOException {
        e(str, aVar);
    }
}

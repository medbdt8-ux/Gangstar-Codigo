package org.chromium.net;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes10.dex */
public final class UploadDataProviders {

    static class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f81335a;

        a(File file) {
            this.f81335a = file;
        }

        @Override // org.chromium.net.UploadDataProviders.d
        public FileChannel getChannel() throws IOException {
            return new FileInputStream(this.f81335a).getChannel();
        }
    }

    static class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ParcelFileDescriptor f81336a;

        b(ParcelFileDescriptor parcelFileDescriptor) {
            this.f81336a = parcelFileDescriptor;
        }

        @Override // org.chromium.net.UploadDataProviders.d
        public FileChannel getChannel() throws IOException {
            if (this.f81336a.getStatSize() != -1) {
                return new ParcelFileDescriptor.AutoCloseInputStream(this.f81336a).getChannel();
            }
            this.f81336a.close();
            throw new IllegalArgumentException("Not a file: " + this.f81336a);
        }
    }

    private static final class c extends UploadDataProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteBuffer f81337a;

        /* synthetic */ c(ByteBuffer byteBuffer, a aVar) {
            this(byteBuffer);
        }

        @Override // org.chromium.net.UploadDataProvider
        public long getLength() {
            return this.f81337a.limit();
        }

        @Override // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
            if (!byteBuffer.hasRemaining()) {
                throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            if (byteBuffer.remaining() >= this.f81337a.remaining()) {
                byteBuffer.put(this.f81337a);
            } else {
                int iLimit = this.f81337a.limit();
                ByteBuffer byteBuffer2 = this.f81337a;
                byteBuffer2.limit(byteBuffer2.position() + byteBuffer.remaining());
                byteBuffer.put(this.f81337a);
                this.f81337a.limit(iLimit);
            }
            uploadDataSink.onReadSucceeded(false);
        }

        @Override // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) {
            this.f81337a.position(0);
            uploadDataSink.onRewindSucceeded();
        }

        private c(ByteBuffer byteBuffer) {
            this.f81337a = byteBuffer;
        }
    }

    private interface d {
        FileChannel getChannel() throws IOException;
    }

    private static final class e extends UploadDataProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile FileChannel f81338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f81339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f81340c;

        /* synthetic */ e(d dVar, a aVar) {
            this(dVar);
        }

        private FileChannel d() {
            if (this.f81338a == null) {
                synchronized (this.f81340c) {
                    try {
                        if (this.f81338a == null) {
                            this.f81338a = this.f81339b.getChannel();
                        }
                    } finally {
                    }
                }
            }
            return this.f81338a;
        }

        @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            FileChannel fileChannel = this.f81338a;
            if (fileChannel != null) {
                fileChannel.close();
            }
        }

        @Override // org.chromium.net.UploadDataProvider
        public long getLength() throws IOException {
            return d().size();
        }

        @Override // org.chromium.net.UploadDataProvider
        public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
            if (!byteBuffer.hasRemaining()) {
                throw new IllegalStateException("Cronet passed a buffer with no bytes remaining");
            }
            FileChannel fileChannelD = d();
            int i10 = 0;
            while (i10 == 0) {
                int i11 = fileChannelD.read(byteBuffer);
                if (i11 == -1) {
                    break;
                } else {
                    i10 += i11;
                }
            }
            uploadDataSink.onReadSucceeded(false);
        }

        @Override // org.chromium.net.UploadDataProvider
        public void rewind(UploadDataSink uploadDataSink) throws IOException {
            d().position(0L);
            uploadDataSink.onRewindSucceeded();
        }

        private e(d dVar) {
            this.f81340c = new Object();
            this.f81339b = dVar;
        }
    }

    private UploadDataProviders() {
    }

    public static UploadDataProvider create(File file) {
        return new e(new a(file), null);
    }

    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor) {
        return new e(new b(parcelFileDescriptor), null);
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        return new c(byteBuffer.slice(), null);
    }

    public static UploadDataProvider create(byte[] bArr, int i10, int i11) {
        return new c(ByteBuffer.wrap(bArr, i10, i11).slice(), null);
    }

    public static UploadDataProvider create(byte[] bArr) {
        return create(bArr, 0, bArr.length);
    }
}

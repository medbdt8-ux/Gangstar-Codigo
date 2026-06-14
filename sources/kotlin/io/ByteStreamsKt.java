package kotlin.io;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.NoSuchElementException;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteStreamsKt {

    public static final class a extends z {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f77745a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f77746b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f77747c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ BufferedInputStream f77748e;

        a(BufferedInputStream bufferedInputStream) {
            this.f77748e = bufferedInputStream;
        }

        private final void a() throws IOException {
            if (this.f77746b || this.f77747c) {
                return;
            }
            int i10 = this.f77748e.read();
            this.f77745a = i10;
            this.f77746b = true;
            this.f77747c = i10 == -1;
        }

        public final boolean getFinished() {
            return this.f77747c;
        }

        public final int getNextByte() {
            return this.f77745a;
        }

        public final boolean getNextPrepared() {
            return this.f77746b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            a();
            return !this.f77747c;
        }

        @Override // kotlin.collections.z
        public byte nextByte() throws IOException {
            a();
            if (this.f77747c) {
                throw new NoSuchElementException("Input stream is over.");
            }
            byte b10 = (byte) this.f77745a;
            this.f77746b = false;
            return b10;
        }

        public final void setFinished(boolean z10) {
            this.f77747c = z10;
        }

        public final void setNextByte(int i10) {
            this.f77745a = i10;
        }

        public final void setNextPrepared(boolean z10) {
            this.f77746b = z10;
        }
    }

    public static final long copyTo(@NotNull InputStream inputStream, @NotNull OutputStream out, int i10) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        byte[] bArr = new byte[i10];
        int i11 = inputStream.read(bArr);
        long j10 = 0;
        while (i11 >= 0) {
            out.write(bArr, 0, i11);
            j10 += (long) i11;
            i11 = inputStream.read(bArr);
        }
        return j10;
    }

    public static /* synthetic */ long copyTo$default(InputStream inputStream, OutputStream outputStream, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 8192;
        }
        return copyTo(inputStream, outputStream, i10);
    }

    @NotNull
    public static final z iterator(@NotNull BufferedInputStream bufferedInputStream) {
        Intrinsics.checkNotNullParameter(bufferedInputStream, "<this>");
        return new a(bufferedInputStream);
    }

    @NotNull
    public static final byte[] readBytes(@NotNull InputStream inputStream, int i10) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(i10, inputStream.available()));
        copyTo$default(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static /* synthetic */ byte[] readBytes$default(InputStream inputStream, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 8192;
        }
        return readBytes(inputStream, i10);
    }

    @NotNull
    public static final byte[] readBytes(@NotNull InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        copyTo$default(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
        return byteArray;
    }
}

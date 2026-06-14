package com.explorestack.protobuf;

import androidx.work.WorkInfo;
import com.explorestack.protobuf.Utf8;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CodedOutputStream extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Logger f13640c = Logger.getLogger(CodedOutputStream.class.getName());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f13641d = y1.K();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    CodedOutputStreamWriter f13642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13643b;

    public static class OutOfSpaceException extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        OutOfSpaceException() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        OutOfSpaceException(String str) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str);
        }

        OutOfSpaceException(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }

        OutOfSpaceException(String str, Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.: " + str, th);
        }
    }

    private static abstract class b extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final byte[] f13644e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f13645f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f13646g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f13647h;

        b(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f13644e = bArr;
            this.f13645f = bArr.length;
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.f13647h;
        }

        final void o(byte b10) {
            byte[] bArr = this.f13644e;
            int i10 = this.f13646g;
            this.f13646g = i10 + 1;
            bArr[i10] = b10;
            this.f13647h++;
        }

        final void p(int i10) {
            byte[] bArr = this.f13644e;
            int i11 = this.f13646g;
            int i12 = i11 + 1;
            this.f13646g = i12;
            bArr[i11] = (byte) (i10 & 255);
            int i13 = i11 + 2;
            this.f13646g = i13;
            bArr[i12] = (byte) ((i10 >> 8) & 255);
            int i14 = i11 + 3;
            this.f13646g = i14;
            bArr[i13] = (byte) ((i10 >> 16) & 255);
            this.f13646g = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & 255);
            this.f13647h += 4;
        }

        final void q(long j10) {
            byte[] bArr = this.f13644e;
            int i10 = this.f13646g;
            int i11 = i10 + 1;
            this.f13646g = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f13646g = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f13646g = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f13646g = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f13646g = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
            int i16 = i10 + 6;
            this.f13646g = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
            int i17 = i10 + 7;
            this.f13646g = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
            this.f13646g = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            this.f13647h += 8;
        }

        final void r(int i10) {
            if (i10 >= 0) {
                t(i10);
            } else {
                u(i10);
            }
        }

        final void s(int i10, int i11) {
            t(WireFormat.a(i10, i11));
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final int spaceLeft() {
            throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
        }

        final void t(int i10) {
            if (!CodedOutputStream.f13641d) {
                while ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                    byte[] bArr = this.f13644e;
                    int i11 = this.f13646g;
                    this.f13646g = i11 + 1;
                    bArr[i11] = (byte) ((i10 & 127) | 128);
                    this.f13647h++;
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.f13644e;
                int i12 = this.f13646g;
                this.f13646g = i12 + 1;
                bArr2[i12] = (byte) i10;
                this.f13647h++;
                return;
            }
            long j10 = this.f13646g;
            while ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                byte[] bArr3 = this.f13644e;
                int i13 = this.f13646g;
                this.f13646g = i13 + 1;
                y1.S(bArr3, i13, (byte) ((i10 & 127) | 128));
                i10 >>>= 7;
            }
            byte[] bArr4 = this.f13644e;
            int i14 = this.f13646g;
            this.f13646g = i14 + 1;
            y1.S(bArr4, i14, (byte) i10);
            this.f13647h += (int) (((long) this.f13646g) - j10);
        }

        final void u(long j10) {
            if (!CodedOutputStream.f13641d) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f13644e;
                    int i10 = this.f13646g;
                    this.f13646g = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) & 127) | 128);
                    this.f13647h++;
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f13644e;
                int i11 = this.f13646g;
                this.f13646g = i11 + 1;
                bArr2[i11] = (byte) j10;
                this.f13647h++;
                return;
            }
            long j11 = this.f13646g;
            while ((j10 & (-128)) != 0) {
                byte[] bArr3 = this.f13644e;
                int i12 = this.f13646g;
                this.f13646g = i12 + 1;
                y1.S(bArr3, i12, (byte) ((((int) j10) & 127) | 128));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.f13644e;
            int i13 = this.f13646g;
            this.f13646g = i13 + 1;
            y1.S(bArr4, i13, (byte) j10);
            this.f13647h += (int) (((long) this.f13646g) - j11);
        }
    }

    private static class c extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final byte[] f13648e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f13649f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f13650g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f13651h;

        c(byte[] bArr, int i10, int i11) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i12 = i10 + i11;
            if ((i10 | i11 | (bArr.length - i12)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            this.f13648e = bArr;
            this.f13649f = i10;
            this.f13651h = i10;
            this.f13650g = i12;
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void flush() {
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final int getTotalBytesWritten() {
            return this.f13651h - this.f13649f;
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        final void n(int i10, MessageLite messageLite, h1 h1Var) throws IOException {
            writeTag(i10, 2);
            writeUInt32NoTag(((com.explorestack.protobuf.a) messageLite).getSerializedSize(h1Var));
            h1Var.writeTo(messageLite, this.f13642a);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final int spaceLeft() {
            return this.f13650g - this.f13651h;
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public final void write(byte b10) throws IOException {
            try {
                byte[] bArr = this.f13648e;
                int i10 = this.f13651h;
                this.f13651h = i10 + 1;
                bArr[i10] = b10;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13651h), Integer.valueOf(this.f13650g), 1), e10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeBool(int i10, boolean z10) throws IOException {
            writeTag(i10, 0);
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeByteArray(int i10, byte[] bArr) throws IOException {
            writeByteArray(i10, bArr, 0, bArr.length);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeByteArrayNoTag(byte[] bArr, int i10, int i11) throws IOException {
            writeUInt32NoTag(i11);
            write(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeByteBuffer(int i10, ByteBuffer byteBuffer) throws IOException {
            writeTag(i10, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeBytes(int i10, ByteString byteString) throws IOException {
            writeTag(i10, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeFixed32(int i10, int i11) throws IOException {
            writeTag(i10, 5);
            writeFixed32NoTag(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeFixed32NoTag(int i10) throws IOException {
            try {
                byte[] bArr = this.f13648e;
                int i11 = this.f13651h;
                int i12 = i11 + 1;
                this.f13651h = i12;
                bArr[i11] = (byte) (i10 & 255);
                int i13 = i11 + 2;
                this.f13651h = i13;
                bArr[i12] = (byte) ((i10 >> 8) & 255);
                int i14 = i11 + 3;
                this.f13651h = i14;
                bArr[i13] = (byte) ((i10 >> 16) & 255);
                this.f13651h = i11 + 4;
                bArr[i14] = (byte) ((i10 >> 24) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13651h), Integer.valueOf(this.f13650g), 1), e10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeFixed64(int i10, long j10) throws IOException {
            writeTag(i10, 1);
            writeFixed64NoTag(j10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeFixed64NoTag(long j10) throws IOException {
            try {
                byte[] bArr = this.f13648e;
                int i10 = this.f13651h;
                int i11 = i10 + 1;
                this.f13651h = i11;
                bArr[i10] = (byte) (((int) j10) & 255);
                int i12 = i10 + 2;
                this.f13651h = i12;
                bArr[i11] = (byte) (((int) (j10 >> 8)) & 255);
                int i13 = i10 + 3;
                this.f13651h = i13;
                bArr[i12] = (byte) (((int) (j10 >> 16)) & 255);
                int i14 = i10 + 4;
                this.f13651h = i14;
                bArr[i13] = (byte) (((int) (j10 >> 24)) & 255);
                int i15 = i10 + 5;
                this.f13651h = i15;
                bArr[i14] = (byte) (((int) (j10 >> 32)) & 255);
                int i16 = i10 + 6;
                this.f13651h = i16;
                bArr[i15] = (byte) (((int) (j10 >> 40)) & 255);
                int i17 = i10 + 7;
                this.f13651h = i17;
                bArr[i16] = (byte) (((int) (j10 >> 48)) & 255);
                this.f13651h = i10 + 8;
                bArr[i17] = (byte) (((int) (j10 >> 56)) & 255);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13651h), Integer.valueOf(this.f13650g), 1), e10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeInt32NoTag(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeInt32NoTag(int i10) throws IOException {
            if (i10 >= 0) {
                writeUInt32NoTag(i10);
            } else {
                writeUInt64NoTag(i10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public final void writeLazy(byte[] bArr, int i10, int i11) throws IOException {
            write(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeMessage(int i10, MessageLite messageLite) throws IOException {
            writeTag(i10, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeMessageSetExtension(int i10, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            write(byteBufferDuplicate);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeRawMessageSetExtension(int i10, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeString(int i10, String str) throws IOException {
            writeTag(i10, 2);
            writeStringNoTag(str);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeStringNoTag(String str) throws IOException {
            int i10 = this.f13651h;
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int i11 = i10 + iComputeUInt32SizeNoTag2;
                    this.f13651h = i11;
                    int i12 = Utf8.i(str, this.f13648e, i11, spaceLeft());
                    this.f13651h = i10;
                    writeUInt32NoTag((i12 - i10) - iComputeUInt32SizeNoTag2);
                    this.f13651h = i12;
                } else {
                    writeUInt32NoTag(Utf8.k(str));
                    this.f13651h = Utf8.i(str, this.f13648e, this.f13651h, spaceLeft());
                }
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f13651h = i10;
                h(str, e10);
            } catch (IndexOutOfBoundsException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeTag(int i10, int i11) throws IOException {
            writeUInt32NoTag(WireFormat.a(i10, i11));
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeUInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeUInt32NoTag(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeUInt32NoTag(int i10) throws IOException {
            if (!CodedOutputStream.f13641d || com.explorestack.protobuf.d.c() || spaceLeft() < 5) {
                while ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                    try {
                        byte[] bArr = this.f13648e;
                        int i11 = this.f13651h;
                        this.f13651h = i11 + 1;
                        bArr[i11] = (byte) ((i10 & 127) | 128);
                        i10 >>>= 7;
                    } catch (IndexOutOfBoundsException e10) {
                        throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13651h), Integer.valueOf(this.f13650g), 1), e10);
                    }
                }
                byte[] bArr2 = this.f13648e;
                int i12 = this.f13651h;
                this.f13651h = i12 + 1;
                bArr2[i12] = (byte) i10;
                return;
            }
            if ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                byte[] bArr3 = this.f13648e;
                int i13 = this.f13651h;
                this.f13651h = i13 + 1;
                y1.S(bArr3, i13, (byte) i10);
                return;
            }
            byte[] bArr4 = this.f13648e;
            int i14 = this.f13651h;
            this.f13651h = i14 + 1;
            y1.S(bArr4, i14, (byte) (i10 | 128));
            int i15 = i10 >>> 7;
            if ((i15 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                byte[] bArr5 = this.f13648e;
                int i16 = this.f13651h;
                this.f13651h = i16 + 1;
                y1.S(bArr5, i16, (byte) i15);
                return;
            }
            byte[] bArr6 = this.f13648e;
            int i17 = this.f13651h;
            this.f13651h = i17 + 1;
            y1.S(bArr6, i17, (byte) (i15 | 128));
            int i18 = i10 >>> 14;
            if ((i18 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                byte[] bArr7 = this.f13648e;
                int i19 = this.f13651h;
                this.f13651h = i19 + 1;
                y1.S(bArr7, i19, (byte) i18);
                return;
            }
            byte[] bArr8 = this.f13648e;
            int i20 = this.f13651h;
            this.f13651h = i20 + 1;
            y1.S(bArr8, i20, (byte) (i18 | 128));
            int i21 = i10 >>> 21;
            if ((i21 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                byte[] bArr9 = this.f13648e;
                int i22 = this.f13651h;
                this.f13651h = i22 + 1;
                y1.S(bArr9, i22, (byte) i21);
                return;
            }
            byte[] bArr10 = this.f13648e;
            int i23 = this.f13651h;
            this.f13651h = i23 + 1;
            y1.S(bArr10, i23, (byte) (i21 | 128));
            byte[] bArr11 = this.f13648e;
            int i24 = this.f13651h;
            this.f13651h = i24 + 1;
            y1.S(bArr11, i24, (byte) (i10 >>> 28));
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeUInt64(int i10, long j10) throws IOException {
            writeTag(i10, 0);
            writeUInt64NoTag(j10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeUInt64NoTag(long j10) throws IOException {
            if (CodedOutputStream.f13641d && spaceLeft() >= 10) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f13648e;
                    int i10 = this.f13651h;
                    this.f13651h = i10 + 1;
                    y1.S(bArr, i10, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f13648e;
                int i11 = this.f13651h;
                this.f13651h = i11 + 1;
                y1.S(bArr2, i11, (byte) j10);
                return;
            }
            while ((j10 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.f13648e;
                    int i12 = this.f13651h;
                    this.f13651h = i12 + 1;
                    bArr3[i12] = (byte) ((((int) j10) & 127) | 128);
                    j10 >>>= 7;
                } catch (IndexOutOfBoundsException e10) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13651h), Integer.valueOf(this.f13650g), 1), e10);
                }
            }
            byte[] bArr4 = this.f13648e;
            int i13 = this.f13651h;
            this.f13651h = i13 + 1;
            bArr4[i13] = (byte) j10;
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public final void writeByteArray(int i10, byte[] bArr, int i11, int i12) throws IOException {
            writeTag(i10, 2);
            writeByteArrayNoTag(bArr, i11, i12);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public final void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public final void write(byte[] bArr, int i10, int i11) throws IOException {
            try {
                System.arraycopy(bArr, i10, this.f13648e, this.f13651h, i11);
                this.f13651h += i11;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13651h), Integer.valueOf(this.f13650g), Integer.valueOf(i11)), e10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public final void write(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            try {
                byteBuffer.get(this.f13648e, this.f13651h, iRemaining);
                this.f13651h += iRemaining;
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f13651h), Integer.valueOf(this.f13650g), Integer.valueOf(iRemaining)), e10);
            }
        }
    }

    private static final class d extends c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final ByteBuffer f13652i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f13653j;

        d(ByteBuffer byteBuffer) {
            super(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            this.f13652i = byteBuffer;
            this.f13653j = byteBuffer.position();
        }

        @Override // com.explorestack.protobuf.CodedOutputStream.c, com.explorestack.protobuf.CodedOutputStream
        public void flush() {
            this.f13652i.position(this.f13653j + getTotalBytesWritten());
        }
    }

    private static final class e extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final OutputStream f13654i;

        e(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f13654i = outputStream;
        }

        private void v() throws IOException {
            this.f13654i.write(this.f13644e, 0, this.f13646g);
            this.f13646g = 0;
        }

        private void w(int i10) throws IOException {
            if (this.f13645f - this.f13646g < i10) {
                v();
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void flush() throws IOException {
            if (this.f13646g > 0) {
                v();
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        void n(int i10, MessageLite messageLite, h1 h1Var) throws IOException {
            writeTag(i10, 2);
            x(messageLite, h1Var);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void write(byte b10) throws IOException {
            if (this.f13646g == this.f13645f) {
                v();
            }
            o(b10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeBool(int i10, boolean z10) throws IOException {
            w(11);
            s(i10, 0);
            o(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr) throws IOException {
            writeByteArray(i10, bArr, 0, bArr.length);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i10, int i11) throws IOException {
            writeUInt32NoTag(i11);
            write(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteBuffer(int i10, ByteBuffer byteBuffer) throws IOException {
            writeTag(i10, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeBytes(int i10, ByteString byteString) throws IOException {
            writeTag(i10, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed32(int i10, int i11) throws IOException {
            w(14);
            s(i10, 5);
            p(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i10) throws IOException {
            w(4);
            p(i10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed64(int i10, long j10) throws IOException {
            w(18);
            s(i10, 1);
            q(j10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j10) throws IOException {
            w(8);
            q(j10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeInt32(int i10, int i11) throws IOException {
            w(20);
            s(i10, 0);
            r(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i10) throws IOException {
            if (i10 >= 0) {
                writeUInt32NoTag(i10);
            } else {
                writeUInt64NoTag(i10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void writeLazy(byte[] bArr, int i10, int i11) throws IOException {
            write(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeMessage(int i10, MessageLite messageLite) throws IOException {
            writeTag(i10, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i10, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            write(byteBufferDuplicate);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i10, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeString(int i10, String str) throws IOException {
            writeTag(i10, 2);
            writeStringNoTag(str);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int iK;
            try {
                int length = str.length() * 3;
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(length);
                int i10 = iComputeUInt32SizeNoTag + length;
                int i11 = this.f13645f;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int i12 = Utf8.i(str, bArr, 0, length);
                    writeUInt32NoTag(i12);
                    writeLazy(bArr, 0, i12);
                    return;
                }
                if (i10 > i11 - this.f13646g) {
                    v();
                }
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                int i13 = this.f13646g;
                try {
                    if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                        int i14 = i13 + iComputeUInt32SizeNoTag2;
                        this.f13646g = i14;
                        int i15 = Utf8.i(str, this.f13644e, i14, this.f13645f - i14);
                        this.f13646g = i13;
                        iK = (i15 - i13) - iComputeUInt32SizeNoTag2;
                        t(iK);
                        this.f13646g = i15;
                    } else {
                        iK = Utf8.k(str);
                        t(iK);
                        this.f13646g = Utf8.i(str, this.f13644e, this.f13646g, iK);
                    }
                    this.f13647h += iK;
                } catch (Utf8.UnpairedSurrogateException e10) {
                    this.f13647h -= this.f13646g - i13;
                    this.f13646g = i13;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new OutOfSpaceException(e11);
                }
            } catch (Utf8.UnpairedSurrogateException e12) {
                h(str, e12);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeTag(int i10, int i11) throws IOException {
            writeUInt32NoTag(WireFormat.a(i10, i11));
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt32(int i10, int i11) throws IOException {
            w(20);
            s(i10, 0);
            t(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i10) throws IOException {
            w(5);
            t(i10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt64(int i10, long j10) throws IOException {
            w(20);
            s(i10, 0);
            u(j10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j10) throws IOException {
            w(10);
            u(j10);
        }

        void x(MessageLite messageLite, h1 h1Var) throws IOException {
            writeUInt32NoTag(((com.explorestack.protobuf.a) messageLite).getSerializedSize(h1Var));
            h1Var.writeTo(messageLite, this.f13642a);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr, int i11, int i12) throws IOException {
            writeTag(i10, 2);
            writeByteArrayNoTag(bArr, i11, i12);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f13645f;
            int i13 = this.f13646g;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f13644e, i13, i11);
                this.f13646g += i11;
                this.f13647h += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.f13644e, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f13646g = this.f13645f;
            this.f13647h += i14;
            v();
            if (i16 <= this.f13645f) {
                System.arraycopy(bArr, i15, this.f13644e, 0, i16);
                this.f13646g = i16;
            } else {
                this.f13654i.write(bArr, i15, i16);
            }
            this.f13647h += i16;
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void write(ByteBuffer byteBuffer) throws IOException {
            int iRemaining = byteBuffer.remaining();
            int i10 = this.f13645f;
            int i11 = this.f13646g;
            if (i10 - i11 >= iRemaining) {
                byteBuffer.get(this.f13644e, i11, iRemaining);
                this.f13646g += iRemaining;
                this.f13647h += iRemaining;
                return;
            }
            int i12 = i10 - i11;
            byteBuffer.get(this.f13644e, i11, i12);
            int i13 = iRemaining - i12;
            this.f13646g = this.f13645f;
            this.f13647h += i12;
            v();
            while (true) {
                int i14 = this.f13645f;
                if (i13 > i14) {
                    byteBuffer.get(this.f13644e, 0, i14);
                    this.f13654i.write(this.f13644e, 0, this.f13645f);
                    int i15 = this.f13645f;
                    i13 -= i15;
                    this.f13647h += i15;
                } else {
                    byteBuffer.get(this.f13644e, 0, i13);
                    this.f13646g = i13;
                    this.f13647h += i13;
                    return;
                }
            }
        }
    }

    private static final class f extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ByteBuffer f13655e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ByteBuffer f13656f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f13657g;

        f(ByteBuffer byteBuffer) {
            super();
            this.f13655e = byteBuffer;
            this.f13656f = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            this.f13657g = byteBuffer.position();
        }

        private void o(String str) throws OutOfSpaceException {
            try {
                Utf8.j(str, this.f13656f);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void flush() {
            this.f13655e.position(this.f13656f.position());
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return this.f13656f.position() - this.f13657g;
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        void n(int i10, MessageLite messageLite, h1 h1Var) throws IOException {
            writeTag(i10, 2);
            p(messageLite, h1Var);
        }

        void p(MessageLite messageLite, h1 h1Var) throws IOException {
            writeUInt32NoTag(((com.explorestack.protobuf.a) messageLite).getSerializedSize(h1Var));
            h1Var.writeTo(messageLite, this.f13642a);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public int spaceLeft() {
            return this.f13656f.remaining();
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void write(byte b10) throws IOException {
            try {
                this.f13656f.put(b10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeBool(int i10, boolean z10) throws IOException {
            writeTag(i10, 0);
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr) throws IOException {
            writeByteArray(i10, bArr, 0, bArr.length);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i10, int i11) throws IOException {
            writeUInt32NoTag(i11);
            write(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteBuffer(int i10, ByteBuffer byteBuffer) throws IOException {
            writeTag(i10, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeBytes(int i10, ByteString byteString) throws IOException {
            writeTag(i10, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed32(int i10, int i11) throws IOException {
            writeTag(i10, 5);
            writeFixed32NoTag(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i10) throws IOException {
            try {
                this.f13656f.putInt(i10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed64(int i10, long j10) throws IOException {
            writeTag(i10, 1);
            writeFixed64NoTag(j10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j10) throws IOException {
            try {
                this.f13656f.putLong(j10);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeInt32NoTag(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i10) throws IOException {
            if (i10 >= 0) {
                writeUInt32NoTag(i10);
            } else {
                writeUInt64NoTag(i10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void writeLazy(byte[] bArr, int i10, int i11) throws IOException {
            write(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeMessage(int i10, MessageLite messageLite) throws IOException {
            writeTag(i10, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i10, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            write(byteBufferDuplicate);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i10, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeString(int i10, String str) throws IOException {
            writeTag(i10, 2);
            writeStringNoTag(str);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            int iPosition = this.f13656f.position();
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int iPosition2 = this.f13656f.position() + iComputeUInt32SizeNoTag2;
                    this.f13656f.position(iPosition2);
                    o(str);
                    int iPosition3 = this.f13656f.position();
                    this.f13656f.position(iPosition);
                    writeUInt32NoTag(iPosition3 - iPosition2);
                    this.f13656f.position(iPosition3);
                } else {
                    writeUInt32NoTag(Utf8.k(str));
                    o(str);
                }
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f13656f.position(iPosition);
                h(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeTag(int i10, int i11) throws IOException {
            writeUInt32NoTag(WireFormat.a(i10, i11));
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeUInt32NoTag(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i10) throws IOException {
            while ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                try {
                    this.f13656f.put((byte) ((i10 & 127) | 128));
                    i10 >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new OutOfSpaceException(e10);
                }
            }
            this.f13656f.put((byte) i10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt64(int i10, long j10) throws IOException {
            writeTag(i10, 0);
            writeUInt64NoTag(j10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j10) throws IOException {
            while (((-128) & j10) != 0) {
                try {
                    this.f13656f.put((byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                } catch (BufferOverflowException e10) {
                    throw new OutOfSpaceException(e10);
                }
            }
            this.f13656f.put((byte) j10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr, int i11, int i12) throws IOException {
            writeTag(i10, 2);
            writeByteArrayNoTag(bArr, i11, i12);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            try {
                this.f13656f.put(bArr, i10, i11);
            } catch (IndexOutOfBoundsException e10) {
                throw new OutOfSpaceException(e10);
            } catch (BufferOverflowException e11) {
                throw new OutOfSpaceException(e11);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void write(ByteBuffer byteBuffer) throws IOException {
            try {
                this.f13656f.put(byteBuffer);
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }
    }

    private static final class g extends CodedOutputStream {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ByteBuffer f13658e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ByteBuffer f13659f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f13660g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f13661h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final long f13662i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final long f13663j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f13664k;

        g(ByteBuffer byteBuffer) {
            super();
            this.f13658e = byteBuffer;
            this.f13659f = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            long jK = y1.k(byteBuffer);
            this.f13660g = jK;
            long jPosition = ((long) byteBuffer.position()) + jK;
            this.f13661h = jPosition;
            long jLimit = jK + ((long) byteBuffer.limit());
            this.f13662i = jLimit;
            this.f13663j = jLimit - 10;
            this.f13664k = jPosition;
        }

        private int o(long j10) {
            return (int) (j10 - this.f13660g);
        }

        static boolean p() {
            return y1.L();
        }

        private void q(long j10) {
            this.f13659f.position(o(j10));
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void flush() {
            this.f13658e.position(o(this.f13664k));
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public int getTotalBytesWritten() {
            return (int) (this.f13664k - this.f13661h);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        void n(int i10, MessageLite messageLite, h1 h1Var) throws IOException {
            writeTag(i10, 2);
            r(messageLite, h1Var);
        }

        void r(MessageLite messageLite, h1 h1Var) throws IOException {
            writeUInt32NoTag(((com.explorestack.protobuf.a) messageLite).getSerializedSize(h1Var));
            h1Var.writeTo(messageLite, this.f13642a);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public int spaceLeft() {
            return (int) (this.f13662i - this.f13664k);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void write(byte b10) throws IOException {
            long j10 = this.f13664k;
            if (j10 >= this.f13662i) {
                throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f13664k), Long.valueOf(this.f13662i), 1));
            }
            this.f13664k = 1 + j10;
            y1.R(j10, b10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeBool(int i10, boolean z10) throws IOException {
            writeTag(i10, 0);
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr) throws IOException {
            writeByteArray(i10, bArr, 0, bArr.length);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteArrayNoTag(byte[] bArr, int i10, int i11) throws IOException {
            writeUInt32NoTag(i11);
            write(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteBuffer(int i10, ByteBuffer byteBuffer) throws IOException {
            writeTag(i10, 2);
            writeUInt32NoTag(byteBuffer.capacity());
            writeRawBytes(byteBuffer);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeBytes(int i10, ByteString byteString) throws IOException {
            writeTag(i10, 2);
            writeBytesNoTag(byteString);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeBytesNoTag(ByteString byteString) throws IOException {
            writeUInt32NoTag(byteString.size());
            byteString.writeTo(this);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed32(int i10, int i11) throws IOException {
            writeTag(i10, 5);
            writeFixed32NoTag(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed32NoTag(int i10) throws IOException {
            this.f13659f.putInt(o(this.f13664k), i10);
            this.f13664k += 4;
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed64(int i10, long j10) throws IOException {
            writeTag(i10, 1);
            writeFixed64NoTag(j10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeFixed64NoTag(long j10) throws IOException {
            this.f13659f.putLong(o(this.f13664k), j10);
            this.f13664k += 8;
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeInt32NoTag(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeInt32NoTag(int i10) throws IOException {
            if (i10 >= 0) {
                writeUInt32NoTag(i10);
            } else {
                writeUInt64NoTag(i10);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void writeLazy(byte[] bArr, int i10, int i11) throws IOException {
            write(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeMessage(int i10, MessageLite messageLite) throws IOException {
            writeTag(i10, 2);
            writeMessageNoTag(messageLite);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeMessageNoTag(MessageLite messageLite) throws IOException {
            writeUInt32NoTag(messageLite.getSerializedSize());
            messageLite.writeTo(this);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeMessageSetExtension(int i10, MessageLite messageLite) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeMessage(3, messageLite);
            writeTag(1, 4);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeRawBytes(ByteBuffer byteBuffer) throws IOException {
            if (byteBuffer.hasArray()) {
                write(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.capacity());
                return;
            }
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.clear();
            write(byteBufferDuplicate);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeRawMessageSetExtension(int i10, ByteString byteString) throws IOException {
            writeTag(1, 3);
            writeUInt32(2, i10);
            writeBytes(3, byteString);
            writeTag(1, 4);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeString(int i10, String str) throws IOException {
            writeTag(i10, 2);
            writeStringNoTag(str);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeStringNoTag(String str) throws IOException {
            long j10 = this.f13664k;
            try {
                int iComputeUInt32SizeNoTag = CodedOutputStream.computeUInt32SizeNoTag(str.length() * 3);
                int iComputeUInt32SizeNoTag2 = CodedOutputStream.computeUInt32SizeNoTag(str.length());
                if (iComputeUInt32SizeNoTag2 == iComputeUInt32SizeNoTag) {
                    int iO = o(this.f13664k) + iComputeUInt32SizeNoTag2;
                    this.f13659f.position(iO);
                    Utf8.j(str, this.f13659f);
                    int iPosition = this.f13659f.position() - iO;
                    writeUInt32NoTag(iPosition);
                    this.f13664k += (long) iPosition;
                } else {
                    int iK = Utf8.k(str);
                    writeUInt32NoTag(iK);
                    q(this.f13664k);
                    Utf8.j(str, this.f13659f);
                    this.f13664k += (long) iK;
                }
            } catch (Utf8.UnpairedSurrogateException e10) {
                this.f13664k = j10;
                q(j10);
                h(str, e10);
            } catch (IllegalArgumentException e11) {
                throw new OutOfSpaceException(e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new OutOfSpaceException(e12);
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeTag(int i10, int i11) throws IOException {
            writeUInt32NoTag(WireFormat.a(i10, i11));
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt32(int i10, int i11) throws IOException {
            writeTag(i10, 0);
            writeUInt32NoTag(i11);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt32NoTag(int i10) throws IOException {
            if (this.f13664k <= this.f13663j) {
                while ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) != 0) {
                    long j10 = this.f13664k;
                    this.f13664k = j10 + 1;
                    y1.R(j10, (byte) ((i10 & 127) | 128));
                    i10 >>>= 7;
                }
                long j11 = this.f13664k;
                this.f13664k = 1 + j11;
                y1.R(j11, (byte) i10);
                return;
            }
            while (true) {
                long j12 = this.f13664k;
                if (j12 >= this.f13662i) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f13664k), Long.valueOf(this.f13662i), 1));
                }
                if ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                    this.f13664k = 1 + j12;
                    y1.R(j12, (byte) i10);
                    return;
                } else {
                    this.f13664k = j12 + 1;
                    y1.R(j12, (byte) ((i10 & 127) | 128));
                    i10 >>>= 7;
                }
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt64(int i10, long j10) throws IOException {
            writeTag(i10, 0);
            writeUInt64NoTag(j10);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeUInt64NoTag(long j10) throws IOException {
            if (this.f13664k <= this.f13663j) {
                while ((j10 & (-128)) != 0) {
                    long j11 = this.f13664k;
                    this.f13664k = j11 + 1;
                    y1.R(j11, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
                long j12 = this.f13664k;
                this.f13664k = 1 + j12;
                y1.R(j12, (byte) j10);
                return;
            }
            while (true) {
                long j13 = this.f13664k;
                if (j13 >= this.f13662i) {
                    throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f13664k), Long.valueOf(this.f13662i), 1));
                }
                if ((j10 & (-128)) == 0) {
                    this.f13664k = 1 + j13;
                    y1.R(j13, (byte) j10);
                    return;
                } else {
                    this.f13664k = j13 + 1;
                    y1.R(j13, (byte) ((((int) j10) & 127) | 128));
                    j10 >>>= 7;
                }
            }
        }

        @Override // com.explorestack.protobuf.CodedOutputStream
        public void writeByteArray(int i10, byte[] bArr, int i11, int i12) throws IOException {
            writeTag(i10, 2);
            writeByteArrayNoTag(bArr, i11, i12);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void writeLazy(ByteBuffer byteBuffer) throws IOException {
            write(byteBuffer);
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void write(byte[] bArr, int i10, int i11) throws IOException {
            if (bArr != null && i10 >= 0 && i11 >= 0 && bArr.length - i11 >= i10) {
                long j10 = i11;
                long j11 = this.f13662i - j10;
                long j12 = this.f13664k;
                if (j11 >= j12) {
                    y1.q(bArr, i10, j12, j10);
                    this.f13664k += j10;
                    return;
                }
            }
            if (bArr == null) {
                throw new NullPointerException("value");
            }
            throw new OutOfSpaceException(String.format("Pos: %d, limit: %d, len: %d", Long.valueOf(this.f13664k), Long.valueOf(this.f13662i), Integer.valueOf(i11)));
        }

        @Override // com.explorestack.protobuf.CodedOutputStream, com.explorestack.protobuf.j
        public void write(ByteBuffer byteBuffer) throws IOException {
            try {
                int iRemaining = byteBuffer.remaining();
                q(this.f13664k);
                this.f13659f.put(byteBuffer);
                this.f13664k += (long) iRemaining;
            } catch (BufferOverflowException e10) {
                throw new OutOfSpaceException(e10);
            }
        }
    }

    static int b(int i10, MessageLite messageLite, h1 h1Var) {
        return (computeTagSize(i10) * 2) + c(messageLite, h1Var);
    }

    static int c(MessageLite messageLite, h1 h1Var) {
        return ((com.explorestack.protobuf.a) messageLite).getSerializedSize(h1Var);
    }

    public static int computeBoolSize(int i10, boolean z10) {
        return computeTagSize(i10) + computeBoolSizeNoTag(z10);
    }

    public static int computeBoolSizeNoTag(boolean z10) {
        return 1;
    }

    public static int computeByteArraySize(int i10, byte[] bArr) {
        return computeTagSize(i10) + computeByteArraySizeNoTag(bArr);
    }

    public static int computeByteArraySizeNoTag(byte[] bArr) {
        return d(bArr.length);
    }

    public static int computeByteBufferSize(int i10, ByteBuffer byteBuffer) {
        return computeTagSize(i10) + computeByteBufferSizeNoTag(byteBuffer);
    }

    public static int computeByteBufferSizeNoTag(ByteBuffer byteBuffer) {
        return d(byteBuffer.capacity());
    }

    public static int computeBytesSize(int i10, ByteString byteString) {
        return computeTagSize(i10) + computeBytesSizeNoTag(byteString);
    }

    public static int computeBytesSizeNoTag(ByteString byteString) {
        return d(byteString.size());
    }

    public static int computeDoubleSize(int i10, double d10) {
        return computeTagSize(i10) + computeDoubleSizeNoTag(d10);
    }

    public static int computeDoubleSizeNoTag(double d10) {
        return 8;
    }

    public static int computeEnumSize(int i10, int i11) {
        return computeTagSize(i10) + computeEnumSizeNoTag(i11);
    }

    public static int computeEnumSizeNoTag(int i10) {
        return computeInt32SizeNoTag(i10);
    }

    public static int computeFixed32Size(int i10, int i11) {
        return computeTagSize(i10) + computeFixed32SizeNoTag(i11);
    }

    public static int computeFixed32SizeNoTag(int i10) {
        return 4;
    }

    public static int computeFixed64Size(int i10, long j10) {
        return computeTagSize(i10) + computeFixed64SizeNoTag(j10);
    }

    public static int computeFixed64SizeNoTag(long j10) {
        return 8;
    }

    public static int computeFloatSize(int i10, float f10) {
        return computeTagSize(i10) + computeFloatSizeNoTag(f10);
    }

    public static int computeFloatSizeNoTag(float f10) {
        return 4;
    }

    @Deprecated
    public static int computeGroupSize(int i10, MessageLite messageLite) {
        return (computeTagSize(i10) * 2) + computeGroupSizeNoTag(messageLite);
    }

    @Deprecated
    public static int computeGroupSizeNoTag(MessageLite messageLite) {
        return messageLite.getSerializedSize();
    }

    public static int computeInt32Size(int i10, int i11) {
        return computeTagSize(i10) + computeInt32SizeNoTag(i11);
    }

    public static int computeInt32SizeNoTag(int i10) {
        if (i10 >= 0) {
            return computeUInt32SizeNoTag(i10);
        }
        return 10;
    }

    public static int computeInt64Size(int i10, long j10) {
        return computeTagSize(i10) + computeInt64SizeNoTag(j10);
    }

    public static int computeInt64SizeNoTag(long j10) {
        return computeUInt64SizeNoTag(j10);
    }

    public static int computeLazyFieldMessageSetExtensionSize(int i10, LazyFieldLite lazyFieldLite) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i10) + computeLazyFieldSize(3, lazyFieldLite);
    }

    public static int computeLazyFieldSize(int i10, LazyFieldLite lazyFieldLite) {
        return computeTagSize(i10) + computeLazyFieldSizeNoTag(lazyFieldLite);
    }

    public static int computeLazyFieldSizeNoTag(LazyFieldLite lazyFieldLite) {
        return d(lazyFieldLite.getSerializedSize());
    }

    public static int computeMessageSetExtensionSize(int i10, MessageLite messageLite) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i10) + computeMessageSize(3, messageLite);
    }

    public static int computeMessageSize(int i10, MessageLite messageLite) {
        return computeTagSize(i10) + computeMessageSizeNoTag(messageLite);
    }

    public static int computeMessageSizeNoTag(MessageLite messageLite) {
        return d(messageLite.getSerializedSize());
    }

    public static int computeRawMessageSetExtensionSize(int i10, ByteString byteString) {
        return (computeTagSize(1) * 2) + computeUInt32Size(2, i10) + computeBytesSize(3, byteString);
    }

    @Deprecated
    public static int computeRawVarint32Size(int i10) {
        return computeUInt32SizeNoTag(i10);
    }

    @Deprecated
    public static int computeRawVarint64Size(long j10) {
        return computeUInt64SizeNoTag(j10);
    }

    public static int computeSFixed32Size(int i10, int i11) {
        return computeTagSize(i10) + computeSFixed32SizeNoTag(i11);
    }

    public static int computeSFixed32SizeNoTag(int i10) {
        return 4;
    }

    public static int computeSFixed64Size(int i10, long j10) {
        return computeTagSize(i10) + computeSFixed64SizeNoTag(j10);
    }

    public static int computeSFixed64SizeNoTag(long j10) {
        return 8;
    }

    public static int computeSInt32Size(int i10, int i11) {
        return computeTagSize(i10) + computeSInt32SizeNoTag(i11);
    }

    public static int computeSInt32SizeNoTag(int i10) {
        return computeUInt32SizeNoTag(encodeZigZag32(i10));
    }

    public static int computeSInt64Size(int i10, long j10) {
        return computeTagSize(i10) + computeSInt64SizeNoTag(j10);
    }

    public static int computeSInt64SizeNoTag(long j10) {
        return computeUInt64SizeNoTag(encodeZigZag64(j10));
    }

    public static int computeStringSize(int i10, String str) {
        return computeTagSize(i10) + computeStringSizeNoTag(str);
    }

    public static int computeStringSizeNoTag(String str) {
        int length;
        try {
            length = Utf8.k(str);
        } catch (Utf8.UnpairedSurrogateException unused) {
            length = str.getBytes(Internal.f14300a).length;
        }
        return d(length);
    }

    public static int computeTagSize(int i10) {
        return computeUInt32SizeNoTag(WireFormat.a(i10, 0));
    }

    public static int computeUInt32Size(int i10, int i11) {
        return computeTagSize(i10) + computeUInt32SizeNoTag(i11);
    }

    public static int computeUInt32SizeNoTag(int i10) {
        if ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int computeUInt64Size(int i10, long j10) {
        return computeTagSize(i10) + computeUInt64SizeNoTag(j10);
    }

    public static int computeUInt64SizeNoTag(long j10) {
        int i10;
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (j10 < 0) {
            return 10;
        }
        if (((-34359738368L) & j10) != 0) {
            j10 >>>= 28;
            i10 = 6;
        } else {
            i10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            i10 += 2;
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? i10 + 1 : i10;
    }

    static int d(int i10) {
        return computeUInt32SizeNoTag(i10) + i10;
    }

    static int e(int i10, MessageLite messageLite, h1 h1Var) {
        return computeTagSize(i10) + f(messageLite, h1Var);
    }

    public static int encodeZigZag32(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    public static long encodeZigZag64(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    static int f(MessageLite messageLite, h1 h1Var) {
        return d(((com.explorestack.protobuf.a) messageLite).getSerializedSize(h1Var));
    }

    static int g(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    static CodedOutputStream j(ByteBuffer byteBuffer) {
        return new f(byteBuffer);
    }

    static CodedOutputStream k(ByteBuffer byteBuffer) {
        return new g(byteBuffer);
    }

    public static CodedOutputStream newInstance(OutputStream outputStream) {
        return newInstance(outputStream, 4096);
    }

    public final void checkNoSpaceLeft() {
        if (spaceLeft() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void flush() throws IOException;

    public abstract int getTotalBytesWritten();

    final void h(String str, Utf8.UnpairedSurrogateException unpairedSurrogateException) throws IOException {
        f13640c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) unpairedSurrogateException);
        byte[] bytes = str.getBytes(Internal.f14300a);
        try {
            writeUInt32NoTag(bytes.length);
            writeLazy(bytes, 0, bytes.length);
        } catch (OutOfSpaceException e10) {
            throw e10;
        } catch (IndexOutOfBoundsException e11) {
            throw new OutOfSpaceException(e11);
        }
    }

    boolean i() {
        return this.f13643b;
    }

    final void l(int i10, MessageLite messageLite, h1 h1Var) throws IOException {
        writeTag(i10, 3);
        m(messageLite, h1Var);
        writeTag(i10, 4);
    }

    final void m(MessageLite messageLite, h1 h1Var) throws IOException {
        h1Var.writeTo(messageLite, this.f13642a);
    }

    abstract void n(int i10, MessageLite messageLite, h1 h1Var);

    public abstract int spaceLeft();

    public void useDeterministicSerialization() {
        this.f13643b = true;
    }

    @Override // com.explorestack.protobuf.j
    public abstract void write(byte b10) throws IOException;

    @Override // com.explorestack.protobuf.j
    public abstract void write(ByteBuffer byteBuffer) throws IOException;

    @Override // com.explorestack.protobuf.j
    public abstract void write(byte[] bArr, int i10, int i11) throws IOException;

    public abstract void writeBool(int i10, boolean z10) throws IOException;

    public final void writeBoolNoTag(boolean z10) throws IOException {
        write(z10 ? (byte) 1 : (byte) 0);
    }

    public abstract void writeByteArray(int i10, byte[] bArr) throws IOException;

    public abstract void writeByteArray(int i10, byte[] bArr, int i11, int i12) throws IOException;

    public final void writeByteArrayNoTag(byte[] bArr) throws IOException {
        writeByteArrayNoTag(bArr, 0, bArr.length);
    }

    abstract void writeByteArrayNoTag(byte[] bArr, int i10, int i11);

    public abstract void writeByteBuffer(int i10, ByteBuffer byteBuffer) throws IOException;

    public abstract void writeBytes(int i10, ByteString byteString) throws IOException;

    public abstract void writeBytesNoTag(ByteString byteString) throws IOException;

    public final void writeDouble(int i10, double d10) throws IOException {
        writeFixed64(i10, Double.doubleToRawLongBits(d10));
    }

    public final void writeDoubleNoTag(double d10) throws IOException {
        writeFixed64NoTag(Double.doubleToRawLongBits(d10));
    }

    public final void writeEnum(int i10, int i11) throws IOException {
        writeInt32(i10, i11);
    }

    public final void writeEnumNoTag(int i10) throws IOException {
        writeInt32NoTag(i10);
    }

    public abstract void writeFixed32(int i10, int i11) throws IOException;

    public abstract void writeFixed32NoTag(int i10) throws IOException;

    public abstract void writeFixed64(int i10, long j10) throws IOException;

    public abstract void writeFixed64NoTag(long j10) throws IOException;

    public final void writeFloat(int i10, float f10) throws IOException {
        writeFixed32(i10, Float.floatToRawIntBits(f10));
    }

    public final void writeFloatNoTag(float f10) throws IOException {
        writeFixed32NoTag(Float.floatToRawIntBits(f10));
    }

    @Deprecated
    public final void writeGroup(int i10, MessageLite messageLite) throws IOException {
        writeTag(i10, 3);
        writeGroupNoTag(messageLite);
        writeTag(i10, 4);
    }

    @Deprecated
    public final void writeGroupNoTag(MessageLite messageLite) throws IOException {
        messageLite.writeTo(this);
    }

    public abstract void writeInt32(int i10, int i11) throws IOException;

    public abstract void writeInt32NoTag(int i10) throws IOException;

    public final void writeInt64(int i10, long j10) throws IOException {
        writeUInt64(i10, j10);
    }

    public final void writeInt64NoTag(long j10) throws IOException {
        writeUInt64NoTag(j10);
    }

    @Override // com.explorestack.protobuf.j
    public abstract void writeLazy(ByteBuffer byteBuffer) throws IOException;

    @Override // com.explorestack.protobuf.j
    public abstract void writeLazy(byte[] bArr, int i10, int i11) throws IOException;

    public abstract void writeMessage(int i10, MessageLite messageLite) throws IOException;

    public abstract void writeMessageNoTag(MessageLite messageLite) throws IOException;

    public abstract void writeMessageSetExtension(int i10, MessageLite messageLite) throws IOException;

    public final void writeRawByte(byte b10) throws IOException {
        write(b10);
    }

    public abstract void writeRawBytes(ByteBuffer byteBuffer) throws IOException;

    public final void writeRawBytes(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Deprecated
    public final void writeRawLittleEndian32(int i10) throws IOException {
        writeFixed32NoTag(i10);
    }

    @Deprecated
    public final void writeRawLittleEndian64(long j10) throws IOException {
        writeFixed64NoTag(j10);
    }

    public abstract void writeRawMessageSetExtension(int i10, ByteString byteString) throws IOException;

    @Deprecated
    public final void writeRawVarint32(int i10) throws IOException {
        writeUInt32NoTag(i10);
    }

    @Deprecated
    public final void writeRawVarint64(long j10) throws IOException {
        writeUInt64NoTag(j10);
    }

    public final void writeSFixed32(int i10, int i11) throws IOException {
        writeFixed32(i10, i11);
    }

    public final void writeSFixed32NoTag(int i10) throws IOException {
        writeFixed32NoTag(i10);
    }

    public final void writeSFixed64(int i10, long j10) throws IOException {
        writeFixed64(i10, j10);
    }

    public final void writeSFixed64NoTag(long j10) throws IOException {
        writeFixed64NoTag(j10);
    }

    public final void writeSInt32(int i10, int i11) throws IOException {
        writeUInt32(i10, encodeZigZag32(i11));
    }

    public final void writeSInt32NoTag(int i10) throws IOException {
        writeUInt32NoTag(encodeZigZag32(i10));
    }

    public final void writeSInt64(int i10, long j10) throws IOException {
        writeUInt64(i10, encodeZigZag64(j10));
    }

    public final void writeSInt64NoTag(long j10) throws IOException {
        writeUInt64NoTag(encodeZigZag64(j10));
    }

    public abstract void writeString(int i10, String str) throws IOException;

    public abstract void writeStringNoTag(String str) throws IOException;

    public abstract void writeTag(int i10, int i11) throws IOException;

    public abstract void writeUInt32(int i10, int i11) throws IOException;

    public abstract void writeUInt32NoTag(int i10) throws IOException;

    public abstract void writeUInt64(int i10, long j10) throws IOException;

    public abstract void writeUInt64NoTag(long j10) throws IOException;

    private CodedOutputStream() {
    }

    public static CodedOutputStream newInstance(OutputStream outputStream, int i10) {
        return new e(outputStream, i10);
    }

    public final void writeRawByte(int i10) throws IOException {
        write((byte) i10);
    }

    public final void writeRawBytes(byte[] bArr, int i10, int i11) throws IOException {
        write(bArr, i10, i11);
    }

    public static CodedOutputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public final void writeRawBytes(ByteString byteString) throws IOException {
        byteString.writeTo(this);
    }

    public static CodedOutputStream newInstance(byte[] bArr, int i10, int i11) {
        return new c(bArr, i10, i11);
    }

    public static CodedOutputStream newInstance(ByteBuffer byteBuffer) {
        if (byteBuffer.hasArray()) {
            return new d(byteBuffer);
        }
        if (byteBuffer.isDirect() && !byteBuffer.isReadOnly()) {
            if (g.p()) {
                return k(byteBuffer);
            }
            return j(byteBuffer);
        }
        throw new IllegalArgumentException("ByteBuffer is read-only");
    }

    @Deprecated
    public static CodedOutputStream newInstance(ByteBuffer byteBuffer, int i10) {
        return newInstance(byteBuffer);
    }
}

package com.explorestack.protobuf;

import androidx.work.WorkInfo;
import com.explorestack.protobuf.Internal;
import com.explorestack.protobuf.MapEntryLite;
import com.explorestack.protobuf.Utf8;
import com.explorestack.protobuf.WireFormat;
import com.explorestack.protobuf.Writer;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
abstract class BinaryWriter extends j implements Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BufferAllocator f13558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f13559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayDeque f13560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f13561d;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13562a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f13562a = iArr;
            try {
                iArr[WireFormat.FieldType.f14528i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13562a[WireFormat.FieldType.f14527h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13562a[WireFormat.FieldType.f14526g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13562a[WireFormat.FieldType.f14525f.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13562a[WireFormat.FieldType.f14523c.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13562a[WireFormat.FieldType.f14535p.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13562a[WireFormat.FieldType.f14536q.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13562a[WireFormat.FieldType.f14537r.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13562a[WireFormat.FieldType.f14538s.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13562a[WireFormat.FieldType.f14529j.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13562a[WireFormat.FieldType.f14533n.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13562a[WireFormat.FieldType.f14524e.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13562a[WireFormat.FieldType.f14522b.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13562a[WireFormat.FieldType.f14521a.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13562a[WireFormat.FieldType.f14531l.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13562a[WireFormat.FieldType.f14532m.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13562a[WireFormat.FieldType.f14534o.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private static final class b extends BinaryWriter {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ByteBuffer f13563e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f13564f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f13565g;

        b(BufferAllocator bufferAllocator, int i10) {
            super(bufferAllocator, i10, null);
            T();
        }

        private int S() {
            return this.f13564f - this.f13565g;
        }

        private void T() {
            V(f());
        }

        private void U(int i10) {
            V(g(i10));
        }

        private void V(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.hasNioBuffer()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferNioBuffer = allocatedBuffer.nioBuffer();
            if (!byteBufferNioBuffer.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            c();
            this.f13560c.addFirst(allocatedBuffer);
            this.f13563e = byteBufferNioBuffer;
            byteBufferNioBuffer.limit(byteBufferNioBuffer.capacity());
            this.f13563e.position(0);
            this.f13563e.order(ByteOrder.LITTLE_ENDIAN);
            int iLimit = this.f13563e.limit() - 1;
            this.f13564f = iLimit;
            this.f13565g = iLimit;
        }

        private void X(int i10) {
            ByteBuffer byteBuffer = this.f13563e;
            int i11 = this.f13565g;
            this.f13565g = i11 - 1;
            byteBuffer.put(i11, (byte) (i10 >>> 28));
            int i12 = this.f13565g;
            this.f13565g = i12 - 4;
            this.f13563e.putInt(i12 - 3, (i10 & 127) | 128 | ((((i10 >>> 21) & 127) | 128) << 24) | ((((i10 >>> 14) & 127) | 128) << 16) | ((((i10 >>> 7) & 127) | 128) << 8));
        }

        private void Y(int i10) {
            int i11 = this.f13565g;
            this.f13565g = i11 - 4;
            this.f13563e.putInt(i11 - 3, (i10 & 127) | 128 | ((266338304 & i10) << 3) | (((2080768 & i10) | 2097152) << 2) | (((i10 & 16256) | 16384) << 1));
        }

        private void Z(int i10) {
            ByteBuffer byteBuffer = this.f13563e;
            int i11 = this.f13565g;
            this.f13565g = i11 - 1;
            byteBuffer.put(i11, (byte) i10);
        }

        private void a0(int i10) {
            int i11 = this.f13565g - 3;
            this.f13565g = i11;
            this.f13563e.putInt(i11, (((i10 & 127) | 128) << 8) | ((2080768 & i10) << 10) | (((i10 & 16256) | 16384) << 9));
        }

        private void b0(int i10) {
            int i11 = this.f13565g;
            this.f13565g = i11 - 2;
            this.f13563e.putShort(i11 - 1, (short) ((i10 & 127) | 128 | ((i10 & 16256) << 1)));
        }

        private void c0(long j10) {
            int i10 = this.f13565g;
            this.f13565g = i10 - 8;
            this.f13563e.putLong(i10 - 7, (j10 & 127) | 128 | ((71494644084506624L & j10) << 7) | (((558551906910208L & j10) | 562949953421312L) << 6) | (((4363686772736L & j10) | 4398046511104L) << 5) | (((34091302912L & j10) | 34359738368L) << 4) | (((266338304 & j10) | 268435456) << 3) | (((2080768 & j10) | 2097152) << 2) | (((16256 & j10) | 16384) << 1));
        }

        private void d0(long j10) {
            int i10 = this.f13565g;
            this.f13565g = i10 - 8;
            this.f13563e.putLong(i10 - 7, (j10 & 127) | 128 | (((71494644084506624L & j10) | 72057594037927936L) << 7) | (((558551906910208L & j10) | 562949953421312L) << 6) | (((4363686772736L & j10) | 4398046511104L) << 5) | (((34091302912L & j10) | 34359738368L) << 4) | (((266338304 & j10) | 268435456) << 3) | (((2080768 & j10) | 2097152) << 2) | (((16256 & j10) | 16384) << 1));
        }

        private void e0(long j10) {
            int i10 = this.f13565g;
            this.f13565g = i10 - 5;
            this.f13563e.putLong(i10 - 7, (((j10 & 127) | 128) << 24) | ((34091302912L & j10) << 28) | (((266338304 & j10) | 268435456) << 27) | (((2080768 & j10) | 2097152) << 26) | (((16256 & j10) | 16384) << 25));
        }

        private void f0(long j10) {
            Y((int) j10);
        }

        private void g0(long j10) {
            ByteBuffer byteBuffer = this.f13563e;
            int i10 = this.f13565g;
            this.f13565g = i10 - 1;
            byteBuffer.put(i10, (byte) (j10 >>> 56));
            d0(j10 & 72057594037927935L);
        }

        private void h0(long j10) {
            Z((int) j10);
        }

        private void i0(long j10) {
            int i10 = this.f13565g - 7;
            this.f13565g = i10;
            this.f13563e.putLong(i10, (((j10 & 127) | 128) << 8) | ((558551906910208L & j10) << 14) | (((4363686772736L & j10) | 4398046511104L) << 13) | (((34091302912L & j10) | 34359738368L) << 12) | (((266338304 & j10) | 268435456) << 11) | (((2080768 & j10) | 2097152) << 10) | (((16256 & j10) | 16384) << 9));
        }

        private void j0(long j10) {
            int i10 = this.f13565g;
            this.f13565g = i10 - 6;
            this.f13563e.putLong(i10 - 7, (((j10 & 127) | 128) << 16) | ((4363686772736L & j10) << 21) | (((34091302912L & j10) | 34359738368L) << 20) | (((266338304 & j10) | 268435456) << 19) | (((2080768 & j10) | 2097152) << 18) | (((16256 & j10) | 16384) << 17));
        }

        private void k0(long j10) {
            ByteBuffer byteBuffer = this.f13563e;
            int i10 = this.f13565g;
            this.f13565g = i10 - 1;
            byteBuffer.put(i10, (byte) (j10 >>> 63));
            ByteBuffer byteBuffer2 = this.f13563e;
            int i11 = this.f13565g;
            this.f13565g = i11 - 1;
            byteBuffer2.put(i11, (byte) (((j10 >>> 56) & 127) | 128));
            d0(j10 & 72057594037927935L);
        }

        private void l0(long j10) {
            a0((int) j10);
        }

        private void m0(long j10) {
            b0((int) j10);
        }

        private int spaceLeft() {
            return this.f13565g + 1;
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void B(int i10) {
            if (i10 >= 0) {
                Q(i10);
            } else {
                R(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void G(int i10) {
            Q(CodedOutputStream.encodeZigZag32(i10));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void J(long j10) {
            R(CodedOutputStream.encodeZigZag64(j10));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void Q(int i10) {
            if ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                Z(i10);
                return;
            }
            if ((i10 & (-16384)) == 0) {
                b0(i10);
                return;
            }
            if (((-2097152) & i10) == 0) {
                a0(i10);
            } else if (((-268435456) & i10) == 0) {
                Y(i10);
            } else {
                X(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void R(long j10) {
            switch (BinaryWriter.b(j10)) {
                case 1:
                    h0(j10);
                    break;
                case 2:
                    m0(j10);
                    break;
                case 3:
                    l0(j10);
                    break;
                case 4:
                    f0(j10);
                    break;
                case 5:
                    e0(j10);
                    break;
                case 6:
                    j0(j10);
                    break;
                case 7:
                    i0(j10);
                    break;
                case 8:
                    c0(j10);
                    break;
                case 9:
                    g0(j10);
                    break;
                case 10:
                    k0(j10);
                    break;
            }
        }

        void W(String str) {
            int i10;
            int i11;
            int i12;
            char cCharAt;
            n(str.length());
            int length = str.length() - 1;
            this.f13565g -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < 128) {
                this.f13563e.put(this.f13565g + length, (byte) cCharAt);
                length--;
            }
            if (length == -1) {
                this.f13565g--;
                return;
            }
            this.f13565g += length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < 128 && (i12 = this.f13565g) >= 0) {
                    ByteBuffer byteBuffer = this.f13563e;
                    this.f13565g = i12 - 1;
                    byteBuffer.put(i12, (byte) cCharAt2);
                } else if (cCharAt2 < 2048 && (i11 = this.f13565g) > 0) {
                    ByteBuffer byteBuffer2 = this.f13563e;
                    this.f13565g = i11 - 1;
                    byteBuffer2.put(i11, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer3 = this.f13563e;
                    int i13 = this.f13565g;
                    this.f13565g = i13 - 1;
                    byteBuffer3.put(i13, (byte) ((cCharAt2 >>> 6) | 960));
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i10 = this.f13565g) > 1) {
                    ByteBuffer byteBuffer4 = this.f13563e;
                    this.f13565g = i10 - 1;
                    byteBuffer4.put(i10, (byte) ((cCharAt2 & '?') | 128));
                    ByteBuffer byteBuffer5 = this.f13563e;
                    int i14 = this.f13565g;
                    this.f13565g = i14 - 1;
                    byteBuffer5.put(i14, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                    ByteBuffer byteBuffer6 = this.f13563e;
                    int i15 = this.f13565g;
                    this.f13565g = i15 - 1;
                    byteBuffer6.put(i15, (byte) ((cCharAt2 >>> '\f') | 480));
                } else {
                    if (this.f13565g > 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                ByteBuffer byteBuffer7 = this.f13563e;
                                int i16 = this.f13565g;
                                this.f13565g = i16 - 1;
                                byteBuffer7.put(i16, (byte) ((codePoint & 63) | 128));
                                ByteBuffer byteBuffer8 = this.f13563e;
                                int i17 = this.f13565g;
                                this.f13565g = i17 - 1;
                                byteBuffer8.put(i17, (byte) (((codePoint >>> 6) & 63) | 128));
                                ByteBuffer byteBuffer9 = this.f13563e;
                                int i18 = this.f13565g;
                                this.f13565g = i18 - 1;
                                byteBuffer9.put(i18, (byte) (((codePoint >>> 12) & 63) | 128));
                                ByteBuffer byteBuffer10 = this.f13563e;
                                int i19 = this.f13565g;
                                this.f13565g = i19 - 1;
                                byteBuffer10.put(i19, (byte) ((codePoint >>> 18) | 240));
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    n(length);
                    length++;
                }
                length--;
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void c() {
            if (this.f13563e != null) {
                this.f13561d += S();
                this.f13563e.position(this.f13565g + 1);
                this.f13563e = null;
                this.f13565g = 0;
                this.f13564f = 0;
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.f13561d + S();
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void n(int i10) {
            if (spaceLeft() < i10) {
                U(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void o(boolean z10) {
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void t(int i10) {
            int i11 = this.f13565g;
            this.f13565g = i11 - 4;
            this.f13563e.putInt(i11 - 3, i10);
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void w(long j10) {
            int i10 = this.f13565g;
            this.f13565g = i10 - 8;
            this.f13563e.putLong(i10 - 7, j10);
        }

        @Override // com.explorestack.protobuf.j
        public void write(byte b10) {
            ByteBuffer byteBuffer = this.f13563e;
            int i10 = this.f13565g;
            this.f13565g = i10 - 1;
            byteBuffer.put(i10, b10);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeBool(int i10, boolean z10) {
            n(6);
            write(z10 ? (byte) 1 : (byte) 0);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeBytes(int i10, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                n(10);
                Q(byteString.size());
                writeTag(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeEndGroup(int i10) {
            writeTag(i10, 4);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeFixed32(int i10, int i11) {
            n(9);
            t(i11);
            writeTag(i10, 5);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeFixed64(int i10, long j10) {
            n(13);
            w(j10);
            writeTag(i10, 1);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeGroup(int i10, Object obj) throws IOException {
            writeTag(i10, 4);
            Protobuf.getInstance().writeTo(obj, this);
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeInt32(int i10, int i11) {
            n(15);
            B(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.j
        public void writeLazy(byte[] bArr, int i10, int i11) {
            if (spaceLeft() < i11) {
                this.f13561d += i11;
                this.f13560c.addFirst(AllocatedBuffer.wrap(bArr, i10, i11));
                T();
            } else {
                int i12 = this.f13565g - i11;
                this.f13565g = i12;
                this.f13563e.position(i12 + 1);
                this.f13563e.put(bArr, i10, i11);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeMessage(int i10, Object obj) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.getInstance().writeTo(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeSInt32(int i10, int i11) {
            n(10);
            G(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeSInt64(int i10, long j10) {
            n(15);
            J(j10);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeStartGroup(int i10) {
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeString(int i10, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            W(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void writeTag(int i10, int i11) {
            Q(WireFormat.a(i10, i11));
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeUInt32(int i10, int i11) {
            n(10);
            Q(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeUInt64(int i10, long j10) {
            n(15);
            R(j10);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.j
        public void write(byte[] bArr, int i10, int i11) {
            if (spaceLeft() < i11) {
                U(i11);
            }
            int i12 = this.f13565g - i11;
            this.f13565g = i12;
            this.f13563e.position(i12 + 1);
            this.f13563e.put(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeGroup(int i10, Object obj, h1 h1Var) throws IOException {
            writeTag(i10, 4);
            h1Var.writeTo(obj, this);
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.j
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                U(iRemaining);
            }
            int i10 = this.f13565g - iRemaining;
            this.f13565g = i10;
            this.f13563e.position(i10 + 1);
            this.f13563e.put(byteBuffer);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeMessage(int i10, Object obj, h1 h1Var) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            h1Var.writeTo(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.j
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.f13561d += iRemaining;
                this.f13560c.addFirst(AllocatedBuffer.wrap(byteBuffer));
                T();
            } else {
                int i10 = this.f13565g - iRemaining;
                this.f13565g = i10;
                this.f13563e.position(i10 + 1);
                this.f13563e.put(byteBuffer);
            }
        }
    }

    private static final class c extends BinaryWriter {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private AllocatedBuffer f13566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte[] f13567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f13568g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f13569h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13570i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f13571j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f13572k;

        c(BufferAllocator bufferAllocator, int i10) {
            super(bufferAllocator, i10, null);
            T();
        }

        private void T() {
            V(h());
        }

        private void U(int i10) {
            V(i(i10));
        }

        private void V(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.hasArray()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            c();
            this.f13560c.addFirst(allocatedBuffer);
            this.f13566e = allocatedBuffer;
            this.f13567f = allocatedBuffer.array();
            int iArrayOffset = allocatedBuffer.arrayOffset();
            this.f13569h = allocatedBuffer.limit() + iArrayOffset;
            int iPosition = iArrayOffset + allocatedBuffer.position();
            this.f13568g = iPosition;
            this.f13570i = iPosition - 1;
            int i10 = this.f13569h - 1;
            this.f13571j = i10;
            this.f13572k = i10;
        }

        private void X(int i10) {
            byte[] bArr = this.f13567f;
            int i11 = this.f13572k;
            int i12 = i11 - 1;
            this.f13572k = i12;
            bArr[i11] = (byte) (i10 >>> 28);
            int i13 = i11 - 2;
            this.f13572k = i13;
            bArr[i12] = (byte) (((i10 >>> 21) & 127) | 128);
            int i14 = i11 - 3;
            this.f13572k = i14;
            bArr[i13] = (byte) (((i10 >>> 14) & 127) | 128);
            int i15 = i11 - 4;
            this.f13572k = i15;
            bArr[i14] = (byte) (((i10 >>> 7) & 127) | 128);
            this.f13572k = i11 - 5;
            bArr[i15] = (byte) ((i10 & 127) | 128);
        }

        private void Y(int i10) {
            byte[] bArr = this.f13567f;
            int i11 = this.f13572k;
            int i12 = i11 - 1;
            this.f13572k = i12;
            bArr[i11] = (byte) (i10 >>> 21);
            int i13 = i11 - 2;
            this.f13572k = i13;
            bArr[i12] = (byte) (((i10 >>> 14) & 127) | 128);
            int i14 = i11 - 3;
            this.f13572k = i14;
            bArr[i13] = (byte) (((i10 >>> 7) & 127) | 128);
            this.f13572k = i11 - 4;
            bArr[i14] = (byte) ((i10 & 127) | 128);
        }

        private void Z(int i10) {
            byte[] bArr = this.f13567f;
            int i11 = this.f13572k;
            this.f13572k = i11 - 1;
            bArr[i11] = (byte) i10;
        }

        private void a0(int i10) {
            byte[] bArr = this.f13567f;
            int i11 = this.f13572k;
            int i12 = i11 - 1;
            this.f13572k = i12;
            bArr[i11] = (byte) (i10 >>> 14);
            int i13 = i11 - 2;
            this.f13572k = i13;
            bArr[i12] = (byte) (((i10 >>> 7) & 127) | 128);
            this.f13572k = i11 - 3;
            bArr[i13] = (byte) ((i10 & 127) | 128);
        }

        private void b0(int i10) {
            byte[] bArr = this.f13567f;
            int i11 = this.f13572k;
            int i12 = i11 - 1;
            this.f13572k = i12;
            bArr[i11] = (byte) (i10 >>> 7);
            this.f13572k = i11 - 2;
            bArr[i12] = (byte) ((i10 & 127) | 128);
        }

        private void c0(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            int i11 = i10 - 1;
            this.f13572k = i11;
            bArr[i10] = (byte) (j10 >>> 49);
            int i12 = i10 - 2;
            this.f13572k = i12;
            bArr[i11] = (byte) (((j10 >>> 42) & 127) | 128);
            int i13 = i10 - 3;
            this.f13572k = i13;
            bArr[i12] = (byte) (((j10 >>> 35) & 127) | 128);
            int i14 = i10 - 4;
            this.f13572k = i14;
            bArr[i13] = (byte) (((j10 >>> 28) & 127) | 128);
            int i15 = i10 - 5;
            this.f13572k = i15;
            bArr[i14] = (byte) (((j10 >>> 21) & 127) | 128);
            int i16 = i10 - 6;
            this.f13572k = i16;
            bArr[i15] = (byte) (((j10 >>> 14) & 127) | 128);
            int i17 = i10 - 7;
            this.f13572k = i17;
            bArr[i16] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f13572k = i10 - 8;
            bArr[i17] = (byte) ((j10 & 127) | 128);
        }

        private void d0(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            int i11 = i10 - 1;
            this.f13572k = i11;
            bArr[i10] = (byte) (j10 >>> 28);
            int i12 = i10 - 2;
            this.f13572k = i12;
            bArr[i11] = (byte) (((j10 >>> 21) & 127) | 128);
            int i13 = i10 - 3;
            this.f13572k = i13;
            bArr[i12] = (byte) (((j10 >>> 14) & 127) | 128);
            int i14 = i10 - 4;
            this.f13572k = i14;
            bArr[i13] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f13572k = i10 - 5;
            bArr[i14] = (byte) ((j10 & 127) | 128);
        }

        private void e0(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            int i11 = i10 - 1;
            this.f13572k = i11;
            bArr[i10] = (byte) (j10 >>> 21);
            int i12 = i10 - 2;
            this.f13572k = i12;
            bArr[i11] = (byte) (((j10 >>> 14) & 127) | 128);
            int i13 = i10 - 3;
            this.f13572k = i13;
            bArr[i12] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f13572k = i10 - 4;
            bArr[i13] = (byte) ((j10 & 127) | 128);
        }

        private void f0(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            int i11 = i10 - 1;
            this.f13572k = i11;
            bArr[i10] = (byte) (j10 >>> 56);
            int i12 = i10 - 2;
            this.f13572k = i12;
            bArr[i11] = (byte) (((j10 >>> 49) & 127) | 128);
            int i13 = i10 - 3;
            this.f13572k = i13;
            bArr[i12] = (byte) (((j10 >>> 42) & 127) | 128);
            int i14 = i10 - 4;
            this.f13572k = i14;
            bArr[i13] = (byte) (((j10 >>> 35) & 127) | 128);
            int i15 = i10 - 5;
            this.f13572k = i15;
            bArr[i14] = (byte) (((j10 >>> 28) & 127) | 128);
            int i16 = i10 - 6;
            this.f13572k = i16;
            bArr[i15] = (byte) (((j10 >>> 21) & 127) | 128);
            int i17 = i10 - 7;
            this.f13572k = i17;
            bArr[i16] = (byte) (((j10 >>> 14) & 127) | 128);
            int i18 = i10 - 8;
            this.f13572k = i18;
            bArr[i17] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f13572k = i10 - 9;
            bArr[i18] = (byte) ((j10 & 127) | 128);
        }

        private void g0(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            this.f13572k = i10 - 1;
            bArr[i10] = (byte) j10;
        }

        private void h0(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            int i11 = i10 - 1;
            this.f13572k = i11;
            bArr[i10] = (byte) (j10 >>> 42);
            int i12 = i10 - 2;
            this.f13572k = i12;
            bArr[i11] = (byte) (((j10 >>> 35) & 127) | 128);
            int i13 = i10 - 3;
            this.f13572k = i13;
            bArr[i12] = (byte) (((j10 >>> 28) & 127) | 128);
            int i14 = i10 - 4;
            this.f13572k = i14;
            bArr[i13] = (byte) (((j10 >>> 21) & 127) | 128);
            int i15 = i10 - 5;
            this.f13572k = i15;
            bArr[i14] = (byte) (((j10 >>> 14) & 127) | 128);
            int i16 = i10 - 6;
            this.f13572k = i16;
            bArr[i15] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f13572k = i10 - 7;
            bArr[i16] = (byte) ((j10 & 127) | 128);
        }

        private void i0(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            int i11 = i10 - 1;
            this.f13572k = i11;
            bArr[i10] = (byte) (j10 >>> 35);
            int i12 = i10 - 2;
            this.f13572k = i12;
            bArr[i11] = (byte) (((j10 >>> 28) & 127) | 128);
            int i13 = i10 - 3;
            this.f13572k = i13;
            bArr[i12] = (byte) (((j10 >>> 21) & 127) | 128);
            int i14 = i10 - 4;
            this.f13572k = i14;
            bArr[i13] = (byte) (((j10 >>> 14) & 127) | 128);
            int i15 = i10 - 5;
            this.f13572k = i15;
            bArr[i14] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f13572k = i10 - 6;
            bArr[i15] = (byte) ((j10 & 127) | 128);
        }

        private void j0(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            int i11 = i10 - 1;
            this.f13572k = i11;
            bArr[i10] = (byte) (j10 >>> 63);
            int i12 = i10 - 2;
            this.f13572k = i12;
            bArr[i11] = (byte) (((j10 >>> 56) & 127) | 128);
            int i13 = i10 - 3;
            this.f13572k = i13;
            bArr[i12] = (byte) (((j10 >>> 49) & 127) | 128);
            int i14 = i10 - 4;
            this.f13572k = i14;
            bArr[i13] = (byte) (((j10 >>> 42) & 127) | 128);
            int i15 = i10 - 5;
            this.f13572k = i15;
            bArr[i14] = (byte) (((j10 >>> 35) & 127) | 128);
            int i16 = i10 - 6;
            this.f13572k = i16;
            bArr[i15] = (byte) (((j10 >>> 28) & 127) | 128);
            int i17 = i10 - 7;
            this.f13572k = i17;
            bArr[i16] = (byte) (((j10 >>> 21) & 127) | 128);
            int i18 = i10 - 8;
            this.f13572k = i18;
            bArr[i17] = (byte) (((j10 >>> 14) & 127) | 128);
            int i19 = i10 - 9;
            this.f13572k = i19;
            bArr[i18] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f13572k = i10 - 10;
            bArr[i19] = (byte) ((j10 & 127) | 128);
        }

        private void k0(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            int i11 = i10 - 1;
            this.f13572k = i11;
            bArr[i10] = (byte) (((int) j10) >>> 14);
            int i12 = i10 - 2;
            this.f13572k = i12;
            bArr[i11] = (byte) (((j10 >>> 7) & 127) | 128);
            this.f13572k = i10 - 3;
            bArr[i12] = (byte) ((j10 & 127) | 128);
        }

        private void l0(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            int i11 = i10 - 1;
            this.f13572k = i11;
            bArr[i10] = (byte) (j10 >>> 7);
            this.f13572k = i10 - 2;
            bArr[i11] = (byte) ((((int) j10) & 127) | 128);
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void B(int i10) {
            if (i10 >= 0) {
                Q(i10);
            } else {
                R(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void G(int i10) {
            Q(CodedOutputStream.encodeZigZag32(i10));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void J(long j10) {
            R(CodedOutputStream.encodeZigZag64(j10));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void Q(int i10) {
            if ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                Z(i10);
                return;
            }
            if ((i10 & (-16384)) == 0) {
                b0(i10);
                return;
            }
            if (((-2097152) & i10) == 0) {
                a0(i10);
            } else if (((-268435456) & i10) == 0) {
                Y(i10);
            } else {
                X(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void R(long j10) {
            switch (BinaryWriter.b(j10)) {
                case 1:
                    g0(j10);
                    break;
                case 2:
                    l0(j10);
                    break;
                case 3:
                    k0(j10);
                    break;
                case 4:
                    e0(j10);
                    break;
                case 5:
                    d0(j10);
                    break;
                case 6:
                    i0(j10);
                    break;
                case 7:
                    h0(j10);
                    break;
                case 8:
                    c0(j10);
                    break;
                case 9:
                    f0(j10);
                    break;
                case 10:
                    j0(j10);
                    break;
            }
        }

        int S() {
            return this.f13571j - this.f13572k;
        }

        void W(String str) {
            int i10;
            int i11;
            int i12;
            char cCharAt;
            n(str.length());
            int length = str.length() - 1;
            this.f13572k -= length;
            while (length >= 0 && (cCharAt = str.charAt(length)) < 128) {
                this.f13567f[this.f13572k + length] = (byte) cCharAt;
                length--;
            }
            if (length == -1) {
                this.f13572k--;
                return;
            }
            this.f13572k += length;
            while (length >= 0) {
                char cCharAt2 = str.charAt(length);
                if (cCharAt2 < 128 && (i12 = this.f13572k) > this.f13570i) {
                    byte[] bArr = this.f13567f;
                    this.f13572k = i12 - 1;
                    bArr[i12] = (byte) cCharAt2;
                } else if (cCharAt2 < 2048 && (i11 = this.f13572k) > this.f13568g) {
                    byte[] bArr2 = this.f13567f;
                    int i13 = i11 - 1;
                    this.f13572k = i13;
                    bArr2[i11] = (byte) ((cCharAt2 & '?') | 128);
                    this.f13572k = i11 - 2;
                    bArr2[i13] = (byte) ((cCharAt2 >>> 6) | 960);
                } else if ((cCharAt2 < 55296 || 57343 < cCharAt2) && (i10 = this.f13572k) > this.f13568g + 1) {
                    byte[] bArr3 = this.f13567f;
                    int i14 = i10 - 1;
                    this.f13572k = i14;
                    bArr3[i10] = (byte) ((cCharAt2 & '?') | 128);
                    int i15 = i10 - 2;
                    this.f13572k = i15;
                    bArr3[i14] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                    this.f13572k = i10 - 3;
                    bArr3[i15] = (byte) ((cCharAt2 >>> '\f') | 480);
                } else {
                    if (this.f13572k > this.f13568g + 2) {
                        if (length != 0) {
                            char cCharAt3 = str.charAt(length - 1);
                            if (Character.isSurrogatePair(cCharAt3, cCharAt2)) {
                                length--;
                                int codePoint = Character.toCodePoint(cCharAt3, cCharAt2);
                                byte[] bArr4 = this.f13567f;
                                int i16 = this.f13572k;
                                int i17 = i16 - 1;
                                this.f13572k = i17;
                                bArr4[i16] = (byte) ((codePoint & 63) | 128);
                                int i18 = i16 - 2;
                                this.f13572k = i18;
                                bArr4[i17] = (byte) (((codePoint >>> 6) & 63) | 128);
                                int i19 = i16 - 3;
                                this.f13572k = i19;
                                bArr4[i18] = (byte) (((codePoint >>> 12) & 63) | 128);
                                this.f13572k = i16 - 4;
                                bArr4[i19] = (byte) ((codePoint >>> 18) | 240);
                            }
                        }
                        throw new Utf8.UnpairedSurrogateException(length - 1, length);
                    }
                    n(length);
                    length++;
                }
                length--;
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void c() {
            if (this.f13566e != null) {
                this.f13561d += S();
                AllocatedBuffer allocatedBuffer = this.f13566e;
                allocatedBuffer.position((this.f13572k - allocatedBuffer.arrayOffset()) + 1);
                this.f13566e = null;
                this.f13572k = 0;
                this.f13571j = 0;
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.f13561d + S();
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void n(int i10) {
            if (spaceLeft() < i10) {
                U(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void o(boolean z10) {
            write(z10 ? (byte) 1 : (byte) 0);
        }

        int spaceLeft() {
            return this.f13572k - this.f13570i;
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void t(int i10) {
            byte[] bArr = this.f13567f;
            int i11 = this.f13572k;
            int i12 = i11 - 1;
            this.f13572k = i12;
            bArr[i11] = (byte) ((i10 >> 24) & 255);
            int i13 = i11 - 2;
            this.f13572k = i13;
            bArr[i12] = (byte) ((i10 >> 16) & 255);
            int i14 = i11 - 3;
            this.f13572k = i14;
            bArr[i13] = (byte) ((i10 >> 8) & 255);
            this.f13572k = i11 - 4;
            bArr[i14] = (byte) (i10 & 255);
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void w(long j10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            int i11 = i10 - 1;
            this.f13572k = i11;
            bArr[i10] = (byte) (((int) (j10 >> 56)) & 255);
            int i12 = i10 - 2;
            this.f13572k = i12;
            bArr[i11] = (byte) (((int) (j10 >> 48)) & 255);
            int i13 = i10 - 3;
            this.f13572k = i13;
            bArr[i12] = (byte) (((int) (j10 >> 40)) & 255);
            int i14 = i10 - 4;
            this.f13572k = i14;
            bArr[i13] = (byte) (((int) (j10 >> 32)) & 255);
            int i15 = i10 - 5;
            this.f13572k = i15;
            bArr[i14] = (byte) (((int) (j10 >> 24)) & 255);
            int i16 = i10 - 6;
            this.f13572k = i16;
            bArr[i15] = (byte) (((int) (j10 >> 16)) & 255);
            int i17 = i10 - 7;
            this.f13572k = i17;
            bArr[i16] = (byte) (((int) (j10 >> 8)) & 255);
            this.f13572k = i10 - 8;
            bArr[i17] = (byte) (((int) j10) & 255);
        }

        @Override // com.explorestack.protobuf.j
        public void write(byte b10) {
            byte[] bArr = this.f13567f;
            int i10 = this.f13572k;
            this.f13572k = i10 - 1;
            bArr[i10] = b10;
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeBool(int i10, boolean z10) throws IOException {
            n(6);
            write(z10 ? (byte) 1 : (byte) 0);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeBytes(int i10, ByteString byteString) throws IOException {
            try {
                byteString.writeToReverse(this);
                n(10);
                Q(byteString.size());
                writeTag(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeEndGroup(int i10) {
            writeTag(i10, 4);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeFixed32(int i10, int i11) throws IOException {
            n(9);
            t(i11);
            writeTag(i10, 5);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeFixed64(int i10, long j10) throws IOException {
            n(13);
            w(j10);
            writeTag(i10, 1);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeGroup(int i10, Object obj) throws IOException {
            writeTag(i10, 4);
            Protobuf.getInstance().writeTo(obj, this);
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeInt32(int i10, int i11) throws IOException {
            n(15);
            B(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.j
        public void writeLazy(byte[] bArr, int i10, int i11) {
            if (spaceLeft() < i11) {
                this.f13561d += i11;
                this.f13560c.addFirst(AllocatedBuffer.wrap(bArr, i10, i11));
                T();
            } else {
                int i12 = this.f13572k - i11;
                this.f13572k = i12;
                System.arraycopy(bArr, i10, this.f13567f, i12 + 1, i11);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeMessage(int i10, Object obj) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.getInstance().writeTo(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeSInt32(int i10, int i11) throws IOException {
            n(10);
            G(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeSInt64(int i10, long j10) throws IOException {
            n(15);
            J(j10);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeStartGroup(int i10) {
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeString(int i10, String str) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            W(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void writeTag(int i10, int i11) {
            Q(WireFormat.a(i10, i11));
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeUInt32(int i10, int i11) throws IOException {
            n(10);
            Q(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeUInt64(int i10, long j10) throws IOException {
            n(15);
            R(j10);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.j
        public void write(byte[] bArr, int i10, int i11) {
            if (spaceLeft() < i11) {
                U(i11);
            }
            int i12 = this.f13572k - i11;
            this.f13572k = i12;
            System.arraycopy(bArr, i10, this.f13567f, i12 + 1, i11);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeGroup(int i10, Object obj, h1 h1Var) throws IOException {
            writeTag(i10, 4);
            h1Var.writeTo(obj, this);
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.j
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                U(iRemaining);
            }
            int i10 = this.f13572k - iRemaining;
            this.f13572k = i10;
            byteBuffer.get(this.f13567f, i10 + 1, iRemaining);
        }

        @Override // com.explorestack.protobuf.j
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.f13561d += iRemaining;
                this.f13560c.addFirst(AllocatedBuffer.wrap(byteBuffer));
                T();
            }
            int i10 = this.f13572k - iRemaining;
            this.f13572k = i10;
            byteBuffer.get(this.f13567f, i10 + 1, iRemaining);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeMessage(int i10, Object obj, h1 h1Var) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            h1Var.writeTo(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }
    }

    private static final class d extends BinaryWriter {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private ByteBuffer f13573e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f13574f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f13575g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f13576h;

        d(BufferAllocator bufferAllocator, int i10) {
            super(bufferAllocator, i10, null);
            W();
        }

        private int T() {
            return (int) (this.f13576h - this.f13574f);
        }

        private int U() {
            return (int) (this.f13575g - this.f13576h);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean V() {
            return y1.L();
        }

        private void W() {
            Y(f());
        }

        private void X(int i10) {
            Y(g(i10));
        }

        private void Y(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.hasNioBuffer()) {
                throw new RuntimeException("Allocated buffer does not have NIO buffer");
            }
            ByteBuffer byteBufferNioBuffer = allocatedBuffer.nioBuffer();
            if (!byteBufferNioBuffer.isDirect()) {
                throw new RuntimeException("Allocator returned non-direct buffer");
            }
            c();
            this.f13560c.addFirst(allocatedBuffer);
            this.f13573e = byteBufferNioBuffer;
            byteBufferNioBuffer.limit(byteBufferNioBuffer.capacity());
            this.f13573e.position(0);
            long jK = y1.k(this.f13573e);
            this.f13574f = jK;
            long jLimit = jK + ((long) (this.f13573e.limit() - 1));
            this.f13575g = jLimit;
            this.f13576h = jLimit;
        }

        private void a0(int i10) {
            long j10 = this.f13576h;
            this.f13576h = j10 - 1;
            y1.R(j10, (byte) (i10 >>> 28));
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (((i10 >>> 21) & 127) | 128));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((i10 >>> 14) & 127) | 128));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) (((i10 >>> 7) & 127) | 128));
            long j14 = this.f13576h;
            this.f13576h = j14 - 1;
            y1.R(j14, (byte) ((i10 & 127) | 128));
        }

        private void b0(int i10) {
            long j10 = this.f13576h;
            this.f13576h = j10 - 1;
            y1.R(j10, (byte) (i10 >>> 21));
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (((i10 >>> 14) & 127) | 128));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((i10 >>> 7) & 127) | 128));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) ((i10 & 127) | 128));
        }

        private void c0(int i10) {
            long j10 = this.f13576h;
            this.f13576h = j10 - 1;
            y1.R(j10, (byte) i10);
        }

        private void d0(int i10) {
            long j10 = this.f13576h;
            this.f13576h = j10 - 1;
            y1.R(j10, (byte) (i10 >>> 14));
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (((i10 >>> 7) & 127) | 128));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) ((i10 & 127) | 128));
        }

        private void e0(int i10) {
            long j10 = this.f13576h;
            this.f13576h = j10 - 1;
            y1.R(j10, (byte) (i10 >>> 7));
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) ((i10 & 127) | 128));
        }

        private void f0(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (j10 >>> 49));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((j10 >>> 42) & 127) | 128));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) (((j10 >>> 35) & 127) | 128));
            long j14 = this.f13576h;
            this.f13576h = j14 - 1;
            y1.R(j14, (byte) (((j10 >>> 28) & 127) | 128));
            long j15 = this.f13576h;
            this.f13576h = j15 - 1;
            y1.R(j15, (byte) (((j10 >>> 21) & 127) | 128));
            long j16 = this.f13576h;
            this.f13576h = j16 - 1;
            y1.R(j16, (byte) (((j10 >>> 14) & 127) | 128));
            long j17 = this.f13576h;
            this.f13576h = j17 - 1;
            y1.R(j17, (byte) (((j10 >>> 7) & 127) | 128));
            long j18 = this.f13576h;
            this.f13576h = j18 - 1;
            y1.R(j18, (byte) ((j10 & 127) | 128));
        }

        private void g0(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (j10 >>> 28));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((j10 >>> 21) & 127) | 128));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) (((j10 >>> 14) & 127) | 128));
            long j14 = this.f13576h;
            this.f13576h = j14 - 1;
            y1.R(j14, (byte) (((j10 >>> 7) & 127) | 128));
            long j15 = this.f13576h;
            this.f13576h = j15 - 1;
            y1.R(j15, (byte) ((j10 & 127) | 128));
        }

        private void h0(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (j10 >>> 21));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((j10 >>> 14) & 127) | 128));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) (((j10 >>> 7) & 127) | 128));
            long j14 = this.f13576h;
            this.f13576h = j14 - 1;
            y1.R(j14, (byte) ((j10 & 127) | 128));
        }

        private void i0(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (j10 >>> 56));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((j10 >>> 49) & 127) | 128));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) (((j10 >>> 42) & 127) | 128));
            long j14 = this.f13576h;
            this.f13576h = j14 - 1;
            y1.R(j14, (byte) (((j10 >>> 35) & 127) | 128));
            long j15 = this.f13576h;
            this.f13576h = j15 - 1;
            y1.R(j15, (byte) (((j10 >>> 28) & 127) | 128));
            long j16 = this.f13576h;
            this.f13576h = j16 - 1;
            y1.R(j16, (byte) (((j10 >>> 21) & 127) | 128));
            long j17 = this.f13576h;
            this.f13576h = j17 - 1;
            y1.R(j17, (byte) (((j10 >>> 14) & 127) | 128));
            long j18 = this.f13576h;
            this.f13576h = j18 - 1;
            y1.R(j18, (byte) (((j10 >>> 7) & 127) | 128));
            long j19 = this.f13576h;
            this.f13576h = j19 - 1;
            y1.R(j19, (byte) ((j10 & 127) | 128));
        }

        private void j0(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) j10);
        }

        private void k0(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (j10 >>> 42));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((j10 >>> 35) & 127) | 128));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) (((j10 >>> 28) & 127) | 128));
            long j14 = this.f13576h;
            this.f13576h = j14 - 1;
            y1.R(j14, (byte) (((j10 >>> 21) & 127) | 128));
            long j15 = this.f13576h;
            this.f13576h = j15 - 1;
            y1.R(j15, (byte) (((j10 >>> 14) & 127) | 128));
            long j16 = this.f13576h;
            this.f13576h = j16 - 1;
            y1.R(j16, (byte) (((j10 >>> 7) & 127) | 128));
            long j17 = this.f13576h;
            this.f13576h = j17 - 1;
            y1.R(j17, (byte) ((j10 & 127) | 128));
        }

        private void l0(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (j10 >>> 35));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((j10 >>> 28) & 127) | 128));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) (((j10 >>> 21) & 127) | 128));
            long j14 = this.f13576h;
            this.f13576h = j14 - 1;
            y1.R(j14, (byte) (((j10 >>> 14) & 127) | 128));
            long j15 = this.f13576h;
            this.f13576h = j15 - 1;
            y1.R(j15, (byte) (((j10 >>> 7) & 127) | 128));
            long j16 = this.f13576h;
            this.f13576h = j16 - 1;
            y1.R(j16, (byte) ((j10 & 127) | 128));
        }

        private void m0(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (j10 >>> 63));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((j10 >>> 56) & 127) | 128));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) (((j10 >>> 49) & 127) | 128));
            long j14 = this.f13576h;
            this.f13576h = j14 - 1;
            y1.R(j14, (byte) (((j10 >>> 42) & 127) | 128));
            long j15 = this.f13576h;
            this.f13576h = j15 - 1;
            y1.R(j15, (byte) (((j10 >>> 35) & 127) | 128));
            long j16 = this.f13576h;
            this.f13576h = j16 - 1;
            y1.R(j16, (byte) (((j10 >>> 28) & 127) | 128));
            long j17 = this.f13576h;
            this.f13576h = j17 - 1;
            y1.R(j17, (byte) (((j10 >>> 21) & 127) | 128));
            long j18 = this.f13576h;
            this.f13576h = j18 - 1;
            y1.R(j18, (byte) (((j10 >>> 14) & 127) | 128));
            long j19 = this.f13576h;
            this.f13576h = j19 - 1;
            y1.R(j19, (byte) (((j10 >>> 7) & 127) | 128));
            long j20 = this.f13576h;
            this.f13576h = j20 - 1;
            y1.R(j20, (byte) ((j10 & 127) | 128));
        }

        private void n0(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (((int) j10) >>> 14));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((j10 >>> 7) & 127) | 128));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) ((j10 & 127) | 128));
        }

        private void o0(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (j10 >>> 7));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) ((((int) j10) & 127) | 128));
        }

        private int spaceLeft() {
            return T() + 1;
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void B(int i10) {
            if (i10 >= 0) {
                Q(i10);
            } else {
                R(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void G(int i10) {
            Q(CodedOutputStream.encodeZigZag32(i10));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void J(long j10) {
            R(CodedOutputStream.encodeZigZag64(j10));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void Q(int i10) {
            if ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                c0(i10);
                return;
            }
            if ((i10 & (-16384)) == 0) {
                e0(i10);
                return;
            }
            if (((-2097152) & i10) == 0) {
                d0(i10);
            } else if (((-268435456) & i10) == 0) {
                b0(i10);
            } else {
                a0(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void R(long j10) {
            switch (BinaryWriter.b(j10)) {
                case 1:
                    j0(j10);
                    break;
                case 2:
                    o0(j10);
                    break;
                case 3:
                    n0(j10);
                    break;
                case 4:
                    h0(j10);
                    break;
                case 5:
                    g0(j10);
                    break;
                case 6:
                    l0(j10);
                    break;
                case 7:
                    k0(j10);
                    break;
                case 8:
                    f0(j10);
                    break;
                case 9:
                    i0(j10);
                    break;
                case 10:
                    m0(j10);
                    break;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void Z(java.lang.String r13) {
            /*
                Method dump skipped, instruction units count: 273
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.BinaryWriter.d.Z(java.lang.String):void");
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void c() {
            if (this.f13573e != null) {
                this.f13561d += U();
                this.f13573e.position(T() + 1);
                this.f13573e = null;
                this.f13576h = 0L;
                this.f13575g = 0L;
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.f13561d + U();
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void n(int i10) {
            if (spaceLeft() < i10) {
                X(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void o(boolean z10) {
            write(z10 ? (byte) 1 : (byte) 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void t(int i10) {
            long j10 = this.f13576h;
            this.f13576h = j10 - 1;
            y1.R(j10, (byte) ((i10 >> 24) & 255));
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) ((i10 >> 16) & 255));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) ((i10 >> 8) & 255));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) (i10 & 255));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void w(long j10) {
            long j11 = this.f13576h;
            this.f13576h = j11 - 1;
            y1.R(j11, (byte) (((int) (j10 >> 56)) & 255));
            long j12 = this.f13576h;
            this.f13576h = j12 - 1;
            y1.R(j12, (byte) (((int) (j10 >> 48)) & 255));
            long j13 = this.f13576h;
            this.f13576h = j13 - 1;
            y1.R(j13, (byte) (((int) (j10 >> 40)) & 255));
            long j14 = this.f13576h;
            this.f13576h = j14 - 1;
            y1.R(j14, (byte) (((int) (j10 >> 32)) & 255));
            long j15 = this.f13576h;
            this.f13576h = j15 - 1;
            y1.R(j15, (byte) (((int) (j10 >> 24)) & 255));
            long j16 = this.f13576h;
            this.f13576h = j16 - 1;
            y1.R(j16, (byte) (((int) (j10 >> 16)) & 255));
            long j17 = this.f13576h;
            this.f13576h = j17 - 1;
            y1.R(j17, (byte) (((int) (j10 >> 8)) & 255));
            long j18 = this.f13576h;
            this.f13576h = j18 - 1;
            y1.R(j18, (byte) (((int) j10) & 255));
        }

        @Override // com.explorestack.protobuf.j
        public void write(byte b10) {
            long j10 = this.f13576h;
            this.f13576h = j10 - 1;
            y1.R(j10, b10);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeBool(int i10, boolean z10) {
            n(6);
            write(z10 ? (byte) 1 : (byte) 0);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeBytes(int i10, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                n(10);
                Q(byteString.size());
                writeTag(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeEndGroup(int i10) {
            writeTag(i10, 4);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeFixed32(int i10, int i11) {
            n(9);
            t(i11);
            writeTag(i10, 5);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeFixed64(int i10, long j10) {
            n(13);
            w(j10);
            writeTag(i10, 1);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeGroup(int i10, Object obj) throws IOException {
            writeTag(i10, 4);
            Protobuf.getInstance().writeTo(obj, this);
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeInt32(int i10, int i11) {
            n(15);
            B(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.j
        public void writeLazy(byte[] bArr, int i10, int i11) {
            if (spaceLeft() < i11) {
                this.f13561d += i11;
                this.f13560c.addFirst(AllocatedBuffer.wrap(bArr, i10, i11));
                W();
            } else {
                this.f13576h -= (long) i11;
                this.f13573e.position(T() + 1);
                this.f13573e.put(bArr, i10, i11);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeMessage(int i10, Object obj) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.getInstance().writeTo(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeSInt32(int i10, int i11) {
            n(10);
            G(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeSInt64(int i10, long j10) {
            n(15);
            J(j10);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeStartGroup(int i10) {
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeString(int i10, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            Z(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void writeTag(int i10, int i11) {
            Q(WireFormat.a(i10, i11));
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeUInt32(int i10, int i11) {
            n(10);
            Q(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeUInt64(int i10, long j10) {
            n(15);
            R(j10);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.j
        public void write(byte[] bArr, int i10, int i11) {
            if (spaceLeft() < i11) {
                X(i11);
            }
            this.f13576h -= (long) i11;
            this.f13573e.position(T() + 1);
            this.f13573e.put(bArr, i10, i11);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeGroup(int i10, Object obj, h1 h1Var) throws IOException {
            writeTag(i10, 4);
            h1Var.writeTo(obj, this);
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.j
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                X(iRemaining);
            }
            this.f13576h -= (long) iRemaining;
            this.f13573e.position(T() + 1);
            this.f13573e.put(byteBuffer);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeMessage(int i10, Object obj, h1 h1Var) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            h1Var.writeTo(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.j
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.f13561d += iRemaining;
                this.f13560c.addFirst(AllocatedBuffer.wrap(byteBuffer));
                W();
            } else {
                this.f13576h -= (long) iRemaining;
                this.f13573e.position(T() + 1);
                this.f13573e.put(byteBuffer);
            }
        }
    }

    private static final class e extends BinaryWriter {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private AllocatedBuffer f13577e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private byte[] f13578f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f13579g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f13580h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f13581i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f13582j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f13583k;

        e(BufferAllocator bufferAllocator, int i10) {
            super(bufferAllocator, i10, null);
            V();
        }

        private int S() {
            return (int) this.f13583k;
        }

        static boolean U() {
            return y1.K();
        }

        private void V() {
            X(h());
        }

        private void W(int i10) {
            X(i(i10));
        }

        private void X(AllocatedBuffer allocatedBuffer) {
            if (!allocatedBuffer.hasArray()) {
                throw new RuntimeException("Allocator returned non-heap buffer");
            }
            c();
            this.f13560c.addFirst(allocatedBuffer);
            this.f13577e = allocatedBuffer;
            this.f13578f = allocatedBuffer.array();
            int iArrayOffset = allocatedBuffer.arrayOffset();
            this.f13580h = allocatedBuffer.limit() + iArrayOffset;
            long jPosition = iArrayOffset + allocatedBuffer.position();
            this.f13579g = jPosition;
            this.f13581i = jPosition - 1;
            long j10 = this.f13580h - 1;
            this.f13582j = j10;
            this.f13583k = j10;
        }

        private void Z(int i10) {
            byte[] bArr = this.f13578f;
            long j10 = this.f13583k;
            this.f13583k = j10 - 1;
            y1.S(bArr, j10, (byte) (i10 >>> 28));
            byte[] bArr2 = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr2, j11, (byte) (((i10 >>> 21) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr3, j12, (byte) (((i10 >>> 14) & 127) | 128));
            byte[] bArr4 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr4, j13, (byte) (((i10 >>> 7) & 127) | 128));
            byte[] bArr5 = this.f13578f;
            long j14 = this.f13583k;
            this.f13583k = j14 - 1;
            y1.S(bArr5, j14, (byte) ((i10 & 127) | 128));
        }

        private void a0(int i10) {
            byte[] bArr = this.f13578f;
            long j10 = this.f13583k;
            this.f13583k = j10 - 1;
            y1.S(bArr, j10, (byte) (i10 >>> 21));
            byte[] bArr2 = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr2, j11, (byte) (((i10 >>> 14) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr3, j12, (byte) (((i10 >>> 7) & 127) | 128));
            byte[] bArr4 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr4, j13, (byte) ((i10 & 127) | 128));
        }

        private void b0(int i10) {
            byte[] bArr = this.f13578f;
            long j10 = this.f13583k;
            this.f13583k = j10 - 1;
            y1.S(bArr, j10, (byte) i10);
        }

        private void c0(int i10) {
            byte[] bArr = this.f13578f;
            long j10 = this.f13583k;
            this.f13583k = j10 - 1;
            y1.S(bArr, j10, (byte) (i10 >>> 14));
            byte[] bArr2 = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr2, j11, (byte) (((i10 >>> 7) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr3, j12, (byte) ((i10 & 127) | 128));
        }

        private void d0(int i10) {
            byte[] bArr = this.f13578f;
            long j10 = this.f13583k;
            this.f13583k = j10 - 1;
            y1.S(bArr, j10, (byte) (i10 >>> 7));
            byte[] bArr2 = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr2, j11, (byte) ((i10 & 127) | 128));
        }

        private void e0(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) (j10 >>> 49));
            byte[] bArr2 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr2, j12, (byte) (((j10 >>> 42) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr3, j13, (byte) (((j10 >>> 35) & 127) | 128));
            byte[] bArr4 = this.f13578f;
            long j14 = this.f13583k;
            this.f13583k = j14 - 1;
            y1.S(bArr4, j14, (byte) (((j10 >>> 28) & 127) | 128));
            byte[] bArr5 = this.f13578f;
            long j15 = this.f13583k;
            this.f13583k = j15 - 1;
            y1.S(bArr5, j15, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr6 = this.f13578f;
            long j16 = this.f13583k;
            this.f13583k = j16 - 1;
            y1.S(bArr6, j16, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr7 = this.f13578f;
            long j17 = this.f13583k;
            this.f13583k = j17 - 1;
            y1.S(bArr7, j17, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr8 = this.f13578f;
            long j18 = this.f13583k;
            this.f13583k = j18 - 1;
            y1.S(bArr8, j18, (byte) ((j10 & 127) | 128));
        }

        private void f0(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) (j10 >>> 28));
            byte[] bArr2 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr2, j12, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr3, j13, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr4 = this.f13578f;
            long j14 = this.f13583k;
            this.f13583k = j14 - 1;
            y1.S(bArr4, j14, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr5 = this.f13578f;
            long j15 = this.f13583k;
            this.f13583k = j15 - 1;
            y1.S(bArr5, j15, (byte) ((j10 & 127) | 128));
        }

        private void g0(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) (j10 >>> 21));
            byte[] bArr2 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr2, j12, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr3, j13, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr4 = this.f13578f;
            long j14 = this.f13583k;
            this.f13583k = j14 - 1;
            y1.S(bArr4, j14, (byte) ((j10 & 127) | 128));
        }

        private void h0(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) (j10 >>> 56));
            byte[] bArr2 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr2, j12, (byte) (((j10 >>> 49) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr3, j13, (byte) (((j10 >>> 42) & 127) | 128));
            byte[] bArr4 = this.f13578f;
            long j14 = this.f13583k;
            this.f13583k = j14 - 1;
            y1.S(bArr4, j14, (byte) (((j10 >>> 35) & 127) | 128));
            byte[] bArr5 = this.f13578f;
            long j15 = this.f13583k;
            this.f13583k = j15 - 1;
            y1.S(bArr5, j15, (byte) (((j10 >>> 28) & 127) | 128));
            byte[] bArr6 = this.f13578f;
            long j16 = this.f13583k;
            this.f13583k = j16 - 1;
            y1.S(bArr6, j16, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr7 = this.f13578f;
            long j17 = this.f13583k;
            this.f13583k = j17 - 1;
            y1.S(bArr7, j17, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr8 = this.f13578f;
            long j18 = this.f13583k;
            this.f13583k = j18 - 1;
            y1.S(bArr8, j18, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr9 = this.f13578f;
            long j19 = this.f13583k;
            this.f13583k = j19 - 1;
            y1.S(bArr9, j19, (byte) ((j10 & 127) | 128));
        }

        private void i0(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) j10);
        }

        private void j0(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) (j10 >>> 42));
            byte[] bArr2 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr2, j12, (byte) (((j10 >>> 35) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr3, j13, (byte) (((j10 >>> 28) & 127) | 128));
            byte[] bArr4 = this.f13578f;
            long j14 = this.f13583k;
            this.f13583k = j14 - 1;
            y1.S(bArr4, j14, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr5 = this.f13578f;
            long j15 = this.f13583k;
            this.f13583k = j15 - 1;
            y1.S(bArr5, j15, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr6 = this.f13578f;
            long j16 = this.f13583k;
            this.f13583k = j16 - 1;
            y1.S(bArr6, j16, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr7 = this.f13578f;
            long j17 = this.f13583k;
            this.f13583k = j17 - 1;
            y1.S(bArr7, j17, (byte) ((j10 & 127) | 128));
        }

        private void k0(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) (j10 >>> 35));
            byte[] bArr2 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr2, j12, (byte) (((j10 >>> 28) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr3, j13, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr4 = this.f13578f;
            long j14 = this.f13583k;
            this.f13583k = j14 - 1;
            y1.S(bArr4, j14, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr5 = this.f13578f;
            long j15 = this.f13583k;
            this.f13583k = j15 - 1;
            y1.S(bArr5, j15, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr6 = this.f13578f;
            long j16 = this.f13583k;
            this.f13583k = j16 - 1;
            y1.S(bArr6, j16, (byte) ((j10 & 127) | 128));
        }

        private void l0(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) (j10 >>> 63));
            byte[] bArr2 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr2, j12, (byte) (((j10 >>> 56) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr3, j13, (byte) (((j10 >>> 49) & 127) | 128));
            byte[] bArr4 = this.f13578f;
            long j14 = this.f13583k;
            this.f13583k = j14 - 1;
            y1.S(bArr4, j14, (byte) (((j10 >>> 42) & 127) | 128));
            byte[] bArr5 = this.f13578f;
            long j15 = this.f13583k;
            this.f13583k = j15 - 1;
            y1.S(bArr5, j15, (byte) (((j10 >>> 35) & 127) | 128));
            byte[] bArr6 = this.f13578f;
            long j16 = this.f13583k;
            this.f13583k = j16 - 1;
            y1.S(bArr6, j16, (byte) (((j10 >>> 28) & 127) | 128));
            byte[] bArr7 = this.f13578f;
            long j17 = this.f13583k;
            this.f13583k = j17 - 1;
            y1.S(bArr7, j17, (byte) (((j10 >>> 21) & 127) | 128));
            byte[] bArr8 = this.f13578f;
            long j18 = this.f13583k;
            this.f13583k = j18 - 1;
            y1.S(bArr8, j18, (byte) (((j10 >>> 14) & 127) | 128));
            byte[] bArr9 = this.f13578f;
            long j19 = this.f13583k;
            this.f13583k = j19 - 1;
            y1.S(bArr9, j19, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr10 = this.f13578f;
            long j20 = this.f13583k;
            this.f13583k = j20 - 1;
            y1.S(bArr10, j20, (byte) ((j10 & 127) | 128));
        }

        private void m0(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) (((int) j10) >>> 14));
            byte[] bArr2 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr2, j12, (byte) (((j10 >>> 7) & 127) | 128));
            byte[] bArr3 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr3, j13, (byte) ((j10 & 127) | 128));
        }

        private void n0(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) (j10 >>> 7));
            byte[] bArr2 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr2, j12, (byte) ((((int) j10) & 127) | 128));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void B(int i10) {
            if (i10 >= 0) {
                Q(i10);
            } else {
                R(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void G(int i10) {
            Q(CodedOutputStream.encodeZigZag32(i10));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void J(long j10) {
            R(CodedOutputStream.encodeZigZag64(j10));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void Q(int i10) {
            if ((i10 & WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT) == 0) {
                b0(i10);
                return;
            }
            if ((i10 & (-16384)) == 0) {
                d0(i10);
                return;
            }
            if (((-2097152) & i10) == 0) {
                c0(i10);
            } else if (((-268435456) & i10) == 0) {
                a0(i10);
            } else {
                Z(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void R(long j10) {
            switch (BinaryWriter.b(j10)) {
                case 1:
                    i0(j10);
                    break;
                case 2:
                    n0(j10);
                    break;
                case 3:
                    m0(j10);
                    break;
                case 4:
                    g0(j10);
                    break;
                case 5:
                    f0(j10);
                    break;
                case 6:
                    k0(j10);
                    break;
                case 7:
                    j0(j10);
                    break;
                case 8:
                    e0(j10);
                    break;
                case 9:
                    h0(j10);
                    break;
                case 10:
                    l0(j10);
                    break;
            }
        }

        int T() {
            return (int) (this.f13582j - this.f13583k);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0073  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00b5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void Y(java.lang.String r13) {
            /*
                Method dump skipped, instruction units count: 295
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.BinaryWriter.e.Y(java.lang.String):void");
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void c() {
            if (this.f13577e != null) {
                this.f13561d += T();
                this.f13577e.position((S() - this.f13577e.arrayOffset()) + 1);
                this.f13577e = null;
                this.f13583k = 0L;
                this.f13582j = 0L;
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        public int getTotalBytesWritten() {
            return this.f13561d + T();
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void n(int i10) {
            if (spaceLeft() < i10) {
                W(i10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void o(boolean z10) {
            write(z10 ? (byte) 1 : (byte) 0);
        }

        int spaceLeft() {
            return (int) (this.f13583k - this.f13581i);
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void t(int i10) {
            byte[] bArr = this.f13578f;
            long j10 = this.f13583k;
            this.f13583k = j10 - 1;
            y1.S(bArr, j10, (byte) ((i10 >> 24) & 255));
            byte[] bArr2 = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr2, j11, (byte) ((i10 >> 16) & 255));
            byte[] bArr3 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr3, j12, (byte) ((i10 >> 8) & 255));
            byte[] bArr4 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr4, j13, (byte) (i10 & 255));
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void w(long j10) {
            byte[] bArr = this.f13578f;
            long j11 = this.f13583k;
            this.f13583k = j11 - 1;
            y1.S(bArr, j11, (byte) (((int) (j10 >> 56)) & 255));
            byte[] bArr2 = this.f13578f;
            long j12 = this.f13583k;
            this.f13583k = j12 - 1;
            y1.S(bArr2, j12, (byte) (((int) (j10 >> 48)) & 255));
            byte[] bArr3 = this.f13578f;
            long j13 = this.f13583k;
            this.f13583k = j13 - 1;
            y1.S(bArr3, j13, (byte) (((int) (j10 >> 40)) & 255));
            byte[] bArr4 = this.f13578f;
            long j14 = this.f13583k;
            this.f13583k = j14 - 1;
            y1.S(bArr4, j14, (byte) (((int) (j10 >> 32)) & 255));
            byte[] bArr5 = this.f13578f;
            long j15 = this.f13583k;
            this.f13583k = j15 - 1;
            y1.S(bArr5, j15, (byte) (((int) (j10 >> 24)) & 255));
            byte[] bArr6 = this.f13578f;
            long j16 = this.f13583k;
            this.f13583k = j16 - 1;
            y1.S(bArr6, j16, (byte) (((int) (j10 >> 16)) & 255));
            byte[] bArr7 = this.f13578f;
            long j17 = this.f13583k;
            this.f13583k = j17 - 1;
            y1.S(bArr7, j17, (byte) (((int) (j10 >> 8)) & 255));
            byte[] bArr8 = this.f13578f;
            long j18 = this.f13583k;
            this.f13583k = j18 - 1;
            y1.S(bArr8, j18, (byte) (((int) j10) & 255));
        }

        @Override // com.explorestack.protobuf.j
        public void write(byte b10) {
            byte[] bArr = this.f13578f;
            long j10 = this.f13583k;
            this.f13583k = j10 - 1;
            y1.S(bArr, j10, b10);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeBool(int i10, boolean z10) {
            n(6);
            write(z10 ? (byte) 1 : (byte) 0);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeBytes(int i10, ByteString byteString) {
            try {
                byteString.writeToReverse(this);
                n(10);
                Q(byteString.size());
                writeTag(i10, 2);
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeEndGroup(int i10) {
            writeTag(i10, 4);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeFixed32(int i10, int i11) {
            n(9);
            t(i11);
            writeTag(i10, 5);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeFixed64(int i10, long j10) {
            n(13);
            w(j10);
            writeTag(i10, 1);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeGroup(int i10, Object obj) throws IOException {
            writeTag(i10, 4);
            Protobuf.getInstance().writeTo(obj, this);
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeInt32(int i10, int i11) {
            n(15);
            B(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.j
        public void writeLazy(byte[] bArr, int i10, int i11) {
            if (i10 < 0 || i10 + i11 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            if (spaceLeft() >= i11) {
                this.f13583k -= (long) i11;
                System.arraycopy(bArr, i10, this.f13578f, S() + 1, i11);
            } else {
                this.f13561d += i11;
                this.f13560c.addFirst(AllocatedBuffer.wrap(bArr, i10, i11));
                V();
            }
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeMessage(int i10, Object obj) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            Protobuf.getInstance().writeTo(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeSInt32(int i10, int i11) {
            n(10);
            G(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeSInt64(int i10, long j10) {
            n(15);
            J(j10);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeStartGroup(int i10) {
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeString(int i10, String str) {
            int totalBytesWritten = getTotalBytesWritten();
            Y(str);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.BinaryWriter
        void writeTag(int i10, int i11) {
            Q(WireFormat.a(i10, i11));
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeUInt32(int i10, int i11) {
            n(10);
            Q(i11);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeUInt64(int i10, long j10) {
            n(15);
            R(j10);
            writeTag(i10, 0);
        }

        @Override // com.explorestack.protobuf.j
        public void write(byte[] bArr, int i10, int i11) {
            if (i10 < 0 || i10 + i11 > bArr.length) {
                throw new ArrayIndexOutOfBoundsException(String.format("value.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
            }
            n(i11);
            this.f13583k -= (long) i11;
            System.arraycopy(bArr, i10, this.f13578f, S() + 1, i11);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeGroup(int i10, Object obj, h1 h1Var) throws IOException {
            writeTag(i10, 4);
            h1Var.writeTo(obj, this);
            writeTag(i10, 3);
        }

        @Override // com.explorestack.protobuf.BinaryWriter, com.explorestack.protobuf.Writer
        public void writeMessage(int i10, Object obj, h1 h1Var) throws IOException {
            int totalBytesWritten = getTotalBytesWritten();
            h1Var.writeTo(obj, this);
            int totalBytesWritten2 = getTotalBytesWritten() - totalBytesWritten;
            n(10);
            Q(totalBytesWritten2);
            writeTag(i10, 2);
        }

        @Override // com.explorestack.protobuf.j
        public void write(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            n(iRemaining);
            this.f13583k -= (long) iRemaining;
            byteBuffer.get(this.f13578f, S() + 1, iRemaining);
        }

        @Override // com.explorestack.protobuf.j
        public void writeLazy(ByteBuffer byteBuffer) {
            int iRemaining = byteBuffer.remaining();
            if (spaceLeft() < iRemaining) {
                this.f13561d += iRemaining;
                this.f13560c.addFirst(AllocatedBuffer.wrap(byteBuffer));
                V();
            }
            this.f13583k -= (long) iRemaining;
            byteBuffer.get(this.f13578f, S() + 1, iRemaining);
        }
    }

    /* synthetic */ BinaryWriter(BufferAllocator bufferAllocator, int i10, a aVar) {
        this(bufferAllocator, i10);
    }

    private final void A(int i10, List list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFloat(i10, ((Float) list.get(size)).floatValue());
            }
            return;
        }
        n((list.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            t(Float.floatToRawIntBits(((Float) list.get(size2)).floatValue()));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void C(int i10, IntArrayList intArrayList, boolean z10) throws IOException {
        if (!z10) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeInt32(i10, intArrayList.getInt(size));
            }
            return;
        }
        n((intArrayList.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            B(intArrayList.getInt(size2));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void D(int i10, List list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeInt32(i10, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        n((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            B(((Integer) list.get(size2)).intValue());
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private void E(int i10, Object obj) throws IOException {
        if (obj instanceof String) {
            writeString(i10, (String) obj);
        } else {
            writeBytes(i10, (ByteString) obj);
        }
    }

    static final void F(Writer writer, int i10, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (a.f13562a[fieldType.ordinal()]) {
            case 1:
                writer.writeBool(i10, ((Boolean) obj).booleanValue());
                return;
            case 2:
                writer.writeFixed32(i10, ((Integer) obj).intValue());
                return;
            case 3:
                writer.writeFixed64(i10, ((Long) obj).longValue());
                return;
            case 4:
                writer.writeInt32(i10, ((Integer) obj).intValue());
                return;
            case 5:
                writer.writeInt64(i10, ((Long) obj).longValue());
                return;
            case 6:
                writer.writeSFixed32(i10, ((Integer) obj).intValue());
                return;
            case 7:
                writer.writeSFixed64(i10, ((Long) obj).longValue());
                return;
            case 8:
                writer.writeSInt32(i10, ((Integer) obj).intValue());
                return;
            case 9:
                writer.writeSInt64(i10, ((Long) obj).longValue());
                return;
            case 10:
                writer.writeString(i10, (String) obj);
                return;
            case 11:
                writer.writeUInt32(i10, ((Integer) obj).intValue());
                return;
            case 12:
                writer.writeUInt64(i10, ((Long) obj).longValue());
                return;
            case 13:
                writer.writeFloat(i10, ((Float) obj).floatValue());
                return;
            case 14:
                writer.writeDouble(i10, ((Double) obj).doubleValue());
                return;
            case 15:
                writer.writeMessage(i10, obj);
                return;
            case 16:
                writer.writeBytes(i10, (ByteString) obj);
                return;
            case 17:
                if (obj instanceof Internal.c) {
                    writer.writeEnum(i10, ((Internal.c) obj).getNumber());
                    return;
                } else {
                    if (!(obj instanceof Integer)) {
                        throw new IllegalArgumentException("Unexpected type for enum in map.");
                    }
                    writer.writeEnum(i10, ((Integer) obj).intValue());
                    return;
                }
            default:
                throw new IllegalArgumentException("Unsupported map value type for: " + fieldType);
        }
    }

    private final void H(int i10, IntArrayList intArrayList, boolean z10) throws IOException {
        if (!z10) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeSInt32(i10, intArrayList.getInt(size));
            }
            return;
        }
        n((intArrayList.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            G(intArrayList.getInt(size2));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void I(int i10, List list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt32(i10, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        n((list.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            G(((Integer) list.get(size2)).intValue());
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void K(int i10, LongArrayList longArrayList, boolean z10) throws IOException {
        if (!z10) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeSInt64(i10, longArrayList.getLong(size));
            }
            return;
        }
        n((longArrayList.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            J(longArrayList.getLong(size2));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void L(int i10, List list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeSInt64(i10, ((Long) list.get(size)).longValue());
            }
            return;
        }
        n((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            J(((Long) list.get(size2)).longValue());
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void M(int i10, IntArrayList intArrayList, boolean z10) throws IOException {
        if (!z10) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeUInt32(i10, intArrayList.getInt(size));
            }
            return;
        }
        n((intArrayList.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            Q(intArrayList.getInt(size2));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void N(int i10, List list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt32(i10, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        n((list.size() * 5) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Q(((Integer) list.get(size2)).intValue());
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void O(int i10, LongArrayList longArrayList, boolean z10) throws IOException {
        if (!z10) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeUInt64(i10, longArrayList.getLong(size));
            }
            return;
        }
        n((longArrayList.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            R(longArrayList.getLong(size2));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void P(int i10, List list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeUInt64(i10, ((Long) list.get(size)).longValue());
            }
            return;
        }
        n((list.size() * 10) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            R(((Long) list.get(size2)).longValue());
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte b(long j10) {
        byte b10;
        if (((-128) & j10) == 0) {
            return (byte) 1;
        }
        if (j10 < 0) {
            return (byte) 10;
        }
        if (((-34359738368L) & j10) != 0) {
            b10 = (byte) 6;
            j10 >>>= 28;
        } else {
            b10 = 2;
        }
        if (((-2097152) & j10) != 0) {
            b10 = (byte) (b10 + 2);
            j10 >>>= 14;
        }
        return (j10 & (-16384)) != 0 ? (byte) (b10 + 1) : b10;
    }

    static boolean d() {
        return d.V();
    }

    static boolean e() {
        return e.U();
    }

    static BinaryWriter j(BufferAllocator bufferAllocator, int i10) {
        return new b(bufferAllocator, i10);
    }

    static BinaryWriter k(BufferAllocator bufferAllocator, int i10) {
        return new c(bufferAllocator, i10);
    }

    static BinaryWriter l(BufferAllocator bufferAllocator, int i10) {
        if (d()) {
            return new d(bufferAllocator, i10);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    static BinaryWriter m(BufferAllocator bufferAllocator, int i10) {
        if (e()) {
            return new e(bufferAllocator, i10);
        }
        throw new UnsupportedOperationException("Unsafe operations not supported");
    }

    public static BinaryWriter newDirectInstance(BufferAllocator bufferAllocator) {
        return newDirectInstance(bufferAllocator, 4096);
    }

    public static BinaryWriter newHeapInstance(BufferAllocator bufferAllocator) {
        return newHeapInstance(bufferAllocator, 4096);
    }

    private final void p(int i10, BooleanArrayList booleanArrayList, boolean z10) throws IOException {
        if (!z10) {
            for (int size = booleanArrayList.size() - 1; size >= 0; size--) {
                writeBool(i10, booleanArrayList.getBoolean(size));
            }
            return;
        }
        n(booleanArrayList.size() + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = booleanArrayList.size() - 1; size2 >= 0; size2--) {
            o(booleanArrayList.getBoolean(size2));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void q(int i10, List list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeBool(i10, ((Boolean) list.get(size)).booleanValue());
            }
            return;
        }
        n(list.size() + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            o(((Boolean) list.get(size2)).booleanValue());
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void r(int i10, DoubleArrayList doubleArrayList, boolean z10) throws IOException {
        if (!z10) {
            for (int size = doubleArrayList.size() - 1; size >= 0; size--) {
                writeDouble(i10, doubleArrayList.getDouble(size));
            }
            return;
        }
        n((doubleArrayList.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = doubleArrayList.size() - 1; size2 >= 0; size2--) {
            w(Double.doubleToRawLongBits(doubleArrayList.getDouble(size2)));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void s(int i10, List list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeDouble(i10, ((Double) list.get(size)).doubleValue());
            }
            return;
        }
        n((list.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            w(Double.doubleToRawLongBits(((Double) list.get(size2)).doubleValue()));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void u(int i10, IntArrayList intArrayList, boolean z10) throws IOException {
        if (!z10) {
            for (int size = intArrayList.size() - 1; size >= 0; size--) {
                writeFixed32(i10, intArrayList.getInt(size));
            }
            return;
        }
        n((intArrayList.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = intArrayList.size() - 1; size2 >= 0; size2--) {
            t(intArrayList.getInt(size2));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void v(int i10, List list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed32(i10, ((Integer) list.get(size)).intValue());
            }
            return;
        }
        n((list.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            t(((Integer) list.get(size2)).intValue());
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void x(int i10, LongArrayList longArrayList, boolean z10) throws IOException {
        if (!z10) {
            for (int size = longArrayList.size() - 1; size >= 0; size--) {
                writeFixed64(i10, longArrayList.getLong(size));
            }
            return;
        }
        n((longArrayList.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = longArrayList.size() - 1; size2 >= 0; size2--) {
            w(longArrayList.getLong(size2));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void y(int i10, List list, boolean z10) throws IOException {
        if (!z10) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeFixed64(i10, ((Long) list.get(size)).longValue());
            }
            return;
        }
        n((list.size() * 8) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            w(((Long) list.get(size2)).longValue());
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    private final void z(int i10, FloatArrayList floatArrayList, boolean z10) throws IOException {
        if (!z10) {
            for (int size = floatArrayList.size() - 1; size >= 0; size--) {
                writeFloat(i10, floatArrayList.getFloat(size));
            }
            return;
        }
        n((floatArrayList.size() * 4) + 10);
        int totalBytesWritten = getTotalBytesWritten();
        for (int size2 = floatArrayList.size() - 1; size2 >= 0; size2--) {
            t(Float.floatToRawIntBits(floatArrayList.getFloat(size2)));
        }
        Q(getTotalBytesWritten() - totalBytesWritten);
        writeTag(i10, 2);
    }

    abstract void B(int i10);

    abstract void G(int i10);

    abstract void J(long j10);

    abstract void Q(int i10);

    abstract void R(long j10);

    abstract void c();

    public final Queue<AllocatedBuffer> complete() {
        c();
        return this.f13560c;
    }

    final AllocatedBuffer f() {
        return this.f13558a.allocateDirectBuffer(this.f13559b);
    }

    @Override // com.explorestack.protobuf.Writer
    public final Writer.FieldOrder fieldOrder() {
        return Writer.FieldOrder.DESCENDING;
    }

    final AllocatedBuffer g(int i10) {
        return this.f13558a.allocateDirectBuffer(Math.max(i10, this.f13559b));
    }

    public abstract int getTotalBytesWritten();

    final AllocatedBuffer h() {
        return this.f13558a.allocateHeapBuffer(this.f13559b);
    }

    final AllocatedBuffer i(int i10) {
        return this.f13558a.allocateHeapBuffer(Math.max(i10, this.f13559b));
    }

    abstract void n(int i10);

    abstract void o(boolean z10);

    abstract void t(int i10);

    abstract void w(long j10);

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeBool(int i10, boolean z10) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeBoolList(int i10, List<Boolean> list, boolean z10) throws IOException {
        if (list instanceof BooleanArrayList) {
            p(i10, (BooleanArrayList) list, z10);
        } else {
            q(i10, list, z10);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeBytes(int i10, ByteString byteString) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeBytesList(int i10, List<ByteString> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeBytes(i10, list.get(size));
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeDouble(int i10, double d10) throws IOException {
        writeFixed64(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeDoubleList(int i10, List<Double> list, boolean z10) throws IOException {
        if (list instanceof DoubleArrayList) {
            r(i10, (DoubleArrayList) list, z10);
        } else {
            s(i10, list, z10);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    @Deprecated
    public abstract /* synthetic */ void writeEndGroup(int i10) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeEnum(int i10, int i11) throws IOException {
        writeInt32(i10, i11);
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeEnumList(int i10, List<Integer> list, boolean z10) throws IOException {
        writeInt32List(i10, list, z10);
    }

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeFixed32(int i10, int i11) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeFixed32List(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof IntArrayList) {
            u(i10, (IntArrayList) list, z10);
        } else {
            v(i10, list, z10);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeFixed64(int i10, long j10) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeFixed64List(int i10, List<Long> list, boolean z10) throws IOException {
        if (list instanceof LongArrayList) {
            x(i10, (LongArrayList) list, z10);
        } else {
            y(i10, list, z10);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeFloat(int i10, float f10) throws IOException {
        writeFixed32(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeFloatList(int i10, List<Float> list, boolean z10) throws IOException {
        if (list instanceof FloatArrayList) {
            z(i10, (FloatArrayList) list, z10);
        } else {
            A(i10, list, z10);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    @Deprecated
    public abstract /* synthetic */ void writeGroup(int i10, Object obj) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    @Deprecated
    public abstract /* synthetic */ void writeGroup(int i10, Object obj, h1 h1Var) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeGroupList(int i10, List<?> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeGroup(i10, list.get(size));
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeInt32(int i10, int i11) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeInt32List(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof IntArrayList) {
            C(i10, (IntArrayList) list, z10);
        } else {
            D(i10, list, z10);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeInt64(int i10, long j10) throws IOException {
        writeUInt64(i10, j10);
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeInt64List(int i10, List<Long> list, boolean z10) throws IOException {
        writeUInt64List(i10, list, z10);
    }

    @Override // com.explorestack.protobuf.Writer
    public <K, V> void writeMap(int i10, MapEntryLite.b bVar, Map<K, V> map) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            int totalBytesWritten = getTotalBytesWritten();
            F(this, 2, bVar.f14354c, entry.getValue());
            F(this, 1, bVar.f14352a, entry.getKey());
            Q(getTotalBytesWritten() - totalBytesWritten);
            writeTag(i10, 2);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeMessage(int i10, Object obj) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeMessage(int i10, Object obj, h1 h1Var) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeMessageList(int i10, List<?> list) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeMessage(i10, list.get(size));
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeMessageSetItem(int i10, Object obj) throws IOException {
        writeTag(1, 4);
        if (obj instanceof ByteString) {
            writeBytes(3, (ByteString) obj);
        } else {
            writeMessage(3, obj);
        }
        writeUInt32(2, i10);
        writeTag(1, 3);
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeSFixed32(int i10, int i11) throws IOException {
        writeFixed32(i10, i11);
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeSFixed32List(int i10, List<Integer> list, boolean z10) throws IOException {
        writeFixed32List(i10, list, z10);
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeSFixed64(int i10, long j10) throws IOException {
        writeFixed64(i10, j10);
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeSFixed64List(int i10, List<Long> list, boolean z10) throws IOException {
        writeFixed64List(i10, list, z10);
    }

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeSInt32(int i10, int i11) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeSInt32List(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof IntArrayList) {
            H(i10, (IntArrayList) list, z10);
        } else {
            I(i10, list, z10);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeSInt64(int i10, long j10) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeSInt64List(int i10, List<Long> list, boolean z10) throws IOException {
        if (list instanceof LongArrayList) {
            K(i10, (LongArrayList) list, z10);
        } else {
            L(i10, list, z10);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    @Deprecated
    public abstract /* synthetic */ void writeStartGroup(int i10) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeString(int i10, String str) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeStringList(int i10, List<String> list) throws IOException {
        if (!(list instanceof d0)) {
            for (int size = list.size() - 1; size >= 0; size--) {
                writeString(i10, list.get(size));
            }
            return;
        }
        d0 d0Var = (d0) list;
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            E(i10, d0Var.getRaw(size2));
        }
    }

    abstract void writeTag(int i10, int i11);

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeUInt32(int i10, int i11) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeUInt32List(int i10, List<Integer> list, boolean z10) throws IOException {
        if (list instanceof IntArrayList) {
            M(i10, (IntArrayList) list, z10);
        } else {
            N(i10, list, z10);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public abstract /* synthetic */ void writeUInt64(int i10, long j10) throws IOException;

    @Override // com.explorestack.protobuf.Writer
    public final void writeUInt64List(int i10, List<Long> list, boolean z10) throws IOException {
        if (list instanceof LongArrayList) {
            O(i10, (LongArrayList) list, z10);
        } else {
            P(i10, list, z10);
        }
    }

    private BinaryWriter(BufferAllocator bufferAllocator, int i10) {
        this.f13560c = new ArrayDeque(4);
        if (i10 <= 0) {
            throw new IllegalArgumentException("chunkSize must be > 0");
        }
        this.f13558a = (BufferAllocator) Internal.b(bufferAllocator, "alloc");
        this.f13559b = i10;
    }

    public static BinaryWriter newDirectInstance(BufferAllocator bufferAllocator, int i10) {
        return d() ? l(bufferAllocator, i10) : j(bufferAllocator, i10);
    }

    public static BinaryWriter newHeapInstance(BufferAllocator bufferAllocator, int i10) {
        return e() ? m(bufferAllocator, i10) : k(bufferAllocator, i10);
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeGroupList(int i10, List<?> list, h1 h1Var) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeGroup(i10, list.get(size), h1Var);
        }
    }

    @Override // com.explorestack.protobuf.Writer
    public final void writeMessageList(int i10, List<?> list, h1 h1Var) throws IOException {
        for (int size = list.size() - 1; size >= 0; size--) {
            writeMessage(i10, list.get(size), h1Var);
        }
    }
}

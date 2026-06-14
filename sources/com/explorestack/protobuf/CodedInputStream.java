package com.explorestack.protobuf;

import androidx.work.WorkInfo;
import com.explorestack.protobuf.MessageLite;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CodedInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f13588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f13589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f13590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    CodedInputStreamReader f13591d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13592e;

    private static final class b extends CodedInputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final byte[] f13593f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f13594g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f13595h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13596i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f13597j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f13598k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f13599l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f13600m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f13601n;

        private void h() {
            int i10 = this.f13595h + this.f13596i;
            this.f13595h = i10;
            int i11 = i10 - this.f13598k;
            int i12 = this.f13601n;
            if (i11 <= i12) {
                this.f13596i = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f13596i = i13;
            this.f13595h = i10 - i13;
        }

        private void i() throws InvalidProtocolBufferException {
            if (this.f13595h - this.f13597j >= 10) {
                j();
            } else {
                k();
            }
        }

        private void j() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f13593f;
                int i11 = this.f13597j;
                this.f13597j = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void k() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void checkLastTagWas(int i10) throws InvalidProtocolBufferException {
            if (this.f13599l != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void enableAliasing(boolean z10) {
            this.f13600m = z10;
        }

        long g() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte rawByte = readRawByte();
                j10 |= ((long) (rawByte & 127)) << i10;
                if ((rawByte & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i10 = this.f13601n;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - getTotalBytesRead();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f13599l;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.f13597j - this.f13598k;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
            return this.f13597j == this.f13595h;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void popLimit(int i10) {
            this.f13601n = i10;
            h();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int pushLimit(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i10 + getTotalBytesRead();
            if (totalBytesRead < 0) {
                throw InvalidProtocolBufferException.parseFailure();
            }
            int i11 = this.f13601n;
            if (totalBytesRead > i11) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13601n = totalBytesRead;
            h();
            return i11;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i10 = this.f13595h;
                int i11 = this.f13597j;
                if (rawVarint32 <= i10 - i11) {
                    ByteBuffer byteBufferWrap = (this.f13594g || !this.f13600m) ? ByteBuffer.wrap(Arrays.copyOfRange(this.f13593f, i11, i11 + rawVarint32)) : ByteBuffer.wrap(this.f13593f, i11, rawVarint32).slice();
                    this.f13597j += rawVarint32;
                    return byteBufferWrap;
                }
            }
            if (rawVarint32 == 0) {
                return Internal.f14303d;
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i10 = this.f13595h;
                int i11 = this.f13597j;
                if (rawVarint32 <= i10 - i11) {
                    ByteString byteStringWrap = (this.f13594g && this.f13600m) ? ByteString.wrap(this.f13593f, i11, rawVarint32) : ByteString.copyFrom(this.f13593f, i11, rawVarint32);
                    this.f13597j += rawVarint32;
                    return byteStringWrap;
                }
            }
            return rawVarint32 == 0 ? ByteString.EMPTY : ByteString.wrap(readRawBytes(rawVarint32));
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void readGroup(int i10, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i11 = this.f13588a;
            if (i11 >= this.f13589b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.f13588a = i11 + 1;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13588a--;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            if (this.f13588a >= this.f13589b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int iPushLimit = pushLimit(rawVarint32);
            this.f13588a++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.f13588a--;
            popLimit(iPushLimit);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
            int i10 = this.f13597j;
            if (i10 == this.f13595h) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f13593f;
            this.f13597j = i10 + 1;
            return bArr[i10];
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte[] readRawBytes(int i10) throws IOException {
            if (i10 > 0) {
                int i11 = this.f13595h;
                int i12 = this.f13597j;
                if (i10 <= i11 - i12) {
                    int i13 = i10 + i12;
                    this.f13597j = i13;
                    return Arrays.copyOfRange(this.f13593f, i12, i13);
                }
            }
            if (i10 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i10 == 0) {
                return Internal.f14302c;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
            int i10 = this.f13597j;
            if (this.f13595h - i10 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f13593f;
            this.f13597j = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
            int i10 = this.f13597j;
            if (this.f13595h - i10 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = this.f13593f;
            this.f13597j = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
            int i10;
            int i11 = this.f13597j;
            int i12 = this.f13595h;
            if (i12 != i11) {
                byte[] bArr = this.f13593f;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f13597j = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f13597j = i14;
                    return i10;
                }
            }
            return (int) g();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10 = this.f13597j;
            int i11 = this.f13595h;
            if (i11 != i10) {
                byte[] bArr = this.f13593f;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f13597j = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f13597j = i13;
                    return j10;
                }
            }
            return g();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i10 = this.f13595h;
                int i11 = this.f13597j;
                if (rawVarint32 <= i10 - i11) {
                    String str = new String(this.f13593f, i11, rawVarint32, Internal.f14300a);
                    this.f13597j += rawVarint32;
                    return str;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i10 = this.f13595h;
                int i11 = this.f13597j;
                if (rawVarint32 <= i10 - i11) {
                    String strH = Utf8.h(this.f13593f, i11, rawVarint32);
                    this.f13597j += rawVarint32;
                    return strH;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.f13599l = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f13599l = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f13599l;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        @Deprecated
        public void readUnknownGroup(int i10, MessageLite.Builder builder) throws IOException {
            readGroup(i10, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f13598k = this.f13597j;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean skipField(int i10) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                i();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.a(WireFormat.getTagFieldNumber(i10), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipMessage() throws IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag));
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipRawBytes(int i10) throws IOException {
            if (i10 >= 0) {
                int i11 = this.f13595h;
                int i12 = this.f13597j;
                if (i10 <= i11 - i12) {
                    this.f13597j = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f13601n = Integer.MAX_VALUE;
            this.f13593f = bArr;
            this.f13595h = i11 + i10;
            this.f13597j = i10;
            this.f13598k = i10;
            this.f13594g = z10;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipMessage(CodedOutputStream codedOutputStream) throws IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag, codedOutputStream));
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public <T extends MessageLite> T readGroup(int i10, a1 a1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i11 = this.f13588a;
            if (i11 < this.f13589b) {
                this.f13588a = i11 + 1;
                T t10 = (T) a1Var.parsePartialFrom(this, extensionRegistryLite);
                checkLastTagWas(WireFormat.a(i10, 4));
                this.f13588a--;
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public <T extends MessageLite> T readMessage(a1 a1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            if (this.f13588a < this.f13589b) {
                int iPushLimit = pushLimit(rawVarint32);
                this.f13588a++;
                T t10 = (T) a1Var.parsePartialFrom(this, extensionRegistryLite);
                checkLastTagWas(0);
                this.f13588a--;
                popLimit(iPushLimit);
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeRawVarint32(i10);
                skipMessage(codedOutputStream);
                int iA = WireFormat.a(WireFormat.getTagFieldNumber(i10), 4);
                checkLastTagWas(iA);
                codedOutputStream.writeRawVarint32(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    private static final class c extends CodedInputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Iterable f13602f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Iterator f13603g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private ByteBuffer f13604h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f13605i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f13606j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f13607k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f13608l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f13609m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f13610n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f13611o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f13612p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f13613q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private long f13614r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private long f13615s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private long f13616t;

        private long g() {
            return this.f13616t - this.f13613q;
        }

        private void h() throws InvalidProtocolBufferException {
            if (!this.f13603g.hasNext()) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            o();
        }

        private void i(byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            if (i11 < 0 || i11 > l()) {
                if (i11 > 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (i11 != 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                return;
            }
            int i12 = i11;
            while (i12 > 0) {
                if (g() == 0) {
                    h();
                }
                int iMin = Math.min(i12, (int) g());
                long j10 = iMin;
                y1.p(this.f13613q, bArr, (i11 - i12) + i10, j10);
                i12 -= iMin;
                this.f13613q += j10;
            }
        }

        private void k() {
            int i10 = this.f13607k + this.f13608l;
            this.f13607k = i10;
            int i11 = i10 - this.f13612p;
            int i12 = this.f13609m;
            if (i11 <= i12) {
                this.f13608l = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f13608l = i13;
            this.f13607k = i10 - i13;
        }

        private int l() {
            return (int) ((((long) (this.f13607k - this.f13611o)) - this.f13613q) + this.f13614r);
        }

        private void m() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private ByteBuffer n(int i10, int i11) {
            int iPosition = this.f13604h.position();
            int iLimit = this.f13604h.limit();
            try {
                try {
                    this.f13604h.position(i10);
                    this.f13604h.limit(i11);
                    return this.f13604h.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                this.f13604h.position(iPosition);
                this.f13604h.limit(iLimit);
            }
        }

        private void o() {
            ByteBuffer byteBuffer = (ByteBuffer) this.f13603g.next();
            this.f13604h = byteBuffer;
            this.f13611o += (int) (this.f13613q - this.f13614r);
            long jPosition = byteBuffer.position();
            this.f13613q = jPosition;
            this.f13614r = jPosition;
            this.f13616t = this.f13604h.limit();
            long jK = y1.k(this.f13604h);
            this.f13615s = jK;
            this.f13613q += jK;
            this.f13614r += jK;
            this.f13616t += jK;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void checkLastTagWas(int i10) throws InvalidProtocolBufferException {
            if (this.f13610n != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void enableAliasing(boolean z10) {
            this.f13606j = z10;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i10 = this.f13609m;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - getTotalBytesRead();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f13610n;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) ((((long) (this.f13611o - this.f13612p)) + this.f13613q) - this.f13614r);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
            return (((long) this.f13611o) + this.f13613q) - this.f13614r == ((long) this.f13607k);
        }

        long j() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte rawByte = readRawByte();
                j10 |= ((long) (rawByte & 127)) << i10;
                if ((rawByte & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void popLimit(int i10) {
            this.f13609m = i10;
            k();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int pushLimit(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i10 + getTotalBytesRead();
            int i11 = this.f13609m;
            if (totalBytesRead > i11) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13609m = totalBytesRead;
            k();
            return i11;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j10 = rawVarint32;
                if (j10 <= g()) {
                    if (this.f13605i || !this.f13606j) {
                        byte[] bArr = new byte[rawVarint32];
                        y1.p(this.f13613q, bArr, 0L, j10);
                        this.f13613q += j10;
                        return ByteBuffer.wrap(bArr);
                    }
                    long j11 = this.f13613q + j10;
                    this.f13613q = j11;
                    long j12 = this.f13615s;
                    return n((int) ((j11 - j12) - j10), (int) (j11 - j12));
                }
            }
            if (rawVarint32 > 0 && rawVarint32 <= l()) {
                byte[] bArr2 = new byte[rawVarint32];
                i(bArr2, 0, rawVarint32);
                return ByteBuffer.wrap(bArr2);
            }
            if (rawVarint32 == 0) {
                return Internal.f14303d;
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j10 = rawVarint32;
                long j11 = this.f13616t;
                long j12 = this.f13613q;
                if (j10 <= j11 - j12) {
                    if (this.f13605i && this.f13606j) {
                        int i10 = (int) (j12 - this.f13615s);
                        ByteString byteStringWrap = ByteString.wrap(n(i10, rawVarint32 + i10));
                        this.f13613q += j10;
                        return byteStringWrap;
                    }
                    byte[] bArr = new byte[rawVarint32];
                    y1.p(j12, bArr, 0L, j10);
                    this.f13613q += j10;
                    return ByteString.wrap(bArr);
                }
            }
            if (rawVarint32 <= 0 || rawVarint32 > l()) {
                if (rawVarint32 == 0) {
                    return ByteString.EMPTY;
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (!this.f13605i || !this.f13606j) {
                byte[] bArr2 = new byte[rawVarint32];
                i(bArr2, 0, rawVarint32);
                return ByteString.wrap(bArr2);
            }
            ArrayList arrayList = new ArrayList();
            while (rawVarint32 > 0) {
                if (g() == 0) {
                    h();
                }
                int iMin = Math.min(rawVarint32, (int) g());
                int i11 = (int) (this.f13613q - this.f13615s);
                arrayList.add(ByteString.wrap(n(i11, i11 + iMin)));
                rawVarint32 -= iMin;
                this.f13613q += (long) iMin;
            }
            return ByteString.copyFrom(arrayList);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void readGroup(int i10, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i11 = this.f13588a;
            if (i11 >= this.f13589b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.f13588a = i11 + 1;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13588a--;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            if (this.f13588a >= this.f13589b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int iPushLimit = pushLimit(rawVarint32);
            this.f13588a++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.f13588a--;
            popLimit(iPushLimit);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
            if (g() == 0) {
                h();
            }
            long j10 = this.f13613q;
            this.f13613q = 1 + j10;
            return y1.x(j10);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte[] readRawBytes(int i10) throws IOException {
            if (i10 >= 0) {
                long j10 = i10;
                if (j10 <= g()) {
                    byte[] bArr = new byte[i10];
                    y1.p(this.f13613q, bArr, 0L, j10);
                    this.f13613q += j10;
                    return bArr;
                }
            }
            if (i10 >= 0 && i10 <= l()) {
                byte[] bArr2 = new byte[i10];
                i(bArr2, 0, i10);
                return bArr2;
            }
            if (i10 > 0) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i10 == 0) {
                return Internal.f14302c;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
            if (g() < 4) {
                return (readRawByte() & 255) | ((readRawByte() & 255) << 8) | ((readRawByte() & 255) << 16) | ((readRawByte() & 255) << 24);
            }
            long j10 = this.f13613q;
            this.f13613q = 4 + j10;
            return ((y1.x(j10 + 3) & 255) << 24) | (y1.x(j10) & 255) | ((y1.x(1 + j10) & 255) << 8) | ((y1.x(2 + j10) & 255) << 16);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
            long rawByte;
            byte rawByte2;
            if (g() >= 8) {
                long j10 = this.f13613q;
                this.f13613q = 8 + j10;
                rawByte = (((long) y1.x(j10)) & 255) | ((((long) y1.x(1 + j10)) & 255) << 8) | ((((long) y1.x(2 + j10)) & 255) << 16) | ((((long) y1.x(3 + j10)) & 255) << 24) | ((((long) y1.x(4 + j10)) & 255) << 32) | ((((long) y1.x(5 + j10)) & 255) << 40) | ((((long) y1.x(6 + j10)) & 255) << 48);
                rawByte2 = y1.x(j10 + 7);
            } else {
                rawByte = (((long) readRawByte()) & 255) | ((((long) readRawByte()) & 255) << 8) | ((((long) readRawByte()) & 255) << 16) | ((((long) readRawByte()) & 255) << 24) | ((((long) readRawByte()) & 255) << 32) | ((((long) readRawByte()) & 255) << 40) | ((((long) readRawByte()) & 255) << 48);
                rawByte2 = readRawByte();
            }
            return ((((long) rawByte2) & 255) << 56) | rawByte;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
            int i10;
            long j10 = this.f13613q;
            if (this.f13616t != j10) {
                long j11 = j10 + 1;
                byte bX = y1.x(j10);
                if (bX >= 0) {
                    this.f13613q++;
                    return bX;
                }
                if (this.f13616t - this.f13613q >= 10) {
                    long j12 = 2 + j10;
                    int iX = (y1.x(j11) << 7) ^ bX;
                    if (iX < 0) {
                        i10 = iX ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                    } else {
                        long j13 = 3 + j10;
                        int iX2 = (y1.x(j12) << 14) ^ iX;
                        if (iX2 >= 0) {
                            i10 = iX2 ^ 16256;
                        } else {
                            long j14 = 4 + j10;
                            int iX3 = iX2 ^ (y1.x(j13) << 21);
                            if (iX3 < 0) {
                                i10 = (-2080896) ^ iX3;
                            } else {
                                j13 = 5 + j10;
                                byte bX2 = y1.x(j14);
                                int i11 = (iX3 ^ (bX2 << 28)) ^ 266354560;
                                if (bX2 < 0) {
                                    j14 = 6 + j10;
                                    if (y1.x(j13) < 0) {
                                        j13 = 7 + j10;
                                        if (y1.x(j14) < 0) {
                                            j14 = 8 + j10;
                                            if (y1.x(j13) < 0) {
                                                j13 = 9 + j10;
                                                if (y1.x(j14) < 0) {
                                                    long j15 = j10 + 10;
                                                    if (y1.x(j13) >= 0) {
                                                        i10 = i11;
                                                        j12 = j15;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i11;
                                }
                                i10 = i11;
                            }
                            j12 = j14;
                        }
                        j12 = j13;
                    }
                    this.f13613q = j12;
                    return i10;
                }
            }
            return (int) j();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
            long j10;
            long j11;
            long j12;
            long j13 = this.f13613q;
            if (this.f13616t != j13) {
                long j14 = j13 + 1;
                byte bX = y1.x(j13);
                if (bX >= 0) {
                    this.f13613q++;
                    return bX;
                }
                if (this.f13616t - this.f13613q >= 10) {
                    long j15 = 2 + j13;
                    int iX = (y1.x(j14) << 7) ^ bX;
                    if (iX < 0) {
                        j10 = iX ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                    } else {
                        long j16 = 3 + j13;
                        int iX2 = (y1.x(j15) << 14) ^ iX;
                        if (iX2 >= 0) {
                            j10 = iX2 ^ 16256;
                            j15 = j16;
                        } else {
                            long j17 = 4 + j13;
                            int iX3 = iX2 ^ (y1.x(j16) << 21);
                            if (iX3 < 0) {
                                j10 = (-2080896) ^ iX3;
                                j15 = j17;
                            } else {
                                long j18 = 5 + j13;
                                long jX = (((long) y1.x(j17)) << 28) ^ ((long) iX3);
                                if (jX >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j19 = 6 + j13;
                                    long jX2 = jX ^ (((long) y1.x(j18)) << 35);
                                    if (jX2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j18 = 7 + j13;
                                        jX = jX2 ^ (((long) y1.x(j19)) << 42);
                                        if (jX >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j19 = 8 + j13;
                                            jX2 = jX ^ (((long) y1.x(j18)) << 49);
                                            if (jX2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                j18 = 9 + j13;
                                                long jX3 = (jX2 ^ (((long) y1.x(j19)) << 56)) ^ 71499008037633920L;
                                                if (jX3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (y1.x(j18) >= 0) {
                                                        j10 = jX3;
                                                        j15 = j20;
                                                    }
                                                } else {
                                                    j10 = jX3;
                                                    j15 = j18;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jX2;
                                    j15 = j19;
                                }
                                j10 = j12 ^ jX;
                                j15 = j18;
                            }
                        }
                    }
                    this.f13613q = j15;
                    return j10;
                }
            }
            return j();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j10 = rawVarint32;
                long j11 = this.f13616t;
                long j12 = this.f13613q;
                if (j10 <= j11 - j12) {
                    byte[] bArr = new byte[rawVarint32];
                    y1.p(j12, bArr, 0L, j10);
                    String str = new String(bArr, Internal.f14300a);
                    this.f13613q += j10;
                    return str;
                }
            }
            if (rawVarint32 > 0 && rawVarint32 <= l()) {
                byte[] bArr2 = new byte[rawVarint32];
                i(bArr2, 0, rawVarint32);
                return new String(bArr2, Internal.f14300a);
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                long j10 = rawVarint32;
                long j11 = this.f13616t;
                long j12 = this.f13613q;
                if (j10 <= j11 - j12) {
                    String strG = Utf8.g(this.f13604h, (int) (j12 - this.f13614r), rawVarint32);
                    this.f13613q += j10;
                    return strG;
                }
            }
            if (rawVarint32 >= 0 && rawVarint32 <= l()) {
                byte[] bArr = new byte[rawVarint32];
                i(bArr, 0, rawVarint32);
                return Utf8.h(bArr, 0, rawVarint32);
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.f13610n = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f13610n = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f13610n;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        @Deprecated
        public void readUnknownGroup(int i10, MessageLite.Builder builder) throws IOException {
            readGroup(i10, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f13612p = (int) ((((long) this.f13611o) + this.f13613q) - this.f13614r);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean skipField(int i10) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                m();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.a(WireFormat.getTagFieldNumber(i10), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipMessage() throws IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag));
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipRawBytes(int i10) throws IOException {
            if (i10 < 0 || i10 > (((long) (this.f13607k - this.f13611o)) - this.f13613q) + this.f13614r) {
                if (i10 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            while (i10 > 0) {
                if (g() == 0) {
                    h();
                }
                int iMin = Math.min(i10, (int) g());
                i10 -= iMin;
                this.f13613q += (long) iMin;
            }
        }

        private c(Iterable iterable, int i10, boolean z10) {
            super();
            this.f13609m = Integer.MAX_VALUE;
            this.f13607k = i10;
            this.f13602f = iterable;
            this.f13603g = iterable.iterator();
            this.f13605i = z10;
            this.f13611o = 0;
            this.f13612p = 0;
            if (i10 != 0) {
                o();
                return;
            }
            this.f13604h = Internal.f14303d;
            this.f13613q = 0L;
            this.f13614r = 0L;
            this.f13616t = 0L;
            this.f13615s = 0L;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipMessage(CodedOutputStream codedOutputStream) throws IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag, codedOutputStream));
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public <T extends MessageLite> T readGroup(int i10, a1 a1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i11 = this.f13588a;
            if (i11 < this.f13589b) {
                this.f13588a = i11 + 1;
                T t10 = (T) a1Var.parsePartialFrom(this, extensionRegistryLite);
                checkLastTagWas(WireFormat.a(i10, 4));
                this.f13588a--;
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public <T extends MessageLite> T readMessage(a1 a1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            if (this.f13588a < this.f13589b) {
                int iPushLimit = pushLimit(rawVarint32);
                this.f13588a++;
                T t10 = (T) a1Var.parsePartialFrom(this, extensionRegistryLite);
                checkLastTagWas(0);
                this.f13588a--;
                popLimit(iPushLimit);
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeRawVarint32(i10);
                skipMessage(codedOutputStream);
                int iA = WireFormat.a(WireFormat.getTagFieldNumber(i10), 4);
                checkLastTagWas(iA);
                codedOutputStream.writeRawVarint32(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    private static final class d extends CodedInputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final InputStream f13617f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final byte[] f13618g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f13619h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f13620i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f13621j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f13622k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f13623l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f13624m;

        private static int g(InputStream inputStream) throws InvalidProtocolBufferException {
            try {
                return inputStream.available();
            } catch (InvalidProtocolBufferException e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        private static int h(InputStream inputStream, byte[] bArr, int i10, int i11) throws InvalidProtocolBufferException {
            try {
                return inputStream.read(bArr, i10, i11);
            } catch (InvalidProtocolBufferException e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        private ByteString i(int i10) throws IOException {
            byte[] bArrK = k(i10);
            if (bArrK != null) {
                return ByteString.copyFrom(bArrK);
            }
            int i11 = this.f13621j;
            int i12 = this.f13619h;
            int length = i12 - i11;
            this.f13623l += i12;
            this.f13621j = 0;
            this.f13619h = 0;
            List<byte[]> listL = l(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f13618g, i11, bArr, 0, length);
            for (byte[] bArr2 : listL) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return ByteString.wrap(bArr);
        }

        private byte[] j(int i10, boolean z10) throws IOException {
            byte[] bArrK = k(i10);
            if (bArrK != null) {
                return z10 ? (byte[]) bArrK.clone() : bArrK;
            }
            int i11 = this.f13621j;
            int i12 = this.f13619h;
            int length = i12 - i11;
            this.f13623l += i12;
            this.f13621j = 0;
            this.f13619h = 0;
            List<byte[]> listL = l(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f13618g, i11, bArr, 0, length);
            for (byte[] bArr2 : listL) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        private byte[] k(int i10) throws IOException {
            if (i10 == 0) {
                return Internal.f14302c;
            }
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i11 = this.f13623l;
            int i12 = this.f13621j;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f13590c > 0) {
                throw InvalidProtocolBufferException.sizeLimitExceeded();
            }
            int i14 = this.f13624m;
            if (i13 > i14) {
                skipRawBytes((i14 - i11) - i12);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            int i15 = this.f13619h - i12;
            int i16 = i10 - i15;
            if (i16 >= 4096 && i16 > g(this.f13617f)) {
                return null;
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f13618g, this.f13621j, bArr, 0, i15);
            this.f13623l += this.f13619h;
            this.f13621j = 0;
            this.f13619h = 0;
            while (i15 < i10) {
                int iH = h(this.f13617f, bArr, i15, i10 - i15);
                if (iH == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.f13623l += iH;
                i15 += iH;
            }
            return bArr;
        }

        private List l(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f13617f.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw InvalidProtocolBufferException.truncatedMessage();
                    }
                    this.f13623l += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        private void n() {
            int i10 = this.f13619h + this.f13620i;
            this.f13619h = i10;
            int i11 = this.f13623l + i10;
            int i12 = this.f13624m;
            if (i11 <= i12) {
                this.f13620i = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f13620i = i13;
            this.f13619h = i10 - i13;
        }

        private void o(int i10) throws InvalidProtocolBufferException {
            if (u(i10)) {
                return;
            }
            if (i10 <= (this.f13590c - this.f13623l) - this.f13621j) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            throw InvalidProtocolBufferException.sizeLimitExceeded();
        }

        private static long p(InputStream inputStream, long j10) throws InvalidProtocolBufferException {
            try {
                return inputStream.skip(j10);
            } catch (InvalidProtocolBufferException e10) {
                e10.setThrownFromInputStream();
                throw e10;
            }
        }

        private void q(int i10) throws IOException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i11 = this.f13623l;
            int i12 = this.f13621j;
            int i13 = i11 + i12 + i10;
            int i14 = this.f13624m;
            if (i13 > i14) {
                skipRawBytes((i14 - i11) - i12);
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13623l = i11 + i12;
            int i15 = this.f13619h - i12;
            this.f13619h = 0;
            this.f13621j = 0;
            while (i15 < i10) {
                try {
                    long j10 = i10 - i15;
                    long jP = p(this.f13617f, j10);
                    if (jP < 0 || jP > j10) {
                        throw new IllegalStateException(this.f13617f.getClass() + "#skip returned invalid result: " + jP + "\nThe InputStream implementation is buggy.");
                    }
                    if (jP == 0) {
                        break;
                    } else {
                        i15 += (int) jP;
                    }
                } finally {
                    this.f13623l += i15;
                    n();
                }
            }
            if (i15 >= i10) {
                return;
            }
            int i16 = this.f13619h;
            int i17 = i16 - this.f13621j;
            this.f13621j = i16;
            o(1);
            while (true) {
                int i18 = i10 - i17;
                int i19 = this.f13619h;
                if (i18 <= i19) {
                    this.f13621j = i18;
                    return;
                } else {
                    i17 += i19;
                    this.f13621j = i19;
                    o(1);
                }
            }
        }

        private void r() throws InvalidProtocolBufferException {
            if (this.f13619h - this.f13621j >= 10) {
                s();
            } else {
                t();
            }
        }

        private void s() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                byte[] bArr = this.f13618g;
                int i11 = this.f13621j;
                this.f13621j = i11 + 1;
                if (bArr[i11] >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void t() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private boolean u(int i10) throws InvalidProtocolBufferException {
            int i11 = this.f13621j;
            int i12 = i11 + i10;
            int i13 = this.f13619h;
            if (i12 <= i13) {
                throw new IllegalStateException("refillBuffer() called when " + i10 + " bytes were already available in buffer");
            }
            int i14 = this.f13590c;
            int i15 = this.f13623l;
            if (i10 > (i14 - i15) - i11 || i15 + i11 + i10 > this.f13624m) {
                return false;
            }
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f13618g;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f13623l += i11;
                this.f13619h -= i11;
                this.f13621j = 0;
            }
            InputStream inputStream = this.f13617f;
            byte[] bArr2 = this.f13618g;
            int i16 = this.f13619h;
            int iH = h(inputStream, bArr2, i16, Math.min(bArr2.length - i16, (this.f13590c - this.f13623l) - i16));
            if (iH == 0 || iH < -1 || iH > this.f13618g.length) {
                throw new IllegalStateException(this.f13617f.getClass() + "#read(byte[]) returned invalid result: " + iH + "\nThe InputStream implementation is buggy.");
            }
            if (iH <= 0) {
                return false;
            }
            this.f13619h += iH;
            n();
            if (this.f13619h >= i10) {
                return true;
            }
            return u(i10);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void checkLastTagWas(int i10) throws InvalidProtocolBufferException {
            if (this.f13622k != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void enableAliasing(boolean z10) {
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i10 = this.f13624m;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - (this.f13623l + this.f13621j);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f13622k;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return this.f13623l + this.f13621j;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
            return this.f13621j == this.f13619h && !u(1);
        }

        long m() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte rawByte = readRawByte();
                j10 |= ((long) (rawByte & 127)) << i10;
                if ((rawByte & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void popLimit(int i10) {
            this.f13624m = i10;
            n();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int pushLimit(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int i11 = i10 + this.f13623l + this.f13621j;
            int i12 = this.f13624m;
            if (i11 > i12) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13624m = i11;
            n();
            return i12;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
            int rawVarint32 = readRawVarint32();
            int i10 = this.f13619h;
            int i11 = this.f13621j;
            if (rawVarint32 > i10 - i11 || rawVarint32 <= 0) {
                return j(rawVarint32, false);
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f13618g, i11, i11 + rawVarint32);
            this.f13621j += rawVarint32;
            return bArrCopyOfRange;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            int i10 = this.f13619h;
            int i11 = this.f13621j;
            if (rawVarint32 > i10 - i11 || rawVarint32 <= 0) {
                return rawVarint32 == 0 ? Internal.f14303d : ByteBuffer.wrap(j(rawVarint32, true));
            }
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(Arrays.copyOfRange(this.f13618g, i11, i11 + rawVarint32));
            this.f13621j += rawVarint32;
            return byteBufferWrap;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            int i10 = this.f13619h;
            int i11 = this.f13621j;
            if (rawVarint32 > i10 - i11 || rawVarint32 <= 0) {
                return rawVarint32 == 0 ? ByteString.EMPTY : i(rawVarint32);
            }
            ByteString byteStringCopyFrom = ByteString.copyFrom(this.f13618g, i11, rawVarint32);
            this.f13621j += rawVarint32;
            return byteStringCopyFrom;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void readGroup(int i10, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i11 = this.f13588a;
            if (i11 >= this.f13589b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.f13588a = i11 + 1;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13588a--;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            if (this.f13588a >= this.f13589b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int iPushLimit = pushLimit(rawVarint32);
            this.f13588a++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.f13588a--;
            popLimit(iPushLimit);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
            if (this.f13621j == this.f13619h) {
                o(1);
            }
            byte[] bArr = this.f13618g;
            int i10 = this.f13621j;
            this.f13621j = i10 + 1;
            return bArr[i10];
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte[] readRawBytes(int i10) throws IOException {
            int i11 = this.f13621j;
            if (i10 > this.f13619h - i11 || i10 <= 0) {
                return j(i10, false);
            }
            int i12 = i10 + i11;
            this.f13621j = i12;
            return Arrays.copyOfRange(this.f13618g, i11, i12);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
            int i10 = this.f13621j;
            if (this.f13619h - i10 < 4) {
                o(4);
                i10 = this.f13621j;
            }
            byte[] bArr = this.f13618g;
            this.f13621j = i10 + 4;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
            int i10 = this.f13621j;
            if (this.f13619h - i10 < 8) {
                o(8);
                i10 = this.f13621j;
            }
            byte[] bArr = this.f13618g;
            this.f13621j = i10 + 8;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readRawVarint32() throws IOException {
            int i10;
            int i11 = this.f13621j;
            int i12 = this.f13619h;
            if (i12 != i11) {
                byte[] bArr = this.f13618g;
                int i13 = i11 + 1;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f13621j = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f13621j = i14;
                    return i10;
                }
            }
            return (int) m();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10 = this.f13621j;
            int i11 = this.f13619h;
            if (i11 != i10) {
                byte[] bArr = this.f13618g;
                int i12 = i10 + 1;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f13621j = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                long j13 = (-2080896) ^ i18;
                                i13 = i17;
                                j10 = j13;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    int i19 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i19]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i19 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i19]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i20 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i20;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j15 ^ j12;
                            }
                        }
                    }
                    this.f13621j = i13;
                    return j10;
                }
            }
            return m();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0) {
                int i10 = this.f13619h;
                int i11 = this.f13621j;
                if (rawVarint32 <= i10 - i11) {
                    String str = new String(this.f13618g, i11, rawVarint32, Internal.f14300a);
                    this.f13621j += rawVarint32;
                    return str;
                }
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 > this.f13619h) {
                return new String(j(rawVarint32, false), Internal.f14300a);
            }
            o(rawVarint32);
            String str2 = new String(this.f13618g, this.f13621j, rawVarint32, Internal.f14300a);
            this.f13621j += rawVarint32;
            return str2;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
            byte[] bArrJ;
            int rawVarint32 = readRawVarint32();
            int i10 = this.f13621j;
            int i11 = this.f13619h;
            if (rawVarint32 <= i11 - i10 && rawVarint32 > 0) {
                bArrJ = this.f13618g;
                this.f13621j = i10 + rawVarint32;
            } else {
                if (rawVarint32 == 0) {
                    return "";
                }
                i10 = 0;
                if (rawVarint32 <= i11) {
                    o(rawVarint32);
                    bArrJ = this.f13618g;
                    this.f13621j = rawVarint32;
                } else {
                    bArrJ = j(rawVarint32, false);
                }
            }
            return Utf8.h(bArrJ, i10, rawVarint32);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.f13622k = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f13622k = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f13622k;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        @Deprecated
        public void readUnknownGroup(int i10, MessageLite.Builder builder) throws IOException {
            readGroup(i10, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f13623l = -this.f13621j;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean skipField(int i10) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                r();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.a(WireFormat.getTagFieldNumber(i10), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipMessage() throws IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag));
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipRawBytes(int i10) throws IOException {
            int i11 = this.f13619h;
            int i12 = this.f13621j;
            if (i10 > i11 - i12 || i10 < 0) {
                q(i10);
            } else {
                this.f13621j = i12 + i10;
            }
        }

        private d(InputStream inputStream, int i10) {
            super();
            this.f13624m = Integer.MAX_VALUE;
            Internal.b(inputStream, "input");
            this.f13617f = inputStream;
            this.f13618g = new byte[i10];
            this.f13619h = 0;
            this.f13621j = 0;
            this.f13623l = 0;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipMessage(CodedOutputStream codedOutputStream) throws IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag, codedOutputStream));
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public <T extends MessageLite> T readGroup(int i10, a1 a1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i11 = this.f13588a;
            if (i11 < this.f13589b) {
                this.f13588a = i11 + 1;
                T t10 = (T) a1Var.parsePartialFrom(this, extensionRegistryLite);
                checkLastTagWas(WireFormat.a(i10, 4));
                this.f13588a--;
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public <T extends MessageLite> T readMessage(a1 a1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            if (this.f13588a < this.f13589b) {
                int iPushLimit = pushLimit(rawVarint32);
                this.f13588a++;
                T t10 = (T) a1Var.parsePartialFrom(this, extensionRegistryLite);
                checkLastTagWas(0);
                this.f13588a--;
                popLimit(iPushLimit);
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeRawVarint32(i10);
                skipMessage(codedOutputStream);
                int iA = WireFormat.a(WireFormat.getTagFieldNumber(i10), 4);
                checkLastTagWas(iA);
                codedOutputStream.writeRawVarint32(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    private static final class e extends CodedInputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final ByteBuffer f13625f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final boolean f13626g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final long f13627h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private long f13628i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private long f13629j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f13630k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f13631l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f13632m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f13633n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f13634o;

        private int g(long j10) {
            return (int) (j10 - this.f13627h);
        }

        static boolean h() {
            return y1.L();
        }

        private void j() {
            long j10 = this.f13628i + ((long) this.f13631l);
            this.f13628i = j10;
            int i10 = (int) (j10 - this.f13630k);
            int i11 = this.f13634o;
            if (i10 <= i11) {
                this.f13631l = 0;
                return;
            }
            int i12 = i10 - i11;
            this.f13631l = i12;
            this.f13628i = j10 - ((long) i12);
        }

        private int k() {
            return (int) (this.f13628i - this.f13629j);
        }

        private void l() throws InvalidProtocolBufferException {
            if (k() >= 10) {
                m();
            } else {
                n();
            }
        }

        private void m() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                long j10 = this.f13629j;
                this.f13629j = 1 + j10;
                if (y1.x(j10) >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private void n() throws InvalidProtocolBufferException {
            for (int i10 = 0; i10 < 10; i10++) {
                if (readRawByte() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        private ByteBuffer o(long j10, long j11) {
            int iPosition = this.f13625f.position();
            int iLimit = this.f13625f.limit();
            try {
                try {
                    this.f13625f.position(g(j10));
                    this.f13625f.limit(g(j11));
                    return this.f13625f.slice();
                } catch (IllegalArgumentException unused) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
            } finally {
                this.f13625f.position(iPosition);
                this.f13625f.limit(iLimit);
            }
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void checkLastTagWas(int i10) throws InvalidProtocolBufferException {
            if (this.f13632m != i10) {
                throw InvalidProtocolBufferException.invalidEndTag();
            }
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void enableAliasing(boolean z10) {
            this.f13633n = z10;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getBytesUntilLimit() {
            int i10 = this.f13634o;
            if (i10 == Integer.MAX_VALUE) {
                return -1;
            }
            return i10 - getTotalBytesRead();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getLastTag() {
            return this.f13632m;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int getTotalBytesRead() {
            return (int) (this.f13629j - this.f13630k);
        }

        long i() throws IOException {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                byte rawByte = readRawByte();
                j10 |= ((long) (rawByte & 127)) << i10;
                if ((rawByte & 128) == 0) {
                    return j10;
                }
            }
            throw InvalidProtocolBufferException.malformedVarint();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean isAtEnd() throws IOException {
            return this.f13629j == this.f13628i;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void popLimit(int i10) {
            this.f13634o = i10;
            j();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int pushLimit(int i10) throws InvalidProtocolBufferException {
            if (i10 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            int totalBytesRead = i10 + getTotalBytesRead();
            int i11 = this.f13634o;
            if (totalBytesRead > i11) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13634o = totalBytesRead;
            j();
            return i11;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean readBool() throws IOException {
            return readRawVarint64() != 0;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte[] readByteArray() throws IOException {
            return readRawBytes(readRawVarint32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public ByteBuffer readByteBuffer() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > k()) {
                if (rawVarint32 == 0) {
                    return Internal.f14303d;
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.f13626g || !this.f13633n) {
                byte[] bArr = new byte[rawVarint32];
                long j10 = rawVarint32;
                y1.p(this.f13629j, bArr, 0L, j10);
                this.f13629j += j10;
                return ByteBuffer.wrap(bArr);
            }
            long j11 = this.f13629j;
            long j12 = rawVarint32;
            ByteBuffer byteBufferO = o(j11, j11 + j12);
            this.f13629j += j12;
            return byteBufferO;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public ByteString readBytes() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > k()) {
                if (rawVarint32 == 0) {
                    return ByteString.EMPTY;
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (this.f13626g && this.f13633n) {
                long j10 = this.f13629j;
                long j11 = rawVarint32;
                ByteBuffer byteBufferO = o(j10, j10 + j11);
                this.f13629j += j11;
                return ByteString.wrap(byteBufferO);
            }
            byte[] bArr = new byte[rawVarint32];
            long j12 = rawVarint32;
            y1.p(this.f13629j, bArr, 0L, j12);
            this.f13629j += j12;
            return ByteString.wrap(bArr);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readRawLittleEndian64());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readEnum() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readRawLittleEndian32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void readGroup(int i10, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i11 = this.f13588a;
            if (i11 >= this.f13589b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            this.f13588a = i11 + 1;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(WireFormat.a(i10, 4));
            this.f13588a--;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            if (this.f13588a >= this.f13589b) {
                throw InvalidProtocolBufferException.recursionLimitExceeded();
            }
            int iPushLimit = pushLimit(rawVarint32);
            this.f13588a++;
            builder.mergeFrom(this, extensionRegistryLite);
            checkLastTagWas(0);
            this.f13588a--;
            popLimit(iPushLimit);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte readRawByte() throws IOException {
            long j10 = this.f13629j;
            if (j10 == this.f13628i) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13629j = 1 + j10;
            return y1.x(j10);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public byte[] readRawBytes(int i10) throws IOException {
            if (i10 < 0 || i10 > k()) {
                if (i10 > 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                if (i10 == 0) {
                    return Internal.f14302c;
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
            byte[] bArr = new byte[i10];
            long j10 = this.f13629j;
            long j11 = i10;
            o(j10, j10 + j11).get(bArr);
            this.f13629j += j11;
            return bArr;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readRawLittleEndian32() throws IOException {
            long j10 = this.f13629j;
            if (this.f13628i - j10 < 4) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13629j = 4 + j10;
            return ((y1.x(j10 + 3) & 255) << 24) | (y1.x(j10) & 255) | ((y1.x(1 + j10) & 255) << 8) | ((y1.x(2 + j10) & 255) << 16);
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readRawLittleEndian64() throws IOException {
            long j10 = this.f13629j;
            if (this.f13628i - j10 < 8) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            this.f13629j = 8 + j10;
            return ((((long) y1.x(j10 + 7)) & 255) << 56) | (((long) y1.x(j10)) & 255) | ((((long) y1.x(1 + j10)) & 255) << 8) | ((((long) y1.x(2 + j10)) & 255) << 16) | ((((long) y1.x(3 + j10)) & 255) << 24) | ((((long) y1.x(4 + j10)) & 255) << 32) | ((((long) y1.x(5 + j10)) & 255) << 40) | ((((long) y1.x(6 + j10)) & 255) << 48);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
        
            if (com.explorestack.protobuf.y1.x(r3) < 0) goto L34;
         */
        @Override // com.explorestack.protobuf.CodedInputStream
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public int readRawVarint32() throws java.io.IOException {
            /*
                r9 = this;
                long r0 = r9.f13629j
                long r2 = r9.f13628i
                int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r2 != 0) goto La
                goto L8e
            La:
                r2 = 1
                long r2 = r2 + r0
                byte r4 = com.explorestack.protobuf.y1.x(r0)
                if (r4 < 0) goto L16
                r9.f13629j = r2
                return r4
            L16:
                long r5 = r9.f13628i
                long r5 = r5 - r2
                r7 = 9
                int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
                if (r5 >= 0) goto L21
                goto L8e
            L21:
                r5 = 2
                long r5 = r5 + r0
                byte r2 = com.explorestack.protobuf.y1.x(r2)
                int r2 = r2 << 7
                r2 = r2 ^ r4
                if (r2 >= 0) goto L31
                r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
                goto L98
            L31:
                r3 = 3
                long r3 = r3 + r0
                byte r5 = com.explorestack.protobuf.y1.x(r5)
                int r5 = r5 << 14
                r2 = r2 ^ r5
                if (r2 < 0) goto L41
                r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
            L3f:
                r5 = r3
                goto L98
            L41:
                r5 = 4
                long r5 = r5 + r0
                byte r3 = com.explorestack.protobuf.y1.x(r3)
                int r3 = r3 << 21
                r2 = r2 ^ r3
                if (r2 >= 0) goto L52
                r0 = -2080896(0xffffffffffe03f80, float:NaN)
                r0 = r0 ^ r2
                goto L98
            L52:
                r3 = 5
                long r3 = r3 + r0
                byte r5 = com.explorestack.protobuf.y1.x(r5)
                int r6 = r5 << 28
                r2 = r2 ^ r6
                r6 = 266354560(0xfe03f80, float:2.2112565E-29)
                r2 = r2 ^ r6
                if (r5 >= 0) goto L96
                r5 = 6
                long r5 = r5 + r0
                byte r3 = com.explorestack.protobuf.y1.x(r3)
                if (r3 >= 0) goto L94
                r3 = 7
                long r3 = r3 + r0
                byte r5 = com.explorestack.protobuf.y1.x(r5)
                if (r5 >= 0) goto L96
                r5 = 8
                long r5 = r5 + r0
                byte r3 = com.explorestack.protobuf.y1.x(r3)
                if (r3 >= 0) goto L94
                long r3 = r0 + r7
                byte r5 = com.explorestack.protobuf.y1.x(r5)
                if (r5 >= 0) goto L96
                r5 = 10
                long r5 = r5 + r0
                byte r0 = com.explorestack.protobuf.y1.x(r3)
                if (r0 >= 0) goto L94
            L8e:
                long r0 = r9.i()
                int r0 = (int) r0
                return r0
            L94:
                r0 = r2
                goto L98
            L96:
                r0 = r2
                goto L3f
            L98:
                r9.f13629j = r5
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.explorestack.protobuf.CodedInputStream.e.readRawVarint32():int");
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readRawVarint64() throws IOException {
            long j10;
            long j11;
            long j12;
            int i10;
            long j13 = this.f13629j;
            if (this.f13628i != j13) {
                long j14 = 1 + j13;
                byte bX = y1.x(j13);
                if (bX >= 0) {
                    this.f13629j = j14;
                    return bX;
                }
                if (this.f13628i - j14 >= 9) {
                    long j15 = 2 + j13;
                    int iX = (y1.x(j14) << 7) ^ bX;
                    if (iX >= 0) {
                        long j16 = 3 + j13;
                        int iX2 = iX ^ (y1.x(j15) << 14);
                        if (iX2 >= 0) {
                            j10 = iX2 ^ 16256;
                            j15 = j16;
                        } else {
                            j15 = 4 + j13;
                            int iX3 = iX2 ^ (y1.x(j16) << 21);
                            if (iX3 < 0) {
                                i10 = (-2080896) ^ iX3;
                            } else {
                                long j17 = 5 + j13;
                                long jX = ((long) iX3) ^ (((long) y1.x(j15)) << 28);
                                if (jX >= 0) {
                                    j12 = 266354560;
                                } else {
                                    long j18 = 6 + j13;
                                    long jX2 = jX ^ (((long) y1.x(j17)) << 35);
                                    if (jX2 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        j17 = 7 + j13;
                                        jX = jX2 ^ (((long) y1.x(j18)) << 42);
                                        if (jX >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            j18 = 8 + j13;
                                            jX2 = jX ^ (((long) y1.x(j17)) << 49);
                                            if (jX2 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                long j19 = j13 + 9;
                                                long jX3 = (jX2 ^ (((long) y1.x(j18)) << 56)) ^ 71499008037633920L;
                                                if (jX3 < 0) {
                                                    long j20 = j13 + 10;
                                                    if (y1.x(j19) >= 0) {
                                                        j15 = j20;
                                                        j10 = jX3;
                                                    }
                                                } else {
                                                    j10 = jX3;
                                                    j15 = j19;
                                                }
                                            }
                                        }
                                    }
                                    j10 = j11 ^ jX2;
                                    j15 = j18;
                                }
                                j10 = j12 ^ jX;
                                j15 = j17;
                            }
                        }
                        this.f13629j = j15;
                        return j10;
                    }
                    i10 = iX ^ WorkInfo.STOP_REASON_FOREGROUND_SERVICE_TIMEOUT;
                    j10 = i10;
                    this.f13629j = j15;
                    return j10;
                }
            }
            return i();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readSFixed32() throws IOException {
            return readRawLittleEndian32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readSFixed64() throws IOException {
            return readRawLittleEndian64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readSInt32() throws IOException {
            return CodedInputStream.decodeZigZag32(readRawVarint32());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readSInt64() throws IOException {
            return CodedInputStream.decodeZigZag64(readRawVarint64());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public String readString() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 <= 0 || rawVarint32 > k()) {
                if (rawVarint32 == 0) {
                    return "";
                }
                if (rawVarint32 < 0) {
                    throw InvalidProtocolBufferException.negativeSize();
                }
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            byte[] bArr = new byte[rawVarint32];
            long j10 = rawVarint32;
            y1.p(this.f13629j, bArr, 0L, j10);
            String str = new String(bArr, Internal.f14300a);
            this.f13629j += j10;
            return str;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public String readStringRequireUtf8() throws IOException {
            int rawVarint32 = readRawVarint32();
            if (rawVarint32 > 0 && rawVarint32 <= k()) {
                String strG = Utf8.g(this.f13625f, g(this.f13629j), rawVarint32);
                this.f13629j += (long) rawVarint32;
                return strG;
            }
            if (rawVarint32 == 0) {
                return "";
            }
            if (rawVarint32 <= 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            throw InvalidProtocolBufferException.truncatedMessage();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readTag() throws IOException {
            if (isAtEnd()) {
                this.f13632m = 0;
                return 0;
            }
            int rawVarint32 = readRawVarint32();
            this.f13632m = rawVarint32;
            if (WireFormat.getTagFieldNumber(rawVarint32) != 0) {
                return this.f13632m;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public int readUInt32() throws IOException {
            return readRawVarint32();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public long readUInt64() throws IOException {
            return readRawVarint64();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        @Deprecated
        public void readUnknownGroup(int i10, MessageLite.Builder builder) throws IOException {
            readGroup(i10, builder, ExtensionRegistryLite.getEmptyRegistry());
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void resetSizeCounter() {
            this.f13630k = this.f13629j;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean skipField(int i10) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                l();
                return true;
            }
            if (tagWireType == 1) {
                skipRawBytes(8);
                return true;
            }
            if (tagWireType == 2) {
                skipRawBytes(readRawVarint32());
                return true;
            }
            if (tagWireType == 3) {
                skipMessage();
                checkLastTagWas(WireFormat.a(WireFormat.getTagFieldNumber(i10), 4));
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidWireType();
            }
            skipRawBytes(4);
            return true;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipMessage() throws IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag));
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipRawBytes(int i10) throws IOException {
            if (i10 >= 0 && i10 <= k()) {
                this.f13629j += (long) i10;
            } else {
                if (i10 >= 0) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                throw InvalidProtocolBufferException.negativeSize();
            }
        }

        private e(ByteBuffer byteBuffer, boolean z10) {
            super();
            this.f13634o = Integer.MAX_VALUE;
            this.f13625f = byteBuffer;
            long jK = y1.k(byteBuffer);
            this.f13627h = jK;
            this.f13628i = ((long) byteBuffer.limit()) + jK;
            long jPosition = jK + ((long) byteBuffer.position());
            this.f13629j = jPosition;
            this.f13630k = jPosition;
            this.f13626g = z10;
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public void skipMessage(CodedOutputStream codedOutputStream) throws IOException {
            int tag;
            do {
                tag = readTag();
                if (tag == 0) {
                    return;
                }
            } while (skipField(tag, codedOutputStream));
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public <T extends MessageLite> T readGroup(int i10, a1 a1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int i11 = this.f13588a;
            if (i11 < this.f13589b) {
                this.f13588a = i11 + 1;
                T t10 = (T) a1Var.parsePartialFrom(this, extensionRegistryLite);
                checkLastTagWas(WireFormat.a(i10, 4));
                this.f13588a--;
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public <T extends MessageLite> T readMessage(a1 a1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            int rawVarint32 = readRawVarint32();
            if (this.f13588a < this.f13589b) {
                int iPushLimit = pushLimit(rawVarint32);
                this.f13588a++;
                T t10 = (T) a1Var.parsePartialFrom(this, extensionRegistryLite);
                checkLastTagWas(0);
                this.f13588a--;
                popLimit(iPushLimit);
                return t10;
            }
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }

        @Override // com.explorestack.protobuf.CodedInputStream
        public boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException {
            int tagWireType = WireFormat.getTagWireType(i10);
            if (tagWireType == 0) {
                long int64 = readInt64();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeUInt64NoTag(int64);
                return true;
            }
            if (tagWireType == 1) {
                long rawLittleEndian64 = readRawLittleEndian64();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeFixed64NoTag(rawLittleEndian64);
                return true;
            }
            if (tagWireType == 2) {
                ByteString bytes = readBytes();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeBytesNoTag(bytes);
                return true;
            }
            if (tagWireType == 3) {
                codedOutputStream.writeRawVarint32(i10);
                skipMessage(codedOutputStream);
                int iA = WireFormat.a(WireFormat.getTagFieldNumber(i10), 4);
                checkLastTagWas(iA);
                codedOutputStream.writeRawVarint32(iA);
                return true;
            }
            if (tagWireType == 4) {
                return false;
            }
            if (tagWireType == 5) {
                int rawLittleEndian32 = readRawLittleEndian32();
                codedOutputStream.writeRawVarint32(i10);
                codedOutputStream.writeFixed32NoTag(rawLittleEndian32);
                return true;
            }
            throw InvalidProtocolBufferException.invalidWireType();
        }
    }

    static CodedInputStream b(Iterable iterable, boolean z10) {
        Iterator it = iterable.iterator();
        int i10 = 0;
        int iRemaining = 0;
        while (it.hasNext()) {
            ByteBuffer byteBuffer = (ByteBuffer) it.next();
            iRemaining += byteBuffer.remaining();
            i10 = byteBuffer.hasArray() ? i10 | 1 : byteBuffer.isDirect() ? i10 | 2 : i10 | 4;
        }
        return i10 == 2 ? new c(iterable, iRemaining, z10) : newInstance(new a0(iterable));
    }

    static CodedInputStream c(ByteBuffer byteBuffer, boolean z10) {
        if (byteBuffer.hasArray()) {
            return d(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), z10);
        }
        if (byteBuffer.isDirect() && e.h()) {
            return new e(byteBuffer, z10);
        }
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.duplicate().get(bArr);
        return d(bArr, 0, iRemaining, true);
    }

    static CodedInputStream d(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.pushLimit(i11);
            return bVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int decodeZigZag32(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long decodeZigZag64(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static CodedInputStream newInstance(InputStream inputStream) {
        return newInstance(inputStream, 4096);
    }

    public static int readRawVarint32(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if ((i14 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    final void a() {
        this.f13592e = true;
    }

    public abstract void checkLastTagWas(int i10) throws InvalidProtocolBufferException;

    final boolean e() {
        return this.f13592e;
    }

    public abstract void enableAliasing(boolean z10);

    final void f() {
        this.f13592e = false;
    }

    public abstract int getBytesUntilLimit();

    public abstract int getLastTag();

    public abstract int getTotalBytesRead();

    public abstract boolean isAtEnd() throws IOException;

    public abstract void popLimit(int i10);

    public abstract int pushLimit(int i10) throws InvalidProtocolBufferException;

    public abstract boolean readBool() throws IOException;

    public abstract byte[] readByteArray() throws IOException;

    public abstract ByteBuffer readByteBuffer() throws IOException;

    public abstract ByteString readBytes() throws IOException;

    public abstract double readDouble() throws IOException;

    public abstract int readEnum() throws IOException;

    public abstract int readFixed32() throws IOException;

    public abstract long readFixed64() throws IOException;

    public abstract float readFloat() throws IOException;

    public abstract <T extends MessageLite> T readGroup(int i10, a1 a1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    public abstract void readGroup(int i10, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    public abstract int readInt32() throws IOException;

    public abstract long readInt64() throws IOException;

    public abstract <T extends MessageLite> T readMessage(a1 a1Var, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    public abstract void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) throws IOException;

    public abstract byte readRawByte() throws IOException;

    public abstract byte[] readRawBytes(int i10) throws IOException;

    public abstract int readRawLittleEndian32() throws IOException;

    public abstract long readRawLittleEndian64() throws IOException;

    public abstract int readRawVarint32() throws IOException;

    public abstract long readRawVarint64() throws IOException;

    public abstract int readSFixed32() throws IOException;

    public abstract long readSFixed64() throws IOException;

    public abstract int readSInt32() throws IOException;

    public abstract long readSInt64() throws IOException;

    public abstract String readString() throws IOException;

    public abstract String readStringRequireUtf8() throws IOException;

    public abstract int readTag() throws IOException;

    public abstract int readUInt32() throws IOException;

    public abstract long readUInt64() throws IOException;

    @Deprecated
    public abstract void readUnknownGroup(int i10, MessageLite.Builder builder) throws IOException;

    public abstract void resetSizeCounter();

    public final int setRecursionLimit(int i10) {
        if (i10 >= 0) {
            int i11 = this.f13589b;
            this.f13589b = i10;
            return i11;
        }
        throw new IllegalArgumentException("Recursion limit cannot be negative: " + i10);
    }

    public final int setSizeLimit(int i10) {
        if (i10 >= 0) {
            int i11 = this.f13590c;
            this.f13590c = i10;
            return i11;
        }
        throw new IllegalArgumentException("Size limit cannot be negative: " + i10);
    }

    public abstract boolean skipField(int i10) throws IOException;

    @Deprecated
    public abstract boolean skipField(int i10, CodedOutputStream codedOutputStream) throws IOException;

    public abstract void skipMessage() throws IOException;

    public abstract void skipMessage(CodedOutputStream codedOutputStream) throws IOException;

    public abstract void skipRawBytes(int i10) throws IOException;

    private CodedInputStream() {
        this.f13589b = 100;
        this.f13590c = Integer.MAX_VALUE;
        this.f13592e = false;
    }

    public static CodedInputStream newInstance(InputStream inputStream, int i10) {
        if (i10 > 0) {
            return inputStream == null ? newInstance(Internal.f14302c) : new d(inputStream, i10);
        }
        throw new IllegalArgumentException("bufferSize must be > 0");
    }

    public static CodedInputStream newInstance(Iterable<ByteBuffer> iterable) {
        if (!e.h()) {
            return newInstance(new a0(iterable));
        }
        return b(iterable, false);
    }

    public static CodedInputStream newInstance(byte[] bArr) {
        return newInstance(bArr, 0, bArr.length);
    }

    public static CodedInputStream newInstance(byte[] bArr, int i10, int i11) {
        return d(bArr, i10, i11, false);
    }

    public static CodedInputStream newInstance(ByteBuffer byteBuffer) {
        return c(byteBuffer, false);
    }
}

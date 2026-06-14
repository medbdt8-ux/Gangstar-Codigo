package com.explorestack.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
abstract class AllocatedBuffer {

    static class a extends AllocatedBuffer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ByteBuffer f13521a;

        a(ByteBuffer byteBuffer) {
            this.f13521a = byteBuffer;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public byte[] array() {
            return this.f13521a.array();
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public int arrayOffset() {
            return this.f13521a.arrayOffset();
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public boolean hasArray() {
            return this.f13521a.hasArray();
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public boolean hasNioBuffer() {
            return true;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public int limit() {
            return this.f13521a.limit();
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public ByteBuffer nioBuffer() {
            return this.f13521a;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public int position() {
            return this.f13521a.position();
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public int remaining() {
            return this.f13521a.remaining();
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public AllocatedBuffer position(int i10) {
            this.f13521a.position(i10);
            return this;
        }
    }

    static class b extends AllocatedBuffer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f13522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ byte[] f13523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f13524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f13525d;

        b(byte[] bArr, int i10, int i11) {
            this.f13523b = bArr;
            this.f13524c = i10;
            this.f13525d = i11;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public byte[] array() {
            return this.f13523b;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public int arrayOffset() {
            return this.f13524c;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public boolean hasArray() {
            return true;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public boolean hasNioBuffer() {
            return false;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public int limit() {
            return this.f13525d;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public ByteBuffer nioBuffer() {
            throw new UnsupportedOperationException();
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public int position() {
            return this.f13522a;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public int remaining() {
            return this.f13525d - this.f13522a;
        }

        @Override // com.explorestack.protobuf.AllocatedBuffer
        public AllocatedBuffer position(int i10) {
            if (i10 >= 0 && i10 <= this.f13525d) {
                this.f13522a = i10;
                return this;
            }
            throw new IllegalArgumentException("Invalid position: " + i10);
        }
    }

    AllocatedBuffer() {
    }

    private static AllocatedBuffer a(byte[] bArr, int i10, int i11) {
        return new b(bArr, i10, i11);
    }

    public static AllocatedBuffer wrap(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public abstract byte[] array();

    public abstract int arrayOffset();

    public abstract boolean hasArray();

    public abstract boolean hasNioBuffer();

    public abstract int limit();

    public abstract ByteBuffer nioBuffer();

    public abstract int position();

    public abstract AllocatedBuffer position(int i10);

    public abstract int remaining();

    public static AllocatedBuffer wrap(byte[] bArr, int i10, int i11) {
        if (i10 < 0 || i11 < 0 || i10 + i11 > bArr.length) {
            throw new IndexOutOfBoundsException(String.format("bytes.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), Integer.valueOf(i10), Integer.valueOf(i11)));
        }
        return a(bArr, i10, i11);
    }

    public static AllocatedBuffer wrap(ByteBuffer byteBuffer) {
        Internal.b(byteBuffer, "buffer");
        return new a(byteBuffer);
    }
}

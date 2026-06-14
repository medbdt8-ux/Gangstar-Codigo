package com.explorestack.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
abstract class BufferAllocator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final BufferAllocator f13587a = new a();

    static class a extends BufferAllocator {
        a() {
        }

        @Override // com.explorestack.protobuf.BufferAllocator
        public AllocatedBuffer allocateDirectBuffer(int i10) {
            return AllocatedBuffer.wrap(ByteBuffer.allocateDirect(i10));
        }

        @Override // com.explorestack.protobuf.BufferAllocator
        public AllocatedBuffer allocateHeapBuffer(int i10) {
            return AllocatedBuffer.wrap(new byte[i10]);
        }
    }

    BufferAllocator() {
    }

    public static BufferAllocator unpooled() {
        return f13587a;
    }

    public abstract AllocatedBuffer allocateDirectBuffer(int i10);

    public abstract AllocatedBuffer allocateHeapBuffer(int i10);
}

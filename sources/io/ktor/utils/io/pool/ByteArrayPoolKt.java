package io.ktor.utils.io.pool;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ByteArrayPoolKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ObjectPool f70089a = new a();

    public static final class a extends io.ktor.utils.io.pool.a {
        a() {
            super(128);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.io.pool.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public byte[] produceInstance() {
            return new byte[4096];
        }
    }

    @NotNull
    public static final ObjectPool getByteArrayPool() {
        return f70089a;
    }
}

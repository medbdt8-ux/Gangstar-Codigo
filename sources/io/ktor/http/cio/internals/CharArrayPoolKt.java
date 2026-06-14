package io.ktor.http.cio.internals;

import io.ktor.utils.io.pool.ObjectPool;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class CharArrayPoolKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ObjectPool f69571a;

    public static final class a extends io.ktor.utils.io.pool.b {
        a() {
        }

        @Override // io.ktor.utils.io.pool.b, io.ktor.utils.io.pool.ObjectPool
        public char[] borrow() {
            return new char[2048];
        }
    }

    public static final class b extends io.ktor.utils.io.pool.a {
        b() {
            super(4096);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // io.ktor.utils.io.pool.a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public char[] produceInstance() {
            return new char[2048];
        }
    }

    static {
        f69571a = CharArrayPoolJvmKt.isPoolingDisabled() ? new a() : new b();
    }

    @NotNull
    public static final ObjectPool getCharArrayPool() {
        return f69571a;
    }
}

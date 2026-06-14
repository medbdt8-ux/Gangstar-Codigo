package com.google.common.hash;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
final class LongAddables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.common.base.k f27658a;

    private static final class PureJavaLongAddable extends AtomicLong implements o {
        private PureJavaLongAddable() {
        }

        @Override // com.google.common.hash.o
        public void add(long j10) {
            getAndAdd(j10);
        }

        @Override // com.google.common.hash.o
        public void increment() {
            getAndIncrement();
        }

        @Override // com.google.common.hash.o
        public long sum() {
            return get();
        }

        /* synthetic */ PureJavaLongAddable(a aVar) {
            this();
        }
    }

    class a implements com.google.common.base.k {
        a() {
        }

        @Override // com.google.common.base.k
        public o get() {
            return new LongAdder();
        }
    }

    class b implements com.google.common.base.k {
        b() {
        }

        @Override // com.google.common.base.k
        public o get() {
            return new PureJavaLongAddable(null);
        }
    }

    static {
        com.google.common.base.k bVar;
        try {
            new LongAdder();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        f27658a = bVar;
    }

    public static o create() {
        return (o) f27658a.get();
    }
}

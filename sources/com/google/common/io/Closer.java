package com.google.common.io;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes6.dex */
public final class Closer implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f27800e = new a() { // from class: com.google.common.io.h
        @Override // com.google.common.io.Closer.a
        public final void suppress(Closeable closeable, Throwable th, Throwable th2) {
            Closer.b(closeable, th, th2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f27801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deque f27802b = new ArrayDeque(4);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Throwable f27803c;

    interface a {
        void suppress(Closeable closeable, Throwable th, Throwable th2);
    }

    Closer(a aVar) {
        this.f27801a = (a) Preconditions.checkNotNull(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(Closeable closeable, Throwable th, Throwable th2) {
        if (th == th2) {
            return;
        }
        try {
            th.addSuppressed(th2);
        } catch (Throwable unused) {
            Closeables.f27799a.log(Level.WARNING, "Suppressing exception thrown when closing " + closeable, th2);
        }
    }

    public static Closer create() {
        return new Closer(f27800e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        Throwable th = this.f27803c;
        while (!this.f27802b.isEmpty()) {
            Closeable closeable = (Closeable) this.f27802b.removeFirst();
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.f27801a.suppress(closeable, th, th2);
                }
            }
        }
        if (this.f27803c != null || th == null) {
            return;
        }
        Throwables.throwIfInstanceOf(th, IOException.class);
        Throwables.throwIfUnchecked(th);
        throw new AssertionError(th);
    }

    public <C extends Closeable> C register(C c10) {
        if (c10 != null) {
            this.f27802b.addFirst(c10);
        }
        return c10;
    }

    public RuntimeException rethrow(Throwable th) throws Throwable {
        Preconditions.checkNotNull(th);
        this.f27803c = th;
        Throwables.throwIfInstanceOf(th, IOException.class);
        Throwables.throwIfUnchecked(th);
        throw new RuntimeException(th);
    }

    public <X extends Exception> RuntimeException rethrow(Throwable th, Class<X> cls) throws Exception {
        Preconditions.checkNotNull(th);
        this.f27803c = th;
        Throwables.throwIfInstanceOf(th, IOException.class);
        Throwables.throwIfInstanceOf(th, cls);
        Throwables.throwIfUnchecked(th);
        throw new RuntimeException(th);
    }

    public <X1 extends Exception, X2 extends Exception> RuntimeException rethrow(Throwable th, Class<X1> cls, Class<X2> cls2) throws Exception {
        Preconditions.checkNotNull(th);
        this.f27803c = th;
        Throwables.throwIfInstanceOf(th, IOException.class);
        Throwables.throwIfInstanceOf(th, cls);
        Throwables.throwIfInstanceOf(th, cls2);
        Throwables.throwIfUnchecked(th);
        throw new RuntimeException(th);
    }
}

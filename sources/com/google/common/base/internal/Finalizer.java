package com.google.common.base.internal;

import java.lang.ref.PhantomReference;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public class Finalizer implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f26142e = Logger.getLogger(Finalizer.class.getName());

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Constructor f26143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Field f26144g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference f26145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PhantomReference f26146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReferenceQueue f26147c;

    static {
        Constructor constructorC = c();
        f26143f = constructorC;
        f26144g = constructorC == null ? e() : null;
    }

    private boolean a(Reference reference) {
        Reference referencePoll;
        Method methodD = d();
        if (methodD == null || !b(reference, methodD)) {
            return false;
        }
        do {
            referencePoll = this.f26147c.poll();
            if (referencePoll == null) {
                return true;
            }
        } while (b(referencePoll, methodD));
        return false;
    }

    private boolean b(Reference reference, Method method) {
        reference.clear();
        if (reference == this.f26146b) {
            return false;
        }
        try {
            method.invoke(reference, null);
            return true;
        } catch (Throwable th) {
            f26142e.log(Level.SEVERE, "Error cleaning up after reference.", th);
            return true;
        }
    }

    private static Constructor c() {
        try {
            return Thread.class.getConstructor(ThreadGroup.class, Runnable.class, String.class, Long.TYPE, Boolean.TYPE);
        } catch (Throwable unused) {
            return null;
        }
    }

    private Method d() {
        Class cls = (Class) this.f26145a.get();
        if (cls == null) {
            return null;
        }
        try {
            return cls.getMethod("finalizeReferent", null);
        } catch (NoSuchMethodException e10) {
            throw new AssertionError(e10);
        }
    }

    private static Field e() {
        try {
            Field declaredField = Thread.class.getDeclaredField("inheritableThreadLocals");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            f26142e.log(Level.INFO, "Couldn't access Thread.inheritableThreadLocals. Reference finalizer threads will inherit thread local values.");
            return null;
        }
    }

    public static void startFinalizer(Class<?> cls, ReferenceQueue<Object> referenceQueue, PhantomReference<Object> phantomReference) {
        cls.getName();
        throw new IllegalArgumentException("Expected com.google.common.base.FinalizableReference.");
    }

    @Override // java.lang.Runnable
    public void run() {
        while (a(this.f26147c.remove())) {
        }
    }
}

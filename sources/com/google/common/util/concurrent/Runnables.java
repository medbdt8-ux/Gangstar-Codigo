package com.google.common.util.concurrent;

/* JADX INFO: loaded from: classes5.dex */
public final class Runnables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Runnable f28315a = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    public static Runnable doNothing() {
        return f28315a;
    }
}

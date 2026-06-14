package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f28402a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile Logger f28404c;

    j0(Class cls) {
        this.f28403b = cls.getName();
    }

    Logger a() {
        Logger logger = this.f28404c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f28402a) {
            try {
                Logger logger2 = this.f28404c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f28403b);
                this.f28404c = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

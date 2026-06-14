package com.ironsource;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class Q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f35619a = a.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f35620b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f35621c;

    enum a {
        NOT_READY,
        READY
    }

    public Q3(String str) {
        this.f35621c = str;
    }

    public synchronized void a(Runnable runnable) {
        if (this.f35619a != a.READY) {
            this.f35620b.add(runnable);
        } else {
            runnable.run();
        }
    }

    public synchronized void b() {
        this.f35619a = a.NOT_READY;
    }

    public synchronized void c() {
        this.f35619a = a.READY;
    }

    public synchronized void a() {
        try {
            Object[] array = this.f35620b.toArray();
            for (int i10 = 0; i10 < array.length; i10++) {
                ((Runnable) array[i10]).run();
                array[i10] = null;
            }
            this.f35620b.clear();
        } catch (Throwable th) {
            throw th;
        }
    }
}

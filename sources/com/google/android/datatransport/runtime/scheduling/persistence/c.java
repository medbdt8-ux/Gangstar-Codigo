package com.google.android.datatransport.runtime.scheduling.persistence;

import com.google.android.datatransport.runtime.scheduling.persistence.a;

/* JADX INFO: loaded from: classes5.dex */
abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c f20959a = a().f(10485760).d(200).b(10000).c(604800000).e(81920).a();

    static abstract class a {
        a() {
        }

        abstract c a();

        abstract a b(int i10);

        abstract a c(long j10);

        abstract a d(int i10);

        abstract a e(int i10);

        abstract a f(long j10);
    }

    c() {
    }

    static a a() {
        return new a.b();
    }

    abstract int b();

    abstract long c();

    abstract int d();

    abstract int e();

    abstract long f();
}

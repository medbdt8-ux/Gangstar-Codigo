package com.bykv.vk.openvk.preload.a;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d<IN, OUT> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static AtomicLong f11274d = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f11275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    IN f11276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    OUT f11277c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.a.b.a f11278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f11279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f11280g;

    public abstract Object a(b<OUT> bVar, IN in) throws Throwable;

    protected void a(Object... objArr) {
    }

    public final long b() {
        return this.f11280g;
    }

    final void c() {
        com.bykv.vk.openvk.preload.a.b.a aVar = this.f11278e;
        if (aVar == null) {
            return;
        }
        aVar.a(this.f11279f, this);
    }

    final void d() {
        com.bykv.vk.openvk.preload.a.b.a aVar = this.f11278e;
        if (aVar == null) {
            return;
        }
        aVar.c(this.f11279f, this);
    }

    final void e() {
        com.bykv.vk.openvk.preload.a.b.a aVar = this.f11278e;
        if (aVar == null) {
            return;
        }
        aVar.b(this.f11279f, this);
    }

    public final OUT f() {
        return this.f11277c;
    }

    final void a(b bVar, d dVar, IN in, com.bykv.vk.openvk.preload.a.b.a aVar, Object[] objArr) {
        this.f11279f = new m(bVar);
        this.f11275a = dVar;
        this.f11276b = in;
        this.f11278e = aVar;
        if (dVar != null) {
            this.f11280g = dVar.f11280g;
        } else {
            long andIncrement = f11274d.getAndIncrement();
            this.f11280g = andIncrement;
            if (andIncrement < 0) {
                throw new RuntimeException("Pipeline ID use up!");
            }
        }
        a(objArr);
    }

    final void b(Throwable th) {
        com.bykv.vk.openvk.preload.a.b.a aVar = this.f11278e;
        if (aVar == null) {
            return;
        }
        aVar.a(this.f11279f, this, th);
    }

    final void c(Throwable th) {
        com.bykv.vk.openvk.preload.a.b.a aVar = this.f11278e;
        if (aVar == null) {
            return;
        }
        aVar.b(this.f11279f, this, th);
    }

    protected final void d(Throwable th) {
        com.bykv.vk.openvk.preload.a.b.a aVar = this.f11278e;
        if (aVar == null) {
            return;
        }
        aVar.c(this.f11279f, this, th);
    }
}

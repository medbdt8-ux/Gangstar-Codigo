package com.iab.omid.library.jungroup.walking.async;

import java.util.ArrayDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f33417b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f33418c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f33416a = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public final void a() {
        c cVar = (c) this.f33417b.poll();
        this.f33418c = cVar;
        if (cVar != null) {
            cVar.a(this.f33416a);
        }
    }

    public final void a(c cVar) {
        cVar.f33414a = this;
        this.f33417b.add(cVar);
        if (this.f33418c == null) {
            a();
        }
    }
}

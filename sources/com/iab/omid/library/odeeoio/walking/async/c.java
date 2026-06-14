package com.iab.omid.library.odeeoio.walking.async;

import com.iab.omid.library.odeeoio.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class c implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f33832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f33833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f33834c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f33835d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f33832a = linkedBlockingQueue;
        this.f33833b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b bVarPoll = this.f33834c.poll();
        this.f33835d = bVarPoll;
        if (bVarPoll != null) {
            bVarPoll.a(this.f33833b);
        }
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f33834c.add(bVar);
        if (this.f33835d == null) {
            a();
        }
    }

    @Override // com.iab.omid.library.odeeoio.walking.async.b.a
    public void a(b bVar) {
        this.f33835d = null;
        a();
    }
}

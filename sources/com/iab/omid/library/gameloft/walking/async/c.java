package com.iab.omid.library.gameloft.walking.async;

import com.iab.omid.library.gameloft.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class c implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f33161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f33162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f33163c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f33164d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f33161a = linkedBlockingQueue;
        this.f33162b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b bVarPoll = this.f33163c.poll();
        this.f33164d = bVarPoll;
        if (bVarPoll != null) {
            bVarPoll.a(this.f33162b);
        }
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f33163c.add(bVar);
        if (this.f33164d == null) {
            a();
        }
    }

    @Override // com.iab.omid.library.gameloft.walking.async.b.a
    public void a(b bVar) {
        this.f33164d = null;
        a();
    }
}

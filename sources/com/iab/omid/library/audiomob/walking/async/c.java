package com.iab.omid.library.audiomob.walking.async;

import com.iab.omid.library.audiomob.walking.async.b;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class c implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<Runnable> f32767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f32768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<b> f32769c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f32770d = null;

    public c() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.f32767a = linkedBlockingQueue;
        this.f32768b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    private void a() {
        b bVarPoll = this.f32769c.poll();
        this.f32770d = bVarPoll;
        if (bVarPoll != null) {
            bVarPoll.a(this.f32768b);
        }
    }

    public void b(b bVar) {
        bVar.a(this);
        this.f32769c.add(bVar);
        if (this.f32770d == null) {
            a();
        }
    }

    @Override // com.iab.omid.library.audiomob.walking.async.b.a
    public void a(b bVar) {
        this.f32770d = null;
        a();
    }
}

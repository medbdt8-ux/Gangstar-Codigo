package org.slf4j.helpers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public class h implements vd.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile boolean f81505a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f81506b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final LinkedBlockingQueue f81507c = new LinkedBlockingQueue();

    public void clear() {
        this.f81506b.clear();
        this.f81507c.clear();
    }

    public LinkedBlockingQueue<org.slf4j.event.d> getEventQueue() {
        return this.f81507c;
    }

    @Override // vd.a
    public synchronized vd.c getLogger(String str) {
        g gVar;
        gVar = (g) this.f81506b.get(str);
        if (gVar == null) {
            gVar = new g(str, this.f81507c, this.f81505a);
            this.f81506b.put(str, gVar);
        }
        return gVar;
    }

    public List<String> getLoggerNames() {
        return new ArrayList(this.f81506b.keySet());
    }

    public List<g> getLoggers() {
        return new ArrayList(this.f81506b.values());
    }

    public void postInitialization() {
        this.f81505a = true;
    }
}

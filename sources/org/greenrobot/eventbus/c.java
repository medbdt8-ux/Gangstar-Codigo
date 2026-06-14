package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.greenrobot.eventbus.Logger;
import org.greenrobot.eventbus.android.AndroidComponents;

/* JADX INFO: loaded from: classes10.dex */
public class c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ExecutorService f81380n = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f81385e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f81387g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f81388h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    List f81390j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    List f81391k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Logger f81392l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    rd.a f81393m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f81381a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f81382b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f81383c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f81384d = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f81386f = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ExecutorService f81389i = f81380n;

    c() {
    }

    Logger a() {
        Logger logger = this.f81392l;
        return logger != null ? logger : Logger.Default.get();
    }

    public c addIndex(td.b bVar) {
        if (this.f81391k == null) {
            this.f81391k = new ArrayList();
        }
        this.f81391k.add(bVar);
        return this;
    }

    rd.a b() {
        rd.a aVar = this.f81393m;
        if (aVar != null) {
            return aVar;
        }
        if (AndroidComponents.areAvailable()) {
            return AndroidComponents.get().f81375b;
        }
        return null;
    }

    public EventBus build() {
        return new EventBus(this);
    }

    public c eventInheritance(boolean z10) {
        this.f81386f = z10;
        return this;
    }

    public c executorService(ExecutorService executorService) {
        this.f81389i = executorService;
        return this;
    }

    public c ignoreGeneratedIndex(boolean z10) {
        this.f81387g = z10;
        return this;
    }

    public EventBus installDefaultEventBus() {
        EventBus eventBus;
        synchronized (EventBus.class) {
            try {
                if (EventBus.f81342s != null) {
                    throw new EventBusException("Default instance already exists. It may be only set once before it's used the first time to ensure consistent behavior.");
                }
                EventBus.f81342s = build();
                eventBus = EventBus.f81342s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eventBus;
    }

    public c logNoSubscriberMessages(boolean z10) {
        this.f81382b = z10;
        return this;
    }

    public c logSubscriberExceptions(boolean z10) {
        this.f81381a = z10;
        return this;
    }

    public c logger(Logger logger) {
        this.f81392l = logger;
        return this;
    }

    public c sendNoSubscriberEvent(boolean z10) {
        this.f81384d = z10;
        return this;
    }

    public c sendSubscriberExceptionEvent(boolean z10) {
        this.f81383c = z10;
        return this;
    }

    public c skipMethodVerificationFor(Class<?> cls) {
        if (this.f81390j == null) {
            this.f81390j = new ArrayList();
        }
        this.f81390j.add(cls);
        return this;
    }

    public c strictMethodVerification(boolean z10) {
        this.f81388h = z10;
        return this;
    }

    public c throwSubscriberException(boolean z10) {
        this.f81385e = z10;
        return this;
    }
}

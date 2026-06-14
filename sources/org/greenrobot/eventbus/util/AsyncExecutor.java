package org.greenrobot.eventbus.util;

import java.lang.reflect.Constructor;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes10.dex */
public class AsyncExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f81425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Constructor f81426b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final EventBus f81427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f81428d;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Executor f81429a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Class f81430b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private EventBus f81431c;

        public AsyncExecutor build() {
            return buildForScope(null);
        }

        public AsyncExecutor buildForScope(Object obj) {
            if (this.f81431c == null) {
                this.f81431c = EventBus.getDefault();
            }
            if (this.f81429a == null) {
                this.f81429a = Executors.newCachedThreadPool();
            }
            if (this.f81430b == null) {
                this.f81430b = ud.c.class;
            }
            return new AsyncExecutor(this.f81429a, this.f81431c, this.f81430b, obj);
        }

        public b eventBus(EventBus eventBus) {
            this.f81431c = eventBus;
            return this;
        }

        public b failureEventType(Class<?> cls) {
            this.f81430b = cls;
            return this;
        }

        public b threadPool(Executor executor) {
            this.f81429a = executor;
            return this;
        }

        private b() {
        }
    }

    public interface c {
        void run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(c cVar) {
        try {
            cVar.run();
        } catch (Exception e10) {
            try {
                Object objNewInstance = this.f81426b.newInstance(e10);
                if (objNewInstance instanceof ud.b) {
                    ((ud.b) objNewInstance).setExecutionScope(this.f81428d);
                }
                this.f81427c.post(objNewInstance);
            } catch (Exception e11) {
                this.f81427c.getLogger().log(Level.SEVERE, "Original exception:", e10);
                throw new RuntimeException("Could not create failure event", e11);
            }
        }
    }

    public static b builder() {
        return new b();
    }

    public static AsyncExecutor create() {
        return new b().build();
    }

    public void execute(final c cVar) {
        this.f81425a.execute(new Runnable(cVar) { // from class: ud.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f82759a.b(null);
            }
        });
    }

    private AsyncExecutor(Executor executor, EventBus eventBus, Class cls, Object obj) {
        this.f81425a = executor;
        this.f81427c = eventBus;
        this.f81428d = obj;
        try {
            this.f81426b = cls.getConstructor(Throwable.class);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException("Failure event class must have a constructor with one parameter of type Throwable", e10);
        }
    }
}

package com.google.firebase.components;

import androidx.annotation.NonNull;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes5.dex */
class OptionalProvider<T> implements Provider<T>, Deferred<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Deferred.DeferredHandler f28578c = new Deferred.DeferredHandler() { // from class: com.google.firebase.components.o
        @Override // com.google.firebase.inject.Deferred.DeferredHandler
        public final void handle(Provider provider) {
            OptionalProvider.e(provider);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Provider f28579d = new Provider() { // from class: com.google.firebase.components.p
        @Override // com.google.firebase.inject.Provider
        public final Object get() {
            return OptionalProvider.f();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Deferred.DeferredHandler f28580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Provider f28581b;

    private OptionalProvider(Deferred.DeferredHandler deferredHandler, Provider provider) {
        this.f28580a = deferredHandler;
        this.f28581b = provider;
    }

    static OptionalProvider d() {
        return new OptionalProvider(f28578c, f28579d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(Provider provider) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object f() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(Deferred.DeferredHandler deferredHandler, Deferred.DeferredHandler deferredHandler2, Provider provider) {
        deferredHandler.handle(provider);
        deferredHandler2.handle(provider);
    }

    static OptionalProvider h(Provider provider) {
        return new OptionalProvider(null, provider);
    }

    @Override // com.google.firebase.inject.Provider
    public T get() {
        return (T) this.f28581b.get();
    }

    void i(Provider provider) {
        Deferred.DeferredHandler deferredHandler;
        if (this.f28581b != f28579d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            deferredHandler = this.f28580a;
            this.f28580a = null;
            this.f28581b = provider;
        }
        deferredHandler.handle(provider);
    }

    @Override // com.google.firebase.inject.Deferred
    public void whenAvailable(@NonNull final Deferred.DeferredHandler<T> deferredHandler) {
        Provider<T> provider;
        Provider<T> provider2;
        Provider<T> provider3 = this.f28581b;
        Provider<T> provider4 = f28579d;
        if (provider3 != provider4) {
            deferredHandler.handle(provider3);
            return;
        }
        synchronized (this) {
            provider = this.f28581b;
            if (provider != provider4) {
                provider2 = provider;
            } else {
                final Deferred.DeferredHandler deferredHandler2 = this.f28580a;
                this.f28580a = new Deferred.DeferredHandler() { // from class: com.google.firebase.components.q
                    @Override // com.google.firebase.inject.Deferred.DeferredHandler
                    public final void handle(Provider provider5) {
                        OptionalProvider.g(deferredHandler2, deferredHandler, provider5);
                    }
                };
                provider2 = null;
            }
        }
        if (provider2 != null) {
            deferredHandler.handle(provider);
        }
    }
}

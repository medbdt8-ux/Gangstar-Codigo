package dagger.hilt.android.internal.lifecycle;

import android.app.Application;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.internal.b;
import gc.a;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class DefaultViewModelFactories_InternalFactoryFactory_Factory implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f54329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f54330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f54331c;

    public DefaultViewModelFactories_InternalFactoryFactory_Factory(a aVar, a aVar2, a aVar3) {
        this.f54329a = aVar;
        this.f54330b = aVar2;
        this.f54331c = aVar3;
    }

    public static DefaultViewModelFactories_InternalFactoryFactory_Factory create(a aVar, a aVar2, a aVar3) {
        return new DefaultViewModelFactories_InternalFactoryFactory_Factory(aVar, aVar2, aVar3);
    }

    public static DefaultViewModelFactories.c newInstance(Application application, Set<String> set, p6.a aVar) {
        return new DefaultViewModelFactories.c(application, set, aVar);
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    public DefaultViewModelFactories.c get() {
        Application application = (Application) this.f54329a.get();
        Set set = (Set) this.f54330b.get();
        coil.intercept.a.a(this.f54331c.get());
        return newInstance(application, set, null);
    }
}

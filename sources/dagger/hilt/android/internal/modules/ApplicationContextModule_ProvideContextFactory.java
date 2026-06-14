package dagger.hilt.android.internal.modules;

import android.content.Context;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class ApplicationContextModule_ProvideContextFactory implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f54349a;

    public ApplicationContextModule_ProvideContextFactory(b bVar) {
        this.f54349a = bVar;
    }

    public static ApplicationContextModule_ProvideContextFactory create(b bVar) {
        return new ApplicationContextModule_ProvideContextFactory(bVar);
    }

    public static Context provideContext(b bVar) {
        return (Context) Preconditions.checkNotNullFromProvides(bVar.b());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    public Context get() {
        return provideContext(this.f54349a);
    }
}

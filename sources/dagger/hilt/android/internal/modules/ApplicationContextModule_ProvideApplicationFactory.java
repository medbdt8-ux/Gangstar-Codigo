package dagger.hilt.android.internal.modules;

import android.app.Application;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class ApplicationContextModule_ProvideApplicationFactory implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f54348a;

    public ApplicationContextModule_ProvideApplicationFactory(b bVar) {
        this.f54348a = bVar;
    }

    public static ApplicationContextModule_ProvideApplicationFactory create(b bVar) {
        return new ApplicationContextModule_ProvideApplicationFactory(bVar);
    }

    public static Application provideApplication(b bVar) {
        return (Application) Preconditions.checkNotNullFromProvides(bVar.a());
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    public Application get() {
        return provideApplication(this.f54348a);
    }
}

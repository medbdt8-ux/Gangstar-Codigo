package dagger.hilt.android.internal.modules;

import android.app.Application;
import android.content.Context;
import dagger.hilt.android.internal.Contexts;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f54350a;

    public b(Context context) {
        this.f54350a = context;
    }

    Application a() {
        return Contexts.getApplication(this.f54350a);
    }

    Context b() {
        return this.f54350a;
    }
}

package dagger.hilt.android;

import android.app.Application;
import android.content.Context;
import coil.intercept.a;
import dagger.hilt.android.internal.Contexts;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class EarlyEntryPoints {
    public static <T> T get(Context context, Class<T> cls) {
        Application application = Contexts.getApplication(context);
        Preconditions.checkState(false, "Expected application context to implement GeneratedComponentManagerHolder. Check that you're passing in an application context that uses Hilt.", new Object[0]);
        a.a(application);
        throw null;
    }
}

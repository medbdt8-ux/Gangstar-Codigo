package dagger.hilt.android.migration;

import android.app.Application;
import androidx.annotation.NonNull;
import coil.intercept.a;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class CustomInjection {
    public static void inject(@NonNull Application application) {
        Preconditions.checkNotNull(application);
        Preconditions.checkArgument(false, "'%s' is not a custom inject application. Check that you have annotated the application with both @HiltAndroidApp and @CustomInject.", application.getClass());
        a.a(application);
        throw null;
    }
}

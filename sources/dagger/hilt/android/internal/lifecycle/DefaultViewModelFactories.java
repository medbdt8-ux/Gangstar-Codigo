package dagger.hilt.android.internal.lifecycle;

import android.app.Application;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import dagger.hilt.EntryPoints;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class DefaultViewModelFactories {

    public interface a {
    }

    public interface b {
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Application f54327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f54328b;

        c(Application application, Set set, p6.a aVar) {
            this.f54327a = application;
            this.f54328b = set;
        }
    }

    public static ViewModelProvider.Factory getActivityFactory(ComponentActivity componentActivity, ViewModelProvider.Factory factory) {
        coil.intercept.a.a(EntryPoints.get(componentActivity, a.class));
        throw null;
    }

    public static ViewModelProvider.Factory getFragmentFactory(Fragment fragment, ViewModelProvider.Factory factory) {
        coil.intercept.a.a(EntryPoints.get(fragment, b.class));
        throw null;
    }
}

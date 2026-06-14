package dagger.hilt.android.internal.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AbstractSavedStateViewModelFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.savedstate.SavedStateRegistryOwner;
import dagger.hilt.EntryPoints;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class HiltViewModelFactory implements ViewModelProvider.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f54332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewModelProvider.Factory f54333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractSavedStateViewModelFactory f54334c;

    class a extends AbstractSavedStateViewModelFactory {
        a(SavedStateRegistryOwner savedStateRegistryOwner, Bundle bundle, p6.a aVar) {
            super(savedStateRegistryOwner, bundle);
        }

        @Override // androidx.lifecycle.AbstractSavedStateViewModelFactory
        protected ViewModel create(String str, Class cls, SavedStateHandle savedStateHandle) {
            throw null;
        }
    }

    interface b {
    }

    public HiltViewModelFactory(@NonNull SavedStateRegistryOwner savedStateRegistryOwner, @Nullable Bundle bundle, @NonNull Set<String> set, @NonNull ViewModelProvider.Factory factory, @NonNull p6.a aVar) {
        this.f54332a = set;
        this.f54333b = factory;
        this.f54334c = new a(savedStateRegistryOwner, bundle, aVar);
    }

    public static ViewModelProvider.Factory createInternal(@NonNull Activity activity, @NonNull SavedStateRegistryOwner savedStateRegistryOwner, @Nullable Bundle bundle, @NonNull ViewModelProvider.Factory factory) {
        coil.intercept.a.a(EntryPoints.get(activity, b.class));
        throw null;
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    @NonNull
    public <T extends ViewModel> T create(@NonNull Class<T> cls) {
        return this.f54332a.contains(cls.getName()) ? (T) this.f54334c.create(cls) : (T) this.f54333b.create(cls);
    }
}

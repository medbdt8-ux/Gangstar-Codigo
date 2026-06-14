package dagger.hilt.android.internal.modules;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class ActivityModule_ProvideFragmentActivityFactory implements dagger.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gc.a f54347a;

    public ActivityModule_ProvideFragmentActivityFactory(gc.a aVar) {
        this.f54347a = aVar;
    }

    public static ActivityModule_ProvideFragmentActivityFactory create(gc.a aVar) {
        return new ActivityModule_ProvideFragmentActivityFactory(aVar);
    }

    public static FragmentActivity provideFragmentActivity(Activity activity) {
        return (FragmentActivity) Preconditions.checkNotNullFromProvides(a.a(activity));
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    public FragmentActivity get() {
        return provideFragmentActivity((Activity) this.f54347a.get());
    }
}

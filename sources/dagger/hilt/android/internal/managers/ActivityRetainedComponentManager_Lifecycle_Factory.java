package dagger.hilt.android.internal.managers;

import dagger.internal.b;

/* JADX INFO: loaded from: classes8.dex */
public final class ActivityRetainedComponentManager_Lifecycle_Factory implements b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ActivityRetainedComponentManager_Lifecycle_Factory f54336a = new ActivityRetainedComponentManager_Lifecycle_Factory();
    }

    public static ActivityRetainedComponentManager_Lifecycle_Factory create() {
        return a.f54336a;
    }

    public static dagger.hilt.android.internal.managers.a newInstance() {
        return new dagger.hilt.android.internal.managers.a();
    }

    @Override // dagger.internal.b, dagger.internal.c, gc.a
    public dagger.hilt.android.internal.managers.a get() {
        return newInstance();
    }
}

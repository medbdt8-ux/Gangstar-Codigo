package dagger.hilt.android.internal.managers;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import dagger.hilt.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewComponentManager$FragmentContextWrapper extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Fragment f54340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayoutInflater f54341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LayoutInflater f54342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LifecycleEventObserver f54343d;

    ViewComponentManager$FragmentContextWrapper(Context context, Fragment fragment) {
        super((Context) Preconditions.checkNotNull(context));
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ViewComponentManager$FragmentContextWrapper.this.f54340a = null;
                    ViewComponentManager$FragmentContextWrapper.this.f54341b = null;
                    ViewComponentManager$FragmentContextWrapper.this.f54342c = null;
                }
            }
        };
        this.f54343d = lifecycleEventObserver;
        this.f54341b = null;
        Fragment fragment2 = (Fragment) Preconditions.checkNotNull(fragment);
        this.f54340a = fragment2;
        fragment2.getLifecycle().addObserver(lifecycleEventObserver);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f54342c == null) {
            if (this.f54341b == null) {
                this.f54341b = (LayoutInflater) getBaseContext().getSystemService("layout_inflater");
            }
            this.f54342c = this.f54341b.cloneInContext(this);
        }
        return this.f54342c;
    }

    ViewComponentManager$FragmentContextWrapper(LayoutInflater layoutInflater, Fragment fragment) {
        super((Context) Preconditions.checkNotNull(((LayoutInflater) Preconditions.checkNotNull(layoutInflater)).getContext()));
        LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ViewComponentManager$FragmentContextWrapper.this.f54340a = null;
                    ViewComponentManager$FragmentContextWrapper.this.f54341b = null;
                    ViewComponentManager$FragmentContextWrapper.this.f54342c = null;
                }
            }
        };
        this.f54343d = lifecycleEventObserver;
        this.f54341b = layoutInflater;
        Fragment fragment2 = (Fragment) Preconditions.checkNotNull(fragment);
        this.f54340a = fragment2;
        fragment2.getLifecycle().addObserver(lifecycleEventObserver);
    }
}

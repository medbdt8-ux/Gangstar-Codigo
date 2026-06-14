package dagger.hilt.android.internal.managers;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.fragment.app.Fragment;
import dagger.hilt.EntryPoints;
import dagger.hilt.internal.Preconditions;
import q6.b;

/* JADX INFO: loaded from: classes8.dex */
public class FragmentComponentManager implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f54337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f54338b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Fragment f54339c;

    public interface a {
    }

    public FragmentComponentManager(Fragment fragment) {
        this.f54339c = fragment;
    }

    private Object a() {
        Preconditions.checkNotNull(this.f54339c.getHost(), "Hilt Fragments must be attached before creating the component.");
        Preconditions.checkState(this.f54339c.getHost() instanceof b, "Hilt Fragments must be attached to an @AndroidEntryPoint Activity. Found: %s", this.f54339c.getHost().getClass());
        b(this.f54339c);
        coil.intercept.a.a(EntryPoints.get(this.f54339c.getHost(), a.class));
        throw null;
    }

    public static ContextWrapper createContextWrapper(Context context, Fragment fragment) {
        return new ViewComponentManager$FragmentContextWrapper(context, fragment);
    }

    public static final Context findActivity(Context context) {
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return context;
    }

    public static final void initializeArguments(Fragment fragment) {
        Preconditions.checkNotNull(fragment);
        if (fragment.getArguments() == null) {
            fragment.setArguments(new Bundle());
        }
    }

    protected void b(Fragment fragment) {
    }

    @Override // q6.b
    public Object generatedComponent() {
        if (this.f54337a == null) {
            synchronized (this.f54338b) {
                try {
                    if (this.f54337a == null) {
                        this.f54337a = a();
                    }
                } finally {
                }
            }
        }
        return this.f54337a;
    }

    public static ContextWrapper createContextWrapper(LayoutInflater layoutInflater, Fragment fragment) {
        return new ViewComponentManager$FragmentContextWrapper(layoutInflater, fragment);
    }
}

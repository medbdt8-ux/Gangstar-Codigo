package com.bumptech.glide.manager;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Glide;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class p extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.manager.a f11081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f11082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f11083c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.bumptech.glide.g f11084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p f11085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Fragment f11086g;

    private class a implements s {
        a() {
        }

        @Override // com.bumptech.glide.manager.s
        @NonNull
        public Set<com.bumptech.glide.g> getDescendants() {
            Set<p> setB = p.this.b();
            HashSet hashSet = new HashSet(setB.size());
            for (p pVar : setB) {
                if (pVar.getRequestManager() != null) {
                    hashSet.add(pVar.getRequestManager());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + p.this + "}";
        }
    }

    public p() {
        this(new com.bumptech.glide.manager.a());
    }

    private void a(p pVar) {
        this.f11083c.add(pVar);
    }

    private Fragment d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f11086g;
    }

    private boolean e(Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void f(Activity activity) {
        i();
        p pVarK = Glide.get(activity).getRequestManagerRetriever().k(activity);
        this.f11085f = pVarK;
        if (equals(pVarK)) {
            return;
        }
        this.f11085f.a(this);
    }

    private void g(p pVar) {
        this.f11083c.remove(pVar);
    }

    private void i() {
        p pVar = this.f11085f;
        if (pVar != null) {
            pVar.g(this);
            this.f11085f = null;
        }
    }

    Set b() {
        if (equals(this.f11085f)) {
            return Collections.unmodifiableSet(this.f11083c);
        }
        if (this.f11085f == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (p pVar : this.f11085f.b()) {
            if (e(pVar.getParentFragment())) {
                hashSet.add(pVar);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    com.bumptech.glide.manager.a c() {
        return this.f11081a;
    }

    @Nullable
    public com.bumptech.glide.g getRequestManager() {
        return this.f11084e;
    }

    @NonNull
    public s getRequestManagerTreeNode() {
        return this.f11082b;
    }

    void h(Fragment fragment) {
        this.f11086g = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        f(fragment.getActivity());
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            f(activity);
        } catch (IllegalStateException e10) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e10);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f11081a.a();
        i();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        i();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.f11081a.b();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.f11081a.c();
    }

    public void setRequestManager(@Nullable com.bumptech.glide.g gVar) {
        this.f11084e = gVar;
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }

    p(com.bumptech.glide.manager.a aVar) {
        this.f11082b = new a();
        this.f11083c = new HashSet();
        this.f11081a = aVar;
    }
}

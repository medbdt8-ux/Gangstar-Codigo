package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class v extends Fragment {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.bumptech.glide.manager.a f11116l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final s f11117m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set f11118n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private v f11119o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.bumptech.glide.g f11120p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Fragment f11121q;

    private class a implements s {
        a() {
        }

        @Override // com.bumptech.glide.manager.s
        @NonNull
        public Set<com.bumptech.glide.g> getDescendants() {
            Set<v> setN = v.this.n();
            HashSet hashSet = new HashSet(setN.size());
            for (v vVar : setN) {
                if (vVar.getRequestManager() != null) {
                    hashSet.add(vVar.getRequestManager());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + v.this + "}";
        }
    }

    public v() {
        this(new com.bumptech.glide.manager.a());
    }

    private void b(v vVar) {
        this.f11118n.add(vVar);
    }

    private Fragment p() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f11121q;
    }

    private static FragmentManager q(Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    private boolean r(Fragment fragment) {
        Fragment fragmentP = p();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(fragmentP)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void s(Context context, FragmentManager fragmentManager) {
        v();
        v vVarM = Glide.get(context).getRequestManagerRetriever().m(fragmentManager);
        this.f11119o = vVarM;
        if (equals(vVarM)) {
            return;
        }
        this.f11119o.b(this);
    }

    private void t(v vVar) {
        this.f11118n.remove(vVar);
    }

    private void v() {
        v vVar = this.f11119o;
        if (vVar != null) {
            vVar.t(this);
            this.f11119o = null;
        }
    }

    @Nullable
    public com.bumptech.glide.g getRequestManager() {
        return this.f11120p;
    }

    @NonNull
    public s getRequestManagerTreeNode() {
        return this.f11117m;
    }

    Set n() {
        v vVar = this.f11119o;
        if (vVar == null) {
            return Collections.emptySet();
        }
        if (equals(vVar)) {
            return Collections.unmodifiableSet(this.f11118n);
        }
        HashSet hashSet = new HashSet();
        for (v vVar2 : this.f11119o.n()) {
            if (r(vVar2.p())) {
                hashSet.add(vVar2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    com.bumptech.glide.manager.a o() {
        return this.f11116l;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager fragmentManagerQ = q(this);
        if (fragmentManagerQ == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                s(getContext(), fragmentManagerQ);
            } catch (IllegalStateException e10) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e10);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f11116l.a();
        v();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f11121q = null;
        v();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.f11116l.b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.f11116l.c();
    }

    public void setRequestManager(@Nullable com.bumptech.glide.g gVar) {
        this.f11120p = gVar;
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + p() + "}";
    }

    void u(Fragment fragment) {
        FragmentManager fragmentManagerQ;
        this.f11121q = fragment;
        if (fragment == null || fragment.getContext() == null || (fragmentManagerQ = q(fragment)) == null) {
            return;
        }
        s(fragment.getContext(), fragmentManagerQ);
    }

    @SuppressLint({"ValidFragment"})
    @VisibleForTesting
    public v(@NonNull com.bumptech.glide.manager.a aVar) {
        this.f11117m = new a();
        this.f11118n = new HashSet();
        this.f11116l = aVar;
    }
}

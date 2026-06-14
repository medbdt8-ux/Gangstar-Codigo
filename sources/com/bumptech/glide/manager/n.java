package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.bumptech.glide.Glide;
import com.bumptech.glide.manager.r;
import com.bumptech.glide.util.Util;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f11075a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.b f11076b;

    class a implements m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Lifecycle f11077a;

        a(Lifecycle lifecycle) {
            this.f11077a = lifecycle;
        }

        @Override // com.bumptech.glide.manager.m
        public void onDestroy() {
            n.this.f11075a.remove(this.f11077a);
        }

        @Override // com.bumptech.glide.manager.m
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.m
        public void onStop() {
        }
    }

    private final class b implements s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FragmentManager f11079a;

        b(FragmentManager fragmentManager) {
            this.f11079a = fragmentManager;
        }

        private void a(FragmentManager fragmentManager, Set set) {
            List<Fragment> fragments = fragmentManager.getFragments();
            int size = fragments.size();
            for (int i10 = 0; i10 < size; i10++) {
                Fragment fragment = fragments.get(i10);
                a(fragment.getChildFragmentManager(), set);
                com.bumptech.glide.g gVarA = n.this.a(fragment.getLifecycle());
                if (gVarA != null) {
                    set.add(gVarA);
                }
            }
        }

        @Override // com.bumptech.glide.manager.s
        @NonNull
        public Set<com.bumptech.glide.g> getDescendants() {
            HashSet hashSet = new HashSet();
            a(this.f11079a, hashSet);
            return hashSet;
        }
    }

    n(r.b bVar) {
        this.f11076b = bVar;
    }

    com.bumptech.glide.g a(Lifecycle lifecycle) {
        Util.assertMainThread();
        return (com.bumptech.glide.g) this.f11075a.get(lifecycle);
    }

    com.bumptech.glide.g b(Context context, Glide glide, Lifecycle lifecycle, FragmentManager fragmentManager, boolean z10) {
        Util.assertMainThread();
        com.bumptech.glide.g gVarA = a(lifecycle);
        if (gVarA != null) {
            return gVarA;
        }
        LifecycleLifecycle lifecycleLifecycle = new LifecycleLifecycle(lifecycle);
        com.bumptech.glide.g gVarBuild = this.f11076b.build(glide, lifecycleLifecycle, new b(fragmentManager), context);
        this.f11075a.put(lifecycle, gVarBuild);
        lifecycleLifecycle.addListener(new a(lifecycle));
        if (z10) {
            gVarBuild.onStart();
        }
        return gVarBuild;
    }
}

package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class w implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f11123a = Collections.newSetFromMap(new WeakHashMap());

    public void clear() {
        this.f11123a.clear();
    }

    @NonNull
    public List<g0.i> getAll() {
        return Util.getSnapshot(this.f11123a);
    }

    @Override // com.bumptech.glide.manager.m
    public void onDestroy() {
        Iterator it = Util.getSnapshot(this.f11123a).iterator();
        while (it.hasNext()) {
            ((g0.i) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.m
    public void onStart() {
        Iterator it = Util.getSnapshot(this.f11123a).iterator();
        while (it.hasNext()) {
            ((g0.i) it.next()).onStart();
        }
    }

    @Override // com.bumptech.glide.manager.m
    public void onStop() {
        Iterator it = Util.getSnapshot(this.f11123a).iterator();
        while (it.hasNext()) {
            ((g0.i) it.next()).onStop();
        }
    }

    public void track(@NonNull g0.i iVar) {
        this.f11123a.add(iVar);
    }

    public void untrack(@NonNull g0.i iVar) {
        this.f11123a.remove(iVar);
    }
}

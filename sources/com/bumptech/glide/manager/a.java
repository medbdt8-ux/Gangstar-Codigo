package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f11070a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11072c;

    a() {
    }

    void a() {
        this.f11072c = true;
        Iterator it = Util.getSnapshot(this.f11070a).iterator();
        while (it.hasNext()) {
            ((m) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.l
    public void addListener(@NonNull m mVar) {
        this.f11070a.add(mVar);
        if (this.f11072c) {
            mVar.onDestroy();
        } else if (this.f11071b) {
            mVar.onStart();
        } else {
            mVar.onStop();
        }
    }

    void b() {
        this.f11071b = true;
        Iterator it = Util.getSnapshot(this.f11070a).iterator();
        while (it.hasNext()) {
            ((m) it.next()).onStart();
        }
    }

    void c() {
        this.f11071b = false;
        Iterator it = Util.getSnapshot(this.f11070a).iterator();
        while (it.hasNext()) {
            ((m) it.next()).onStop();
        }
    }

    @Override // com.bumptech.glide.manager.l
    public void removeListener(@NonNull m mVar) {
        this.f11070a.remove(mVar);
    }
}

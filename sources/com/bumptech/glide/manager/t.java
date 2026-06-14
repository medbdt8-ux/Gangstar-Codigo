package com.bumptech.glide.manager;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f11099a = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f11100b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11101c;

    public boolean clearAndRemove(@Nullable com.bumptech.glide.request.e eVar) {
        boolean z10 = true;
        if (eVar == null) {
            return true;
        }
        boolean zRemove = this.f11099a.remove(eVar);
        if (!this.f11100b.remove(eVar) && !zRemove) {
            z10 = false;
        }
        if (z10) {
            eVar.clear();
        }
        return z10;
    }

    public void clearRequests() {
        Iterator it = Util.getSnapshot(this.f11099a).iterator();
        while (it.hasNext()) {
            clearAndRemove((com.bumptech.glide.request.e) it.next());
        }
        this.f11100b.clear();
    }

    public boolean isPaused() {
        return this.f11101c;
    }

    public void pauseAllRequests() {
        this.f11101c = true;
        for (com.bumptech.glide.request.e eVar : Util.getSnapshot(this.f11099a)) {
            if (eVar.isRunning() || eVar.isComplete()) {
                eVar.clear();
                this.f11100b.add(eVar);
            }
        }
    }

    public void pauseRequests() {
        this.f11101c = true;
        for (com.bumptech.glide.request.e eVar : Util.getSnapshot(this.f11099a)) {
            if (eVar.isRunning()) {
                eVar.pause();
                this.f11100b.add(eVar);
            }
        }
    }

    public void restartRequests() {
        for (com.bumptech.glide.request.e eVar : Util.getSnapshot(this.f11099a)) {
            if (!eVar.isComplete() && !eVar.isCleared()) {
                eVar.clear();
                if (this.f11101c) {
                    this.f11100b.add(eVar);
                } else {
                    eVar.begin();
                }
            }
        }
    }

    public void resumeRequests() {
        this.f11101c = false;
        for (com.bumptech.glide.request.e eVar : Util.getSnapshot(this.f11099a)) {
            if (!eVar.isComplete() && !eVar.isRunning()) {
                eVar.begin();
            }
        }
        this.f11100b.clear();
    }

    public void runRequest(@NonNull com.bumptech.glide.request.e eVar) {
        this.f11099a.add(eVar);
        if (!this.f11101c) {
            eVar.begin();
            return;
        }
        eVar.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f11100b.add(eVar);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f11099a.size() + ", isPaused=" + this.f11101c + "}";
    }
}

package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.transition.NoTransition;
import com.bumptech.glide.request.transition.f;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;

/* JADX INFO: loaded from: classes.dex */
public abstract class h implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private h0.c f10529a = NoTransition.getFactory();

    private h b() {
        return this;
    }

    final h0.c a() {
        return this.f10529a;
    }

    @NonNull
    public final h dontTransition() {
        return transition(NoTransition.getFactory());
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return Util.bothNullOrEqual(this.f10529a, ((h) obj).f10529a);
        }
        return false;
    }

    public int hashCode() {
        h0.c cVar = this.f10529a;
        if (cVar != null) {
            return cVar.hashCode();
        }
        return 0;
    }

    @NonNull
    public final h transition(int i10) {
        return transition(new com.bumptech.glide.request.transition.d(i10));
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final h m4613clone() {
        try {
            return (h) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @NonNull
    public final h transition(@NonNull f.a aVar) {
        return transition(new com.bumptech.glide.request.transition.e(aVar));
    }

    @NonNull
    public final h transition(@NonNull h0.c cVar) {
        this.f10529a = (h0.c) Preconditions.checkNotNull(cVar);
        return b();
    }
}

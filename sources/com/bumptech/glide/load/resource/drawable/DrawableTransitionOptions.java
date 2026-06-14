package com.bumptech.glide.load.resource.drawable;

import androidx.annotation.NonNull;
import com.bumptech.glide.h;
import h0.b;
import h0.c;

/* JADX INFO: loaded from: classes.dex */
public final class DrawableTransitionOptions extends h {
    @NonNull
    public static DrawableTransitionOptions with(@NonNull c cVar) {
        return (DrawableTransitionOptions) new DrawableTransitionOptions().transition(cVar);
    }

    @NonNull
    public static DrawableTransitionOptions withCrossFade() {
        return new DrawableTransitionOptions().crossFade();
    }

    @NonNull
    public DrawableTransitionOptions crossFade() {
        return crossFade(new b.a());
    }

    @Override // com.bumptech.glide.h
    public boolean equals(Object obj) {
        return (obj instanceof DrawableTransitionOptions) && super.equals(obj);
    }

    @Override // com.bumptech.glide.h
    public int hashCode() {
        return super.hashCode();
    }

    @NonNull
    public static DrawableTransitionOptions withCrossFade(int i10) {
        return new DrawableTransitionOptions().crossFade(i10);
    }

    @NonNull
    public DrawableTransitionOptions crossFade(int i10) {
        return crossFade(new b.a(i10));
    }

    @NonNull
    public static DrawableTransitionOptions withCrossFade(@NonNull b bVar) {
        return new DrawableTransitionOptions().crossFade(bVar);
    }

    @NonNull
    public DrawableTransitionOptions crossFade(@NonNull b bVar) {
        return (DrawableTransitionOptions) transition(bVar);
    }

    @NonNull
    public static DrawableTransitionOptions withCrossFade(@NonNull b.a aVar) {
        return new DrawableTransitionOptions().crossFade(aVar);
    }

    @NonNull
    public DrawableTransitionOptions crossFade(@NonNull b.a aVar) {
        return crossFade(aVar.build());
    }
}

package com.bumptech.glide.load.resource.bitmap;

import androidx.annotation.NonNull;
import h0.b;

/* JADX INFO: loaded from: classes.dex */
public final class BitmapTransitionOptions extends com.bumptech.glide.h {
    @NonNull
    public static BitmapTransitionOptions with(@NonNull h0.c cVar) {
        return (BitmapTransitionOptions) new BitmapTransitionOptions().transition(cVar);
    }

    @NonNull
    public static BitmapTransitionOptions withCrossFade() {
        return new BitmapTransitionOptions().crossFade();
    }

    @NonNull
    public static BitmapTransitionOptions withWrapped(@NonNull h0.c cVar) {
        return new BitmapTransitionOptions().transitionUsing(cVar);
    }

    @NonNull
    public BitmapTransitionOptions crossFade() {
        return crossFade(new b.a());
    }

    @Override // com.bumptech.glide.h
    public boolean equals(Object obj) {
        return (obj instanceof BitmapTransitionOptions) && super.equals(obj);
    }

    @Override // com.bumptech.glide.h
    public int hashCode() {
        return super.hashCode();
    }

    @NonNull
    public BitmapTransitionOptions transitionUsing(@NonNull h0.c cVar) {
        return (BitmapTransitionOptions) transition(new h0.a(cVar));
    }

    @NonNull
    public static BitmapTransitionOptions withCrossFade(int i10) {
        return new BitmapTransitionOptions().crossFade(i10);
    }

    @NonNull
    public BitmapTransitionOptions crossFade(int i10) {
        return crossFade(new b.a(i10));
    }

    @NonNull
    public static BitmapTransitionOptions withCrossFade(@NonNull h0.b bVar) {
        return new BitmapTransitionOptions().crossFade(bVar);
    }

    @NonNull
    public BitmapTransitionOptions crossFade(@NonNull h0.b bVar) {
        return transitionUsing(bVar);
    }

    @NonNull
    public static BitmapTransitionOptions withCrossFade(@NonNull b.a aVar) {
        return new BitmapTransitionOptions().crossFade(aVar);
    }

    @NonNull
    public BitmapTransitionOptions crossFade(@NonNull b.a aVar) {
        return transitionUsing(aVar.build());
    }
}

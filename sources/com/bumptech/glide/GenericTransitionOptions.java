package com.bumptech.glide;

import androidx.annotation.NonNull;
import com.bumptech.glide.request.transition.f;

/* JADX INFO: loaded from: classes.dex */
public final class GenericTransitionOptions<TranscodeType> extends h {
    @NonNull
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(int i10) {
        return (GenericTransitionOptions) new GenericTransitionOptions().transition(i10);
    }

    @NonNull
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> withNoTransition() {
        return (GenericTransitionOptions) new GenericTransitionOptions().dontTransition();
    }

    @Override // com.bumptech.glide.h
    public boolean equals(Object obj) {
        return (obj instanceof GenericTransitionOptions) && super.equals(obj);
    }

    @Override // com.bumptech.glide.h
    public int hashCode() {
        return super.hashCode();
    }

    @NonNull
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(@NonNull f.a aVar) {
        return (GenericTransitionOptions) new GenericTransitionOptions().transition(aVar);
    }

    @NonNull
    public static <TranscodeType> GenericTransitionOptions<TranscodeType> with(@NonNull h0.c cVar) {
        return (GenericTransitionOptions) new GenericTransitionOptions().transition(cVar);
    }
}

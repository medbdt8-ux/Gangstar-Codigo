package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.c;

/* JADX INFO: loaded from: classes.dex */
public class NoTransition<R> implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final NoTransition f11228a = new NoTransition();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h0.c f11229b = new a();

    public static class a implements h0.c {
        @Override // h0.c
        public c build(DataSource dataSource, boolean z10) {
            return NoTransition.f11228a;
        }
    }

    public static <R> c get() {
        return f11228a;
    }

    public static <R> h0.c getFactory() {
        return f11229b;
    }

    @Override // com.bumptech.glide.request.transition.c
    public boolean transition(Object obj, c.a aVar) {
        return false;
    }
}

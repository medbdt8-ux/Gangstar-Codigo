package com.helpshift.util;

/* JADX INFO: loaded from: classes7.dex */
public class ValuePair<F, S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f31284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f31285b;

    public ValuePair(F f10, S s10) {
        this.f31284a = f10;
        this.f31285b = s10;
    }

    public static <F, S> ValuePair<F, S> from(F f10, S s10) {
        return new ValuePair<>(f10, s10);
    }
}

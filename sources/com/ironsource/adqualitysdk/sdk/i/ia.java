package com.ironsource.adqualitysdk.sdk.i;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class ia<T> {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private hz f2434;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    private boolean f2435;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    private ht f2433 = new ht();

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private Set<Object> f2436 = new HashSet();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    private Set<T> f2437 = new HashSet();

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    private Set<hu> f2432 = new HashSet();

    public ia(hz hzVar) {
        this.f2434 = hzVar;
    }

    /* JADX INFO: renamed from: ﮐ, reason: contains not printable characters */
    public final Set<hu> m7036() {
        return this.f2432;
    }

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public final Set<T> m7037() {
        return this.f2437;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final hz m7038() {
        return this.f2434;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public final ia m7040() {
        this.f2435 = true;
        return this;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final ht m7041() {
        return this.f2433;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final boolean m7043() {
        return this.f2435;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Set<Object> m7044() {
        return this.f2436;
    }

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public final void m7039(T t10) {
        this.f2437.add(t10);
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final void m7042(hu huVar) {
        this.f2432.add(huVar);
    }
}

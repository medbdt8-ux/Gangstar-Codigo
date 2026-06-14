package com.google.common.graph;

import com.google.common.base.Optional;

/* JADX INFO: loaded from: classes6.dex */
abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final boolean f27546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f27547b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ElementOrder f27548c = ElementOrder.insertion();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ElementOrder f27549d = ElementOrder.unordered();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Optional f27550e = Optional.absent();

    i(boolean z10) {
        this.f27546a = z10;
    }
}

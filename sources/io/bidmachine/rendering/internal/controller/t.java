package io.bidmachine.rendering.internal.controller;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class t extends x9.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.bidmachine.rendering.internal.f f63901b;

    public t(io.bidmachine.rendering.internal.f adElement) {
        Intrinsics.checkNotNullParameter(adElement, "adElement");
        this.f63901b = adElement;
    }

    @Override // x9.b
    public void runTask() {
        try {
            this.f63901b.c();
        } catch (Throwable th) {
            io.bidmachine.rendering.internal.n.b(th);
        }
    }
}

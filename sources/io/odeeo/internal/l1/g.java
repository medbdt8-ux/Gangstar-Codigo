package io.odeeo.internal.l1;

import io.odeeo.internal.l1.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class g implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.odeeo.internal.m2.a f73004a;

    public g(@NotNull io.odeeo.internal.m2.a adMarkView) {
        Intrinsics.checkNotNullParameter(adMarkView, "adMarkView");
        this.f73004a = adMarkView;
    }

    @Override // io.odeeo.internal.l1.q
    public void handleEvent(@NotNull u event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof u.a) {
            this.f73004a.setAlpha(1.0f);
        } else if (event instanceof u.c) {
            this.f73004a.setAlpha(0.0f);
        } else {
            boolean z10 = event instanceof u.b;
        }
    }
}

package io.bidmachine.rendering.internal;

import android.view.View;
import android.view.ViewGroup;
import io.bidmachine.rendering.model.AdElementParams;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public interface f {
    void a();

    default void a(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
    }

    void c();

    void d();

    void f();

    AdElementParams h();

    boolean i();

    View j();

    void m();

    default void o() {
    }
}

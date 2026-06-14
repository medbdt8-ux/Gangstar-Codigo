package io.odeeo.internal.t0;

import android.view.Surface;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public class g extends io.odeeo.internal.t.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f75180d;

    public g(Throwable th, @Nullable io.odeeo.internal.t.j jVar, @Nullable Surface surface) {
        super(th, jVar);
        this.f75179c = System.identityHashCode(surface);
        this.f75180d = surface == null || surface.isValid();
    }
}

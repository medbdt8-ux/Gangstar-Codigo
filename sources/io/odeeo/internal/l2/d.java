package io.odeeo.internal.l2;

import android.os.SystemClock;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f73192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final oc.a f73193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f73194c;

    public d(long j10, @NotNull oc.a action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.f73192a = j10;
        this.f73193b = action;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        if (SystemClock.elapsedRealtime() - this.f73194c <= this.f73192a) {
            return;
        }
        this.f73193b.invoke();
        this.f73194c = SystemClock.elapsedRealtime();
    }

    public /* synthetic */ d(long j10, oc.a aVar, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? 1000L : j10, aVar);
    }
}

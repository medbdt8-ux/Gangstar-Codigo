package io.odeeo.internal.p0;

import androidx.annotation.Nullable;
import io.odeeo.internal.c0.k0;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
public final class e extends b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f73873h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final Object f73874i;

    public e(k0 k0Var, int i10) {
        this(k0Var, i10, 0);
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    public int getSelectedIndex() {
        return 0;
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    @Nullable
    public Object getSelectionData() {
        return this.f73874i;
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    public int getSelectionReason() {
        return this.f73873h;
    }

    @Override // io.odeeo.internal.p0.b, io.odeeo.internal.p0.d
    public void updateSelectedTrack(long j10, long j11, long j12, List<? extends io.odeeo.internal.e0.b> list, io.odeeo.internal.e0.c[] cVarArr) {
    }

    public e(k0 k0Var, int i10, int i11) {
        this(k0Var, i10, i11, 0, null);
    }

    public e(k0 k0Var, int i10, int i11, int i12, @Nullable Object obj) {
        super(k0Var, new int[]{i10}, i11);
        this.f73873h = i12;
        this.f73874i = obj;
    }
}

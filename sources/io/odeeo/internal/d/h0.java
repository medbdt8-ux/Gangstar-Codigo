package io.odeeo.internal.d;

import android.os.Bundle;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.compose.foundation.text.selection.TextSelectionMouseDetectorKt;
import io.odeeo.internal.d.g;

/* JADX INFO: loaded from: classes10.dex */
public final class h0 extends o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g.a<h0> f70991c = new g.a() { // from class: za.e
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.h0.b(bundle);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f70992b;

    public h0() {
        this.f70992b = -1.0f;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }

    public static h0 b(Bundle bundle) {
        io.odeeo.internal.s0.a.checkArgument(bundle.getInt(a(0), -1) == 1);
        float f10 = bundle.getFloat(a(1), -1.0f);
        return f10 == -1.0f ? new h0() : new h0(f10);
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof h0) && this.f70992b == ((h0) obj).f70992b;
    }

    public float getPercent() {
        return this.f70992b;
    }

    public int hashCode() {
        return io.odeeo.internal.v0.p.hashCode(Float.valueOf(this.f70992b));
    }

    @Override // io.odeeo.internal.d.o0
    public boolean isRated() {
        return this.f70992b != -1.0f;
    }

    @Override // io.odeeo.internal.d.o0, io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), 1);
        bundle.putFloat(a(1), this.f70992b);
        return bundle;
    }

    public h0(@FloatRange(from = 0.0d, to = TextSelectionMouseDetectorKt.ClicksSlop) float f10) {
        io.odeeo.internal.s0.a.checkArgument(f10 >= 0.0f && f10 <= 100.0f, "percent must be in the range of [0, 100]");
        this.f70992b = f10;
    }
}

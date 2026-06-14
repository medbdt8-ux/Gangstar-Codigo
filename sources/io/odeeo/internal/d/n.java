package io.odeeo.internal.d;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import io.odeeo.internal.d.g;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class n extends i0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g.a<n> f71109k = new g.a() { // from class: za.k
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return new io.odeeo.internal.d.n(bundle);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f71110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public final String f71111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f71112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public final t f71113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f71114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public final io.odeeo.internal.c0.s f71115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f71116j;

    public n(int i10, Throwable th, int i11) {
        this(i10, th, null, i11, null, -1, null, 4, false);
    }

    public static n createForRemote(String str) {
        return new n(3, null, str, 1001, null, -1, null, 4, false);
    }

    public static n createForRenderer(Throwable th, String str, int i10, @Nullable t tVar, int i11, boolean z10, int i12) {
        return new n(1, th, null, i12, str, i10, tVar, tVar == null ? 4 : i11, z10);
    }

    public static n createForSource(IOException iOException, int i10) {
        return new n(0, iOException, i10);
    }

    @Deprecated
    public static n createForUnexpected(RuntimeException runtimeException) {
        return createForUnexpected(runtimeException, 1000);
    }

    @CheckResult
    public n a(@Nullable io.odeeo.internal.c0.s sVar) {
        return new n((String) io.odeeo.internal.s0.g0.castNonNull(getMessage()), getCause(), this.f71020a, this.f71110d, this.f71111e, this.f71112f, this.f71113g, this.f71114h, sVar, this.f71021b, this.f71116j);
    }

    @Override // io.odeeo.internal.d.i0
    public boolean errorInfoEquals(@Nullable i0 i0Var) {
        if (!super.errorInfoEquals(i0Var)) {
            return false;
        }
        n nVar = (n) io.odeeo.internal.s0.g0.castNonNull(i0Var);
        return this.f71110d == nVar.f71110d && io.odeeo.internal.s0.g0.areEqual(this.f71111e, nVar.f71111e) && this.f71112f == nVar.f71112f && io.odeeo.internal.s0.g0.areEqual(this.f71113g, nVar.f71113g) && this.f71114h == nVar.f71114h && io.odeeo.internal.s0.g0.areEqual(this.f71115i, nVar.f71115i) && this.f71116j == nVar.f71116j;
    }

    public Exception getRendererException() {
        io.odeeo.internal.s0.a.checkState(this.f71110d == 1);
        return (Exception) io.odeeo.internal.s0.a.checkNotNull(getCause());
    }

    public IOException getSourceException() {
        io.odeeo.internal.s0.a.checkState(this.f71110d == 0);
        return (IOException) io.odeeo.internal.s0.a.checkNotNull(getCause());
    }

    public RuntimeException getUnexpectedException() {
        io.odeeo.internal.s0.a.checkState(this.f71110d == 2);
        return (RuntimeException) io.odeeo.internal.s0.a.checkNotNull(getCause());
    }

    @Override // io.odeeo.internal.d.i0, io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putInt(i0.a(1001), this.f71110d);
        bundle.putString(i0.a(1002), this.f71111e);
        bundle.putInt(i0.a(1003), this.f71112f);
        bundle.putBundle(i0.a(1004), io.odeeo.internal.s0.c.toNullableBundle(this.f71113g));
        bundle.putInt(i0.a(1005), this.f71114h);
        bundle.putBoolean(i0.a(1006), this.f71116j);
        return bundle;
    }

    public n(int i10, @Nullable Throwable th, @Nullable String str, int i11, @Nullable String str2, int i12, @Nullable t tVar, int i13, boolean z10) {
        this(a(i10, str, str2, i12, tVar, i13), th, i11, i10, str2, i12, tVar, i13, null, SystemClock.elapsedRealtime(), z10);
    }

    public static n createForUnexpected(RuntimeException runtimeException, int i10) {
        return new n(2, runtimeException, i10);
    }

    public static String a(int i10, @Nullable String str, @Nullable String str2, int i11, @Nullable t tVar, int i12) {
        String str3;
        if (i10 == 0) {
            str3 = "Source error";
        } else if (i10 == 1) {
            str3 = str2 + " error, index=" + i11 + ", format=" + tVar + ", format_supported=" + io.odeeo.internal.s0.g0.getFormatSupportString(i12);
        } else if (i10 != 3) {
            str3 = "Unexpected runtime error";
        } else {
            str3 = "Remote error";
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    public n(Bundle bundle) {
        super(bundle);
        this.f71110d = bundle.getInt(i0.a(1001), 2);
        this.f71111e = bundle.getString(i0.a(1002));
        this.f71112f = bundle.getInt(i0.a(1003), -1);
        this.f71113g = (t) io.odeeo.internal.s0.c.fromNullableBundle(t.H, bundle.getBundle(i0.a(1004)));
        this.f71114h = bundle.getInt(i0.a(1005), 4);
        this.f71116j = bundle.getBoolean(i0.a(1006), false);
        this.f71115i = null;
    }

    public n(String str, @Nullable Throwable th, int i10, int i11, @Nullable String str2, int i12, @Nullable t tVar, int i13, @Nullable io.odeeo.internal.c0.s sVar, long j10, boolean z10) {
        super(str, th, i10, j10);
        io.odeeo.internal.s0.a.checkArgument(!z10 || i11 == 1);
        io.odeeo.internal.s0.a.checkArgument(th != null || i11 == 3);
        this.f71110d = i11;
        this.f71111e = str2;
        this.f71112f = i12;
        this.f71113g = tVar;
        this.f71114h = i13;
        this.f71115i = sVar;
        this.f71116j = z10;
    }
}

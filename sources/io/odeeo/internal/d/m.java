package io.odeeo.internal.d;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.g;

/* JADX INFO: loaded from: classes10.dex */
public final class m implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f71090d = new m(0, 0, 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g.a<m> f71091e = new g.a() { // from class: za.j
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.d.m.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f71093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71094c;

    public m(int i10, int i11, int i12) {
        this.f71092a = i10;
        this.f71093b = i11;
        this.f71094c = i12;
    }

    public static /* synthetic */ m a(Bundle bundle) {
        return new m(bundle.getInt(a(0), 0), bundle.getInt(a(1), 0), bundle.getInt(a(2), 0));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f71092a == mVar.f71092a && this.f71093b == mVar.f71093b && this.f71094c == mVar.f71094c;
    }

    public int hashCode() {
        return ((((this.f71092a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f71093b) * 31) + this.f71094c;
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), this.f71092a);
        bundle.putInt(a(1), this.f71093b);
        bundle.putInt(a(2), this.f71094c);
        return bundle;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}

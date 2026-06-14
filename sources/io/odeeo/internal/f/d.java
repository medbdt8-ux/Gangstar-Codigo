package io.odeeo.internal.f;

import android.media.AudioAttributes;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.g;
import io.odeeo.internal.s0.g0;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements io.odeeo.internal.d.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final d f71665f = new b().build();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g.a<d> f71666g = new g.a() { // from class: db.a
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.f.d.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f71667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f71668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f71669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f71670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public AudioAttributes f71671e;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f71672a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f71673b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f71674c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f71675d = 1;

        public d build() {
            return new d(this.f71672a, this.f71673b, this.f71674c, this.f71675d);
        }

        public b setAllowedCapturePolicy(int i10) {
            this.f71675d = i10;
            return this;
        }

        public b setContentType(int i10) {
            this.f71672a = i10;
            return this;
        }

        public b setFlags(int i10) {
            this.f71673b = i10;
            return this;
        }

        public b setUsage(int i10) {
            this.f71674c = i10;
            return this;
        }
    }

    public static /* synthetic */ d a(Bundle bundle) {
        b bVar = new b();
        if (bundle.containsKey(a(0))) {
            bVar.setContentType(bundle.getInt(a(0)));
        }
        if (bundle.containsKey(a(1))) {
            bVar.setFlags(bundle.getInt(a(1)));
        }
        if (bundle.containsKey(a(2))) {
            bVar.setUsage(bundle.getInt(a(2)));
        }
        if (bundle.containsKey(a(3))) {
            bVar.setAllowedCapturePolicy(bundle.getInt(a(3)));
        }
        return bVar.build();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f71667a == dVar.f71667a && this.f71668b == dVar.f71668b && this.f71669c == dVar.f71669c && this.f71670d == dVar.f71670d;
    }

    @RequiresApi(21)
    public AudioAttributes getAudioAttributesV21() {
        if (this.f71671e == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f71667a).setFlags(this.f71668b).setUsage(this.f71669c);
            if (g0.f74881a >= 29) {
                usage.setAllowedCapturePolicy(this.f71670d);
            }
            this.f71671e = usage.build();
        }
        return this.f71671e;
    }

    public int hashCode() {
        return ((((((this.f71667a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f71668b) * 31) + this.f71669c) * 31) + this.f71670d;
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), this.f71667a);
        bundle.putInt(a(1), this.f71668b);
        bundle.putInt(a(2), this.f71669c);
        bundle.putInt(a(3), this.f71670d);
        return bundle;
    }

    public d(int i10, int i11, int i12, int i13) {
        this.f71667a = i10;
        this.f71668b = i11;
        this.f71669c = i12;
        this.f71670d = i13;
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}

package io.odeeo.internal.t0;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import io.odeeo.internal.d.g;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public final class b implements io.odeeo.internal.d.g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g.a<b> f75140f = new g.a() { // from class: bc.a
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return io.odeeo.internal.t0.b.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f75141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f75142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final byte[] f75144d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f75145e;

    public b(int i10, int i11, int i12, @Nullable byte[] bArr) {
        this.f75141a = i10;
        this.f75142b = i11;
        this.f75143c = i12;
        this.f75144d = bArr;
    }

    public static /* synthetic */ b a(Bundle bundle) {
        return new b(bundle.getInt(a(0), -1), bundle.getInt(a(1), -1), bundle.getInt(a(2), -1), bundle.getByteArray(a(3)));
    }

    public static int isoColorPrimariesToColorSpace(int i10) {
        if (i10 == 1) {
            return 1;
        }
        if (i10 != 9) {
            return (i10 == 4 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : -1;
        }
        return 6;
    }

    public static int isoTransferCharacteristicsToColorTransfer(int i10) {
        if (i10 == 1) {
            return 3;
        }
        if (i10 == 16) {
            return 6;
        }
        if (i10 != 18) {
            return (i10 == 6 || i10 == 7) ? 3 : -1;
        }
        return 7;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f75141a == bVar.f75141a && this.f75142b == bVar.f75142b && this.f75143c == bVar.f75143c && Arrays.equals(this.f75144d, bVar.f75144d);
    }

    public int hashCode() {
        if (this.f75145e == 0) {
            this.f75145e = ((((((this.f75141a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f75142b) * 31) + this.f75143c) * 31) + Arrays.hashCode(this.f75144d);
        }
        return this.f75145e;
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(a(0), this.f75141a);
        bundle.putInt(a(1), this.f75142b);
        bundle.putInt(a(2), this.f75143c);
        bundle.putByteArray(a(3), this.f75144d);
        return bundle;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ColorInfo(");
        sb2.append(this.f75141a);
        sb2.append(", ");
        sb2.append(this.f75142b);
        sb2.append(", ");
        sb2.append(this.f75143c);
        sb2.append(", ");
        sb2.append(this.f75144d != null);
        sb2.append(")");
        return sb2.toString();
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}

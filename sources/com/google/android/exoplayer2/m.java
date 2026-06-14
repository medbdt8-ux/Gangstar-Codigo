package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* JADX INFO: loaded from: classes5.dex */
public final class m implements g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f22989e = new m(0, 0, 0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g.a f22990f = new g.a() { // from class: com.google.android.exoplayer2.l
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return m.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f22992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22993c;

    public m(int i10, int i11, int i12) {
        this.f22991a = i10;
        this.f22992b = i11;
        this.f22993c = i12;
    }

    private static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ m c(Bundle bundle) {
        return new m(bundle.getInt(b(0), 0), bundle.getInt(b(1), 0), bundle.getInt(b(2), 0));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f22991a == mVar.f22991a && this.f22992b == mVar.f22992b && this.f22993c == mVar.f22993c;
    }

    public int hashCode() {
        return ((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f22991a) * 31) + this.f22992b) * 31) + this.f22993c;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(b(0), this.f22991a);
        bundle.putInt(b(1), this.f22992b);
        bundle.putInt(b(2), this.f22993c);
        return bundle;
    }
}

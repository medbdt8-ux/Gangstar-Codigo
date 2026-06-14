package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.g;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g3 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g.a f22917a = new g.a() { // from class: com.google.android.exoplayer2.f3
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return g3.b(bundle);
        }
    };

    g3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g3 b(Bundle bundle) {
        int i10 = bundle.getInt(c(0), -1);
        if (i10 == 0) {
            return (g3) f2.f22911e.fromBundle(bundle);
        }
        if (i10 == 1) {
            return (g3) w2.f25630c.fromBundle(bundle);
        }
        if (i10 == 2) {
            return (g3) m3.f22997e.fromBundle(bundle);
        }
        if (i10 == 3) {
            return (g3) q3.f23522e.fromBundle(bundle);
        }
        throw new IllegalArgumentException("Unknown RatingType: " + i10);
    }

    private static String c(int i10) {
        return Integer.toString(i10, 36);
    }

    public abstract boolean isRated();

    @Override // com.google.android.exoplayer2.g
    public abstract /* synthetic */ Bundle toBundle();
}

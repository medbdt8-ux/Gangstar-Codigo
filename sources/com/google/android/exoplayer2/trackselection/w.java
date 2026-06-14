package com.google.android.exoplayer2.trackselection;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.z0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class w implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g.a f24396c = new g.a() { // from class: com.google.android.exoplayer2.trackselection.v
        @Override // com.google.android.exoplayer2.g.a
        public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
            return w.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z0 f24397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImmutableList f24398b;

    public w(z0 z0Var, int i10) {
        this(z0Var, ImmutableList.of(Integer.valueOf(i10)));
    }

    private static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ w c(Bundle bundle) {
        return new w((z0) z0.f23960g.fromBundle((Bundle) Assertions.checkNotNull(bundle.getBundle(b(0)))), Ints.asList((int[]) Assertions.checkNotNull(bundle.getIntArray(b(1)))));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        w wVar = (w) obj;
        return this.f24397a.equals(wVar.f24397a) && this.f24398b.equals(wVar.f24398b);
    }

    public int getType() {
        return this.f24397a.f23963c;
    }

    public int hashCode() {
        return this.f24397a.hashCode() + (this.f24398b.hashCode() * 31);
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBundle(b(0), this.f24397a.toBundle());
        bundle.putIntArray(b(1), Ints.toArray(this.f24398b));
        return bundle;
    }

    public w(z0 z0Var, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= z0Var.f23961a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f24397a = z0Var;
        this.f24398b = ImmutableList.copyOf((Collection) list);
    }
}

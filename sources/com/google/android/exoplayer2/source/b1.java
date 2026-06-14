package com.google.android.exoplayer2.source;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class b1 implements com.google.android.exoplayer2.g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b1 f23696e = new b1(new z0[0]);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g.a f23697f = new g.a() { // from class: com.google.android.exoplayer2.source.a1
        @Override // com.google.android.exoplayer2.g.a
        public final com.google.android.exoplayer2.g fromBundle(Bundle bundle) {
            return b1.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f23698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ImmutableList f23699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23700c;

    public b1(z0... z0VarArr) {
        this.f23699b = ImmutableList.copyOf(z0VarArr);
        this.f23698a = z0VarArr.length;
        d();
    }

    private static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ b1 c(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(b(0));
        return parcelableArrayList == null ? new b1(new z0[0]) : new b1((z0[]) BundleableUtil.fromBundleList(z0.f23960g, parcelableArrayList).toArray(new z0[0]));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void d() {
        int i10 = 0;
        while (i10 < this.f23699b.size()) {
            int i11 = i10 + 1;
            for (int i12 = i11; i12 < this.f23699b.size(); i12++) {
                if (((z0) this.f23699b.get(i10)).equals(this.f23699b.get(i12))) {
                    Log.e("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i10 = i11;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b1.class != obj.getClass()) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return this.f23698a == b1Var.f23698a && this.f23699b.equals(b1Var.f23699b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z0 get(int i10) {
        return (z0) this.f23699b.get(i10);
    }

    public int hashCode() {
        if (this.f23700c == 0) {
            this.f23700c = this.f23699b.hashCode();
        }
        return this.f23700c;
    }

    public int indexOf(z0 z0Var) {
        int iIndexOf = this.f23699b.indexOf(z0Var);
        if (iIndexOf >= 0) {
            return iIndexOf;
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.f23698a == 0;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(b(0), BundleableUtil.toBundleArrayList(this.f23699b));
        return bundle;
    }
}

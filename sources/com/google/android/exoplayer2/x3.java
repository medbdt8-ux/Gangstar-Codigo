package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.x3;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Booleans;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class x3 implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x3 f25635b = new x3(ImmutableList.of());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g.a f25636c = new g.a() { // from class: com.google.android.exoplayer2.v3
        @Override // com.google.android.exoplayer2.g.a
        public final g fromBundle(Bundle bundle) {
            return x3.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableList f25637a;

    public static final class a implements g {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final g.a f25638g = new g.a() { // from class: com.google.android.exoplayer2.w3
            @Override // com.google.android.exoplayer2.g.a
            public final g fromBundle(Bundle bundle) {
                return x3.a.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f25639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.source.z0 f25640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f25641c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int[] f25642e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final boolean[] f25643f;

        public a(com.google.android.exoplayer2.source.z0 z0Var, boolean z10, int[] iArr, boolean[] zArr) {
            int i10 = z0Var.f23961a;
            this.f25639a = i10;
            boolean z11 = false;
            Assertions.checkArgument(i10 == iArr.length && i10 == zArr.length);
            this.f25640b = z0Var;
            if (z10 && i10 > 1) {
                z11 = true;
            }
            this.f25641c = z11;
            this.f25642e = (int[]) iArr.clone();
            this.f25643f = (boolean[]) zArr.clone();
        }

        private static String b(int i10) {
            return Integer.toString(i10, 36);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ a c(Bundle bundle) {
            com.google.android.exoplayer2.source.z0 z0Var = (com.google.android.exoplayer2.source.z0) com.google.android.exoplayer2.source.z0.f23960g.fromBundle((Bundle) Assertions.checkNotNull(bundle.getBundle(b(0))));
            return new a(z0Var, bundle.getBoolean(b(4), false), (int[]) MoreObjects.firstNonNull(bundle.getIntArray(b(1)), new int[z0Var.f23961a]), (boolean[]) MoreObjects.firstNonNull(bundle.getBooleanArray(b(3)), new boolean[z0Var.f23961a]));
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f25641c == aVar.f25641c && this.f25640b.equals(aVar.f25640b) && Arrays.equals(this.f25642e, aVar.f25642e) && Arrays.equals(this.f25643f, aVar.f25643f);
        }

        public com.google.android.exoplayer2.source.z0 getMediaTrackGroup() {
            return this.f25640b;
        }

        public Format getTrackFormat(int i10) {
            return this.f25640b.getFormat(i10);
        }

        public int getTrackSupport(int i10) {
            return this.f25642e[i10];
        }

        public int getType() {
            return this.f25640b.f23963c;
        }

        public int hashCode() {
            return (((((this.f25640b.hashCode() * 31) + (this.f25641c ? 1 : 0)) * 31) + Arrays.hashCode(this.f25642e)) * 31) + Arrays.hashCode(this.f25643f);
        }

        public boolean isAdaptiveSupported() {
            return this.f25641c;
        }

        public boolean isSelected() {
            return Booleans.contains(this.f25643f, true);
        }

        public boolean isSupported() {
            return isSupported(false);
        }

        public boolean isTrackSelected(int i10) {
            return this.f25643f[i10];
        }

        public boolean isTrackSupported(int i10) {
            return isTrackSupported(i10, false);
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(b(0), this.f25640b.toBundle());
            bundle.putIntArray(b(1), this.f25642e);
            bundle.putBooleanArray(b(3), this.f25643f);
            bundle.putBoolean(b(4), this.f25641c);
            return bundle;
        }

        public boolean isSupported(boolean z10) {
            for (int i10 = 0; i10 < this.f25642e.length; i10++) {
                if (isTrackSupported(i10, z10)) {
                    return true;
                }
            }
            return false;
        }

        public boolean isTrackSupported(int i10, boolean z10) {
            int i11 = this.f25642e[i10];
            return i11 == 4 || (z10 && i11 == 3);
        }
    }

    public x3(List<a> list) {
        this.f25637a = ImmutableList.copyOf((Collection) list);
    }

    private static String b(int i10) {
        return Integer.toString(i10, 36);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ x3 c(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(b(0));
        return new x3(parcelableArrayList == null ? ImmutableList.of() : BundleableUtil.fromBundleList(a.f25638g, parcelableArrayList));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean containsType(int i10) {
        for (int i11 = 0; i11 < this.f25637a.size(); i11++) {
            if (((a) this.f25637a.get(i11)).getType() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x3.class != obj.getClass()) {
            return false;
        }
        return this.f25637a.equals(((x3) obj).f25637a);
    }

    public ImmutableList<a> getGroups() {
        return this.f25637a;
    }

    public int hashCode() {
        return this.f25637a.hashCode();
    }

    public boolean isEmpty() {
        return this.f25637a.isEmpty();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isTypeSelected(int i10) {
        for (int i11 = 0; i11 < this.f25637a.size(); i11++) {
            a aVar = (a) this.f25637a.get(i11);
            if (aVar.isSelected() && aVar.getType() == i10) {
                return true;
            }
        }
        return false;
    }

    public boolean isTypeSupported(int i10) {
        return isTypeSupported(i10, false);
    }

    @Deprecated
    public boolean isTypeSupportedOrEmpty(int i10) {
        return isTypeSupportedOrEmpty(i10, false);
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(b(0), BundleableUtil.toBundleArrayList(this.f25637a));
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean isTypeSupported(int i10, boolean z10) {
        for (int i11 = 0; i11 < this.f25637a.size(); i11++) {
            if (((a) this.f25637a.get(i11)).getType() == i10 && ((a) this.f25637a.get(i11)).isSupported(z10)) {
                return true;
            }
        }
        return false;
    }

    @Deprecated
    public boolean isTypeSupportedOrEmpty(int i10, boolean z10) {
        return !containsType(i10) || isTypeSupported(i10, z10);
    }
}

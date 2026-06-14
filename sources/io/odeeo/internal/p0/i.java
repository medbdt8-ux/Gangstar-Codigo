package io.odeeo.internal.p0;

import android.os.Bundle;
import androidx.annotation.Nullable;
import io.odeeo.internal.c0.k0;
import io.odeeo.internal.d.g;
import io.odeeo.internal.p0.i;
import io.odeeo.internal.s0.t;
import io.odeeo.internal.w0.h1;
import io.odeeo.internal.w0.j1;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class i implements io.odeeo.internal.d.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f73886b = new i(j1.of());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g.a<i> f73887c = new g.a() { // from class: tb.f
        @Override // io.odeeo.internal.d.g.a
        public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
            return i.a(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j1<k0, c> f73888a;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap<k0, c> f73889a;

        public b addOverride(c cVar) {
            this.f73889a.put(cVar.f73891a, cVar);
            return this;
        }

        public i build() {
            return new i(this.f73889a);
        }

        public b clearOverride(k0 k0Var) {
            this.f73889a.remove(k0Var);
            return this;
        }

        public b clearOverridesOfType(int i10) {
            Iterator<c> it = this.f73889a.values().iterator();
            while (it.hasNext()) {
                if (it.next().getTrackType() == i10) {
                    it.remove();
                }
            }
            return this;
        }

        public b setOverrideForType(c cVar) {
            clearOverridesOfType(cVar.getTrackType());
            this.f73889a.put(cVar.f73891a, cVar);
            return this;
        }

        public b() {
            this.f73889a = new HashMap<>();
        }

        public b(Map<k0, c> map) {
            this.f73889a = new HashMap<>(map);
        }
    }

    public static /* synthetic */ i a(Bundle bundle) {
        List listFromBundleNullableList = io.odeeo.internal.s0.c.fromBundleNullableList(c.f73890c, bundle.getParcelableArrayList(a(0)), h1.of());
        j1.b bVar = new j1.b();
        for (int i10 = 0; i10 < listFromBundleNullableList.size(); i10++) {
            c cVar = (c) listFromBundleNullableList.get(i10);
            bVar.put(cVar.f73891a, cVar);
        }
        return new i(bVar.build());
    }

    public h1<c> asList() {
        return h1.copyOf((Collection) this.f73888a.values());
    }

    public b buildUpon() {
        return new b(this.f73888a);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        return this.f73888a.equals(((i) obj).f73888a);
    }

    @Nullable
    public c getOverride(k0 k0Var) {
        return this.f73888a.get(k0Var);
    }

    public int hashCode() {
        return this.f73888a.hashCode();
    }

    @Override // io.odeeo.internal.d.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(a(0), io.odeeo.internal.s0.c.toBundleArrayList(this.f73888a.values()));
        return bundle;
    }

    public i(Map<k0, c> map) {
        this.f73888a = j1.copyOf((Map) map);
    }

    public static final class c implements io.odeeo.internal.d.g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final g.a<c> f73890c = new g.a() { // from class: tb.g
            @Override // io.odeeo.internal.d.g.a
            public final io.odeeo.internal.d.g fromBundle(Bundle bundle) {
                return i.c.a(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k0 f73891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h1<Integer> f73892b;

        public c(k0 k0Var) {
            this.f73891a = k0Var;
            h1.a aVar = new h1.a();
            for (int i10 = 0; i10 < k0Var.f70612a; i10++) {
                aVar.add(Integer.valueOf(i10));
            }
            this.f73892b = aVar.build();
        }

        public static /* synthetic */ c a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(a(0));
            io.odeeo.internal.s0.a.checkNotNull(bundle2);
            k0 k0Var = (k0) k0.f70611d.fromBundle(bundle2);
            int[] intArray = bundle.getIntArray(a(1));
            return intArray == null ? new c(k0Var) : new c(k0Var, io.odeeo.internal.y0.d.asList(intArray));
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return this.f73891a.equals(cVar.f73891a) && this.f73892b.equals(cVar.f73892b);
        }

        public int getTrackType() {
            return t.getTrackType(this.f73891a.getFormat(0).f71248l);
        }

        public int hashCode() {
            return this.f73891a.hashCode() + (this.f73892b.hashCode() * 31);
        }

        @Override // io.odeeo.internal.d.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(a(0), this.f73891a.toBundle());
            bundle.putIntArray(a(1), io.odeeo.internal.y0.d.toArray(this.f73892b));
            return bundle;
        }

        public c(k0 k0Var, List<Integer> list) {
            if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= k0Var.f70612a)) {
                throw new IndexOutOfBoundsException();
            }
            this.f73891a = k0Var;
            this.f73892b = h1.copyOf((Collection) list);
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }
    }

    public static String a(int i10) {
        return Integer.toString(i10, 36);
    }
}

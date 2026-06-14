package com.google.common.collect;

import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMaker;
import com.google.common.collect.MapMakerInternalMap;

/* JADX INFO: loaded from: classes6.dex */
public final class Interners {

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MapMaker f26687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f26688b;

        public <E> c4 build() {
            if (!this.f26688b) {
                this.f26687a.weakKeys();
            }
            return new d(this.f26687a);
        }

        public b concurrencyLevel(int i10) {
            this.f26687a.concurrencyLevel(i10);
            return this;
        }

        public b strong() {
            this.f26688b = true;
            return this;
        }

        public b weak() {
            this.f26688b = false;
            return this;
        }

        private b() {
            this.f26687a = new MapMaker();
            this.f26688b = true;
        }
    }

    private static class c implements com.google.common.base.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c4 f26689a;

        public c(c4 c4Var) {
            this.f26689a = c4Var;
        }

        @Override // com.google.common.base.d
        public Object apply(Object obj) {
            return this.f26689a.intern(obj);
        }

        @Override // com.google.common.base.d
        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return this.f26689a.equals(((c) obj).f26689a);
            }
            return false;
        }

        public int hashCode() {
            return this.f26689a.hashCode();
        }
    }

    static final class d implements c4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final MapMakerInternalMap f26690a;

        @Override // com.google.common.collect.c4
        public Object intern(Object obj) {
            Object key;
            do {
                MapMakerInternalMap.h hVarD = this.f26690a.d(obj);
                if (hVarD != null && (key = hVarD.getKey()) != null) {
                    return key;
                }
            } while (((MapMaker.Dummy) this.f26690a.putIfAbsent(obj, MapMaker.Dummy.VALUE)) != null);
            return obj;
        }

        private d(MapMaker mapMaker) {
            this.f26690a = MapMakerInternalMap.c(mapMaker.f(Equivalence.equals()));
        }
    }

    public static <E> com.google.common.base.d asFunction(c4 c4Var) {
        return new c((c4) Preconditions.checkNotNull(c4Var));
    }

    public static b newBuilder() {
        return new b();
    }

    public static <E> c4 newStrongInterner() {
        return newBuilder().strong().build();
    }

    public static <E> c4 newWeakInterner() {
        return newBuilder().weak().build();
    }
}

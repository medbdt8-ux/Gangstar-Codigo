package io.odeeo.internal.w0;

import io.odeeo.internal.v0.o;
import io.odeeo.internal.w0.c2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes10.dex */
public final class b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f75579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f75580b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f75581c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c2.p f75582d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c2.p f75583e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.odeeo.internal.v0.i<Object> f75584f;

    public b2 a(io.odeeo.internal.v0.i<Object> iVar) {
        io.odeeo.internal.v0.i<Object> iVar2 = this.f75584f;
        io.odeeo.internal.v0.u.checkState(iVar2 == null, "key equivalence was already set to %s", iVar2);
        this.f75584f = (io.odeeo.internal.v0.i) io.odeeo.internal.v0.u.checkNotNull(iVar);
        this.f75579a = true;
        return this;
    }

    public int b() {
        int i10 = this.f75580b;
        if (i10 == -1) {
            return 16;
        }
        return i10;
    }

    public io.odeeo.internal.v0.i<Object> c() {
        return (io.odeeo.internal.v0.i) io.odeeo.internal.v0.o.firstNonNull(this.f75584f, d().a());
    }

    public b2 concurrencyLevel(int i10) {
        int i11 = this.f75581c;
        io.odeeo.internal.v0.u.checkState(i11 == -1, "concurrency level was already set to %s", i11);
        io.odeeo.internal.v0.u.checkArgument(i10 > 0);
        this.f75581c = i10;
        return this;
    }

    public c2.p d() {
        return (c2.p) io.odeeo.internal.v0.o.firstNonNull(this.f75582d, c2.p.f75638a);
    }

    public c2.p e() {
        return (c2.p) io.odeeo.internal.v0.o.firstNonNull(this.f75583e, c2.p.f75638a);
    }

    public b2 initialCapacity(int i10) {
        int i11 = this.f75580b;
        io.odeeo.internal.v0.u.checkState(i11 == -1, "initial capacity was already set to %s", i11);
        io.odeeo.internal.v0.u.checkArgument(i10 >= 0);
        this.f75580b = i10;
        return this;
    }

    public <K, V> ConcurrentMap<K, V> makeMap() {
        return !this.f75579a ? new ConcurrentHashMap(b(), 0.75f, a()) : c2.a(this);
    }

    public String toString() {
        o.b stringHelper = io.odeeo.internal.v0.o.toStringHelper(this);
        int i10 = this.f75580b;
        if (i10 != -1) {
            stringHelper.add("initialCapacity", i10);
        }
        int i11 = this.f75581c;
        if (i11 != -1) {
            stringHelper.add("concurrencyLevel", i11);
        }
        c2.p pVar = this.f75582d;
        if (pVar != null) {
            stringHelper.add("keyStrength", io.odeeo.internal.v0.c.toLowerCase(pVar.toString()));
        }
        c2.p pVar2 = this.f75583e;
        if (pVar2 != null) {
            stringHelper.add("valueStrength", io.odeeo.internal.v0.c.toLowerCase(pVar2.toString()));
        }
        if (this.f75584f != null) {
            stringHelper.addValue("keyEquivalence");
        }
        return stringHelper.toString();
    }

    public b2 weakKeys() {
        return a(c2.p.f75639b);
    }

    public b2 weakValues() {
        return b(c2.p.f75639b);
    }

    public b2 b(c2.p pVar) {
        c2.p pVar2 = this.f75583e;
        io.odeeo.internal.v0.u.checkState(pVar2 == null, "Value strength was already set to %s", pVar2);
        this.f75583e = (c2.p) io.odeeo.internal.v0.u.checkNotNull(pVar);
        if (pVar != c2.p.f75638a) {
            this.f75579a = true;
        }
        return this;
    }

    public int a() {
        int i10 = this.f75581c;
        if (i10 == -1) {
            return 4;
        }
        return i10;
    }

    public b2 a(c2.p pVar) {
        c2.p pVar2 = this.f75582d;
        io.odeeo.internal.v0.u.checkState(pVar2 == null, "Key strength was already set to %s", pVar2);
        this.f75582d = (c2.p) io.odeeo.internal.v0.u.checkNotNull(pVar);
        if (pVar != c2.p.f75638a) {
            this.f75579a = true;
        }
        return this;
    }
}

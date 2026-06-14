package com.google.common.collect;

import com.google.common.base.Ascii;
import com.google.common.base.Equivalence;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.MapMakerInternalMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes6.dex */
public final class MapMaker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f26805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f26806b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f26807c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    MapMakerInternalMap.Strength f26808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    MapMakerInternalMap.Strength f26809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Equivalence f26810f;

    enum Dummy {
        VALUE
    }

    int a() {
        int i10 = this.f26807c;
        if (i10 == -1) {
            return 4;
        }
        return i10;
    }

    int b() {
        int i10 = this.f26806b;
        if (i10 == -1) {
            return 16;
        }
        return i10;
    }

    Equivalence c() {
        return (Equivalence) MoreObjects.firstNonNull(this.f26810f, d().g());
    }

    public MapMaker concurrencyLevel(int i10) {
        int i11 = this.f26807c;
        Preconditions.checkState(i11 == -1, "concurrency level was already set to %s", i11);
        Preconditions.checkArgument(i10 > 0);
        this.f26807c = i10;
        return this;
    }

    MapMakerInternalMap.Strength d() {
        return (MapMakerInternalMap.Strength) MoreObjects.firstNonNull(this.f26808d, MapMakerInternalMap.Strength.STRONG);
    }

    MapMakerInternalMap.Strength e() {
        return (MapMakerInternalMap.Strength) MoreObjects.firstNonNull(this.f26809e, MapMakerInternalMap.Strength.STRONG);
    }

    MapMaker f(Equivalence equivalence) {
        Equivalence equivalence2 = this.f26810f;
        Preconditions.checkState(equivalence2 == null, "key equivalence was already set to %s", equivalence2);
        this.f26810f = (Equivalence) Preconditions.checkNotNull(equivalence);
        this.f26805a = true;
        return this;
    }

    MapMaker g(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.f26808d;
        Preconditions.checkState(strength2 == null, "Key strength was already set to %s", strength2);
        this.f26808d = (MapMakerInternalMap.Strength) Preconditions.checkNotNull(strength);
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f26805a = true;
        }
        return this;
    }

    MapMaker h(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.f26809e;
        Preconditions.checkState(strength2 == null, "Value strength was already set to %s", strength2);
        this.f26809e = (MapMakerInternalMap.Strength) Preconditions.checkNotNull(strength);
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.f26805a = true;
        }
        return this;
    }

    public MapMaker initialCapacity(int i10) {
        int i11 = this.f26806b;
        Preconditions.checkState(i11 == -1, "initial capacity was already set to %s", i11);
        Preconditions.checkArgument(i10 >= 0);
        this.f26806b = i10;
        return this;
    }

    public <K, V> ConcurrentMap<K, V> makeMap() {
        return !this.f26805a ? new ConcurrentHashMap(b(), 0.75f, a()) : MapMakerInternalMap.a(this);
    }

    public String toString() {
        MoreObjects.b stringHelper = MoreObjects.toStringHelper(this);
        int i10 = this.f26806b;
        if (i10 != -1) {
            stringHelper.add("initialCapacity", i10);
        }
        int i11 = this.f26807c;
        if (i11 != -1) {
            stringHelper.add("concurrencyLevel", i11);
        }
        MapMakerInternalMap.Strength strength = this.f26808d;
        if (strength != null) {
            stringHelper.add("keyStrength", Ascii.toLowerCase(strength.toString()));
        }
        MapMakerInternalMap.Strength strength2 = this.f26809e;
        if (strength2 != null) {
            stringHelper.add("valueStrength", Ascii.toLowerCase(strength2.toString()));
        }
        if (this.f26810f != null) {
            stringHelper.addValue("keyEquivalence");
        }
        return stringHelper.toString();
    }

    public MapMaker weakKeys() {
        return g(MapMakerInternalMap.Strength.WEAK);
    }

    public MapMaker weakValues() {
        return h(MapMakerInternalMap.Strength.WEAK);
    }
}

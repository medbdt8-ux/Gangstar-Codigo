package com.google.common.collect;

import com.google.common.collect.RegularImmutableMap;

/* JADX INFO: loaded from: classes6.dex */
final class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final RegularImmutableBiMap f27036l = new RegularImmutableBiMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient Object f27037g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final transient Object[] f27038h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient int f27039i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final transient int f27040j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final transient RegularImmutableBiMap f27041k;

    private RegularImmutableBiMap() {
        this.f27037g = null;
        this.f27038h = new Object[0];
        this.f27039i = 0;
        this.f27040j = 0;
        this.f27041k = this;
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet d() {
        return new RegularImmutableMap.EntrySet(this, this.f27038h, this.f27039i, this.f27040j);
    }

    @Override // com.google.common.collect.ImmutableMap
    ImmutableSet g() {
        return new RegularImmutableMap.KeySet(this, new RegularImmutableMap.KeysOrValuesAsList(this.f27038h, this.f27039i, this.f27040j));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        V v10 = (V) RegularImmutableMap.q(this.f27037g, this.f27038h, this.f27040j, this.f27039i, obj);
        if (v10 == null) {
            return null;
        }
        return v10;
    }

    @Override // com.google.common.collect.ImmutableMap
    boolean k() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.f27040j;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.ImmutableMap
    Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.k
    public ImmutableBiMap<V, K> inverse() {
        return this.f27041k;
    }

    RegularImmutableBiMap(Object[] objArr, int i10) {
        this.f27038h = objArr;
        this.f27040j = i10;
        this.f27039i = 0;
        int iK = i10 >= 2 ? ImmutableSet.k(i10) : 0;
        this.f27037g = RegularImmutableMap.p(objArr, i10, iK, 0);
        this.f27041k = new RegularImmutableBiMap(RegularImmutableMap.p(objArr, i10, iK, 1), objArr, i10, this);
    }

    private RegularImmutableBiMap(Object obj, Object[] objArr, int i10, RegularImmutableBiMap regularImmutableBiMap) {
        this.f27037g = obj;
        this.f27038h = objArr;
        this.f27039i = 1;
        this.f27040j = i10;
        this.f27041k = regularImmutableBiMap;
    }
}

package com.fyber.inneractive.sdk.protobuf;

import com.ironsource.C3411b4;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class b3 implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Comparable f18375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f18376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e3 f18377c;

    public b3(e3 e3Var, Map.Entry entry) {
        Comparable comparable = (Comparable) entry.getKey();
        Object value = entry.getValue();
        this.f18377c = e3Var;
        this.f18375a = comparable;
        this.f18376b = value;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f18375a.compareTo(((b3) obj).f18375a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Comparable comparable = this.f18375a;
        Object key = entry.getKey();
        if (comparable == null ? key == null : comparable.equals(key)) {
            Object obj2 = this.f18376b;
            Object value = entry.getValue();
            if (obj2 == null ? value == null : obj2.equals(value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f18375a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f18376b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f18375a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f18376b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f18377c.a();
        Object obj2 = this.f18376b;
        this.f18376b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f18375a + C3411b4.j.f36696b + this.f18376b;
    }

    public b3(e3 e3Var, Comparable comparable, Object obj) {
        this.f18377c = e3Var;
        this.f18375a = comparable;
        this.f18376b = obj;
    }
}

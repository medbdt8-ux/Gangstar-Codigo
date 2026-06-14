package com.applovin.impl;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class s1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f8913c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f8911a = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f8914d = System.currentTimeMillis();

    public s1(String str, Map map) {
        this.f8912b = str;
        this.f8913c = map;
    }

    public long a() {
        return this.f8914d;
    }

    public String b() {
        return this.f8911a;
    }

    public String c() {
        return this.f8912b;
    }

    public Map d() {
        return this.f8913c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        s1 s1Var = (s1) obj;
        if (this.f8914d == s1Var.f8914d && Objects.equals(this.f8912b, s1Var.f8912b) && Objects.equals(this.f8913c, s1Var.f8913c)) {
            return Objects.equals(this.f8911a, s1Var.f8911a);
        }
        return false;
    }

    public int hashCode() {
        String str = this.f8912b;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.f8913c;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        long j10 = this.f8914d;
        int i10 = (iHashCode2 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        String str2 = this.f8911a;
        return i10 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "Event{name='" + this.f8912b + "', id='" + this.f8911a + "', creationTimestampMillis=" + this.f8914d + ", parameters=" + this.f8913c + '}';
    }
}

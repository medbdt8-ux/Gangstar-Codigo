package com.applovin.impl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class u2 implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9588a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9589b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9590c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e3 f9591d;

    u2(String str, String str2, boolean z10, e3 e3Var) {
        this.f9588a = str;
        this.f9589b = str2;
        this.f9590c = z10;
        this.f9591d = e3Var;
    }

    public String a() {
        return this.f9589b;
    }

    public List b() {
        List listL = this.f9591d.l();
        return (listL == null || listL.isEmpty()) ? Collections.singletonList(this.f9588a) : listL;
    }

    public String c() {
        return this.f9588a;
    }

    public e3 d() {
        return this.f9591d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u2 u2Var = (u2) obj;
        String str = this.f9588a;
        if (str == null ? u2Var.f9588a != null : !str.equals(u2Var.f9588a)) {
            return false;
        }
        String str2 = this.f9589b;
        if (str2 == null ? u2Var.f9589b == null : str2.equals(u2Var.f9589b)) {
            return this.f9590c == u2Var.f9590c;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f9588a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f9589b;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.f9590c ? 1 : 0);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(u2 u2Var) {
        return this.f9589b.compareToIgnoreCase(u2Var.f9589b);
    }
}

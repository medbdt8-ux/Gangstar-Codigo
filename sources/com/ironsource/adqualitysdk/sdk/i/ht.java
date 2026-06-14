package com.ironsource.adqualitysdk.sdk.i;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class ht {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    private List<List<Field>> f2378;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    private int f2379;

    public ht() {
        ArrayList arrayList = new ArrayList();
        this.f2378 = arrayList;
        int i10 = (-1) + 1;
        this.f2379 = i10;
        arrayList.add(i10, new ArrayList());
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    final List<List<Field>> m6911() {
        return this.f2378;
    }

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    final void m6912() {
        this.f2378.remove(this.f2379);
        this.f2379--;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    final void m6914(Field field) {
        this.f2378.get(this.f2379).remove(field);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    final void m6915(Field field) {
        this.f2378.get(this.f2379).add(field);
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    final void m6913() {
        int i10 = this.f2379 + 1;
        this.f2379 = i10;
        this.f2378.add(i10, new ArrayList());
    }
}

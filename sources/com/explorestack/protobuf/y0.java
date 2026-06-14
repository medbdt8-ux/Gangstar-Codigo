package com.explorestack.protobuf;

/* JADX INFO: loaded from: classes4.dex */
final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f14803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final java.lang.reflect.Field f14804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final java.lang.reflect.Field f14805c;

    public y0(int i10, java.lang.reflect.Field field, java.lang.reflect.Field field2) {
        this.f14803a = i10;
        this.f14804b = field;
        this.f14805c = field2;
    }

    public java.lang.reflect.Field getCaseField() {
        return this.f14804b;
    }

    public int getId() {
        return this.f14803a;
    }

    public java.lang.reflect.Field getValueField() {
        return this.f14805c;
    }
}

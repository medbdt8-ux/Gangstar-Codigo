package com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
final class v {
    private final java.lang.reflect.Field caseField;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f30366id;
    private final java.lang.reflect.Field valueField;

    public v(int i10, java.lang.reflect.Field field, java.lang.reflect.Field field2) {
        this.f30366id = i10;
        this.caseField = field;
        this.valueField = field2;
    }

    public java.lang.reflect.Field getCaseField() {
        return this.caseField;
    }

    public int getId() {
        return this.f30366id;
    }

    public java.lang.reflect.Field getValueField() {
        return this.valueField;
    }
}

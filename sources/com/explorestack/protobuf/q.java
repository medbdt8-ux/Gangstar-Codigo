package com.explorestack.protobuf;

import com.explorestack.protobuf.WireFormat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class q {
    boolean a() {
        return true;
    }

    public abstract Object getDefaultValue();

    public abstract WireFormat.FieldType getLiteType();

    public abstract MessageLite getMessageDefaultInstance();

    public abstract int getNumber();

    public abstract boolean isRepeated();
}

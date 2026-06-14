package com.explorestack.protobuf;

import com.explorestack.protobuf.Descriptors;
import com.explorestack.protobuf.Internal;

/* JADX INFO: loaded from: classes4.dex */
public interface c1 extends Internal.c {
    Descriptors.EnumDescriptor getDescriptorForType();

    @Override // com.explorestack.protobuf.Internal.c
    int getNumber();

    Descriptors.EnumValueDescriptor getValueDescriptor();
}

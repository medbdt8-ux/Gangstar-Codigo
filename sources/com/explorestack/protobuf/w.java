package com.explorestack.protobuf;

import com.explorestack.protobuf.Field;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface w extends MessageOrBuilder {
    Field.Cardinality getCardinality();

    int getCardinalityValue();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    String getDefaultValue();

    ByteString getDefaultValueBytes();

    String getJsonName();

    ByteString getJsonNameBytes();

    Field.Kind getKind();

    int getKindValue();

    String getName();

    ByteString getNameBytes();

    int getNumber();

    int getOneofIndex();

    Option getOptions(int i10);

    int getOptionsCount();

    List<Option> getOptionsList();

    z0 getOptionsOrBuilder(int i10);

    List<? extends z0> getOptionsOrBuilderList();

    boolean getPacked();

    String getTypeUrl();

    ByteString getTypeUrlBytes();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}

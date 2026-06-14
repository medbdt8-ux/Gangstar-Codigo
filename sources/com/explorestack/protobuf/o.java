package com.explorestack.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface o extends MessageOrBuilder {
    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    EnumValue getEnumvalue(int i10);

    int getEnumvalueCount();

    List<EnumValue> getEnumvalueList();

    p getEnumvalueOrBuilder(int i10);

    List<? extends p> getEnumvalueOrBuilderList();

    String getName();

    ByteString getNameBytes();

    Option getOptions(int i10);

    int getOptionsCount();

    List<Option> getOptionsList();

    z0 getOptionsOrBuilder(int i10);

    List<? extends z0> getOptionsOrBuilderList();

    SourceContext getSourceContext();

    l1 getSourceContextOrBuilder();

    Syntax getSyntax();

    int getSyntaxValue();

    boolean hasSourceContext();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}

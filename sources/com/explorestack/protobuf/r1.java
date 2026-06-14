package com.explorestack.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface r1 extends MessageOrBuilder {
    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    Field getFields(int i10);

    int getFieldsCount();

    List<Field> getFieldsList();

    w getFieldsOrBuilder(int i10);

    List<? extends w> getFieldsOrBuilderList();

    String getName();

    ByteString getNameBytes();

    String getOneofs(int i10);

    ByteString getOneofsBytes(int i10);

    int getOneofsCount();

    List<String> getOneofsList();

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

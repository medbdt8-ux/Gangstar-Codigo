package com.explorestack.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface f extends MessageOrBuilder {
    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    Method getMethods(int i10);

    int getMethodsCount();

    List<Method> getMethodsList();

    r0 getMethodsOrBuilder(int i10);

    List<? extends r0> getMethodsOrBuilderList();

    Mixin getMixins(int i10);

    int getMixinsCount();

    List<Mixin> getMixinsList();

    s0 getMixinsOrBuilder(int i10);

    List<? extends s0> getMixinsOrBuilderList();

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

    String getVersion();

    ByteString getVersionBytes();

    boolean hasSourceContext();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}

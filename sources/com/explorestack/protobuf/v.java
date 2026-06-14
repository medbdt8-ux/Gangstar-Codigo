package com.explorestack.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface v extends MessageOrBuilder {
    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    String getPaths(int i10);

    ByteString getPathsBytes(int i10);

    int getPathsCount();

    List<String> getPathsList();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}

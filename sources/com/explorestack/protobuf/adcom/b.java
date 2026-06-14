package com.explorestack.protobuf.adcom;

import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.adcom.Context;
import com.explorestack.protobuf.e;
import com.explorestack.protobuf.n1;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface b extends MessageOrBuilder {
    Context.App getApp();

    Context.AppOrBuilder getAppOrBuilder();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    Context.Device getDevice();

    Context.DeviceOrBuilder getDeviceOrBuilder();

    Struct getExt();

    n1 getExtOrBuilder();

    Any getExtProto(int i10);

    int getExtProtoCount();

    List<Any> getExtProtoList();

    e getExtProtoOrBuilder(int i10);

    List<? extends e> getExtProtoOrBuilderList();

    Context.Regs getRegs();

    Context.RegsOrBuilder getRegsOrBuilder();

    Context.Restrictions getRestrictions();

    Context.RestrictionsOrBuilder getRestrictionsOrBuilder();

    Context.User getUser();

    Context.UserOrBuilder getUserOrBuilder();

    boolean hasApp();

    boolean hasDevice();

    boolean hasExt();

    boolean hasRegs();

    boolean hasRestrictions();

    boolean hasUser();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}

package com.explorestack.protobuf.openrtb;

import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.e;
import com.explorestack.protobuf.n1;
import com.explorestack.protobuf.openrtb.Response;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface c extends MessageOrBuilder {
    String getBidid();

    ByteString getBididBytes();

    String getCdata();

    ByteString getCdataBytes();

    String getCur();

    ByteString getCurBytes();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ MessageLite getDefaultInstanceForType();

    Struct getExt();

    n1 getExtOrBuilder();

    Any getExtProto(int i10);

    int getExtProtoCount();

    List<Any> getExtProtoList();

    e getExtProtoOrBuilder(int i10);

    List<? extends e> getExtProtoOrBuilderList();

    String getId();

    ByteString getIdBytes();

    NoBidReason getNbr();

    int getNbrValue();

    Response.Seatbid getSeatbid(int i10);

    int getSeatbidCount();

    List<Response.Seatbid> getSeatbidList();

    Response.SeatbidOrBuilder getSeatbidOrBuilder(int i10);

    List<? extends Response.SeatbidOrBuilder> getSeatbidOrBuilderList();

    boolean hasExt();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}

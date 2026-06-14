package com.unity3d.ads.core.data.repository;

import gatewayprotocol.v1.OperativeEventRequestOuterClass;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.l;
import kotlinx.coroutines.flow.q;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class OperativeEventRepository {

    @NotNull
    private final l _operativeEvents;

    @NotNull
    private final q operativeEvents;

    public OperativeEventRepository() {
        l lVarMutableSharedFlow = SharedFlowKt.MutableSharedFlow(10, 10, BufferOverflow.f78472b);
        this._operativeEvents = lVarMutableSharedFlow;
        this.operativeEvents = FlowKt.asSharedFlow(lVarMutableSharedFlow);
    }

    public final void addOperativeEvent(@NotNull OperativeEventRequestOuterClass.OperativeEventRequest operativeEventRequest) {
        Intrinsics.checkNotNullParameter(operativeEventRequest, "operativeEventRequest");
        this._operativeEvents.tryEmit(operativeEventRequest);
    }

    @NotNull
    public final q getOperativeEvents() {
        return this.operativeEvents;
    }
}

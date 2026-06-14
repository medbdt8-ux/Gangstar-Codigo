package app.cash.zipline.internal.bridge;

import app.cash.zipline.internal.bridge.FlowZiplineCollector$Companion$Adapter;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "app.cash.zipline.internal.bridge.FlowZiplineCollector$Companion$Adapter$GeneratedOutboundService", f = "flows.kt", i = {}, l = {39}, m = "emit", n = {}, s = {})
final class FlowZiplineCollector$Companion$Adapter$GeneratedOutboundService$emit$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlowZiplineCollector$Companion$Adapter.GeneratedOutboundService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlowZiplineCollector$Companion$Adapter$GeneratedOutboundService$emit$1(FlowZiplineCollector$Companion$Adapter.GeneratedOutboundService generatedOutboundService, jc.c cVar) {
        super(cVar);
        this.this$0 = generatedOutboundService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}

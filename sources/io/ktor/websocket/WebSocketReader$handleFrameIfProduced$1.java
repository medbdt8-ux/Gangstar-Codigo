package io.ktor.websocket;

import androidx.compose.material.MenuKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.websocket.WebSocketReader", f = "WebSocketReader.kt", i = {}, l = {MenuKt.InTransitionDuration}, m = "handleFrameIfProduced", n = {}, s = {})
final class WebSocketReader$handleFrameIfProduced$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ WebSocketReader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketReader$handleFrameIfProduced$1(WebSocketReader webSocketReader, jc.c cVar) {
        super(cVar);
        this.this$0 = webSocketReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(this);
    }
}

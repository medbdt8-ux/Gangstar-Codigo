package io.ktor.websocket;

import io.ktor.utils.io.pool.ObjectPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.s;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.websocket.WebSocketReader$readerJob$1", f = "WebSocketReader.kt", i = {0}, l = {43}, m = "invokeSuspend", n = {"buffer"}, s = {"L$0"})
final class WebSocketReader$readerJob$1 extends SuspendLambda implements oc.p {
    final /* synthetic */ ObjectPool $pool;
    Object L$0;
    int label;
    final /* synthetic */ WebSocketReader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketReader$readerJob$1(ObjectPool objectPool, WebSocketReader webSocketReader, jc.c cVar) {
        super(2, cVar);
        this.$pool = objectPool;
        this.this$0 = webSocketReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        return new WebSocketReader$readerJob$1(this.$pool, this.this$0, cVar);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        ByteBuffer byteBuffer;
        ProtocolViolationException e10;
        FrameTooBigException e11;
        Object coroutine_suspended = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        int i10 = this.label;
        try {
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                ByteBuffer byteBuffer2 = (ByteBuffer) this.$pool.borrow();
                try {
                    WebSocketReader webSocketReader = this.this$0;
                    this.L$0 = byteBuffer2;
                    this.label = 1;
                    if (webSocketReader.c(byteBuffer2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (FrameTooBigException e12) {
                    byteBuffer = byteBuffer2;
                    e11 = e12;
                    this.this$0.f70221h.close(e11);
                    this.$pool.recycle(byteBuffer);
                    SendChannel.DefaultImpls.close$default(this.this$0.f70221h, null, 1, null);
                    return kotlin.m.f77947a;
                } catch (ProtocolViolationException e13) {
                    byteBuffer = byteBuffer2;
                    e10 = e13;
                    this.this$0.f70221h.close(e10);
                    this.$pool.recycle(byteBuffer);
                    SendChannel.DefaultImpls.close$default(this.this$0.f70221h, null, 1, null);
                    return kotlin.m.f77947a;
                } catch (ClosedChannelException | CancellationException unused) {
                } catch (IOException unused2) {
                    byteBuffer = byteBuffer2;
                    ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) this.this$0.f70221h, (CancellationException) null, 1, (Object) null);
                    this.$pool.recycle(byteBuffer);
                    SendChannel.DefaultImpls.close$default(this.this$0.f70221h, null, 1, null);
                    return kotlin.m.f77947a;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
                byteBuffer = byteBuffer2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                byteBuffer = (ByteBuffer) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (FrameTooBigException e14) {
                    e11 = e14;
                    this.this$0.f70221h.close(e11);
                } catch (ProtocolViolationException e15) {
                    e10 = e15;
                    this.this$0.f70221h.close(e10);
                } catch (ClosedChannelException | CancellationException unused3) {
                } catch (IOException unused4) {
                    ReceiveChannel.DefaultImpls.cancel$default((ReceiveChannel) this.this$0.f70221h, (CancellationException) null, 1, (Object) null);
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            }
            this.$pool.recycle(byteBuffer);
            SendChannel.DefaultImpls.close$default(this.this$0.f70221h, null, 1, null);
            return kotlin.m.f77947a;
        } catch (Throwable th4) {
            this.$pool.recycle(coroutine_suspended);
            SendChannel.DefaultImpls.close$default(this.this$0.f70221h, null, 1, null);
            throw th4;
        }
    }

    @Override // oc.p
    public final Object invoke(s sVar, jc.c<? super kotlin.m> cVar) {
        return ((WebSocketReader$readerJob$1) create(sVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }
}

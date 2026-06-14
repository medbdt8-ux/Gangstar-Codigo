package io.ktor.websocket;

import io.ktor.websocket.CloseReason;
import io.ktor.websocket.Frame;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class WebSocketSessionKt {

    /* JADX INFO: renamed from: io.ktor.websocket.WebSocketSessionKt$close$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.websocket.WebSocketSessionKt", f = "WebSocketSession.kt", i = {0}, l = {150, 151}, m = "close", n = {"$this$close"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(jc.c cVar) {
            super(cVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WebSocketSessionKt.close((WebSocketSession) null, (CloseReason) null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object close(@org.jetbrains.annotations.NotNull io.ktor.websocket.WebSocketSession r5, @org.jetbrains.annotations.NotNull io.ktor.websocket.CloseReason r6, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r7) {
        /*
            boolean r0 = r7 instanceof io.ktor.websocket.WebSocketSessionKt.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            io.ktor.websocket.WebSocketSessionKt$close$1 r0 = (io.ktor.websocket.WebSocketSessionKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.websocket.WebSocketSessionKt$close$1 r0 = new io.ktor.websocket.WebSocketSessionKt$close$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L5b
            goto L5b
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.L$0
            io.ktor.websocket.WebSocketSession r5 = (io.ktor.websocket.WebSocketSession) r5
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L5b
            goto L4f
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            io.ktor.websocket.Frame$b r7 = new io.ktor.websocket.Frame$b     // Catch: java.lang.Throwable -> L5b
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L5b
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L5b
            r0.label = r4     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r6 = r5.send(r7, r0)     // Catch: java.lang.Throwable -> L5b
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r6 = 0
            r0.L$0 = r6     // Catch: java.lang.Throwable -> L5b
            r0.label = r3     // Catch: java.lang.Throwable -> L5b
            java.lang.Object r5 = r5.flush(r0)     // Catch: java.lang.Throwable -> L5b
            if (r5 != r1) goto L5b
            return r1
        L5b:
            kotlin.m r5 = kotlin.m.f77947a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketSessionKt.close(io.ktor.websocket.WebSocketSession, io.ktor.websocket.CloseReason, jc.c):java.lang.Object");
    }

    public static /* synthetic */ Object close$default(WebSocketSession webSocketSession, CloseReason closeReason, jc.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            closeReason = new CloseReason(CloseReason.Codes.f70101e, "");
        }
        return close(webSocketSession, closeReason, (jc.c<? super kotlin.m>) cVar);
    }

    @Nullable
    public static final Object closeExceptionally(@NotNull WebSocketSession webSocketSession, @NotNull Throwable th, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objClose = close(webSocketSession, th instanceof CancellationException ? new CloseReason(CloseReason.Codes.f70101e, "") : new CloseReason(CloseReason.Codes.f70110n, th.toString()), cVar);
        return objClose == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objClose : kotlin.m.f77947a;
    }

    @NotNull
    public static final <T extends k> T extension(@NotNull WebSocketSession webSocketSession, @NotNull l extension) {
        Intrinsics.checkNotNullParameter(webSocketSession, "<this>");
        Intrinsics.checkNotNullParameter(extension, "extension");
        T t10 = (T) extensionOrNull(webSocketSession, extension);
        if (t10 != null) {
            return t10;
        }
        throw new IllegalStateException(("Extension " + extension + " not found.").toString());
    }

    @Nullable
    public static final <T extends k> T extensionOrNull(@NotNull WebSocketSession webSocketSession, @NotNull l extension) {
        Object next;
        Intrinsics.checkNotNullParameter(webSocketSession, "<this>");
        Intrinsics.checkNotNullParameter(extension, "extension");
        Iterator<T> it = webSocketSession.getExtensions().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((k) next).getFactory().getKey() == extension.getKey()) {
                break;
            }
        }
        if (next instanceof k) {
            return (T) next;
        }
        return null;
    }

    @Nullable
    public static final Object send(@NotNull WebSocketSession webSocketSession, @NotNull String str, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objSend = webSocketSession.send(new Frame.f(str), cVar);
        return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
    }

    @Nullable
    public static final Object send(@NotNull WebSocketSession webSocketSession, @NotNull byte[] bArr, @NotNull jc.c<? super kotlin.m> cVar) {
        Object objSend = webSocketSession.send(new Frame.a(true, bArr), cVar);
        return objSend == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objSend : kotlin.m.f77947a;
    }

    @Nullable
    public static final Object close(@NotNull WebSocketSession webSocketSession, @Nullable Throwable th, @NotNull jc.c<? super kotlin.m> cVar) {
        if (th == null) {
            Object objClose$default = close$default(webSocketSession, null, cVar, 1, null);
            return objClose$default == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objClose$default : kotlin.m.f77947a;
        }
        Object objCloseExceptionally = closeExceptionally(webSocketSession, th, cVar);
        return objCloseExceptionally == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objCloseExceptionally : kotlin.m.f77947a;
    }
}

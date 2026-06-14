package io.ktor.http.cio;

import android.support.v4.media.session.PlaybackStateCompat;
import io.ktor.http.cio.n;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.s;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CIOMultipartDataBase implements io.ktor.http.content.i, s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineContext f69521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private io.ktor.http.content.o f69522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ReceiveChannel f69523c;

    /* JADX INFO: renamed from: io.ktor.http.cio.CIOMultipartDataBase$readPart$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.cio.CIOMultipartDataBase", f = "CIOMultipartDataBase.kt", i = {}, l = {39, 45}, m = "readPart", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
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
            return CIOMultipartDataBase.this.readPart(this);
        }
    }

    public CIOMultipartDataBase(@NotNull CoroutineContext coroutineContext, @NotNull ByteReadChannel channel, @NotNull CharSequence contentType, @Nullable Long l10, long j10) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.f69521a = coroutineContext;
        this.f69523c = MultipartKt.parseMultipart(this, channel, contentType, l10, j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(io.ktor.http.cio.n r5, jc.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof io.ktor.http.cio.CIOMultipartDataBase$eventToData$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.http.cio.CIOMultipartDataBase$eventToData$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase$eventToData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$eventToData$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$eventToData$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.L$0
            io.ktor.http.cio.n r5 = (io.ktor.http.cio.n) r5
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L2d
            goto L4c
        L2d:
            r6 = move-exception
            goto L54
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = r5 instanceof io.ktor.http.cio.n.b     // Catch: java.lang.Throwable -> L2d
            if (r6 == 0) goto L4f
            r6 = r5
            io.ktor.http.cio.n$b r6 = (io.ktor.http.cio.n.b) r6     // Catch: java.lang.Throwable -> L2d
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L2d
            r0.label = r3     // Catch: java.lang.Throwable -> L2d
            java.lang.Object r6 = r4.e(r6, r0)     // Catch: java.lang.Throwable -> L2d
            if (r6 != r1) goto L4c
            return r1
        L4c:
            io.ktor.http.content.o r6 = (io.ktor.http.content.o) r6     // Catch: java.lang.Throwable -> L2d
            goto L53
        L4f:
            r5.release()     // Catch: java.lang.Throwable -> L2d
            r6 = 0
        L53:
            return r6
        L54:
            r5.release()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.d(io.ktor.http.cio.n, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(final io.ktor.http.cio.n.b r8, jc.c r9) throws java.lang.Exception {
        /*
            r7 = this;
            boolean r0 = r9 instanceof io.ktor.http.cio.CIOMultipartDataBase$partToData$1
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.http.cio.CIOMultipartDataBase$partToData$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase$partToData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$partToData$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$partToData$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r8 = r0.L$1
            io.ktor.http.cio.HttpHeadersMap r8 = (io.ktor.http.cio.HttpHeadersMap) r8
            java.lang.Object r0 = r0.L$0
            io.ktor.http.cio.n$b r0 = (io.ktor.http.cio.n.b) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8e
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            java.lang.Object r8 = r0.L$0
            io.ktor.http.cio.n$b r8 = (io.ktor.http.cio.n.b) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L57
        L45:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.Deferred r9 = r8.getHeaders()
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r9 = r9.await(r0)
            if (r9 != r1) goto L57
            return r1
        L57:
            io.ktor.http.cio.HttpHeadersMap r9 = (io.ktor.http.cio.HttpHeadersMap) r9
            java.lang.String r2 = "Content-Disposition"
            java.lang.CharSequence r2 = r9.get(r2)
            if (r2 == 0) goto L6c
            io.ktor.http.ContentDisposition$a r4 = io.ktor.http.ContentDisposition.f69264d
            java.lang.String r2 = r2.toString()
            io.ktor.http.ContentDisposition r2 = r4.parse(r2)
            goto L6d
        L6c:
            r2 = r5
        L6d:
            if (r2 == 0) goto L76
            java.lang.String r4 = "filename"
            java.lang.String r2 = r2.parameter(r4)
            goto L77
        L76:
            r2 = r5
        L77:
            io.ktor.utils.io.ByteReadChannel r4 = r8.getBody()
            if (r2 != 0) goto Lae
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r3
            java.lang.Object r0 = io.ktor.utils.io.ByteReadChannelOperationsKt.readRemaining(r4, r0)
            if (r0 != r1) goto L8a
            return r1
        L8a:
            r6 = r0
            r0 = r8
            r8 = r9
            r9 = r6
        L8e:
            kotlinx.io.Source r9 = (kotlinx.io.Source) r9
            io.ktor.http.content.o$d r1 = new io.ktor.http.content.o$d     // Catch: java.lang.Throwable -> La7
            java.lang.String r2 = io.ktor.utils.io.DeprecationKt.readText(r9)     // Catch: java.lang.Throwable -> La7
            io.ktor.http.cio.d r3 = new io.ktor.http.cio.d     // Catch: java.lang.Throwable -> La7
            r3.<init>()     // Catch: java.lang.Throwable -> La7
            io.ktor.http.cio.CIOHeaders r0 = new io.ktor.http.cio.CIOHeaders     // Catch: java.lang.Throwable -> La7
            r0.<init>(r8)     // Catch: java.lang.Throwable -> La7
            r1.<init>(r2, r3, r0)     // Catch: java.lang.Throwable -> La7
            kotlin.jdk7.AutoCloseableKt.closeFinally(r9, r5)
            return r1
        La7:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> La9
        La9:
            r0 = move-exception
            kotlin.jdk7.AutoCloseableKt.closeFinally(r9, r8)
            throw r0
        Lae:
            io.ktor.http.content.o$c r0 = new io.ktor.http.content.o$c
            io.ktor.http.cio.e r1 = new io.ktor.http.cio.e
            r1.<init>()
            io.ktor.http.cio.f r2 = new io.ktor.http.cio.f
            r2.<init>()
            io.ktor.http.cio.CIOHeaders r8 = new io.ktor.http.cio.CIOHeaders
            r8.<init>(r9)
            r0.<init>(r1, r2, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.e(io.ktor.http.cio.n$b, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m f(n.b bVar) {
        bVar.release();
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel g(n.b bVar) {
        return bVar.getBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m h(n.b bVar) {
        bVar.release();
        return kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x004e -> B:25:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(jc.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPartSuspend$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L56
            goto L51
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L56
            goto L46
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
        L3b:
            kotlinx.coroutines.channels.ReceiveChannel r6 = r5.f69523c     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L56
            r0.label = r4     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L56
            java.lang.Object r6 = r6.receive(r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L56
            if (r6 != r1) goto L46
            return r1
        L46:
            io.ktor.http.cio.n r6 = (io.ktor.http.cio.n) r6     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L56
            r0.label = r3     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L56
            java.lang.Object r6 = r5.d(r6, r0)     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L56
            if (r6 != r1) goto L51
            return r1
        L51:
            io.ktor.http.content.o r6 = (io.ktor.http.content.o) r6     // Catch: kotlinx.coroutines.channels.ClosedReceiveChannelException -> L56
            if (r6 == 0) goto L3b
            return r6
        L56:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.i(jc.c):java.lang.Object");
    }

    @Override // kotlinx.coroutines.s
    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.f69521a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0066 -> B:30:0x0069). Please report as a decompilation issue!!! */
    @Override // io.ktor.http.content.i
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object readPart(@org.jetbrains.annotations.NotNull jc.c<? super io.ktor.http.content.o> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof io.ktor.http.cio.CIOMultipartDataBase.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = (io.ktor.http.cio.CIOMultipartDataBase.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.CIOMultipartDataBase$readPart$1 r0 = new io.ktor.http.cio.CIOMultipartDataBase$readPart$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5f
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L69
        L38:
            kotlin.ResultKt.throwOnFailure(r6)
            io.ktor.http.content.o r6 = r5.f69522b
            if (r6 == 0) goto L48
            oc.a r6 = r6.getDispose()
            if (r6 == 0) goto L48
            r6.invoke()
        L48:
            kotlinx.coroutines.channels.ReceiveChannel r6 = r5.f69523c
            java.lang.Object r6 = r6.mo8816tryReceivePtdJZtk()
            java.lang.Object r6 = kotlinx.coroutines.channels.ChannelResult.m8829getOrNullimpl(r6)
            io.ktor.http.cio.n r6 = (io.ktor.http.cio.n) r6
            if (r6 != 0) goto L60
            r0.label = r3
            java.lang.Object r6 = r5.i(r0)
            if (r6 != r1) goto L5f
            return r1
        L5f:
            return r6
        L60:
            r0.label = r4
            java.lang.Object r6 = r5.d(r6, r0)
            if (r6 != r1) goto L69
            return r1
        L69:
            io.ktor.http.content.o r6 = (io.ktor.http.content.o) r6
            if (r6 == 0) goto L48
            r5.f69522b = r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.CIOMultipartDataBase.readPart(jc.c):java.lang.Object");
    }

    public /* synthetic */ CIOMultipartDataBase(CoroutineContext coroutineContext, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l10, long j10, int i10, kotlin.jvm.internal.l lVar) {
        this(coroutineContext, byteReadChannel, charSequence, l10, (i10 & 16) != 0 ? PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH : j10);
    }
}

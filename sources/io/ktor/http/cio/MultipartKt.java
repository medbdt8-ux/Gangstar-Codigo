package io.ktor.http.cio;

import com.explorestack.protobuf.openrtb.LossReason;
import com.vungle.ads.internal.protos.Sdk;
import io.ktor.http.ContentType;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.http.cio.internals.UnsupportedMediaTypeExceptionCIO;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.core.StringsKt;
import java.io.IOException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.s;
import kotlinx.io.bytestring.ByteString;
import kotlinx.io.bytestring.ByteStringKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MultipartKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ByteString f69546a = new ByteString(StringsKt.toByteArray$default("\r\n", null, 1, null), 0, 0, 6, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ByteString f69547b = ByteStringKt.ByteString(45, 45);

    /* JADX INFO: renamed from: io.ktor.http.cio.MultipartKt$parseMultipart$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.http.cio.MultipartKt$parseMultipart$1", f = "Multipart.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 9, 9, 9, 12}, l = {208, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 215, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 229, 236, 248, 249, 256, 256, 259, 261}, m = "invokeSuspend", n = {"$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "body", "headers", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "body", "headers", "readBeforeParse", "$this$produce", "countedInput", "firstBoundary", "body", "headers", "headersMap", "readBeforeParse", "$this$produce", "countedInput", "readBeforeParse", "$this$produce", "countedInput", "readBeforeParse", "$this$produce"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "L$0", "L$1", "J$0", "L$0", "L$1", "J$0", "L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements oc.p {
        final /* synthetic */ ByteString $boundaryPrefixed;
        final /* synthetic */ ByteReadChannel $input;
        final /* synthetic */ long $maxPartSize;
        final /* synthetic */ Long $totalLength;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ByteReadChannel byteReadChannel, ByteString byteString, long j10, Long l10, jc.c cVar) {
            super(2, cVar);
            this.$input = byteReadChannel;
            this.$boundaryPrefixed = byteString;
            this.$maxPartSize = j10;
            this.$totalLength = l10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$input, this.$boundaryPrefixed, this.$maxPartSize, this.$totalLength, cVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Removed duplicated region for block: B:100:0x02fa  */
        /* JADX WARN: Removed duplicated region for block: B:103:0x0311 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:106:0x0316  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x0352 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:118:0x035b  */
        /* JADX WARN: Removed duplicated region for block: B:123:0x0372  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x019c  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x01c6  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x01ea  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x0218 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x0221  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0223  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0267 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0268  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0277 A[Catch: all -> 0x02b9, TRY_LEAVE, TryCatch #3 {all -> 0x02b9, blocks: (B:67:0x0271, B:69:0x0277), top: B:134:0x0271 }] */
        /* JADX WARN: Removed duplicated region for block: B:84:0x02bc  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x02f9 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0221 -> B:41:0x01c0). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x02a1 -> B:128:0x02a8). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 938
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // oc.p
        public final Object invoke(ProducerScope producerScope, jc.c<? super kotlin.m> cVar) {
            return ((AnonymousClass1) create(producerScope, cVar)).invokeSuspend(kotlin.m.f77947a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static final int a(java.lang.CharSequence r12) {
        /*
            int r0 = r12.length()
            r1 = 0
            r2 = r1
            r3 = r2
            r4 = r3
        L8:
            if (r2 >= r0) goto L5f
            char r5 = r12.charAt(r2)
            r6 = 59
            r7 = 1
            if (r3 == 0) goto L59
            r8 = 44
            r9 = 2
            if (r3 == r7) goto L3a
            r10 = 34
            r11 = 3
            if (r3 == r9) goto L31
            r6 = 4
            if (r3 == r11) goto L25
            if (r3 == r6) goto L23
            goto L5c
        L23:
            r3 = r11
            goto L5c
        L25:
            if (r5 == r10) goto L2e
            r7 = 92
            if (r5 == r7) goto L2c
            goto L5c
        L2c:
            r3 = r6
            goto L5c
        L2e:
            r4 = r1
            r3 = r7
            goto L5c
        L31:
            if (r5 == r10) goto L23
            if (r5 == r8) goto L38
            if (r5 == r6) goto L2e
            goto L5c
        L38:
            r3 = r1
            goto L5c
        L3a:
            r10 = 61
            if (r5 != r10) goto L40
            r3 = r9
            goto L5c
        L40:
            if (r5 != r6) goto L44
            r4 = r1
            goto L5c
        L44:
            if (r5 != r8) goto L47
            goto L38
        L47:
            r6 = 32
            if (r5 == r6) goto L5c
            if (r4 != 0) goto L56
            java.lang.String r5 = "boundary="
            boolean r5 = kotlin.text.j.startsWith(r12, r5, r2, r7)
            if (r5 == 0) goto L56
            return r2
        L56:
            int r4 = r4 + 1
            goto L5c
        L59:
            if (r5 != r6) goto L5c
            goto L2e
        L5c:
            int r2 = r2 + 1
            goto L8
        L5f:
            r12 = -1
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.a(java.lang.CharSequence):int");
    }

    private static final void b(Ref$IntRef ref$IntRef, byte[] bArr, byte b10) throws IOException {
        int i10 = ref$IntRef.element;
        if (i10 >= bArr.length) {
            throw new IOException("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        }
        ref$IntRef.element = i10 + 1;
        bArr[i10] = b10;
    }

    private static final ReceiveChannel c(s sVar, ByteString byteString, ByteReadChannel byteReadChannel, Long l10, long j10) {
        return ProduceKt.produce$default(sVar, null, 0, new AnonymousClass1(byteReadChannel, byteString, j10, l10, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(kotlinx.io.bytestring.ByteString r15, io.ktor.utils.io.ByteReadChannel r16, io.ktor.utils.io.ByteWriteChannel r17, io.ktor.http.cio.HttpHeadersMap r18, long r19, jc.c r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.d(kotlinx.io.bytestring.ByteString, io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, io.ktor.http.cio.HttpHeadersMap, long, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object e(io.ktor.utils.io.ByteReadChannel r8, jc.c r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1
            if (r0 == 0) goto L14
            r0 = r9
            io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1 r0 = (io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r4 = r0
            goto L1a
        L14:
            io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1 r0 = new io.ktor.http.cio.MultipartKt$parsePartHeadersImpl$1
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r9 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            java.lang.Object r8 = r4.L$0
            io.ktor.http.cio.internals.CharArrayBuilder r8 = (io.ktor.http.cio.internals.CharArrayBuilder) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L2f
            goto L55
        L2f:
            r9 = move-exception
            goto L66
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            io.ktor.http.cio.internals.CharArrayBuilder r9 = new io.ktor.http.cio.internals.CharArrayBuilder
            r1 = 0
            r9.<init>(r1, r2, r1)
            r4.L$0 = r9     // Catch: java.lang.Throwable -> L62
            r4.label = r2     // Catch: java.lang.Throwable -> L62
            r3 = 0
            r5 = 4
            r6 = 0
            r1 = r8
            r2 = r9
            java.lang.Object r8 = io.ktor.http.cio.HttpParserKt.parseHeaders$default(r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L62
            if (r8 != r0) goto L52
            return r0
        L52:
            r7 = r9
            r9 = r8
            r8 = r7
        L55:
            io.ktor.http.cio.HttpHeadersMap r9 = (io.ktor.http.cio.HttpHeadersMap) r9     // Catch: java.lang.Throwable -> L2f
            if (r9 == 0) goto L5a
            return r9
        L5a:
            java.io.EOFException r9 = new java.io.EOFException     // Catch: java.lang.Throwable -> L2f
            java.lang.String r0 = "Failed to parse multipart headers: unexpected end of stream"
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L2f
            throw r9     // Catch: java.lang.Throwable -> L2f
        L62:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        L66:
            r8.release()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.e(io.ktor.utils.io.ByteReadChannel, jc.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object f(ByteString byteString, ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, long j10, jc.c cVar) {
        return ByteReadChannelOperationsKt.readUntil(byteReadChannel, byteString, byteWriteChannel, j10, true, cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(io.ktor.utils.io.ByteReadChannel r4, kotlinx.io.bytestring.ByteString r5, jc.c r6) {
        /*
            boolean r0 = r6 instanceof io.ktor.http.cio.MultipartKt$skipIfFoundReadCount$1
            if (r0 == 0) goto L13
            r0 = r6
            io.ktor.http.cio.MultipartKt$skipIfFoundReadCount$1 r0 = (io.ktor.http.cio.MultipartKt$skipIfFoundReadCount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.http.cio.MultipartKt$skipIfFoundReadCount$1 r0 = new io.ktor.http.cio.MultipartKt$skipIfFoundReadCount$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r4 = r0.L$0
            r5 = r4
            kotlinx.io.bytestring.ByteString r5 = (kotlinx.io.bytestring.ByteString) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L2e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = io.ktor.utils.io.ByteReadChannelOperationsKt.skipIfFound(r4, r5, r0)
            if (r6 != r1) goto L44
            return r1
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r4 = r6.booleanValue()
            if (r4 == 0) goto L52
            int r4 = r5.getSize()
            long r4 = (long) r4
            goto L54
        L52:
            r4 = 0
        L54:
            java.lang.Long r4 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.MultipartKt.g(io.ktor.utils.io.ByteReadChannel, kotlinx.io.bytestring.ByteString, jc.c):java.lang.Object");
    }

    private static final Void h(long j10, long j11) throws IOException {
        throw new IOException("Multipart content length exceeds limit " + j10 + " > " + j11 + "; limit is defined using 'formFieldLimit' argument");
    }

    @NotNull
    public static final byte[] parseBoundaryInternal(@NotNull CharSequence contentType) throws IOException {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        int iA = a(contentType);
        if (iA == -1) {
            throw new IOException("Failed to parse multipart: Content-Type's boundary parameter is missing");
        }
        byte[] bArr = new byte[74];
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        b(ref$IntRef, bArr, (byte) 13);
        b(ref$IntRef, bArr, (byte) 10);
        b(ref$IntRef, bArr, (byte) 45);
        b(ref$IntRef, bArr, (byte) 45);
        int length = contentType.length();
        char c10 = 0;
        for (int i10 = iA + 9; i10 < length; i10++) {
            char cCharAt = contentType.charAt(i10);
            int i11 = cCharAt & 65535;
            if ((65535 & cCharAt) > 127) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Failed to parse multipart: wrong boundary byte 0x");
                String string = Integer.toString(i11, kotlin.text.b.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                sb2.append(" - should be 7bit character");
                throw new IOException(sb2.toString());
            }
            if (c10 != 0) {
                if (c10 == 1) {
                    if (cCharAt == ' ' || cCharAt == ',' || cCharAt == ';') {
                        break;
                    }
                    b(ref$IntRef, bArr, (byte) i11);
                } else if (c10 == 2) {
                    if (cCharAt == '\"') {
                        break;
                    }
                    if (cCharAt != '\\') {
                        b(ref$IntRef, bArr, (byte) i11);
                    } else {
                        c10 = 3;
                    }
                } else if (c10 == 3) {
                    b(ref$IntRef, bArr, (byte) i11);
                    c10 = 2;
                }
            } else if (cCharAt == ' ') {
                continue;
            } else if (cCharAt == '\"') {
                c10 = 2;
            } else {
                if (cCharAt == ',' || cCharAt == ';') {
                    break;
                }
                b(ref$IntRef, bArr, (byte) i11);
                c10 = 1;
            }
        }
        int i12 = ref$IntRef.element;
        if (i12 != 4) {
            return kotlin.collections.n.copyOfRange(bArr, 0, i12);
        }
        throw new IOException("Empty multipart boundary is not allowed");
    }

    @NotNull
    public static final ReceiveChannel parseMultipart(@NotNull s sVar, @NotNull ByteReadChannel input, @NotNull HttpHeadersMap headers, long j10) throws UnsupportedMediaTypeExceptionCIO {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(headers, "headers");
        CharSequence charSequence = headers.get("Content-Type");
        if (charSequence == null) {
            throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: no Content-Type header");
        }
        CharSequence charSequence2 = headers.get("Content-Length");
        return parseMultipart(sVar, input, charSequence, charSequence2 != null ? Long.valueOf(CharsKt.parseDecLong(charSequence2)) : null, j10);
    }

    public static /* synthetic */ ReceiveChannel parseMultipart$default(s sVar, ByteReadChannel byteReadChannel, HttpHeadersMap httpHeadersMap, long j10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j10 = Long.MAX_VALUE;
        }
        return parseMultipart(sVar, byteReadChannel, httpHeadersMap, j10);
    }

    public static /* synthetic */ ReceiveChannel parseMultipart$default(s sVar, ByteReadChannel byteReadChannel, CharSequence charSequence, Long l10, long j10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            j10 = Long.MAX_VALUE;
        }
        return parseMultipart(sVar, byteReadChannel, charSequence, l10, j10);
    }

    @NotNull
    public static final ReceiveChannel parseMultipart(@NotNull s sVar, @NotNull ByteReadChannel input, @NotNull CharSequence contentType, @Nullable Long l10, long j10) throws UnsupportedMediaTypeExceptionCIO {
        Intrinsics.checkNotNullParameter(sVar, "<this>");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        if (ContentType.d.f69308a.contains(contentType)) {
            return c(sVar, new ByteString(parseBoundaryInternal(contentType), 0, 0, 6, null), input, l10, j10);
        }
        throw new UnsupportedMediaTypeExceptionCIO("Failed to parse multipart: Content-Type should be multipart/* but it is " + ((Object) contentType));
    }
}

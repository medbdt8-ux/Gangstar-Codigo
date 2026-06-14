package io.ktor.client.request.forms;

import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.ktor.client.request.forms.o;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.o;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.b0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.io.Buffer;
import kotlinx.io.Sink;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class MultiPartFormDataContent extends OutgoingContent.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f69183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ContentType f69184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f69185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f69186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f69187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f69188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f69189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Long f69190i;

    /* JADX INFO: renamed from: io.ktor.client.request.forms.MultiPartFormDataContent$writeTo$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "io.ktor.client.request.forms.MultiPartFormDataContent", f = "FormDataContent.kt", i = {0, 0, 1, 1, 2, 2, 3, 4, 5, 6}, l = {124, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 126, Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 135, 139, 142, 146, 146, 146}, m = "writeTo", n = {"channel", "part", "channel", "part", "channel", "part", "channel", "channel", "channel", "channel"}, s = {"L$0", "L$2", "L$0", "L$2", "L$0", "L$2", "L$0", "L$0", "L$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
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
            return MultiPartFormDataContent.this.writeTo(null, this);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MultiPartFormDataContent(List list, String str, ContentType contentType, int i10, kotlin.jvm.internal.l lVar) {
        str = (i10 & 2) != 0 ? FormDataContentKt.b() : str;
        this(list, str, (i10 & 4) != 0 ? ContentType.d.f69308a.getFormData().withParameter(TJAdUnitConstants.String.BOUNDARY, str) : contentType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Source b(byte[] bArr) {
        Buffer buffer = new Buffer();
        BytePacketBuilderKt.writeFully$default(buffer, bArr, 0, 0, 6, null);
        return buffer;
    }

    @NotNull
    public final String getBoundary() {
        return this.f69183b;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @Nullable
    public Long getContentLength() {
        return this.f69190i;
    }

    @Override // io.ktor.http.content.OutgoingContent
    @NotNull
    public ContentType getContentType() {
        return this.f69184c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c5 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:15:0x003e, B:45:0x00bf, B:47:0x00c5, B:50:0x00e3, B:53:0x00fd, B:78:0x0170, B:84:0x0193, B:44:0x00b9), top: B:102:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0116 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011e A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #4 {all -> 0x008c, blocks: (B:57:0x0119, B:59:0x011e, B:65:0x0140, B:71:0x014b, B:73:0x014f, B:82:0x018d, B:83:0x0192, B:69:0x0147, B:70:0x014a, B:33:0x0086, B:38:0x009c, B:41:0x00af, B:67:0x0145, B:60:0x012a, B:64:0x013e, B:28:0x0072), top: B:102:0x0021, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014b A[Catch: all -> 0x008c, TryCatch #4 {all -> 0x008c, blocks: (B:57:0x0119, B:59:0x011e, B:65:0x0140, B:71:0x014b, B:73:0x014f, B:82:0x018d, B:83:0x0192, B:69:0x0147, B:70:0x014a, B:33:0x0086, B:38:0x009c, B:41:0x00af, B:67:0x0145, B:60:0x012a, B:64:0x013e, B:28:0x0072), top: B:102:0x0021, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0189 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0193 A[Catch: all -> 0x0043, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0043, blocks: (B:15:0x003e, B:45:0x00bf, B:47:0x00c5, B:50:0x00e3, B:53:0x00fd, B:78:0x0170, B:84:0x0193, B:44:0x00b9), top: B:102:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c9 A[RETURN] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r14v0, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v23, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v3, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r14v38, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v41, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v45, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r14v53 */
    /* JADX WARN: Type inference failed for: r14v54 */
    /* JADX WARN: Type inference failed for: r14v55 */
    /* JADX WARN: Type inference failed for: r14v56 */
    /* JADX WARN: Type inference failed for: r14v57 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v10, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v18, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r4v20, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v8, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r5v3, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x018a -> B:45:0x00bf). Please report as a decompilation issue!!! */
    @Override // io.ktor.http.content.OutgoingContent.e
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object writeTo(@org.jetbrains.annotations.NotNull io.ktor.utils.io.ByteWriteChannel r14, @org.jetbrains.annotations.NotNull jc.c<? super kotlin.m> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 508
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.request.forms.MultiPartFormDataContent.writeTo(io.ktor.utils.io.ByteWriteChannel, jc.c):java.lang.Object");
    }

    public MultiPartFormDataContent(@NotNull List<? extends io.ktor.http.content.o> parts, @NotNull String boundary, @NotNull ContentType contentType) {
        o aVar;
        Intrinsics.checkNotNullParameter(parts, "parts");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.f69183b = boundary;
        this.f69184c = contentType;
        Long l10 = null;
        byte[] byteArray$default = StringsKt.toByteArray$default("--" + boundary + "\r\n", null, 1, null);
        this.f69185d = byteArray$default;
        byte[] byteArray$default2 = StringsKt.toByteArray$default("--" + boundary + "--\r\n", null, 1, null);
        this.f69186e = byteArray$default2;
        this.f69187f = byteArray$default2.length;
        this.f69188g = (FormDataContentKt.f69178a.length * 2) + byteArray$default.length;
        List<? extends io.ktor.http.content.o> list = parts;
        ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(list, 10));
        for (io.ktor.http.content.o oVar : list) {
            Sink sinkBytePacketBuilder = BytePacketBuilderKt.BytePacketBuilder();
            for (Map.Entry entry : oVar.getHeaders().entries()) {
                StringsKt.writeText$default(sinkBytePacketBuilder, ((String) entry.getKey()) + ": " + b0.joinToString$default((List) entry.getValue(), "; ", null, null, 0, null, null, 62, null), 0, 0, (Charset) null, 14, (Object) null);
                BytePacketBuilderKt.writeFully$default(sinkBytePacketBuilder, FormDataContentKt.f69178a, 0, 0, 6, null);
            }
            Headers headers = oVar.getHeaders();
            HttpHeaders httpHeaders = HttpHeaders.f69372a;
            String str = headers.get(httpHeaders.getContentLength());
            Long lValueOf = str != null ? Long.valueOf(Long.parseLong(str)) : null;
            if (oVar instanceof o.c) {
                byte[] byteArray = SourcesKt.readByteArray(BytePacketBuilderKt.build(sinkBytePacketBuilder));
                aVar = new o.a(byteArray, ((o.c) oVar).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.f69188g) + ((long) byteArray.length)) : null);
            } else if (oVar instanceof o.b) {
                byte[] byteArray2 = SourcesKt.readByteArray(BytePacketBuilderKt.build(sinkBytePacketBuilder));
                aVar = new o.b(byteArray2, ((o.b) oVar).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.f69188g) + ((long) byteArray2.length)) : null);
            } else if (oVar instanceof o.d) {
                Buffer buffer = new Buffer();
                StringsKt.writeText$default(buffer, ((o.d) oVar).getValue(), 0, 0, (Charset) null, 14, (Object) null);
                final byte[] byteArray3 = SourcesKt.readByteArray(buffer);
                oc.a aVar2 = new oc.a() { // from class: io.ktor.client.request.forms.n
                    @Override // oc.a
                    public final Object invoke() {
                        return MultiPartFormDataContent.b(byteArray3);
                    }
                };
                if (lValueOf == null) {
                    StringsKt.writeText$default(sinkBytePacketBuilder, httpHeaders.getContentLength() + ": " + byteArray3.length, 0, 0, (Charset) null, 14, (Object) null);
                    BytePacketBuilderKt.writeFully$default(sinkBytePacketBuilder, FormDataContentKt.f69178a, 0, 0, 6, null);
                }
                aVar = new o.b(SourcesKt.readByteArray(BytePacketBuilderKt.build(sinkBytePacketBuilder)), aVar2, Long.valueOf(byteArray3.length + this.f69188g + r4.length));
            } else if (oVar instanceof o.a) {
                byte[] byteArray4 = SourcesKt.readByteArray(BytePacketBuilderKt.build(sinkBytePacketBuilder));
                aVar = new o.a(byteArray4, ((o.a) oVar).getProvider(), lValueOf != null ? Long.valueOf(lValueOf.longValue() + ((long) this.f69188g) + ((long) byteArray4.length)) : null);
            } else {
                throw new NoWhenBranchMatchedException();
            }
            arrayList.add(aVar);
        }
        this.f69189h = arrayList;
        Long lValueOf2 = 0L;
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                l10 = lValueOf2;
                break;
            }
            Long size = ((o) it.next()).getSize();
            if (size == null) {
                break;
            } else {
                lValueOf2 = lValueOf2 != null ? Long.valueOf(lValueOf2.longValue() + size.longValue()) : null;
            }
        }
        this.f69190i = l10 != null ? Long.valueOf(l10.longValue() + ((long) this.f69187f)) : l10;
    }
}

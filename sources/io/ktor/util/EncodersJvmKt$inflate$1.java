package io.ktor.util;

import com.vungle.ads.internal.protos.Sdk;
import io.bidmachine.protobuf.predictor.Predictor;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes10.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.util.EncodersJvmKt$inflate$1", f = "EncodersJvm.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6}, l = {82, Predictor.GetBidMachineWinRateRequest.WINRATE_MODEL_NAME_FIELD_NUMBER, 100, 110, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 135}, m = "invokeSuspend", n = {"$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "magic", "format", "flags", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "magic", "format", "flags", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize", "$this$writer", "readBuffer", "writeBuffer", "inflater", "checksum", "totalSize"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "S$0", "B$0", "B$1", "L$0", "L$1", "L$2", "L$3", "L$4", "S$0", "B$0", "B$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
final class EncodersJvmKt$inflate$1 extends SuspendLambda implements oc.p {
    final /* synthetic */ boolean $gzip;
    final /* synthetic */ ByteReadChannel $source;
    byte B$0;
    byte B$1;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    short S$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EncodersJvmKt$inflate$1(boolean z10, ByteReadChannel byteReadChannel, jc.c cVar) {
        super(2, cVar);
        this.$gzip = z10;
        this.$source = byteReadChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final jc.c<kotlin.m> create(Object obj, jc.c<?> cVar) {
        EncodersJvmKt$inflate$1 encodersJvmKt$inflate$1 = new EncodersJvmKt$inflate$1(this.$gzip, this.$source, cVar);
        encodersJvmKt$inflate$1.L$0 = obj;
        return encodersJvmKt$inflate$1;
    }

    @Override // oc.p
    public final Object invoke(io.ktor.utils.io.k kVar, jc.c<? super kotlin.m> cVar) {
        return ((EncodersJvmKt$inflate$1) create(kVar, cVar)).invokeSuspend(kotlin.m.f77947a);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x019e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0245 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:7:0x0034, B:93:0x0303, B:87:0x02dc, B:89:0x02e2, B:94:0x031a, B:96:0x031e, B:98:0x0326, B:100:0x0344, B:103:0x0349, B:104:0x036d, B:105:0x036e, B:106:0x0375, B:107:0x0376, B:108:0x0399, B:109:0x039a, B:113:0x03b4, B:114:0x03bb, B:73:0x0279, B:75:0x027f, B:77:0x0285, B:83:0x02c9, B:65:0x023d, B:67:0x0245, B:70:0x025f, B:72:0x0267, B:84:0x02ce, B:86:0x02d6, B:115:0x03bc, B:17:0x0085, B:64:0x0232), top: B:122:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0267 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:7:0x0034, B:93:0x0303, B:87:0x02dc, B:89:0x02e2, B:94:0x031a, B:96:0x031e, B:98:0x0326, B:100:0x0344, B:103:0x0349, B:104:0x036d, B:105:0x036e, B:106:0x0375, B:107:0x0376, B:108:0x0399, B:109:0x039a, B:113:0x03b4, B:114:0x03bb, B:73:0x0279, B:75:0x027f, B:77:0x0285, B:83:0x02c9, B:65:0x023d, B:67:0x0245, B:70:0x025f, B:72:0x0267, B:84:0x02ce, B:86:0x02d6, B:115:0x03bc, B:17:0x0085, B:64:0x0232), top: B:122:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x027f A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:7:0x0034, B:93:0x0303, B:87:0x02dc, B:89:0x02e2, B:94:0x031a, B:96:0x031e, B:98:0x0326, B:100:0x0344, B:103:0x0349, B:104:0x036d, B:105:0x036e, B:106:0x0375, B:107:0x0376, B:108:0x0399, B:109:0x039a, B:113:0x03b4, B:114:0x03bb, B:73:0x0279, B:75:0x027f, B:77:0x0285, B:83:0x02c9, B:65:0x023d, B:67:0x0245, B:70:0x025f, B:72:0x0267, B:84:0x02ce, B:86:0x02d6, B:115:0x03bc, B:17:0x0085, B:64:0x0232), top: B:122:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02ce A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:7:0x0034, B:93:0x0303, B:87:0x02dc, B:89:0x02e2, B:94:0x031a, B:96:0x031e, B:98:0x0326, B:100:0x0344, B:103:0x0349, B:104:0x036d, B:105:0x036e, B:106:0x0375, B:107:0x0376, B:108:0x0399, B:109:0x039a, B:113:0x03b4, B:114:0x03bb, B:73:0x0279, B:75:0x027f, B:77:0x0285, B:83:0x02c9, B:65:0x023d, B:67:0x0245, B:70:0x025f, B:72:0x0267, B:84:0x02ce, B:86:0x02d6, B:115:0x03bc, B:17:0x0085, B:64:0x0232), top: B:122:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02e2 A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:7:0x0034, B:93:0x0303, B:87:0x02dc, B:89:0x02e2, B:94:0x031a, B:96:0x031e, B:98:0x0326, B:100:0x0344, B:103:0x0349, B:104:0x036d, B:105:0x036e, B:106:0x0375, B:107:0x0376, B:108:0x0399, B:109:0x039a, B:113:0x03b4, B:114:0x03bb, B:73:0x0279, B:75:0x027f, B:77:0x0285, B:83:0x02c9, B:65:0x023d, B:67:0x0245, B:70:0x025f, B:72:0x0267, B:84:0x02ce, B:86:0x02d6, B:115:0x03bc, B:17:0x0085, B:64:0x0232), top: B:122:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x031a A[Catch: all -> 0x003c, TryCatch #1 {all -> 0x003c, blocks: (B:7:0x0034, B:93:0x0303, B:87:0x02dc, B:89:0x02e2, B:94:0x031a, B:96:0x031e, B:98:0x0326, B:100:0x0344, B:103:0x0349, B:104:0x036d, B:105:0x036e, B:106:0x0375, B:107:0x0376, B:108:0x0399, B:109:0x039a, B:113:0x03b4, B:114:0x03bb, B:73:0x0279, B:75:0x027f, B:77:0x0285, B:83:0x02c9, B:65:0x023d, B:67:0x0245, B:70:0x025f, B:72:0x0267, B:84:0x02ce, B:86:0x02d6, B:115:0x03bc, B:17:0x0085, B:64:0x0232), top: B:122:0x000b }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0265 -> B:65:0x023d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:72:0x0267 -> B:73:0x0279). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:80:0x02a5 -> B:81:0x02ad). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0302 -> B:93:0x0303). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.io.EOFException {
        /*
            Method dump skipped, instruction units count: 998
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.EncodersJvmKt$inflate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

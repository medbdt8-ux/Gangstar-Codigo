package io.ktor.client.request.forms;

import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.core.StringsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.io.Source;

/* JADX INFO: loaded from: classes10.dex */
public final class FormDataContentKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f69178a = StringsKt.toByteArray$default("\r\n", null, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object a(Source source, ByteWriteChannel byteWriteChannel, jc.c cVar) {
        Object objWritePacket = ByteWriteChannelOperationsKt.writePacket(byteWriteChannel, source, (jc.c<? super kotlin.m>) cVar);
        return objWritePacket == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? objWritePacket : kotlin.m.f77947a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 32; i10++) {
            String string = Integer.toString(Random.f77961a.nextInt(), kotlin.text.b.checkRadix(16));
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb2.append(string);
        }
        return kotlin.text.j.take(sb2.toString(), 70);
    }
}

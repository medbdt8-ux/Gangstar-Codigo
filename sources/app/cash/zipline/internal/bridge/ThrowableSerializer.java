package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineApiMismatchException;
import app.cash.zipline.ZiplineException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class ThrowableSerializer implements KSerializer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThrowableSerializer f4778a = new ThrowableSerializer();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final KSerializer f4779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final SerialDescriptor f4780c;

    static {
        KSerializer kSerializerSerializer = ThrowableSurrogate.Companion.serializer();
        f4779b = kSerializerSerializer;
        f4780c = kSerializerSerializer.getDescriptor();
    }

    private ThrowableSerializer() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ZiplineException b(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new ZiplineException(message, null, 2, null);
    }

    private final oc.l c(String str) {
        if (Intrinsics.areEqual(str, "ZiplineApiMismatchException")) {
            return ThrowableSerializer$knownTypeConstructor$1.f4781e;
        }
        return null;
    }

    private final List d(Throwable th) {
        return th instanceof ZiplineApiMismatchException ? kotlin.collections.b0.listOf("ZiplineApiMismatchException") : kotlin.collections.b0.emptyList();
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o, kotlinx.serialization.d
    @NotNull
    public SerialDescriptor getDescriptor() {
        return f4780c;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.d
    @NotNull
    public Throwable deserialize(@NotNull Decoder decoder) {
        Pair pair;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        ThrowableSurrogate throwableSurrogate = (ThrowableSurrogate) decoder.decodeSerializableValue(f4779b);
        if (throwableSurrogate.getTypes().contains("CancellationException")) {
            return ThrowablesKt.getTheOnlyCancellationException();
        }
        Iterator<T> it = throwableSurrogate.getTypes().iterator();
        while (true) {
            if (!it.hasNext()) {
                pair = null;
                break;
            }
            String str = (String) it.next();
            oc.l lVarC = f4778a.c(str);
            pair = lVarC == null ? null : TuplesKt.to(str, lVarC);
            if (pair != null) {
                break;
            }
        }
        if (pair == null) {
            pair = TuplesKt.to("ZiplineException", new oc.l() { // from class: app.cash.zipline.internal.bridge.e0
                @Override // oc.l
                public final Object invoke(Object obj) {
                    return ThrowableSerializer.b((String) obj);
                }
            });
        }
        String str2 = (String) pair.component1();
        oc.l lVar = (oc.l) pair.component2();
        String stacktraceString = throwableSurrogate.getStacktraceString();
        if (kotlin.text.j.startsWith$default(stacktraceString, str2, false, 2, (Object) null) && kotlin.text.j.regionMatches$default(stacktraceString, str2.length(), ": ", 0, 2, false, 16, (Object) null)) {
            stacktraceString = stacktraceString.substring(str2.length() + 2);
            Intrinsics.checkNotNullExpressionValue(stacktraceString, "substring(...)");
        }
        return ThrowablesJniKt.toInboundThrowable(stacktraceString, lVar);
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.o
    public void serialize(@NotNull Encoder encoder, @NotNull Throwable value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value instanceof CancellationException) {
            encoder.encodeSerializableValue(f4779b, new ThrowableSurrogate(kotlin.collections.b0.listOf("CancellationException"), ""));
            return;
        }
        String strStacktraceString = ThrowablesJniKt.stacktraceString(value);
        encoder.encodeSerializableValue(f4779b, new ThrowableSurrogate(d(value), strStacktraceString));
    }
}

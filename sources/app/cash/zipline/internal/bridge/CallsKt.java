package app.cash.zipline.internal.bridge;

import app.cash.zipline.SerializersKt;
import kotlin.jvm.internal.IntCompanionObject;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.o0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class CallsKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SerialDescriptor f4701a = BuiltinSerializersKt.ListSerializer(BuiltinSerializersKt.serializer(IntCompanionObject.f77906a)).getDescriptor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final KSerializer f4702b = SerializersKt.ziplineServiceSerializer(new c0(kotlin.collections.b0.listOf((Object[]) new KSerializer[]{o0.f79366a}), "app.cash.zipline.internal.bridge.SuspendCallback<kotlin.Int>"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final KSerializer f4703c = SerializersKt.ziplineServiceSerializer(new c(kotlin.collections.b0.listOf((Object[]) new KSerializer[0]), "app.cash.zipline.internal.bridge.CancelCallback"));

    @NotNull
    public static final KSerializer getCancelCallbackSerializer() {
        return f4703c;
    }

    @NotNull
    public static final KSerializer getFailureSuspendCallbackSerializer() {
        return f4702b;
    }
}

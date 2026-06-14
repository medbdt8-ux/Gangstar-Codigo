package kotlinx.serialization.json.internal;

import java.util.Set;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonElementKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class StreamingJsonEncoderKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f79527a = kotlin.collections.s0.setOf((Object[]) new SerialDescriptor[]{BuiltinSerializersKt.serializer(UInt.f77521b).getDescriptor(), BuiltinSerializersKt.serializer(ULong.f77526b).getDescriptor(), BuiltinSerializersKt.serializer(UByte.f77516b).getDescriptor(), BuiltinSerializersKt.serializer(UShort.f77531b).getDescriptor()});

    public static final boolean isUnquotedLiteral(@NotNull SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        return serialDescriptor.isInline() && Intrinsics.areEqual(serialDescriptor, JsonElementKt.getJsonUnquotedLiteralDescriptor());
    }

    public static final boolean isUnsignedNumber(@NotNull SerialDescriptor serialDescriptor) {
        Intrinsics.checkNotNullParameter(serialDescriptor, "<this>");
        return serialDescriptor.isInline() && f79527a.contains(serialDescriptor);
    }
}

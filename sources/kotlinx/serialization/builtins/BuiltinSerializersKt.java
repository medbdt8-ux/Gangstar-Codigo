package kotlinx.serialization.builtins;

import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlin.uuid.Uuid;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.MapEntrySerializer;
import kotlinx.serialization.internal.b2;
import kotlinx.serialization.internal.c;
import kotlinx.serialization.internal.c2;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.e;
import kotlinx.serialization.internal.f;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.g0;
import kotlinx.serialization.internal.h;
import kotlinx.serialization.internal.i;
import kotlinx.serialization.internal.i1;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.j2;
import kotlinx.serialization.internal.l2;
import kotlinx.serialization.internal.m;
import kotlinx.serialization.internal.m2;
import kotlinx.serialization.internal.n;
import kotlinx.serialization.internal.n0;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.o1;
import kotlinx.serialization.internal.o2;
import kotlinx.serialization.internal.p2;
import kotlinx.serialization.internal.r2;
import kotlinx.serialization.internal.s0;
import kotlinx.serialization.internal.s2;
import kotlinx.serialization.internal.u0;
import kotlinx.serialization.internal.u2;
import kotlinx.serialization.internal.v2;
import kotlinx.serialization.internal.w;
import kotlinx.serialization.internal.w2;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.x0;
import kotlinx.serialization.internal.x1;
import kotlinx.serialization.internal.x2;
import kotlinx.serialization.internal.y;
import kotlinx.serialization.internal.y0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class BuiltinSerializersKt {
    public static final /* synthetic */ <T, E extends T> KSerializer ArraySerializer(KSerializer elementSerializer) {
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        Intrinsics.reifiedOperationMarker(4, "T");
        return ArraySerializer(Reflection.getOrCreateKotlinClass(Object.class), elementSerializer);
    }

    @NotNull
    public static final KSerializer BooleanArraySerializer() {
        return e.f79303c;
    }

    @NotNull
    public static final KSerializer ByteArraySerializer() {
        return h.f79323c;
    }

    @NotNull
    public static final KSerializer CharArraySerializer() {
        return m.f79351c;
    }

    @NotNull
    public static final KSerializer DoubleArraySerializer() {
        return w.f79409c;
    }

    @NotNull
    public static final KSerializer FloatArraySerializer() {
        return f0.f79311c;
    }

    @NotNull
    public static final KSerializer IntArraySerializer() {
        return n0.f79361c;
    }

    @NotNull
    public static final <T> KSerializer ListSerializer(@NotNull KSerializer elementSerializer) {
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new c(elementSerializer);
    }

    @NotNull
    public static final KSerializer LongArraySerializer() {
        return x0.f79418c;
    }

    @NotNull
    public static final <K, V> KSerializer MapEntrySerializer(@NotNull KSerializer keySerializer, @NotNull KSerializer valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new MapEntrySerializer(keySerializer, valueSerializer);
    }

    @NotNull
    public static final <K, V> KSerializer MapSerializer(@NotNull KSerializer keySerializer, @NotNull KSerializer valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new s0(keySerializer, valueSerializer);
    }

    @NotNull
    public static final KSerializer NothingSerializer() {
        return i1.f79331a;
    }

    @NotNull
    public static final <K, V> KSerializer PairSerializer(@NotNull KSerializer keySerializer, @NotNull KSerializer valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new o1(keySerializer, valueSerializer);
    }

    @NotNull
    public static final <T> KSerializer SetSerializer(@NotNull KSerializer elementSerializer) {
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new u0(elementSerializer);
    }

    @NotNull
    public static final KSerializer ShortArraySerializer() {
        return b2.f79290c;
    }

    @NotNull
    public static final <A, B, C> KSerializer TripleSerializer(@NotNull KSerializer aSerializer, @NotNull KSerializer bSerializer, @NotNull KSerializer cSerializer) {
        Intrinsics.checkNotNullParameter(aSerializer, "aSerializer");
        Intrinsics.checkNotNullParameter(bSerializer, "bSerializer");
        Intrinsics.checkNotNullParameter(cSerializer, "cSerializer");
        return new j2(aSerializer, bSerializer, cSerializer);
    }

    @NotNull
    public static final KSerializer UByteArraySerializer() {
        return l2.f79350c;
    }

    @NotNull
    public static final KSerializer UIntArraySerializer() {
        return o2.f79369c;
    }

    @NotNull
    public static final KSerializer ULongArraySerializer() {
        return r2.f79387c;
    }

    @NotNull
    public static final KSerializer UShortArraySerializer() {
        return u2.f79401c;
    }

    @NotNull
    public static final <T> KSerializer getNullable(@NotNull KSerializer kSerializer) {
        Intrinsics.checkNotNullParameter(kSerializer, "<this>");
        return kSerializer.getDescriptor().isNullable() ? kSerializer : new j1(kSerializer);
    }

    public static /* synthetic */ void getNullable$annotations(KSerializer kSerializer) {
    }

    @NotNull
    public static final KSerializer serializer(@NotNull CharCompanionObject charCompanionObject) {
        Intrinsics.checkNotNullParameter(charCompanionObject, "<this>");
        return n.f79359a;
    }

    @NotNull
    public static final <T, E extends T> KSerializer ArraySerializer(@NotNull KClass<T> kClass, @NotNull KSerializer elementSerializer) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new x1(kClass, elementSerializer);
    }

    @NotNull
    public static final KSerializer serializer(@NotNull ByteCompanionObject byteCompanionObject) {
        Intrinsics.checkNotNullParameter(byteCompanionObject, "<this>");
        return i.f79328a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull ShortCompanionObject shortCompanionObject) {
        Intrinsics.checkNotNullParameter(shortCompanionObject, "<this>");
        return c2.f79294a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull IntCompanionObject intCompanionObject) {
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        return o0.f79366a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull LongCompanionObject longCompanionObject) {
        Intrinsics.checkNotNullParameter(longCompanionObject, "<this>");
        return y0.f79425a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull FloatCompanionObject floatCompanionObject) {
        Intrinsics.checkNotNullParameter(floatCompanionObject, "<this>");
        return g0.f79317a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull DoubleCompanionObject doubleCompanionObject) {
        Intrinsics.checkNotNullParameter(doubleCompanionObject, "<this>");
        return x.f79416a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        return f.f79309a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull kotlin.m mVar) {
        Intrinsics.checkNotNullParameter(mVar, "<this>");
        return w2.f79414b;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull r rVar) {
        Intrinsics.checkNotNullParameter(rVar, "<this>");
        return d2.f79301a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull UInt.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return p2.f79376a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull ULong.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return s2.f79390a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull UByte.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return m2.f79357a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull UShort.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        return v2.f79407a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull Duration.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return y.f79423a;
    }

    @NotNull
    public static final KSerializer serializer(@NotNull Uuid.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return x2.f79421a;
    }
}

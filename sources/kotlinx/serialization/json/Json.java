package kotlinx.serialization.json;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.internal.JsonStreamsKt;
import kotlinx.serialization.json.internal.StringJsonLexerKt;
import kotlinx.serialization.json.internal.TreeJsonDecoderKt;
import kotlinx.serialization.json.internal.TreeJsonEncoderKt;
import kotlinx.serialization.json.internal.WriteMode;
import kotlinx.serialization.json.internal.m0;
import kotlinx.serialization.json.internal.v0;
import kotlinx.serialization.json.internal.x0;
import kotlinx.serialization.json.internal.y;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlinx.serialization.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Json implements x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f79449d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JsonConfiguration f79450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SerializersModule f79451b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f79452c;

    public static final class a extends Json {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
            super(new JsonConfiguration(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null), SerializersModuleBuildersKt.EmptySerializersModule(), null);
        }
    }

    public /* synthetic */ Json(JsonConfiguration jsonConfiguration, SerializersModule serializersModule, kotlin.jvm.internal.l lVar) {
        this(jsonConfiguration, serializersModule);
    }

    public static /* synthetic */ void get_schemaCache$kotlinx_serialization_json$annotations() {
    }

    public final <T> T decodeFromJsonElement(@NotNull kotlinx.serialization.d deserializer, @NotNull JsonElement element) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(element, "element");
        return (T) TreeJsonDecoderKt.readJson(this, element, deserializer);
    }

    @Override // kotlinx.serialization.x
    public final <T> T decodeFromString(@NotNull kotlinx.serialization.d deserializer, @NotNull String string) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(string, "string");
        x0 x0VarStringJsonLexer = StringJsonLexerKt.StringJsonLexer(this, string);
        T t10 = (T) new v0(this, WriteMode.f79530a, x0VarStringJsonLexer, deserializer.getDescriptor(), null).decodeSerializableValue(deserializer);
        x0VarStringJsonLexer.expectEof();
        return t10;
    }

    @NotNull
    public final <T> JsonElement encodeToJsonElement(@NotNull kotlinx.serialization.o serializer, T t10) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        return TreeJsonEncoderKt.writeJson(this, t10, serializer);
    }

    @Override // kotlinx.serialization.x
    @NotNull
    public final <T> String encodeToString(@NotNull kotlinx.serialization.o serializer, T t10) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        m0 m0Var = new m0();
        try {
            JsonStreamsKt.encodeByWriter(this, m0Var, serializer, t10);
            return m0Var.toString();
        } finally {
            m0Var.release();
        }
    }

    @NotNull
    public final JsonConfiguration getConfiguration() {
        return this.f79450a;
    }

    @Override // kotlinx.serialization.x, kotlinx.serialization.m
    @NotNull
    public SerializersModule getSerializersModule() {
        return this.f79451b;
    }

    @NotNull
    public final y get_schemaCache$kotlinx_serialization_json() {
        return this.f79452c;
    }

    @NotNull
    public final JsonElement parseToJsonElement(@NotNull String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return (JsonElement) decodeFromString(k.f79644a, string);
    }

    private Json(JsonConfiguration jsonConfiguration, SerializersModule serializersModule) {
        this.f79450a = jsonConfiguration;
        this.f79451b = serializersModule;
        this.f79452c = new y();
    }

    public final /* synthetic */ <T> T decodeFromString(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        SerializersModule serializersModule = getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return (T) decodeFromString(SerializersKt.serializer(serializersModule, (KType) null), string);
    }

    public final /* synthetic */ <T> String encodeToString(T t10) {
        SerializersModule serializersModule = getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return encodeToString(SerializersKt.serializer(serializersModule, (KType) null), t10);
    }
}

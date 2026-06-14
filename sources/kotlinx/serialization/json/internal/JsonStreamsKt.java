package kotlinx.serialization.json.internal;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MagicApiIntrinsics;
import kotlin.reflect.KType;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.json.DecodeSequenceMode;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonEncoder;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class JsonStreamsKt {

    public static final class a implements kotlin.sequences.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Iterator f79522a;

        public a(Iterator it) {
            this.f79522a = it;
        }

        @Override // kotlin.sequences.f
        public Iterator<T> iterator() {
            return this.f79522a;
        }
    }

    public static final <T> T decodeByReader(@NotNull Json json, @NotNull kotlinx.serialization.d deserializer, @NotNull z reader) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(reader, "reader");
        t0 t0VarReaderJsonLexer$default = ReaderJsonLexerKt.ReaderJsonLexer$default(json, reader, null, 4, null);
        try {
            T t10 = (T) new v0(json, WriteMode.f79530a, t0VarReaderJsonLexer$default, deserializer.getDescriptor(), null).decodeSerializableValue(deserializer);
            t0VarReaderJsonLexer$default.expectEof();
            return t10;
        } finally {
            t0VarReaderJsonLexer$default.release();
        }
    }

    @NotNull
    public static final <T> kotlin.sequences.f decodeToSequenceByReader(@NotNull Json json, @NotNull z reader, @NotNull kotlinx.serialization.d deserializer, @NotNull DecodeSequenceMode format) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        Intrinsics.checkNotNullParameter(format, "format");
        return kotlin.sequences.i.constrainOnce(new a(JsonIteratorKt.JsonIterator(format, json, ReaderJsonLexerKt.ReaderJsonLexer(json, reader, new char[16384]), deserializer)));
    }

    public static /* synthetic */ kotlin.sequences.f decodeToSequenceByReader$default(Json json, z zVar, kotlinx.serialization.d dVar, DecodeSequenceMode decodeSequenceMode, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            decodeSequenceMode = DecodeSequenceMode.f79446c;
        }
        return decodeToSequenceByReader(json, zVar, dVar, decodeSequenceMode);
    }

    public static final <T> void encodeByWriter(@NotNull Json json, @NotNull a0 writer, @NotNull kotlinx.serialization.o serializer, T t10) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        new w0(writer, json, WriteMode.f79530a, new JsonEncoder[WriteMode.getEntries().size()]).encodeSerializableValue(serializer, t10);
    }

    public static /* synthetic */ kotlin.sequences.f decodeToSequenceByReader$default(Json json, z reader, DecodeSequenceMode format, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            format = DecodeSequenceMode.f79446c;
        }
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(format, "format");
        SerializersModule serializersModule = json.getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return decodeToSequenceByReader(json, reader, SerializersKt.serializer(serializersModule, (KType) null), format);
    }

    public static final /* synthetic */ <T> kotlin.sequences.f decodeToSequenceByReader(Json json, z reader, DecodeSequenceMode format) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(format, "format");
        SerializersModule serializersModule = json.getSerializersModule();
        Intrinsics.reifiedOperationMarker(6, "T");
        MagicApiIntrinsics.voidMagicApiCall("kotlinx.serialization.serializer.withModule");
        return decodeToSequenceByReader(json, reader, SerializersKt.serializer(serializersModule, (KType) null), format);
    }
}

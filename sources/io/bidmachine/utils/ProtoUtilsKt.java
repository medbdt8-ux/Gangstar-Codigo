package io.bidmachine.utils;

import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import io.bidmachine.util.UtilsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ProtoUtilsKt {
    @NotNull
    public static final ListValue.Builder addValue(@NotNull ListValue.Builder builder, @NotNull String value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.addValues(toProtoValue(value));
        return builder;
    }

    @Nullable
    public static final String encodeToStringBase64Safely(@NotNull MessageLite messageLite, int i10) {
        Intrinsics.checkNotNullParameter(messageLite, "<this>");
        try {
            byte[] byteArray = messageLite.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray()");
            return UtilsKt.encodeToStringBase64(byteArray, i10);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ String encodeToStringBase64Safely$default(MessageLite messageLite, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        return encodeToStringBase64Safely(messageLite, i10);
    }

    @Nullable
    public static final Boolean getBoolean(@NotNull Struct struct, @NotNull String key) {
        Intrinsics.checkNotNullParameter(struct, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Value value = getValue(struct, key);
        if (value != null) {
            return Boolean.valueOf(value.getBoolValue());
        }
        return null;
    }

    @Nullable
    public static final Double getDouble(@NotNull Struct struct, @NotNull String key) {
        Intrinsics.checkNotNullParameter(struct, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Value value = getValue(struct, key);
        if (value != null) {
            return Double.valueOf(value.getNumberValue());
        }
        return null;
    }

    @Nullable
    public static final ListValue getListValue(@NotNull Struct struct, @NotNull String key) {
        Intrinsics.checkNotNullParameter(struct, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Value value = getValue(struct, key);
        if (value != null) {
            return value.getListValue();
        }
        return null;
    }

    @Nullable
    public static final String getString(@NotNull Struct struct, @NotNull String key) {
        Intrinsics.checkNotNullParameter(struct, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Value value = getValue(struct, key);
        if (value != null) {
            return value.getStringValue();
        }
        return null;
    }

    @Nullable
    public static final Struct getStruct(@NotNull Struct struct, @NotNull String key) {
        Intrinsics.checkNotNullParameter(struct, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Value value = getValue(struct, key);
        if (value != null) {
            return value.getStructValue();
        }
        return null;
    }

    @Nullable
    public static final Value getValue(@NotNull Struct struct, @NotNull String key) {
        Intrinsics.checkNotNullParameter(struct, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        return struct.getFieldsMap().get(key);
    }

    @NotNull
    public static final <T> ListValue mapNotNullToProtoListValue(@NotNull List<? extends T> list, @NotNull l transform) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        ListValue.Builder builderNewBuilder = ListValue.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Value value = (Value) transform.invoke(it.next());
            if (value != null) {
                builderNewBuilder.addValues(value);
            }
        }
        ListValue listValueBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(listValueBuild, "listValueBuilder.build()");
        return listValueBuild;
    }

    @NotNull
    public static final Struct.Builder putField(@NotNull Struct.Builder builder, @NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.putFields(key, toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final Value toProtoValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Value valueBuild = Value.newBuilder().setStringValue(str).build();
        Intrinsics.checkNotNullExpressionValue(valueBuild, "newBuilder()\n        .se…ue(this)\n        .build()");
        return valueBuild;
    }

    @NotNull
    public static final ListValue.Builder addValue(@NotNull ListValue.Builder builder, boolean z10) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.addValues(toProtoValue(z10));
        return builder;
    }

    @Nullable
    public static final String encodeToStringBase64Safely(@NotNull MessageLite.Builder builder, int i10) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        try {
            MessageLite messageLiteBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(messageLiteBuild, "build()");
            return encodeToStringBase64Safely(messageLiteBuild, i10);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ String encodeToStringBase64Safely$default(MessageLite.Builder builder, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 2;
        }
        return encodeToStringBase64Safely(builder, i10);
    }

    @NotNull
    public static final Struct.Builder putField(@NotNull Struct.Builder builder, @NotNull String key, boolean z10) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        builder.putFields(key, toProtoValue(z10));
        return builder;
    }

    @NotNull
    public static final ListValue.Builder addValue(@NotNull ListValue.Builder builder, @NotNull Number value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.addValues(toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final Struct.Builder putField(@NotNull Struct.Builder builder, @NotNull String key, @NotNull Number value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.putFields(key, toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final ListValue.Builder addValue(@NotNull ListValue.Builder builder, @NotNull Struct.Builder value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.addValues(toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final Struct.Builder putField(@NotNull Struct.Builder builder, @NotNull String key, @NotNull Struct.Builder value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.putFields(key, toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final Value toProtoValue(boolean z10) {
        Value valueBuild = Value.newBuilder().setBoolValue(z10).build();
        Intrinsics.checkNotNullExpressionValue(valueBuild, "newBuilder()\n        .se…ue(this)\n        .build()");
        return valueBuild;
    }

    @NotNull
    public static final ListValue.Builder addValue(@NotNull ListValue.Builder builder, @NotNull Struct value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.addValues(toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final Struct.Builder putField(@NotNull Struct.Builder builder, @NotNull String key, @NotNull Struct value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.putFields(key, toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final ListValue.Builder addValue(@NotNull ListValue.Builder builder, @NotNull ListValue.Builder value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.addValues(toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final Struct.Builder putField(@NotNull Struct.Builder builder, @NotNull String key, @NotNull ListValue.Builder value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.putFields(key, toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final ListValue.Builder addValue(@NotNull ListValue.Builder builder, @NotNull ListValue value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.addValues(toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final Struct.Builder putField(@NotNull Struct.Builder builder, @NotNull String key, @NotNull ListValue value) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        builder.putFields(key, toProtoValue(value));
        return builder;
    }

    @NotNull
    public static final Value toProtoValue(@NotNull Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        Value.Builder builderNewBuilder = Value.newBuilder();
        Double doubleOrDefault$default = UtilsKt.toDoubleOrDefault$default(number, null, 1, null);
        Value valueBuild = builderNewBuilder.setNumberValue(doubleOrDefault$default != null ? doubleOrDefault$default.doubleValue() : number.doubleValue()).build();
        Intrinsics.checkNotNullExpressionValue(valueBuild, "newBuilder()\n        .se…ouble())\n        .build()");
        return valueBuild;
    }

    @NotNull
    public static final Value toProtoValue(@NotNull Struct struct) {
        Intrinsics.checkNotNullParameter(struct, "<this>");
        Value valueBuild = Value.newBuilder().setStructValue(struct).build();
        Intrinsics.checkNotNullExpressionValue(valueBuild, "newBuilder()\n        .se…ue(this)\n        .build()");
        return valueBuild;
    }

    @NotNull
    public static final Value toProtoValue(@NotNull Struct.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Struct structBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(structBuild, "build()");
        return toProtoValue(structBuild);
    }

    @NotNull
    public static final Value toProtoValue(@NotNull ListValue listValue) {
        Intrinsics.checkNotNullParameter(listValue, "<this>");
        Value valueBuild = Value.newBuilder().setListValue(listValue).build();
        Intrinsics.checkNotNullExpressionValue(valueBuild, "newBuilder()\n        .se…ue(this)\n        .build()");
        return valueBuild;
    }

    @NotNull
    public static final Value toProtoValue(@NotNull ListValue.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        ListValue listValueBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(listValueBuild, "build()");
        return toProtoValue(listValueBuild);
    }
}

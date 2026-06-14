package z9;

import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import io.bidmachine.utils.ProtoUtils;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f83560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Double f83561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Struct.Builder f83562c;

    private final Struct.Builder a() {
        Struct.Builder builder = this.f83562c;
        if (builder != null) {
            return builder;
        }
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        this.f83562c = builderNewBuilder;
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder().also {\n    …amsBuilder = it\n        }");
        return builderNewBuilder;
    }

    @NotNull
    public final a addCustomParams(@Nullable Map<String, ? extends Object> map) {
        Struct.Builder builderA = a();
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                Value valueOrNull = ProtoUtils.toValueOrNull(entry.getValue());
                if (valueOrNull != null) {
                    builderA.putFields(entry.getKey(), valueOrNull);
                }
            }
        }
        return this;
    }

    @Nullable
    public final Struct getCustomParams() {
        Struct.Builder builder = this.f83562c;
        if (builder != null) {
            return builder.build();
        }
        return null;
    }

    @Nullable
    public final String getNetworkName() {
        return this.f83560a;
    }

    @Nullable
    public final Double getPrice() {
        return this.f83561b;
    }

    @NotNull
    public final a setCustomParam(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        a().putFields(key, Value.newBuilder().setStringValue(value).build());
        return this;
    }

    @NotNull
    public final a setCustomParams(@Nullable Map<String, ? extends Object> map) {
        this.f83562c = ProtoUtils.toStructBuilderOrNull(map);
        return this;
    }

    @NotNull
    public final a setNetworkName(@Nullable String str) {
        this.f83560a = str;
        return this;
    }

    @NotNull
    public final a setPrice(@Nullable Double d10) {
        this.f83561b = d10;
        return this;
    }

    @NotNull
    public final a setCustomParam(@NotNull String key, double d10) {
        Intrinsics.checkNotNullParameter(key, "key");
        a().putFields(key, Value.newBuilder().setNumberValue(d10).build());
        return this;
    }

    @NotNull
    public final a setCustomParam(@NotNull String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        a().putFields(key, Value.newBuilder().setBoolValue(z10).build());
        return this;
    }
}

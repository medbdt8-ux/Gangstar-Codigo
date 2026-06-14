package io.bidmachine;

import com.explorestack.protobuf.Struct;
import io.bidmachine.utils.ProtoUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class CustomParams implements b9.h {

    @NotNull
    private final Map<String, Object> customMap = new LinkedHashMap();

    @Override // b9.h
    public /* bridge */ /* synthetic */ Object addParams(Map map) {
        return addParams((Map<String, String>) map);
    }

    public final void fillStructBuilder(@NotNull Struct.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        ProtoUtils.fillStructWithPrimitiveValues(builder, this.customMap);
    }

    @Override // b9.h
    @NotNull
    public CustomParams addParams(@NotNull Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.customMap.putAll(params);
        return this;
    }

    @Override // b9.h
    @NotNull
    public CustomParams addParam(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.customMap.put(key, value);
        return this;
    }

    @Override // b9.h
    @NotNull
    public CustomParams addParam(@NotNull String key, int i10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.customMap.put(key, Integer.valueOf(i10));
        return this;
    }

    @Override // b9.h
    @NotNull
    public CustomParams addParam(@NotNull String key, float f10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.customMap.put(key, Float.valueOf(f10));
        return this;
    }

    @Override // b9.h
    @NotNull
    public CustomParams addParam(@NotNull String key, double d10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.customMap.put(key, Double.valueOf(d10));
        return this;
    }

    @Override // b9.h
    @NotNull
    public CustomParams addParam(@NotNull String key, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.customMap.put(key, Boolean.valueOf(z10));
        return this;
    }
}

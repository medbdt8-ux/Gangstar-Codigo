package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public interface R4 {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final Map<String, Object> f35672a;

        public a(@NotNull String providerName) {
            Intrinsics.checkNotNullParameter(providerName, "providerName");
            this.f35672a = kotlin.collections.o0.mutableMapOf(TuplesKt.to(IronSourceConstants.EVENTS_PROVIDER, providerName), TuplesKt.to(IronSourceConstants.EVENTS_DEMAND_ONLY, 1));
        }

        public final void a(@NotNull String key, @NotNull Object value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f35672a.put(key, value);
        }

        @NotNull
        public final Map<String, Object> a() {
            return kotlin.collections.o0.toMutableMap(this.f35672a);
        }
    }

    void a(@NotNull A5 a52, @Nullable EnumC3727te enumC3727te);

    void a(@NotNull A5 a52, @NotNull String str);

    public static final class b implements R4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final C7 f35673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final a f35674b;

        public b(@NotNull C7 eventManager, @NotNull a eventBaseData) {
            Intrinsics.checkNotNullParameter(eventManager, "eventManager");
            Intrinsics.checkNotNullParameter(eventBaseData, "eventBaseData");
            this.f35673a = eventManager;
            this.f35674b = eventBaseData;
        }

        @Override // com.ironsource.R4
        public void a(@NotNull A5 eventName, @NotNull String instanceId) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(instanceId, "instanceId");
            Map<String, Object> mapA = this.f35674b.a();
            mapA.put("spId", instanceId);
            this.f35673a.a(new C3820z5(eventName, new JSONObject(kotlin.collections.o0.toMap(mapA))));
        }

        @Override // com.ironsource.R4
        public void a(@NotNull A5 eventName, @Nullable EnumC3727te enumC3727te) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Map<String, Object> mapA = this.f35674b.a();
            if (enumC3727te != null) {
                mapA.put(IronSourceConstants.EVENTS_EXT1, enumC3727te.toString());
            }
            this.f35673a.a(new C3820z5(eventName, new JSONObject(kotlin.collections.o0.toMap(mapA))));
        }
    }
}

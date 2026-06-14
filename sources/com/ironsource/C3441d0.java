package com.ironsource;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3441d0 implements InterfaceC3458e0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f36891b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final String f36892c = "ext_";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final Map<String, String> f36893a = new HashMap();

    /* JADX INFO: renamed from: com.ironsource.d0$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    @Override // com.ironsource.InterfaceC3458e0
    @NotNull
    public Map<String, String> a() {
        return this.f36893a;
    }

    @Override // com.ironsource.InterfaceC3458e0
    public void b(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f36893a.put("ext_" + key, value);
    }

    @Override // com.ironsource.InterfaceC3458e0
    public void a(@NotNull HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f36893a.putAll(params);
    }

    @Override // com.ironsource.InterfaceC3458e0
    public void a(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f36893a.put(key, value);
    }
}

package com.ironsource;

import com.ironsource.C3411b4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class Z6 implements V6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final JSONObject f36256a;

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final boolean f36258b = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f36260d = 24;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f36257a = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f36259c = EnumC3396a7.SendEvent.b();

        private a() {
        }

        public final int a() {
            return f36259c;
        }
    }

    public Z6(@Nullable JSONObject jSONObject) {
        this.f36256a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    @Override // com.ironsource.V6
    public long a() {
        return ((long) this.f36256a.optInt("timeout", 24)) * 1000;
    }

    @Override // com.ironsource.U5
    public boolean b() {
        return this.f36256a.optBoolean(com.ironsource.mediationsdk.metadata.a.f38148j, false);
    }

    @Override // com.ironsource.V6
    @NotNull
    public EnumC3396a7 c() {
        return EnumC3396a7.f36334b.a(this.f36256a.optInt(C3411b4.f.f36600e, a.f36257a.a()));
    }
}

package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class P3 implements U5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final JSONObject f35559a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f35560a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final boolean f35561b = false;

        private a() {
        }
    }

    public P3(@Nullable JSONObject jSONObject) {
        this.f35559a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    @Override // com.ironsource.U5
    public boolean b() {
        return this.f35559a.optBoolean("clickCheck", false);
    }
}

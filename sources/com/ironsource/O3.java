package com.ironsource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class O3 implements U5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final JSONObject f35509a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f35510a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final boolean f35511b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public static final String f35512c = "curlError";

        private a() {
        }
    }

    public O3(@Nullable JSONObject jSONObject) {
        this.f35509a = jSONObject == null ? new JSONObject() : jSONObject;
    }

    @Override // com.ironsource.U5
    public boolean b() {
        return this.f35509a.optBoolean("enabled", false);
    }

    public final boolean d() {
        return this.f35509a.optBoolean("closeActivity", true);
    }

    public final boolean e() {
        return this.f35509a.optBoolean("reportController", true);
    }
}

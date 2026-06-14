package io.didomi.sdk;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class w9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f68313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final String f68314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f68315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private final String f68316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private final DidomiUserParameters[] f68317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final String f68318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final String f68319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private Map<String, String> f68320h;

    public w9(@NotNull String agent, @NotNull String deviceId, @NotNull String sdkVersion, @NotNull String sourceType, @NotNull DidomiUserParameters[] users, @NotNull String apiKey, @NotNull String domain) {
        Intrinsics.checkNotNullParameter(agent, "agent");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        Intrinsics.checkNotNullParameter(users, "users");
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.f68313a = agent;
        this.f68314b = deviceId;
        this.f68315c = sdkVersion;
        this.f68316d = sourceType;
        this.f68317e = users;
        this.f68318f = apiKey;
        this.f68319g = domain;
        this.f68320h = new LinkedHashMap();
    }

    @NotNull
    public final String a() {
        return this.f68318f;
    }

    @NotNull
    public final Map<String, String> b() {
        return this.f68320h;
    }

    @NotNull
    public final String c() {
        return this.f68319g;
    }

    @NotNull
    public final String d() {
        return this.f68315c;
    }

    @NotNull
    public final String e() {
        return this.f68316d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(w9.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type io.didomi.sdk.user.sync.model.MultiUserSyncParams");
        w9 w9Var = (w9) obj;
        return Intrinsics.areEqual(this.f68313a, w9Var.f68313a) && Intrinsics.areEqual(this.f68314b, w9Var.f68314b) && Intrinsics.areEqual(this.f68315c, w9Var.f68315c) && Intrinsics.areEqual(this.f68316d, w9Var.f68316d) && Intrinsics.areEqual(this.f68318f, w9Var.f68318f) && Intrinsics.areEqual(this.f68319g, w9Var.f68319g);
    }

    @NotNull
    public final DidomiUserParameters[] f() {
        return this.f68317e;
    }

    public int hashCode() {
        return (((((((((this.f68313a.hashCode() * 31) + this.f68314b.hashCode()) * 31) + this.f68315c.hashCode()) * 31) + this.f68316d.hashCode()) * 31) + this.f68318f.hashCode()) * 31) + this.f68319g.hashCode();
    }

    @NotNull
    public String toString() {
        return "MultiUserSyncParams(agent=" + this.f68313a + ", deviceId=" + this.f68314b + ", sdkVersion=" + this.f68315c + ", sourceType=" + this.f68316d + ", users=" + Arrays.toString(this.f68317e) + ", apiKey=" + this.f68318f + ", domain=" + this.f68319g + ")";
    }
}

package io.ktor.client.plugins;

import io.ktor.util.AttributeKey;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpTimeoutConfig {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f68819d = new a(0 == true ? 1 : 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AttributeKey f68820e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f68821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f68822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Long f68823c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final AttributeKey<HttpTimeoutConfig> getKey() {
            return HttpTimeoutConfig.f68820e;
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        KType kTypeTypeOf = null;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(HttpTimeoutConfig.class);
        try {
            kTypeTypeOf = Reflection.typeOf(HttpTimeoutConfig.class);
        } catch (Throwable unused) {
        }
        f68820e = new AttributeKey("TimeoutConfiguration", new ua.a(orCreateKotlinClass, kTypeTypeOf));
    }

    public /* synthetic */ HttpTimeoutConfig(Long l10, Long l11, Long l12, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : l11, (i10 & 4) != 0 ? null : l12);
    }

    private final Long a(Long l10) {
        if (l10 == null || l10.longValue() > 0) {
            return l10;
        }
        throw new IllegalArgumentException("Only positive timeout values are allowed, for infinite timeout use HttpTimeoutConfig.INFINITE_TIMEOUT_MS");
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || HttpTimeoutConfig.class != obj.getClass()) {
            return false;
        }
        HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) obj;
        return Intrinsics.areEqual(this.f68821a, httpTimeoutConfig.f68821a) && Intrinsics.areEqual(this.f68822b, httpTimeoutConfig.f68822b) && Intrinsics.areEqual(this.f68823c, httpTimeoutConfig.f68823c);
    }

    @Nullable
    public final Long getConnectTimeoutMillis() {
        return this.f68822b;
    }

    @Nullable
    public final Long getRequestTimeoutMillis() {
        return this.f68821a;
    }

    @Nullable
    public final Long getSocketTimeoutMillis() {
        return this.f68823c;
    }

    public int hashCode() {
        Long l10 = this.f68821a;
        int iHashCode = (l10 != null ? l10.hashCode() : 0) * 31;
        Long l11 = this.f68822b;
        int iHashCode2 = (iHashCode + (l11 != null ? l11.hashCode() : 0)) * 31;
        Long l12 = this.f68823c;
        return iHashCode2 + (l12 != null ? l12.hashCode() : 0);
    }

    public final void setConnectTimeoutMillis(@Nullable Long l10) {
        this.f68822b = a(l10);
    }

    public final void setRequestTimeoutMillis(@Nullable Long l10) {
        this.f68821a = a(l10);
    }

    public final void setSocketTimeoutMillis(@Nullable Long l10) {
        this.f68823c = a(l10);
    }

    public HttpTimeoutConfig(@Nullable Long l10, @Nullable Long l11, @Nullable Long l12) {
        this.f68821a = 0L;
        this.f68822b = 0L;
        this.f68823c = 0L;
        setRequestTimeoutMillis(l10);
        setConnectTimeoutMillis(l11);
        setSocketTimeoutMillis(l12);
    }
}

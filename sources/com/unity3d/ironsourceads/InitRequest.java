package com.unity3d.ironsourceads;

import com.unity3d.ironsourceads.IronSourceAds;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class InitRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f53875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final List<IronSourceAds.AdFormat> f53876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final LogLevel f53877c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f53878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private List<? extends IronSourceAds.AdFormat> f53879b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private LogLevel f53880c;

        public Builder(@NotNull String appKey) {
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            this.f53878a = appKey;
        }

        @NotNull
        public final InitRequest build() {
            String str = this.f53878a;
            List<? extends IronSourceAds.AdFormat> listEmptyList = this.f53879b;
            if (listEmptyList == null) {
                listEmptyList = b0.emptyList();
            }
            LogLevel logLevel = this.f53880c;
            if (logLevel == null) {
                logLevel = LogLevel.NONE;
            }
            return new InitRequest(str, listEmptyList, logLevel, null);
        }

        @NotNull
        public final String getAppKey() {
            return this.f53878a;
        }

        @NotNull
        public final Builder withLegacyAdFormats(@NotNull List<? extends IronSourceAds.AdFormat> legacyAdFormats) {
            Intrinsics.checkNotNullParameter(legacyAdFormats, "legacyAdFormats");
            this.f53879b = legacyAdFormats;
            return this;
        }

        @NotNull
        public final Builder withLogLevel(@NotNull LogLevel logLevel) {
            Intrinsics.checkNotNullParameter(logLevel, "logLevel");
            this.f53880c = logLevel;
            return this;
        }
    }

    public /* synthetic */ InitRequest(String str, List list, LogLevel logLevel, l lVar) {
        this(str, list, logLevel);
    }

    @NotNull
    public final String getAppKey() {
        return this.f53875a;
    }

    @NotNull
    public final List<IronSourceAds.AdFormat> getLegacyAdFormats() {
        return this.f53876b;
    }

    @NotNull
    public final LogLevel getLogLevel() {
        return this.f53877c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private InitRequest(String str, List<? extends IronSourceAds.AdFormat> list, LogLevel logLevel) {
        this.f53875a = str;
        this.f53876b = list;
        this.f53877c = logLevel;
    }
}

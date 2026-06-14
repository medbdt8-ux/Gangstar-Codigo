package com.unity3d.mediation;

import com.unity3d.mediation.LevelPlay;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class LevelPlayInitRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f53970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final String f53971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final List<LevelPlay.AdFormat> f53972c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final String f53973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private String f53974b;

        public Builder(@NotNull String appKey) {
            Intrinsics.checkNotNullParameter(appKey, "appKey");
            this.f53973a = appKey;
        }

        @NotNull
        public final LevelPlayInitRequest build() {
            return new LevelPlayInitRequest(this.f53973a, this.f53974b, null, 4, null);
        }

        @NotNull
        public final String getAppKey() {
            return this.f53973a;
        }

        @NotNull
        public final Builder withUserId(@NotNull String userId) {
            Intrinsics.checkNotNullParameter(userId, "userId");
            this.f53974b = userId;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private LevelPlayInitRequest(String str, String str2, List<? extends LevelPlay.AdFormat> list) {
        this.f53970a = str;
        this.f53971b = str2;
        this.f53972c = list;
    }

    @NotNull
    public final String getAppKey() {
        return this.f53970a;
    }

    @NotNull
    public final List<LevelPlay.AdFormat> getLegacyAdFormats() {
        return this.f53972c;
    }

    @Nullable
    public final String getUserId() {
        return this.f53971b;
    }

    /* synthetic */ LevelPlayInitRequest(String str, String str2, List list, int i10, l lVar) {
        this(str, str2, (i10 & 4) != 0 ? b0.emptyList() : list);
    }
}

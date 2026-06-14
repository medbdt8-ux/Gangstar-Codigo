package com.unity3d.ads.core.data.datasource;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface UnityBootConfigDataSource {

    @NotNull
    public static final String BUILD_GUID = "build-guid";

    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        public static final String BUILD_GUID = "build-guid";

        private Companion() {
        }
    }

    @Nullable
    String getValue(@NotNull String str);
}

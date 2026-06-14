package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface Y6 {

    public static final class a implements Y6 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final EnumC3396a7 f36157a;

        public a(@NotNull EnumC3396a7 strategy) {
            Intrinsics.checkNotNullParameter(strategy, "strategy");
            this.f36157a = strategy;
        }

        @Override // com.ironsource.Y6
        @NotNull
        public String a() {
            return "WebView is unavailable";
        }

        @Override // com.ironsource.Y6
        @NotNull
        public EnumC3396a7 b() {
            return this.f36157a;
        }

        @NotNull
        public final EnumC3396a7 c() {
            return this.f36157a;
        }
    }

    @NotNull
    String a();

    @NotNull
    EnumC3396a7 b();
}

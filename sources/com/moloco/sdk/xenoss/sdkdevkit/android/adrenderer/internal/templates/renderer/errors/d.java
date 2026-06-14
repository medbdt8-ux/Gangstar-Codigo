package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50652h;

    public static final class a extends d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f50653i = new a();

        public a() {
            super("net::ERR_PROXY_CONNECTION_FAILED", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return 120626217;
        }

        @NotNull
        public String toString() {
            return "ERR_PROXY_CONNECTION_FAILED";
        }
    }

    public /* synthetic */ d(String str, kotlin.jvm.internal.l lVar) {
        this(str);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.g
    @NotNull
    public String c() {
        return this.f50652h;
    }

    public d(String str) {
        super(-5, str, false, true, false, 16, null);
        this.f50652h = str;
    }
}

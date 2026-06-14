package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50654h;

    public static final class a extends e {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f50655i = new a();

        public a() {
            super("net::ERR_TOO_MANY_REDIRECTS", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -1800342769;
        }

        @NotNull
        public String toString() {
            return "ERR_TOO_MANY_REDIRECTS";
        }
    }

    public /* synthetic */ e(String str, kotlin.jvm.internal.l lVar) {
        this(str);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.g
    @NotNull
    public String c() {
        return this.f50654h;
    }

    public e(String str) {
        super(-9, str, true, true, false, 16, null);
        this.f50654h = str;
    }
}

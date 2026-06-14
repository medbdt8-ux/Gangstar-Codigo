package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class j extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50668h;

    public static final class a extends j {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f50669i = new a();

        public a() {
            super("net::ERR_CONNECTION_TIMED_OUT", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -56384004;
        }

        @NotNull
        public String toString() {
            return "ERR_CONNECTION_TIMED_OUT";
        }
    }

    public static final class b extends j {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f50670i = new b();

        public b() {
            super("net::ERR_TIMED_OUT", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 389383759;
        }

        @NotNull
        public String toString() {
            return "ERR_TIMED_OUT";
        }
    }

    public /* synthetic */ j(String str, kotlin.jvm.internal.l lVar) {
        this(str);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.g
    @NotNull
    public String c() {
        return this.f50668h;
    }

    public j(String str) {
        super(-8, str, true, false, false, 16, null);
        this.f50668h = str;
    }
}

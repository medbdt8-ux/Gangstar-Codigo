package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50648h;

    public static final class a extends c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f50649i = new a();

        public a() {
            super("net::ERR_ADDRESS_UNREACHABLE", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -557181147;
        }

        @NotNull
        public String toString() {
            return "ERR_ADDRESS_UNREACHABLE";
        }
    }

    public static final class b extends c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final b f50650i = new b();

        public b() {
            super("net::ERR_INTERNET_DISCONNECTED", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 909214677;
        }

        @NotNull
        public String toString() {
            return "ERR_INTERNET_DISCONNECTED";
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.c$c, reason: collision with other inner class name */
    public static final class C0672c extends c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final C0672c f50651i = new C0672c();

        public C0672c() {
            super("net::ERR_NAME_NOT_RESOLVED", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof C0672c);
        }

        public int hashCode() {
            return -1297026924;
        }

        @NotNull
        public String toString() {
            return "ERR_NAME_NOT_RESOLVED";
        }
    }

    public /* synthetic */ c(String str, kotlin.jvm.internal.l lVar) {
        this(str);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.g
    @NotNull
    public String c() {
        return this.f50648h;
    }

    public c(String str) {
        super(-2, str, true, false, false, 16, null);
        this.f50648h = str;
    }
}

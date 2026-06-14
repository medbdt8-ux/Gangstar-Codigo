package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50642h;

    public static final class a extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f50643i = new a();

        public a() {
            super("net::ERR_CONNECTION_ABORTED", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -262105110;
        }

        @NotNull
        public String toString() {
            return "ERR_CONNECTION_ABORTED";
        }
    }

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.b$b, reason: collision with other inner class name */
    public static final class C0671b extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final C0671b f50644i = new C0671b();

        public C0671b() {
            super("net::ERR_CONNECTION_CLOSED", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof C0671b);
        }

        public int hashCode() {
            return -219055663;
        }

        @NotNull
        public String toString() {
            return "ERR_CONNECTION_CLOSED";
        }
    }

    public static final class c extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final c f50645i = new c();

        public c() {
            super("net::ERR_CONNECTION_REFUSED", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 2018219755;
        }

        @NotNull
        public String toString() {
            return "ERR_CONNECTION_REFUSED";
        }
    }

    public static final class d extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final d f50646i = new d();

        public d() {
            super("net::ERR_CONNECTION_RESET", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof d);
        }

        public int hashCode() {
            return 976412714;
        }

        @NotNull
        public String toString() {
            return "ERR_CONNECTION_RESET";
        }
    }

    public static final class e extends b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final e f50647i = new e();

        public e() {
            super("net::ERR_SOCKET_NOT_CONNECTED", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof e);
        }

        public int hashCode() {
            return 1961158189;
        }

        @NotNull
        public String toString() {
            return "ERR_SOCKET_NOT_CONNECTED";
        }
    }

    public /* synthetic */ b(String str, kotlin.jvm.internal.l lVar) {
        this(str);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.g
    @NotNull
    public String c() {
        return this.f50642h;
    }

    public b(String str) {
        super(-6, str, true, false, false, 16, null);
        this.f50642h = str;
    }
}

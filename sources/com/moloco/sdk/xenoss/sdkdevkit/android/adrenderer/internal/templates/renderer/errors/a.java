package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a extends g {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50640h;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.a$a, reason: collision with other inner class name */
    public static final class C0670a extends a {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final C0670a f50641i = new C0670a();

        public C0670a() {
            super("net::ERR_CERT_AUTHORITY_INVALID", null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof C0670a);
        }

        public int hashCode() {
            return -932810174;
        }

        @NotNull
        public String toString() {
            return "ERR_CERT_AUTHORITY_INVALID";
        }
    }

    public /* synthetic */ a(String str, kotlin.jvm.internal.l lVar) {
        this(str);
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.g
    @NotNull
    public String c() {
        return this.f50640h;
    }

    public a(String str) {
        super(0, str, false, true, false, 16, null);
        this.f50640h = str;
    }
}

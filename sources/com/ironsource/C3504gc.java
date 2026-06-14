package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.gc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class C3504gc {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final a f37223e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static volatile C3504gc f37224f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private C3760vd f37225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final AtomicBoolean f37226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private String f37227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private S3 f37228d;

    /* JADX INFO: renamed from: com.ironsource.gc$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final C3504gc a() {
            C3504gc c3504gc = C3504gc.f37224f;
            if (c3504gc == null) {
                synchronized (this) {
                    c3504gc = C3504gc.f37224f;
                    if (c3504gc == null) {
                        c3504gc = new C3504gc(null);
                        C3504gc.f37224f = c3504gc;
                    }
                }
            }
            return c3504gc;
        }

        private a() {
        }

        @NotNull
        public final InterfaceC3442d1 a(@NotNull IronSource.a adFormat) {
            Intrinsics.checkNotNullParameter(adFormat, "adFormat");
            C3504gc c3504gc = C3504gc.f37224f;
            S3 s3B = c3504gc != null ? c3504gc.b() : null;
            C3504gc c3504gc2 = C3504gc.f37224f;
            C3760vd c3760vdE = c3504gc2 != null ? c3504gc2.e() : null;
            if (s3B != null && c3760vdE != null) {
                return new C3666q3(s3B, c3760vdE, adFormat);
            }
            return new C3564k5();
        }
    }

    public /* synthetic */ C3504gc(kotlin.jvm.internal.l lVar) {
        this();
    }

    @NotNull
    public static final C3504gc d() {
        return f37223e.a();
    }

    @Nullable
    public final S3 b() {
        return this.f37228d;
    }

    @NotNull
    public final AtomicBoolean c() {
        return this.f37226b;
    }

    @Nullable
    public final C3760vd e() {
        return this.f37225a;
    }

    @NotNull
    public final String f() {
        return this.f37227c;
    }

    public final void g() {
        this.f37226b.set(true);
    }

    private C3504gc() {
        this.f37226b = new AtomicBoolean(false);
        this.f37227c = "";
    }

    public final void a(@Nullable C3760vd c3760vd) {
        this.f37225a = c3760vd;
    }

    public final void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f37227c = str;
    }

    public final void a(@Nullable S3 s32) {
        this.f37228d = s32;
    }
}

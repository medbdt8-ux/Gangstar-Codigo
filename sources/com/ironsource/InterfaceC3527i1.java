package com.ironsource;

import com.ironsource.C3577l1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC3527i1 {

    /* JADX INFO: renamed from: com.ironsource.i1$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final C0449a f37341a = new C0449a(null);

        /* JADX INFO: renamed from: com.ironsource.i1$a$a, reason: collision with other inner class name */
        public static final class C0449a {
            public /* synthetic */ C0449a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull C3577l1.j errorCode, @NotNull C3577l1.k errorReason) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(errorReason, "errorReason");
                return new b(403, kotlin.collections.b0.mutableListOf(errorCode, errorReason));
            }

            @NotNull
            public final InterfaceC3527i1 b(@NotNull InterfaceC3594m1... entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new b(404, kotlin.collections.b0.mutableListOf(Arrays.copyOf(entity, entity.length)));
            }

            @NotNull
            public final InterfaceC3527i1 c(@NotNull InterfaceC3594m1... entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new b(409, kotlin.collections.b0.mutableListOf(Arrays.copyOf(entity, entity.length)));
            }

            @NotNull
            public final InterfaceC3527i1 d(@NotNull InterfaceC3594m1... entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new b(401, kotlin.collections.b0.mutableListOf(Arrays.copyOf(entity, entity.length)));
            }

            @NotNull
            public final InterfaceC3527i1 e(@NotNull InterfaceC3594m1... entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new b(408, kotlin.collections.b0.mutableListOf(Arrays.copyOf(entity, entity.length)));
            }

            @NotNull
            public final InterfaceC3527i1 f(@NotNull InterfaceC3594m1... entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new b(405, kotlin.collections.b0.mutableListOf(Arrays.copyOf(entity, entity.length)));
            }

            private C0449a() {
            }

            @NotNull
            public final InterfaceC3527i1 a() {
                return new b(406, new ArrayList());
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull InterfaceC3594m1... entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new b(407, kotlin.collections.b0.mutableListOf(Arrays.copyOf(entity, entity.length)));
            }

            @NotNull
            public final InterfaceC3527i1 a(boolean z10) {
                if (z10) {
                    return new b(410, new ArrayList());
                }
                return new b(411, new ArrayList());
            }
        }

        /* JADX INFO: renamed from: com.ironsource.i1$a$b */
        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final b f37342a = new b();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f37343b = 401;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f37344c = 403;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final int f37345d = 404;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final int f37346e = 405;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public static final int f37347f = 406;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public static final int f37348g = 407;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public static final int f37349h = 408;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public static final int f37350i = 409;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public static final int f37351j = 410;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            public static final int f37352k = 411;

            private b() {
            }
        }

        @NotNull
        public static final InterfaceC3527i1 a() {
            return f37341a.a();
        }

        @NotNull
        public static final InterfaceC3527i1 b(@NotNull InterfaceC3594m1... interfaceC3594m1Arr) {
            return f37341a.b(interfaceC3594m1Arr);
        }

        @NotNull
        public static final InterfaceC3527i1 c(@NotNull InterfaceC3594m1... interfaceC3594m1Arr) {
            return f37341a.c(interfaceC3594m1Arr);
        }

        @NotNull
        public static final InterfaceC3527i1 d(@NotNull InterfaceC3594m1... interfaceC3594m1Arr) {
            return f37341a.d(interfaceC3594m1Arr);
        }

        @NotNull
        public static final InterfaceC3527i1 e(@NotNull InterfaceC3594m1... interfaceC3594m1Arr) {
            return f37341a.e(interfaceC3594m1Arr);
        }

        @NotNull
        public static final InterfaceC3527i1 f(@NotNull InterfaceC3594m1... interfaceC3594m1Arr) {
            return f37341a.f(interfaceC3594m1Arr);
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull InterfaceC3594m1... interfaceC3594m1Arr) {
            return f37341a.a(interfaceC3594m1Arr);
        }

        @NotNull
        public static final InterfaceC3527i1 a(boolean z10) {
            return f37341a.a(z10);
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull C3577l1.j jVar, @NotNull C3577l1.k kVar) {
            return f37341a.a(jVar, kVar);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.i1$b */
    public static final class b implements InterfaceC3527i1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final List<InterfaceC3594m1> f37354b;

        public b(int i10, @NotNull List<InterfaceC3594m1> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "arrayList");
            this.f37353a = i10;
            this.f37354b = arrayList;
        }

        @Override // com.ironsource.InterfaceC3527i1
        public void a(@NotNull InterfaceC3647p1 analytics) {
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            analytics.a(this.f37353a, this.f37354b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.i1$c */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f37355a = new a(null);

        /* JADX INFO: renamed from: com.ironsource.i1$c$a */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final InterfaceC3527i1 a() {
                return new b(201, new ArrayList());
            }

            @NotNull
            public final InterfaceC3527i1 b() {
                return new b(206, new ArrayList());
            }

            private a() {
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull C3577l1.l ext1) {
                Intrinsics.checkNotNullParameter(ext1, "ext1");
                return new b(207, kotlin.collections.b0.mutableListOf(ext1));
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull InterfaceC3594m1 duration) {
                Intrinsics.checkNotNullParameter(duration, "duration");
                return new b(202, kotlin.collections.b0.mutableListOf(duration));
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull C3577l1.j errorCode, @NotNull C3577l1.k errorReason, @NotNull C3577l1.f duration) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(errorReason, "errorReason");
                Intrinsics.checkNotNullParameter(duration, "duration");
                return new b(203, kotlin.collections.b0.mutableListOf(errorCode, errorReason, duration));
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull InterfaceC3594m1... entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new b(204, kotlin.collections.b0.mutableListOf(Arrays.copyOf(entity, entity.length)));
            }
        }

        /* JADX INFO: renamed from: com.ironsource.i1$c$b */
        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final b f37356a = new b();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f37357b = 201;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f37358c = 202;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final int f37359d = 203;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final int f37360e = 204;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public static final int f37361f = 205;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public static final int f37362g = 206;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public static final int f37363h = 207;

            private b() {
            }
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull InterfaceC3594m1... interfaceC3594m1Arr) {
            return f37355a.a(interfaceC3594m1Arr);
        }

        @NotNull
        public static final InterfaceC3527i1 b() {
            return f37355a.b();
        }

        @NotNull
        public static final InterfaceC3527i1 a() {
            return f37355a.a();
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull C3577l1.j jVar, @NotNull C3577l1.k kVar, @NotNull C3577l1.f fVar) {
            return f37355a.a(jVar, kVar, fVar);
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull InterfaceC3594m1 interfaceC3594m1) {
            return f37355a.a(interfaceC3594m1);
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull C3577l1.l lVar) {
            return f37355a.a(lVar);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.i1$d */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public static final a f37364a = new a(null);

        /* JADX INFO: renamed from: com.ironsource.i1$d$a */
        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
                this();
            }

            @NotNull
            public final InterfaceC3527i1 a() {
                return new b(101, new ArrayList());
            }

            @NotNull
            public final InterfaceC3527i1 b(@NotNull InterfaceC3594m1... entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new b(110, kotlin.collections.b0.mutableListOf(Arrays.copyOf(entity, entity.length)));
            }

            @NotNull
            public final b c() {
                return new b(105, new ArrayList());
            }

            private a() {
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull InterfaceC3594m1... entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new b(102, kotlin.collections.b0.mutableListOf(Arrays.copyOf(entity, entity.length)));
            }

            @NotNull
            public final InterfaceC3527i1 b() {
                return new b(112, new ArrayList());
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull C3577l1.f duration) {
                Intrinsics.checkNotNullParameter(duration, "duration");
                return new b(103, kotlin.collections.b0.mutableListOf(duration));
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull C3577l1.j errorCode, @NotNull C3577l1.k errorReason, @NotNull C3577l1.f duration, @NotNull C3577l1.l loaderState) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(errorReason, "errorReason");
                Intrinsics.checkNotNullParameter(duration, "duration");
                Intrinsics.checkNotNullParameter(loaderState, "loaderState");
                return new b(104, kotlin.collections.b0.mutableListOf(errorCode, errorReason, duration, loaderState));
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull C3577l1.j errorCode, @NotNull C3577l1.k errorReason) {
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                Intrinsics.checkNotNullParameter(errorReason, "errorReason");
                return new b(109, kotlin.collections.b0.mutableListOf(errorCode, errorReason));
            }

            @NotNull
            public final InterfaceC3527i1 a(@NotNull InterfaceC3594m1 ext1) {
                Intrinsics.checkNotNullParameter(ext1, "ext1");
                return new b(111, kotlin.collections.b0.mutableListOf(ext1));
            }
        }

        /* JADX INFO: renamed from: com.ironsource.i1$d$b */
        public static final class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @NotNull
            public static final b f37365a = new b();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f37366b = 101;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f37367c = 102;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public static final int f37368d = 103;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final int f37369e = 104;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public static final int f37370f = 105;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public static final int f37371g = 109;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public static final int f37372h = 110;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            public static final int f37373i = 111;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            public static final int f37374j = 112;

            private b() {
            }
        }

        @NotNull
        public static final InterfaceC3527i1 a() {
            return f37364a.a();
        }

        @NotNull
        public static final InterfaceC3527i1 b() {
            return f37364a.b();
        }

        @NotNull
        public static final b c() {
            return f37364a.c();
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull InterfaceC3594m1... interfaceC3594m1Arr) {
            return f37364a.a(interfaceC3594m1Arr);
        }

        @NotNull
        public static final InterfaceC3527i1 b(@NotNull InterfaceC3594m1... interfaceC3594m1Arr) {
            return f37364a.b(interfaceC3594m1Arr);
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull C3577l1.j jVar, @NotNull C3577l1.k kVar) {
            return f37364a.a(jVar, kVar);
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull C3577l1.j jVar, @NotNull C3577l1.k kVar, @NotNull C3577l1.f fVar, @NotNull C3577l1.l lVar) {
            return f37364a.a(jVar, kVar, fVar, lVar);
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull InterfaceC3594m1 interfaceC3594m1) {
            return f37364a.a(interfaceC3594m1);
        }

        @NotNull
        public static final InterfaceC3527i1 a(@NotNull C3577l1.f fVar) {
            return f37364a.a(fVar);
        }
    }

    void a(@NotNull InterfaceC3647p1 interfaceC3647p1);
}

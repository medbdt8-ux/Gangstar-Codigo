package com.moloco.sdk.internal.services;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: com.moloco.sdk.internal.services.a$a, reason: collision with other inner class name */
    public static final class C0615a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f49048a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0615a(@NotNull String carrier) {
            super(null);
            Intrinsics.checkNotNullParameter(carrier, "carrier");
            this.f49048a = carrier;
        }

        @NotNull
        public final String a() {
            return this.f49048a;
        }
    }

    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f49049a = new b();

        public b() {
            super(null);
        }
    }

    public static final class c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f49050a = new c();

        public c() {
            super(null);
        }
    }

    public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
        this();
    }

    public a() {
    }
}

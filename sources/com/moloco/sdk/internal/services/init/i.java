package com.moloco.sdk.internal.services.init;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i {

    public static final class a extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.moloco.sdk.internal.services.init.b f49406a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull com.moloco.sdk.internal.services.init.b type) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "type");
            this.f49406a = type;
        }

        @NotNull
        public final com.moloco.sdk.internal.services.init.b a() {
            return this.f49406a;
        }
    }

    public static final class b extends i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f49407a;

        public b(int i10) {
            super(null);
            this.f49407a = i10;
        }

        public final int a() {
            return this.f49407a;
        }
    }

    public /* synthetic */ i(kotlin.jvm.internal.l lVar) {
        this();
    }

    public i() {
    }
}

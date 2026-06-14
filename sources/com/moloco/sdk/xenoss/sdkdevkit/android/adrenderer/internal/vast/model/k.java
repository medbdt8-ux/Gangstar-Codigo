package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k {

    public static final class a extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List f51677a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull List<h> companions) {
            super(null);
            Intrinsics.checkNotNullParameter(companions, "companions");
            this.f51677a = companions;
        }

        @NotNull
        public final List<h> a() {
            return this.f51677a;
        }
    }

    public static final class b extends k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final r f51678a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull r linear) {
            super(null);
            Intrinsics.checkNotNullParameter(linear, "linear");
            this.f51678a = linear;
        }

        @NotNull
        public final r a() {
            return this.f51678a;
        }
    }

    public /* synthetic */ k(kotlin.jvm.internal.l lVar) {
        this();
    }

    public k() {
    }
}

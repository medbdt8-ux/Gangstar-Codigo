package io.ktor.util.pipeline;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class d {

    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.ktor.util.pipeline.c f69986a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull io.ktor.util.pipeline.c relativeTo) {
            super(null);
            Intrinsics.checkNotNullParameter(relativeTo, "relativeTo");
            this.f69986a = relativeTo;
        }

        @NotNull
        public final io.ktor.util.pipeline.c getRelativeTo() {
            return this.f69986a;
        }
    }

    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.ktor.util.pipeline.c f69987a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull io.ktor.util.pipeline.c relativeTo) {
            super(null);
            Intrinsics.checkNotNullParameter(relativeTo, "relativeTo");
            this.f69987a = relativeTo;
        }

        @NotNull
        public final io.ktor.util.pipeline.c getRelativeTo() {
            return this.f69987a;
        }
    }

    public static final class c extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f69988a = new c();

        private c() {
            super(null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return 967869129;
        }

        @NotNull
        public String toString() {
            return "Last";
        }
    }

    public /* synthetic */ d(l lVar) {
        this();
    }

    private d() {
    }
}

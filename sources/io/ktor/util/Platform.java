package io.ktor.util;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class Platform {

    public static final class Js extends Platform {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JsPlatform f69824a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Js(@NotNull JsPlatform jsPlatform) {
            super(null);
            Intrinsics.checkNotNullParameter(jsPlatform, "jsPlatform");
            this.f69824a = jsPlatform;
        }

        public static /* synthetic */ Js copy$default(Js js, JsPlatform jsPlatform, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jsPlatform = js.f69824a;
            }
            return js.copy(jsPlatform);
        }

        @NotNull
        public final JsPlatform component1() {
            return this.f69824a;
        }

        @NotNull
        public final Js copy(@NotNull JsPlatform jsPlatform) {
            Intrinsics.checkNotNullParameter(jsPlatform, "jsPlatform");
            return new Js(jsPlatform);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Js) && this.f69824a == ((Js) obj).f69824a;
        }

        @NotNull
        public final JsPlatform getJsPlatform() {
            return this.f69824a;
        }

        public int hashCode() {
            return this.f69824a.hashCode();
        }

        @NotNull
        public String toString() {
            return "Js(jsPlatform=" + this.f69824a + ')';
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class JsPlatform {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final JsPlatform f69825a = new JsPlatform("Browser", 0);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final JsPlatform f69826b = new JsPlatform("Node", 1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final /* synthetic */ JsPlatform[] f69827c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ kc.a f69828e;

        static {
            JsPlatform[] jsPlatformArrD = d();
            f69827c = jsPlatformArrD;
            f69828e = EnumEntriesKt.enumEntries(jsPlatformArrD);
        }

        private JsPlatform(String str, int i10) {
        }

        private static final /* synthetic */ JsPlatform[] d() {
            return new JsPlatform[]{f69825a, f69826b};
        }

        @NotNull
        public static kc.a getEntries() {
            return f69828e;
        }

        public static JsPlatform valueOf(String str) {
            return (JsPlatform) Enum.valueOf(JsPlatform.class, str);
        }

        public static JsPlatform[] values() {
            return (JsPlatform[]) f69827c.clone();
        }
    }

    public static final class WasmJs extends Platform {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final JsPlatform f69829a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WasmJs(@NotNull JsPlatform jsPlatform) {
            super(null);
            Intrinsics.checkNotNullParameter(jsPlatform, "jsPlatform");
            this.f69829a = jsPlatform;
        }

        public static /* synthetic */ WasmJs copy$default(WasmJs wasmJs, JsPlatform jsPlatform, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                jsPlatform = wasmJs.f69829a;
            }
            return wasmJs.copy(jsPlatform);
        }

        @NotNull
        public final JsPlatform component1() {
            return this.f69829a;
        }

        @NotNull
        public final WasmJs copy(@NotNull JsPlatform jsPlatform) {
            Intrinsics.checkNotNullParameter(jsPlatform, "jsPlatform");
            return new WasmJs(jsPlatform);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof WasmJs) && this.f69829a == ((WasmJs) obj).f69829a;
        }

        @NotNull
        public final JsPlatform getJsPlatform() {
            return this.f69829a;
        }

        public int hashCode() {
            return this.f69829a.hashCode();
        }

        @NotNull
        public String toString() {
            return "WasmJs(jsPlatform=" + this.f69829a + ')';
        }
    }

    public static final class a extends Platform {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f69830a = new a();

        private a() {
            super(null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return 1051825272;
        }

        @NotNull
        public String toString() {
            return "Jvm";
        }
    }

    public static final class b extends Platform {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f69831a = new b();

        private b() {
            super(null);
        }

        public boolean equals(@Nullable Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -1059277600;
        }

        @NotNull
        public String toString() {
            return "Native";
        }
    }

    public /* synthetic */ Platform(kotlin.jvm.internal.l lVar) {
        this();
    }

    private Platform() {
    }
}

package io.ktor.websocket;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class CloseReason {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final short f70096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f70097b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Codes {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Companion f70098a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Map f70099b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Codes f70100c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Codes f70101e = new Codes("NORMAL", 0, 1000);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Codes f70102f = new Codes("GOING_AWAY", 1, 1001);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Codes f70103g = new Codes("PROTOCOL_ERROR", 2, 1002);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Codes f70104h = new Codes("CANNOT_ACCEPT", 3, 1003);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Codes f70105i = new Codes("CLOSED_ABNORMALLY", 4, 1006);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final Codes f70106j = new Codes("NOT_CONSISTENT", 5, 1007);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final Codes f70107k = new Codes("VIOLATED_POLICY", 6, 1008);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final Codes f70108l = new Codes("TOO_BIG", 7, 1009);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static final Codes f70109m = new Codes("NO_EXTENSION", 8, 1010);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final Codes f70110n = new Codes("INTERNAL_ERROR", 9, 1011);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public static final Codes f70111o = new Codes("SERVICE_RESTART", 10, 1012);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Codes f70112p = new Codes("TRY_AGAIN_LATER", 11, 1013);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final /* synthetic */ Codes[] f70113q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private static final /* synthetic */ kc.a f70114r;
        private final short code;

        public static final class Companion {
            public /* synthetic */ Companion(kotlin.jvm.internal.l lVar) {
                this();
            }

            public static /* synthetic */ void getUNEXPECTED_CONDITION$annotations() {
            }

            @Nullable
            public final Codes byCode(short s10) {
                return (Codes) Codes.f70099b.get(Short.valueOf(s10));
            }

            private Companion() {
            }
        }

        static {
            Codes[] codesArrD = d();
            f70113q = codesArrD;
            f70114r = EnumEntriesKt.enumEntries(codesArrD);
            f70098a = new Companion(null);
            kc.a entries = getEntries();
            LinkedHashMap linkedHashMap = new LinkedHashMap(kotlin.ranges.m.coerceAtLeast(o0.mapCapacity(b0.collectionSizeOrDefault(entries, 10)), 16));
            for (Object obj : entries) {
                linkedHashMap.put(Short.valueOf(((Codes) obj).code), obj);
            }
            f70099b = linkedHashMap;
            f70100c = f70110n;
        }

        private Codes(String str, int i10, short s10) {
            this.code = s10;
        }

        private static final /* synthetic */ Codes[] d() {
            return new Codes[]{f70101e, f70102f, f70103g, f70104h, f70105i, f70106j, f70107k, f70108l, f70109m, f70110n, f70111o, f70112p};
        }

        @NotNull
        public static kc.a getEntries() {
            return f70114r;
        }

        public static Codes valueOf(String str) {
            return (Codes) Enum.valueOf(Codes.class, str);
        }

        public static Codes[] values() {
            return (Codes[]) f70113q.clone();
        }

        public final short getCode() {
            return this.code;
        }
    }

    public CloseReason(short s10, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f70096a = s10;
        this.f70097b = message;
    }

    public static /* synthetic */ CloseReason copy$default(CloseReason closeReason, short s10, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            s10 = closeReason.f70096a;
        }
        if ((i10 & 2) != 0) {
            str = closeReason.f70097b;
        }
        return closeReason.copy(s10, str);
    }

    public final short component1() {
        return this.f70096a;
    }

    @NotNull
    public final String component2() {
        return this.f70097b;
    }

    @NotNull
    public final CloseReason copy(short s10, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new CloseReason(s10, message);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CloseReason)) {
            return false;
        }
        CloseReason closeReason = (CloseReason) obj;
        return this.f70096a == closeReason.f70096a && Intrinsics.areEqual(this.f70097b, closeReason.f70097b);
    }

    public final short getCode() {
        return this.f70096a;
    }

    @Nullable
    public final Codes getKnownReason() {
        return Codes.f70098a.byCode(this.f70096a);
    }

    @NotNull
    public final String getMessage() {
        return this.f70097b;
    }

    public int hashCode() {
        return (Short.hashCode(this.f70096a) * 31) + this.f70097b.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CloseReason(reason=");
        Object knownReason = getKnownReason();
        if (knownReason == null) {
            knownReason = Short.valueOf(this.f70096a);
        }
        sb2.append(knownReason);
        sb2.append(", message=");
        sb2.append(this.f70097b);
        sb2.append(')');
        return sb2.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CloseReason(@NotNull Codes code, @NotNull String message) {
        this(code.getCode(), message);
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(message, "message");
    }
}

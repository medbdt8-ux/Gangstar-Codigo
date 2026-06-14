package io.ktor.utils.io;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class LineEndingMode {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f70045b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f70046c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f70047d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f70048e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f70049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final List f70050g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f70051a;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        /* JADX INFO: renamed from: getAny-f0jXZW8, reason: not valid java name */
        public final int m8159getAnyf0jXZW8() {
            return LineEndingMode.f70049f;
        }

        /* JADX INFO: renamed from: getCR-f0jXZW8, reason: not valid java name */
        public final int m8160getCRf0jXZW8() {
            return LineEndingMode.f70046c;
        }

        /* JADX INFO: renamed from: getCRLF-f0jXZW8, reason: not valid java name */
        public final int m8161getCRLFf0jXZW8() {
            return LineEndingMode.f70048e;
        }

        /* JADX INFO: renamed from: getLF-f0jXZW8, reason: not valid java name */
        public final int m8162getLFf0jXZW8() {
            return LineEndingMode.f70047d;
        }

        private a() {
        }
    }

    static {
        int iA = a(1);
        f70046c = iA;
        int iA2 = a(2);
        f70047d = iA2;
        int iA3 = a(4);
        f70048e = iA3;
        f70049f = a(7);
        f70050g = b0.listOf((Object[]) new LineEndingMode[]{m8151boximpl(iA), m8151boximpl(iA2), m8151boximpl(iA3)});
    }

    private /* synthetic */ LineEndingMode(int i10) {
        this.f70051a = i10;
    }

    private static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ LineEndingMode m8151boximpl(int i10) {
        return new LineEndingMode(i10);
    }

    /* JADX INFO: renamed from: contains-lTjpP64, reason: not valid java name */
    public static final boolean m8152containslTjpP64(int i10, int i11) {
        return (i11 | i10) == i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8153equalsimpl(int i10, Object obj) {
        return (obj instanceof LineEndingMode) && i10 == ((LineEndingMode) obj).m8158unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8154equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8155hashCodeimpl(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: plus-1Ter-O4, reason: not valid java name */
    public static final int m8156plus1TerO4(int i10, int i11) {
        return a(i10 | i11);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8157toStringimpl(int i10) {
        if (m8154equalsimpl0(i10, f70046c)) {
            return "CR";
        }
        if (m8154equalsimpl0(i10, f70047d)) {
            return "LF";
        }
        if (m8154equalsimpl0(i10, f70048e)) {
            return "CRLF";
        }
        List list = f70050g;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (m8152containslTjpP64(i10, ((LineEndingMode) obj).m8158unboximpl())) {
                arrayList.add(obj);
            }
        }
        return arrayList.toString();
    }

    public boolean equals(Object obj) {
        return m8153equalsimpl(this.f70051a, obj);
    }

    public int hashCode() {
        return m8155hashCodeimpl(this.f70051a);
    }

    @NotNull
    public String toString() {
        return m8157toStringimpl(this.f70051a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m8158unboximpl() {
        return this.f70051a;
    }
}

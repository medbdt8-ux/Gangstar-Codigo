package io.ktor.http.cio;

import io.ktor.http.cio.ConnectionOptions;
import io.ktor.http.cio.internals.AsciiCharTree;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class ConnectionOptions {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f69527e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ConnectionOptions f69528f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ConnectionOptions f69529g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ConnectionOptions f69530h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AsciiCharTree f69531i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f69532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f69533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f69534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f69535d;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean c(char c10, int i10) {
            return false;
        }

        private final ConnectionOptions d(CharSequence charSequence) {
            int i10;
            int i11;
            int length = charSequence.length();
            ConnectionOptions keepAlive = null;
            ArrayList arrayList = null;
            int i12 = 0;
            int i13 = 0;
            while (i12 < length) {
                while (true) {
                    char cCharAt = charSequence.charAt(i12);
                    if (cCharAt != ' ' && cCharAt != ',') {
                        i10 = i12;
                        i11 = i10;
                        break;
                    }
                    i12++;
                    if (i12 >= length) {
                        i10 = i12;
                        i11 = i13;
                        break;
                    }
                }
                while (i10 < length) {
                    char cCharAt2 = charSequence.charAt(i10);
                    if (cCharAt2 == ' ' || cCharAt2 == ',') {
                        break;
                    }
                    i10++;
                }
                Pair pair = (Pair) b0.singleOrNull(ConnectionOptions.f69531i.search(charSequence, i11, i10, true, new oc.p() { // from class: io.ktor.http.cio.j
                    @Override // oc.p
                    public final Object invoke(Object obj, Object obj2) {
                        return Boolean.valueOf(ConnectionOptions.a.e(((Character) obj).charValue(), ((Integer) obj2).intValue()));
                    }
                }));
                if (pair == null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(charSequence.subSequence(i11, i10).toString());
                } else if (keepAlive == null) {
                    keepAlive = (ConnectionOptions) pair.getSecond();
                } else {
                    boolean z10 = true;
                    boolean z11 = keepAlive.getClose() || ((ConnectionOptions) pair.getSecond()).getClose();
                    boolean z12 = keepAlive.getKeepAlive() || ((ConnectionOptions) pair.getSecond()).getKeepAlive();
                    if (!keepAlive.getUpgrade() && !((ConnectionOptions) pair.getSecond()).getUpgrade()) {
                        z10 = false;
                    }
                    keepAlive = new ConnectionOptions(z11, z12, z10, b0.emptyList());
                }
                i12 = i10;
                i13 = i11;
            }
            if (keepAlive == null) {
                keepAlive = getKeepAlive();
            }
            return arrayList == null ? keepAlive : new ConnectionOptions(keepAlive.getClose(), keepAlive.getKeepAlive(), keepAlive.getUpgrade(), arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean e(char c10, int i10) {
            return false;
        }

        @NotNull
        public final ConnectionOptions getClose() {
            return ConnectionOptions.f69528f;
        }

        @NotNull
        public final ConnectionOptions getKeepAlive() {
            return ConnectionOptions.f69529g;
        }

        @NotNull
        public final ConnectionOptions getUpgrade() {
            return ConnectionOptions.f69530h;
        }

        @Nullable
        public final ConnectionOptions parse(@Nullable CharSequence charSequence) {
            if (charSequence == null) {
                return null;
            }
            List listSearch$default = AsciiCharTree.search$default(ConnectionOptions.f69531i, charSequence, 0, 0, true, new oc.p() { // from class: io.ktor.http.cio.i
                @Override // oc.p
                public final Object invoke(Object obj, Object obj2) {
                    return Boolean.valueOf(ConnectionOptions.a.c(((Character) obj).charValue(), ((Integer) obj2).intValue()));
                }
            }, 6, null);
            return listSearch$default.size() == 1 ? (ConnectionOptions) ((Pair) listSearch$default.get(0)).getSecond() : d(charSequence);
        }

        private a() {
        }
    }

    static {
        kotlin.jvm.internal.l lVar = null;
        boolean z10 = false;
        List list = null;
        ConnectionOptions connectionOptions = new ConnectionOptions(true, z10, false, list, 14, lVar);
        f69528f = connectionOptions;
        ConnectionOptions connectionOptions2 = new ConnectionOptions(false, true, false, null, 13, null);
        f69529g = connectionOptions2;
        ConnectionOptions connectionOptions3 = new ConnectionOptions(false, z10, true, list, 11, lVar);
        f69530h = connectionOptions3;
        f69531i = AsciiCharTree.f69554b.build(b0.listOf((Object[]) new Pair[]{TuplesKt.to("close", connectionOptions), TuplesKt.to("keep-alive", connectionOptions2), TuplesKt.to("upgrade", connectionOptions3)}), new oc.l() { // from class: io.ktor.http.cio.g
            @Override // oc.l
            public final Object invoke(Object obj) {
                return Integer.valueOf(ConnectionOptions.d((Pair) obj));
            }
        }, new oc.p() { // from class: io.ktor.http.cio.h
            @Override // oc.p
            public final Object invoke(Object obj, Object obj2) {
                return Character.valueOf(ConnectionOptions.e((Pair) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    public ConnectionOptions() {
        this(false, false, false, null, 15, null);
    }

    private final String c() {
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList = new ArrayList(this.f69535d.size() + 3);
        if (this.f69532a) {
            arrayList.add("close");
        }
        if (this.f69533b) {
            arrayList.add("keep-alive");
        }
        if (this.f69534c) {
            arrayList.add("Upgrade");
        }
        if (!this.f69535d.isEmpty()) {
            arrayList.addAll(this.f69535d);
        }
        b0.joinTo(arrayList, sb2, (124 & 2) != 0 ? ", " : null, (124 & 4) != 0 ? "" : null, (124 & 8) == 0 ? null : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : null);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int d(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ((String) it.getFirst()).length();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final char e(Pair t10, int i10) {
        Intrinsics.checkNotNullParameter(t10, "t");
        return ((String) t10.getFirst()).charAt(i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ConnectionOptions.class != obj.getClass()) {
            return false;
        }
        ConnectionOptions connectionOptions = (ConnectionOptions) obj;
        return this.f69532a == connectionOptions.f69532a && this.f69533b == connectionOptions.f69533b && this.f69534c == connectionOptions.f69534c && Intrinsics.areEqual(this.f69535d, connectionOptions.f69535d);
    }

    public final boolean getClose() {
        return this.f69532a;
    }

    @NotNull
    public final List<String> getExtraOptions() {
        return this.f69535d;
    }

    public final boolean getKeepAlive() {
        return this.f69533b;
    }

    public final boolean getUpgrade() {
        return this.f69534c;
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.f69532a) * 31) + Boolean.hashCode(this.f69533b)) * 31) + Boolean.hashCode(this.f69534c)) * 31) + this.f69535d.hashCode();
    }

    @NotNull
    public String toString() {
        if (!this.f69535d.isEmpty()) {
            return c();
        }
        boolean z10 = this.f69532a;
        return (!z10 || this.f69533b || this.f69534c) ? (z10 || !this.f69533b || this.f69534c) ? (!z10 && this.f69533b && this.f69534c) ? "keep-alive, Upgrade" : c() : "keep-alive" : "close";
    }

    public ConnectionOptions(boolean z10, boolean z11, boolean z12, @NotNull List<String> extraOptions) {
        Intrinsics.checkNotNullParameter(extraOptions, "extraOptions");
        this.f69532a = z10;
        this.f69533b = z11;
        this.f69534c = z12;
        this.f69535d = extraOptions;
    }

    public /* synthetic */ ConnectionOptions(boolean z10, boolean z11, boolean z12, List list, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? b0.emptyList() : list);
    }
}

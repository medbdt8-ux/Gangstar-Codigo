package kotlin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class e implements Comparable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f77731f = new a(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f77732g = KotlinVersionCurrentValue.get();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f77735c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f77736e;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        private a() {
        }
    }

    public e(int i10, int i11, int i12) {
        this.f77733a = i10;
        this.f77734b = i11;
        this.f77735c = i12;
        this.f77736e = a(i10, i11, i12);
    }

    private final int a(int i10, int i11, int i12) {
        if (i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256) {
            return (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + '.' + i11 + '.' + i12).toString());
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        e eVar = obj instanceof e ? (e) obj : null;
        return eVar != null && this.f77736e == eVar.f77736e;
    }

    public final int getMajor() {
        return this.f77733a;
    }

    public final int getMinor() {
        return this.f77734b;
    }

    public final int getPatch() {
        return this.f77735c;
    }

    public int hashCode() {
        return this.f77736e;
    }

    public final boolean isAtLeast(int i10, int i11) {
        int i12 = this.f77733a;
        return i12 > i10 || (i12 == i10 && this.f77734b >= i11);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f77733a);
        sb2.append('.');
        sb2.append(this.f77734b);
        sb2.append('.');
        sb2.append(this.f77735c);
        return sb2.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(@NotNull e other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.f77736e - other.f77736e;
    }

    public e(int i10, int i11) {
        this(i10, i11, 0);
    }

    public final boolean isAtLeast(int i10, int i11, int i12) {
        int i13;
        int i14 = this.f77733a;
        return i14 > i10 || (i14 == i10 && ((i13 = this.f77734b) > i11 || (i13 == i11 && this.f77735c >= i12)));
    }
}

package coil.size;

import coil.size.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class Size {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f5812c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Size f5813d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final coil.size.a f5814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final coil.size.a f5815b;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        private a() {
        }
    }

    static {
        a.b bVar = a.b.f5821a;
        f5813d = new Size(bVar, bVar);
    }

    public Size(@NotNull coil.size.a aVar, @NotNull coil.size.a aVar2) {
        this.f5814a = aVar;
        this.f5815b = aVar2;
    }

    public static /* synthetic */ Size copy$default(Size size, coil.size.a aVar, coil.size.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = size.f5814a;
        }
        if ((i10 & 2) != 0) {
            aVar2 = size.f5815b;
        }
        return size.copy(aVar, aVar2);
    }

    @NotNull
    public final coil.size.a component1() {
        return this.f5814a;
    }

    @NotNull
    public final coil.size.a component2() {
        return this.f5815b;
    }

    @NotNull
    public final Size copy(@NotNull coil.size.a aVar, @NotNull coil.size.a aVar2) {
        return new Size(aVar, aVar2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Size)) {
            return false;
        }
        Size size = (Size) obj;
        return Intrinsics.areEqual(this.f5814a, size.f5814a) && Intrinsics.areEqual(this.f5815b, size.f5815b);
    }

    @NotNull
    public final coil.size.a getHeight() {
        return this.f5815b;
    }

    @NotNull
    public final coil.size.a getWidth() {
        return this.f5814a;
    }

    public int hashCode() {
        return (this.f5814a.hashCode() * 31) + this.f5815b.hashCode();
    }

    @NotNull
    public String toString() {
        return "Size(width=" + this.f5814a + ", height=" + this.f5815b + ')';
    }
}

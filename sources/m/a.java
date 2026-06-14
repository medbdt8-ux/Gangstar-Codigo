package m;

import android.graphics.drawable.Drawable;
import coil.decode.DataSource;
import coil.request.ErrorResult;
import coil.request.SuccessResult;
import coil.request.d;
import coil.size.Scale;
import coil.transition.TransitionTarget;
import kotlin.jvm.internal.l;
import m.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TransitionTarget f79860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f79861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f79862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f79863d;

    /* JADX INFO: renamed from: m.a$a, reason: collision with other inner class name */
    public static final class C1083a implements c.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f79864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f79865d;

        /* JADX WARN: Multi-variable type inference failed */
        public C1083a() {
            this(0, 0 == true ? 1 : 0, 3, null);
        }

        @Override // m.c.a
        @NotNull
        public c create(@NotNull TransitionTarget transitionTarget, @NotNull d dVar) {
            return !(dVar instanceof SuccessResult) ? c.a.f79869b.create(transitionTarget, dVar) : ((SuccessResult) dVar).getDataSource() == DataSource.MEMORY_CACHE ? c.a.f79869b.create(transitionTarget, dVar) : new a(transitionTarget, dVar, this.f79864c, this.f79865d);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof C1083a) {
                C1083a c1083a = (C1083a) obj;
                if (this.f79864c == c1083a.f79864c && this.f79865d == c1083a.f79865d) {
                    return true;
                }
            }
            return false;
        }

        public final int getDurationMillis() {
            return this.f79864c;
        }

        public final boolean getPreferExactIntrinsicSize() {
            return this.f79865d;
        }

        public int hashCode() {
            return (this.f79864c * 31) + Boolean.hashCode(this.f79865d);
        }

        public C1083a(int i10) {
            this(i10, false, 2, null);
        }

        public C1083a(int i10, boolean z10) {
            this.f79864c = i10;
            this.f79865d = z10;
            if (i10 <= 0) {
                throw new IllegalArgumentException("durationMillis must be > 0.");
            }
        }

        public /* synthetic */ C1083a(int i10, boolean z10, int i11, l lVar) {
            this((i11 & 1) != 0 ? 100 : i10, (i11 & 2) != 0 ? false : z10);
        }
    }

    public a(@NotNull TransitionTarget transitionTarget, @NotNull d dVar) {
        this(transitionTarget, dVar, 0, false, 12, null);
    }

    public final int getDurationMillis() {
        return this.f79862c;
    }

    public final boolean getPreferExactIntrinsicSize() {
        return this.f79863d;
    }

    @Override // m.c
    public void transition() {
        Drawable drawable = this.f79860a.getDrawable();
        Drawable drawable2 = this.f79861b.getDrawable();
        Scale scale = this.f79861b.getRequest().getScale();
        int i10 = this.f79862c;
        d dVar = this.f79861b;
        h.b bVar = new h.b(drawable, drawable2, scale, i10, ((dVar instanceof SuccessResult) && ((SuccessResult) dVar).isPlaceholderCached()) ? false : true, this.f79863d);
        d dVar2 = this.f79861b;
        if (dVar2 instanceof SuccessResult) {
            this.f79860a.onSuccess(bVar);
        } else if (dVar2 instanceof ErrorResult) {
            this.f79860a.onError(bVar);
        }
    }

    public a(@NotNull TransitionTarget transitionTarget, @NotNull d dVar, int i10) {
        this(transitionTarget, dVar, i10, false, 8, null);
    }

    public a(@NotNull TransitionTarget transitionTarget, @NotNull d dVar, int i10, boolean z10) {
        this.f79860a = transitionTarget;
        this.f79861b = dVar;
        this.f79862c = i10;
        this.f79863d = z10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    public /* synthetic */ a(TransitionTarget transitionTarget, d dVar, int i10, boolean z10, int i11, l lVar) {
        this(transitionTarget, dVar, (i11 & 4) != 0 ? 100 : i10, (i11 & 8) != 0 ? false : z10);
    }
}

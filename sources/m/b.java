package m;

import coil.request.ErrorResult;
import coil.request.SuccessResult;
import coil.request.d;
import coil.transition.TransitionTarget;
import m.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TransitionTarget f79866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f79867b;

    public static final class a implements c.a {
        @Override // m.c.a
        @NotNull
        public c create(@NotNull TransitionTarget transitionTarget, @NotNull d dVar) {
            return new b(transitionTarget, dVar);
        }

        public boolean equals(@Nullable Object obj) {
            return obj instanceof a;
        }

        public int hashCode() {
            return a.class.hashCode();
        }
    }

    public b(@NotNull TransitionTarget transitionTarget, @NotNull d dVar) {
        this.f79866a = transitionTarget;
        this.f79867b = dVar;
    }

    @Override // m.c
    public void transition() {
        d dVar = this.f79867b;
        if (dVar instanceof SuccessResult) {
            this.f79866a.onSuccess(((SuccessResult) dVar).getDrawable());
        } else if (dVar instanceof ErrorResult) {
            this.f79866a.onError(dVar.getDrawable());
        }
    }
}

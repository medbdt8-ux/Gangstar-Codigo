package m;

import androidx.annotation.MainThread;
import coil.request.d;
import coil.transition.TransitionTarget;
import m.b;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface c {

    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1084a f79868a = C1084a.f79870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f79869b = new b.a();

        /* JADX INFO: renamed from: m.c$a$a, reason: collision with other inner class name */
        public static final class C1084a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            static final /* synthetic */ C1084a f79870a = new C1084a();

            private C1084a() {
            }
        }

        @NotNull
        c create(@NotNull TransitionTarget transitionTarget, @NotNull d dVar);
    }

    @MainThread
    void transition();
}

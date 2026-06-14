package f0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f54661a = new ArrayList();

    /* JADX INFO: renamed from: f0.a$a, reason: collision with other inner class name */
    private static final class C0770a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f54662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s.a f54663b;

        C0770a(Class cls, s.a aVar) {
            this.f54662a = cls;
            this.f54663b = aVar;
        }

        boolean a(Class cls) {
            return this.f54662a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void append(@NonNull Class<T> cls, @NonNull s.a aVar) {
        this.f54661a.add(new C0770a(cls, aVar));
    }

    @Nullable
    public synchronized <T> s.a getEncoder(@NonNull Class<T> cls) {
        for (C0770a c0770a : this.f54661a) {
            if (c0770a.a(cls)) {
                return c0770a.f54663b;
            }
        }
        return null;
    }

    public synchronized <T> void prepend(@NonNull Class<T> cls, @NonNull s.a aVar) {
        this.f54661a.add(0, new C0770a(cls, aVar));
    }
}

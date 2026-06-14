package f0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f54675a = new ArrayList();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f54676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s.f f54677b;

        a(Class cls, s.f fVar) {
            this.f54676a = cls;
            this.f54677b = fVar;
        }

        boolean a(Class cls) {
            return this.f54676a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void append(@NonNull Class<Z> cls, @NonNull s.f fVar) {
        this.f54675a.add(new a(cls, fVar));
    }

    @Nullable
    public synchronized <Z> s.f get(@NonNull Class<Z> cls) {
        int size = this.f54675a.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) this.f54675a.get(i10);
            if (aVar.a(cls)) {
                return aVar.f54677b;
            }
        }
        return null;
    }

    public synchronized <Z> void prepend(@NonNull Class<Z> cls, @NonNull s.f fVar) {
        this.f54675a.add(0, new a(cls, fVar));
    }
}

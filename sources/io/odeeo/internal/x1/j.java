package io.odeeo.internal.x1;

import io.odeeo.internal.q2.r;
import io.odeeo.internal.v1.a;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public abstract class j<V, P> extends io.odeeo.internal.d2.a<V, io.odeeo.internal.v1.a, P> {
    public j() {
        super(Dispatchers.getIO());
    }

    @NotNull
    public final io.odeeo.internal.c.c<V, io.odeeo.internal.v1.a> a(@NotNull String serviceName, @NotNull io.odeeo.internal.c.c<r<V>, ? extends Throwable> result) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(result, "result");
        if (!(result instanceof io.odeeo.internal.c.b)) {
            if (!(result instanceof io.odeeo.internal.c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus("Error while fetching ", serviceName));
            return new io.odeeo.internal.c.a(new a.C1025a((Throwable) ((io.odeeo.internal.c.a) result).getError()));
        }
        io.odeeo.internal.c.b bVar = (io.odeeo.internal.c.b) result;
        if (((r) bVar.getValue()).code() != 200) {
            io.odeeo.internal.w1.b.f76269a.d("Code " + ((r) bVar.getValue()).code() + " while fetching " + serviceName);
            return new io.odeeo.internal.c.a(new a.b(((r) bVar.getValue()).code(), ((r) bVar.getValue()).errorBody()));
        }
        Object objBody = ((r) bVar.getValue()).body();
        if (objBody == null) {
            io.odeeo.internal.w1.b.f76269a.d(Intrinsics.stringPlus(serviceName, " is null"));
            return new io.odeeo.internal.c.a(new a.b(500, null));
        }
        io.odeeo.internal.w1.b.f76269a.d("Successfully fetched " + serviceName + ": " + objBody);
        return new io.odeeo.internal.c.b(objBody);
    }
}

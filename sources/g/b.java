package g;

import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f54812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f54813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f54814c;

    public b(@NotNull Object obj, @NotNull String encodedResult, @NotNull List<String> serviceNames) {
        Intrinsics.checkNotNullParameter(encodedResult, "encodedResult");
        Intrinsics.checkNotNullParameter(serviceNames, "serviceNames");
        this.f54812a = obj;
        this.f54813b = encodedResult;
        this.f54814c = b0.toList(serviceNames);
    }

    @NotNull
    public final String getEncodedResult() {
        return this.f54813b;
    }

    @NotNull
    /* JADX INFO: renamed from: getResult-d1pmJ48, reason: not valid java name */
    public final Object m7944getResultd1pmJ48() {
        return this.f54812a;
    }

    @NotNull
    public final List<String> getServiceNames() {
        return this.f54814c;
    }
}

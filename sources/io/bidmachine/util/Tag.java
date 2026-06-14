package io.bidmachine.util;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class Tag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f64813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.f f64814b;

    public Tag(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f64813a = name;
        this.f64814b = kotlin.g.lazy(new oc.a() { // from class: io.bidmachine.util.Tag$tag$2
            {
                super(0);
            }

            @Override // oc.a
            @NotNull
            public final String invoke() {
                return this.this$0.f64813a + " @" + UtilsKt.createHexHashCode(this.this$0);
            }
        });
    }

    private final String a() {
        return (String) this.f64814b.getValue();
    }

    @NotNull
    public String toString() {
        return a();
    }
}

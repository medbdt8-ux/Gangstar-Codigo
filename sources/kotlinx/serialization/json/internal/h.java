package kotlinx.serialization.json.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class h extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f79567c = new h();

    private h() {
    }

    public final void release(@NotNull byte[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        a(array);
    }

    @NotNull
    public final byte[] take() {
        return super.b(512);
    }
}

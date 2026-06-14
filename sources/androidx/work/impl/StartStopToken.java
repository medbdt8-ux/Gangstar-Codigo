package androidx.work.impl;

import androidx.work.impl.model.WorkGenerationalId;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class StartStopToken {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @NotNull
    private final WorkGenerationalId f4546id;

    public StartStopToken(@NotNull WorkGenerationalId id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        this.f4546id = id2;
    }

    @NotNull
    public final WorkGenerationalId getId() {
        return this.f4546id;
    }
}

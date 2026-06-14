package app.cash.zipline.internal.bridge;

import kotlin.Result;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Result f4860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CancelCallback f4861b;

    /* JADX WARN: Multi-variable type inference failed */
    public x() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Nullable
    public final CancelCallback getCallback() {
        return this.f4861b;
    }

    @Nullable
    /* JADX INFO: renamed from: getResult-xLWZpok, reason: not valid java name */
    public final Result<Object> m4397getResultxLWZpok() {
        return this.f4860a;
    }

    public x(@Nullable Result<Object> result, @Nullable CancelCallback cancelCallback) {
        this.f4860a = result;
        this.f4861b = cancelCallback;
        if ((cancelCallback != null) == (result != null)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public /* synthetic */ x(Result result, CancelCallback cancelCallback, int i10, kotlin.jvm.internal.l lVar) {
        this((i10 & 1) != 0 ? null : result, (i10 & 2) != 0 ? null : cancelCallback);
    }
}

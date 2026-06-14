package aa;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f3417a;

    public o(@NonNull k kVar) {
        this.f3417a = kVar;
    }

    @NonNull
    public k getMediationParams() {
        return this.f3417a;
    }

    public abstract boolean isValid(@NonNull c cVar);
}

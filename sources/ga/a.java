package ga;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes9.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f54860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile Object f54861b;

    public a(@NonNull b bVar) {
        this.f54860a = bVar;
    }

    @Override // ga.b
    @NonNull
    public Object get() {
        Object obj = this.f54861b;
        if (obj != null) {
            return obj;
        }
        Object obj2 = this.f54860a.get();
        this.f54861b = obj2;
        return obj2;
    }
}

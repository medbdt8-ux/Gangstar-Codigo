package io.odeeo.internal.o2;

import androidx.annotation.NonNull;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public class c extends IOException {
    private static final long serialVersionUID = 13038402904505L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final b f73617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f73618b;

    public c(int i10, String str) {
        this.f73617a = b.a(i10);
        this.f73618b = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        if (this.f73618b == null) {
            return this.f73617a.b();
        }
        return this.f73617a.b() + ": " + this.f73618b;
    }
}

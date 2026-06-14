package dagger.hilt.android.internal.managers;

import androidx.annotation.NonNull;
import dagger.hilt.android.internal.ThreadUtil;
import java.util.HashSet;
import java.util.Set;
import o6.a;

/* JADX INFO: loaded from: classes8.dex */
final class a implements o6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f54345a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f54346b = false;

    a() {
    }

    private void a() {
        if (this.f54346b) {
            throw new IllegalStateException("There was a race between the call to add/remove an OnClearedListener and onCleared(). This can happen when posting to the Main thread from a background thread, which is not supported.");
        }
    }

    @Override // o6.a
    public void addOnClearedListener(@NonNull a.InterfaceC1095a interfaceC1095a) {
        ThreadUtil.ensureMainThread();
        a();
        this.f54345a.add(interfaceC1095a);
    }

    @Override // o6.a
    public void removeOnClearedListener(@NonNull a.InterfaceC1095a interfaceC1095a) {
        ThreadUtil.ensureMainThread();
        a();
        this.f54345a.remove(interfaceC1095a);
    }
}

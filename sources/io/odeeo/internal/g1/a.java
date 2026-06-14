package io.odeeo.internal.g1;

import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f72168a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f72169b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final AtomicBoolean f72170c = new AtomicBoolean(false);

    public void initialize() {
        f72169b.set(true);
    }

    public boolean isInitialized() {
        return f72169b.get();
    }

    public boolean isInitializedOrLock() {
        return f72169b.get() || f72170c.get();
    }

    public void lockInit() {
        f72170c.set(true);
    }

    public void unlockInit() {
        f72170c.set(false);
    }
}

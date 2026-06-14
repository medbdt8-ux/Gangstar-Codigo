package e4;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f54459b = new AtomicInteger(1);

    public a(String str) {
        this.f54458a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@NotNull Runnable runnable) {
        return new Thread(runnable, "HS-" + this.f54458a + "-t-" + this.f54459b.getAndIncrement());
    }
}

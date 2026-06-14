package io.didomi.sdk;

import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final l1 f66453a = new l1();

    private l1() {
    }

    @NotNull
    public final CoroutineDispatcher a() {
        return Dispatchers.getIO();
    }

    @NotNull
    public final CoroutineDispatcher b() {
        return Dispatchers.getMain();
    }
}

package app.cash.zipline;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface ZiplineService extends AutoCloseable {

    public static final class DefaultImpls {
        public static void close(@NotNull ZiplineService ziplineService) {
        }
    }

    @Override // java.lang.AutoCloseable
    void close();
}

package app.cash.zipline.internal.bridge;

import app.cash.zipline.ZiplineService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface FlowZiplineCollector extends ZiplineService {

    public static final class DefaultImpls {
        public static <T> void close(@NotNull FlowZiplineCollector flowZiplineCollector) {
            ZiplineService.DefaultImpls.close(flowZiplineCollector);
        }
    }

    @Override // app.cash.zipline.ZiplineService, java.lang.AutoCloseable
    /* synthetic */ void close();

    @Nullable
    Object emit(Object obj, @NotNull jc.c<? super kotlin.m> cVar);
}

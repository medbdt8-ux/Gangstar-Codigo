package app.cash.zipline.internal.bridge;

import app.cash.zipline.internal.bridge.FlowZiplineService;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface StateFlowZiplineService extends FlowZiplineService {

    public static final class DefaultImpls {
        public static <T> void close(@NotNull StateFlowZiplineService stateFlowZiplineService) {
            FlowZiplineService.DefaultImpls.close(stateFlowZiplineService);
        }
    }

    @Override // app.cash.zipline.internal.bridge.FlowZiplineService, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
    /* synthetic */ void close();

    @Override // app.cash.zipline.internal.bridge.FlowZiplineService
    @Nullable
    /* synthetic */ Object collect(@NotNull FlowZiplineCollector flowZiplineCollector, @NotNull jc.c cVar);

    Object getValue();
}

package app.cash.zipline.internal;

import app.cash.zipline.ZiplineService;
import app.cash.zipline.internal.EndpointService;
import app.cash.zipline.internal.bridge.SerializableZiplineServiceType;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface HostService extends EndpointService, ZiplineService {

    public static final class DefaultImpls {
        public static void close(@NotNull HostService hostService) {
            EndpointService.DefaultImpls.close(hostService);
        }
    }

    void clearTimeout(int i10);

    @Override // app.cash.zipline.internal.EndpointService, app.cash.zipline.ZiplineService, java.lang.AutoCloseable
    /* synthetic */ void close();

    @Override // app.cash.zipline.internal.EndpointService
    @NotNull
    /* synthetic */ Set getServiceNames();

    void log(@NotNull String str, @NotNull String str2, @Nullable Throwable th);

    void serviceLeaked(@NotNull String str);

    @Override // app.cash.zipline.internal.EndpointService
    @Nullable
    /* synthetic */ SerializableZiplineServiceType serviceType(@NotNull String str);

    void setTimeout(int i10, int i11);
}

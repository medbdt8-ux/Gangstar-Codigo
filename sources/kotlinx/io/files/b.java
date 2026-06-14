package kotlinx.io.files;

import ad.c;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
final class b implements a {
    @Override // kotlinx.io.files.a
    public void move(@NotNull c source, @NotNull c destination) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (!source.getFile$kotlinx_io_core().exists()) {
            throw new FileNotFoundException("Source file does not exist: " + source.getFile$kotlinx_io_core());
        }
        try {
            Files.move(source.getFile$kotlinx_io_core().toPath(), destination.getFile$kotlinx_io_core().toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (Throwable th) {
            if (!(th instanceof IOException)) {
                throw new IOException("Move failed", th);
            }
            throw th;
        }
    }
}

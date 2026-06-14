package io.ktor.network.selector;

import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class SelectorManagerSupportKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Void a() throws IOException {
        throw new IOException("Selectable is already closed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void b(int i10, int i11) {
        throw new IllegalStateException(("Selectable is invalid state: " + i10 + ", " + i11).toString());
    }
}

package coil.util;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: coil.util.-Logs, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class Logs {
    public static final void log(@NotNull g gVar, @NotNull String str, int i10, @NotNull oc.a aVar) {
        if (gVar.getLevel() <= i10) {
            gVar.a(str, i10, (String) aVar.invoke(), null);
        }
    }

    public static final void log(@NotNull g gVar, @NotNull String str, @NotNull Throwable th) {
        if (gVar.getLevel() <= 6) {
            gVar.a(str, 6, null, th);
        }
    }
}

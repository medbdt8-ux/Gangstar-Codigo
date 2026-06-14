package androidx.room.migration;

import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class MigrationKt {
    @NotNull
    public static final Migration Migration(int i10, int i11, @NotNull l lVar) {
        return new MigrationImpl(i10, i11, lVar);
    }
}

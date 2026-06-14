package androidx.room.migration;

import androidx.sqlite.db.SupportSQLiteDatabase;
import oc.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class MigrationImpl extends Migration {

    @NotNull
    private final l migrateCallback;

    public MigrationImpl(int i10, int i11, @NotNull l lVar) {
        super(i10, i11);
        this.migrateCallback = lVar;
    }

    @NotNull
    public final l getMigrateCallback() {
        return this.migrateCallback;
    }

    @Override // androidx.room.migration.Migration
    public void migrate(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
        this.migrateCallback.invoke(supportSQLiteDatabase);
    }
}

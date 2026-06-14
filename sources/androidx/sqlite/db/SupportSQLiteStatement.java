package androidx.sqlite.db;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface SupportSQLiteStatement extends SupportSQLiteProgram {
    void execute();

    long executeInsert();

    int executeUpdateDelete();

    long simpleQueryForLong();

    @Nullable
    String simpleQueryForString();
}

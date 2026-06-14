package kotlin.io.path;

import java.nio.file.FileSystemLoopException;

/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class a0 {
    public static /* synthetic */ FileSystemLoopException a(String str) {
        return new FileSystemLoopException(str);
    }
}

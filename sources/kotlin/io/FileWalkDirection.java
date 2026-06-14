package kotlin.io;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class FileWalkDirection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final FileWalkDirection f77771a = new FileWalkDirection("TOP_DOWN", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final FileWalkDirection f77772b = new FileWalkDirection("BOTTOM_UP", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ FileWalkDirection[] f77773c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kc.a f77774e;

    static {
        FileWalkDirection[] fileWalkDirectionArrD = d();
        f77773c = fileWalkDirectionArrD;
        f77774e = EnumEntriesKt.enumEntries(fileWalkDirectionArrD);
    }

    private FileWalkDirection(String str, int i10) {
    }

    private static final /* synthetic */ FileWalkDirection[] d() {
        return new FileWalkDirection[]{f77771a, f77772b};
    }

    @NotNull
    public static kc.a getEntries() {
        return f77774e;
    }

    public static FileWalkDirection valueOf(String str) {
        return (FileWalkDirection) Enum.valueOf(FileWalkDirection.class, str);
    }

    public static FileWalkDirection[] values() {
        return (FileWalkDirection[]) f77773c.clone();
    }
}

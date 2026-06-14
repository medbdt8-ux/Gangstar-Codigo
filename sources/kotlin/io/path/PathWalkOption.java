package kotlin.io.path;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class PathWalkOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PathWalkOption f77842a = new PathWalkOption("INCLUDE_DIRECTORIES", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PathWalkOption f77843b = new PathWalkOption("BREADTH_FIRST", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final PathWalkOption f77844c = new PathWalkOption("FOLLOW_LINKS", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ PathWalkOption[] f77845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f77846f;

    static {
        PathWalkOption[] pathWalkOptionArrD = d();
        f77845e = pathWalkOptionArrD;
        f77846f = EnumEntriesKt.enumEntries(pathWalkOptionArrD);
    }

    private PathWalkOption(String str, int i10) {
    }

    private static final /* synthetic */ PathWalkOption[] d() {
        return new PathWalkOption[]{f77842a, f77843b, f77844c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f77846f;
    }

    public static PathWalkOption valueOf(String str) {
        return (PathWalkOption) Enum.valueOf(PathWalkOption.class, str);
    }

    public static PathWalkOption[] values() {
        return (PathWalkOption[]) f77845e.clone();
    }
}

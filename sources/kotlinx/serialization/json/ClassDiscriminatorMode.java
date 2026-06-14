package kotlinx.serialization.json;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class ClassDiscriminatorMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ClassDiscriminatorMode f79439a = new ClassDiscriminatorMode("NONE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ClassDiscriminatorMode f79440b = new ClassDiscriminatorMode("ALL_JSON_OBJECTS", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ClassDiscriminatorMode f79441c = new ClassDiscriminatorMode("POLYMORPHIC", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ ClassDiscriminatorMode[] f79442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f79443f;

    static {
        ClassDiscriminatorMode[] classDiscriminatorModeArrD = d();
        f79442e = classDiscriminatorModeArrD;
        f79443f = EnumEntriesKt.enumEntries(classDiscriminatorModeArrD);
    }

    private ClassDiscriminatorMode(String str, int i10) {
    }

    private static final /* synthetic */ ClassDiscriminatorMode[] d() {
        return new ClassDiscriminatorMode[]{f79439a, f79440b, f79441c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f79443f;
    }

    public static ClassDiscriminatorMode valueOf(String str) {
        return (ClassDiscriminatorMode) Enum.valueOf(ClassDiscriminatorMode.class, str);
    }

    public static ClassDiscriminatorMode[] values() {
        return (ClassDiscriminatorMode[]) f79442e.clone();
    }
}

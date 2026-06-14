package io.ktor.client.plugins.cache;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class ValidateStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ValidateStatus f68885a = new ValidateStatus("ShouldValidate", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ValidateStatus f68886b = new ValidateStatus("ShouldNotValidate", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ValidateStatus f68887c = new ValidateStatus("ShouldWarn", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ ValidateStatus[] f68888e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f68889f;

    static {
        ValidateStatus[] validateStatusArrD = d();
        f68888e = validateStatusArrD;
        f68889f = EnumEntriesKt.enumEntries(validateStatusArrD);
    }

    private ValidateStatus(String str, int i10) {
    }

    private static final /* synthetic */ ValidateStatus[] d() {
        return new ValidateStatus[]{f68885a, f68886b, f68887c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f68889f;
    }

    public static ValidateStatus valueOf(String str) {
        return (ValidateStatus) Enum.valueOf(ValidateStatus.class, str);
    }

    public static ValidateStatus[] values() {
        return (ValidateStatus[]) f68888e.clone();
    }
}

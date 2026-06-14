package kotlin.io;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class OnErrorAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final OnErrorAction f77780a = new OnErrorAction("SKIP", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final OnErrorAction f77781b = new OnErrorAction("TERMINATE", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ OnErrorAction[] f77782c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kc.a f77783e;

    static {
        OnErrorAction[] onErrorActionArrD = d();
        f77782c = onErrorActionArrD;
        f77783e = EnumEntriesKt.enumEntries(onErrorActionArrD);
    }

    private OnErrorAction(String str, int i10) {
    }

    private static final /* synthetic */ OnErrorAction[] d() {
        return new OnErrorAction[]{f77780a, f77781b};
    }

    @NotNull
    public static kc.a getEntries() {
        return f77783e;
    }

    public static OnErrorAction valueOf(String str) {
        return (OnErrorAction) Enum.valueOf(OnErrorAction.class, str);
    }

    public static OnErrorAction[] values() {
        return (OnErrorAction[]) f77782c.clone();
    }
}

package io.didomi.sdk;

import android.widget.Button;
import android.widget.Switch;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f65290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f65291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final /* synthetic */ b[] f65292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ kc.a f65293e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final CharSequence f65294a;

    static {
        String name = Button.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        f65290b = new b("BUTTON", 0, name);
        String name2 = Switch.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        f65291c = new b("SWITCH", 1, name2);
        b[] bVarArrA = a();
        f65292d = bVarArrA;
        f65293e = EnumEntriesKt.enumEntries(bVarArrA);
    }

    private b(String str, int i10, CharSequence charSequence) {
        this.f65294a = charSequence;
    }

    private static final /* synthetic */ b[] a() {
        return new b[]{f65290b, f65291c};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f65292d.clone();
    }

    @NotNull
    public final CharSequence b() {
        return this.f65294a;
    }
}

package na;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f80057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f80058b;

    public m0(@NotNull String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f80057a = source;
    }

    public final boolean accept(@NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        boolean zTest = test(predicate);
        if (zTest) {
            this.f80058b++;
        }
        return zTest;
    }

    public final boolean acceptWhile(@NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (!test(predicate)) {
            return false;
        }
        while (test(predicate)) {
            this.f80058b++;
        }
        return true;
    }

    @NotNull
    public final String capture(@NotNull oc.l block) {
        Intrinsics.checkNotNullParameter(block, "block");
        int index = getIndex();
        block.invoke(this);
        String strSubstring = getSource().substring(index, getIndex());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean getHasRemaining() {
        return this.f80058b < this.f80057a.length();
    }

    public final int getIndex() {
        return this.f80058b;
    }

    @NotNull
    public final String getSource() {
        return this.f80057a;
    }

    public final void setIndex(int i10) {
        this.f80058b = i10;
    }

    public final boolean test(@NotNull oc.l predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return this.f80058b < this.f80057a.length() && ((Boolean) predicate.invoke(Character.valueOf(this.f80057a.charAt(this.f80058b)))).booleanValue();
    }
}

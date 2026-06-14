package io.didomi.sdk;

import android.text.Spanned;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class f9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final List<a> f65722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final Spanned f65723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final String f65724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f65725d;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f65726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final List<Integer> f65727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f65728c;

        public a(int i10, @NotNull List<Integer> spaceIndexes, int i11) {
            Intrinsics.checkNotNullParameter(spaceIndexes, "spaceIndexes");
            this.f65726a = i10;
            this.f65727b = spaceIndexes;
            this.f65728c = i11;
        }

        public final int a() {
            return this.f65728c;
        }

        public final int b() {
            return this.f65726a;
        }

        @NotNull
        public final List<Integer> c() {
            return this.f65727b;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f65726a == aVar.f65726a && Intrinsics.areEqual(this.f65727b, aVar.f65727b) && this.f65728c == aVar.f65728c;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.f65726a) * 31) + this.f65727b.hashCode()) * 31) + Integer.hashCode(this.f65728c);
        }

        @NotNull
        public String toString() {
            return "LineInfo(lineIndex=" + this.f65726a + ", spaceIndexes=" + this.f65727b + ", boldCharactersCount=" + this.f65728c + ")";
        }
    }

    public f9(@NotNull List<a> lineInfoList, @NotNull Spanned originalContent, @NotNull String shrunkContent, boolean z10) {
        Intrinsics.checkNotNullParameter(lineInfoList, "lineInfoList");
        Intrinsics.checkNotNullParameter(originalContent, "originalContent");
        Intrinsics.checkNotNullParameter(shrunkContent, "shrunkContent");
        this.f65722a = lineInfoList;
        this.f65723b = originalContent;
        this.f65724c = shrunkContent;
        this.f65725d = z10;
    }

    @NotNull
    public final List<a> a() {
        return this.f65722a;
    }

    @NotNull
    public final Spanned b() {
        return this.f65723b;
    }

    @NotNull
    public final String c() {
        return this.f65724c;
    }

    public final boolean d() {
        return this.f65725d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f9)) {
            return false;
        }
        f9 f9Var = (f9) obj;
        return Intrinsics.areEqual(this.f65722a, f9Var.f65722a) && Intrinsics.areEqual(this.f65723b, f9Var.f65723b) && Intrinsics.areEqual(this.f65724c, f9Var.f65724c) && this.f65725d == f9Var.f65725d;
    }

    public int hashCode() {
        return (((((this.f65722a.hashCode() * 31) + this.f65723b.hashCode()) * 31) + this.f65724c.hashCode()) * 31) + Boolean.hashCode(this.f65725d);
    }

    @NotNull
    public String toString() {
        List<a> list = this.f65722a;
        Spanned spanned = this.f65723b;
        return "JustificationParameters(lineInfoList=" + list + ", originalContent=" + ((Object) spanned) + ", shrunkContent=" + this.f65724c + ", isFontFamilyCustomized=" + this.f65725d + ")";
    }
}

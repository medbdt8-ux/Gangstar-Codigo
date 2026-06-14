package androidx.collection;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class FloatListKt {

    @NotNull
    private static final FloatList EmptyFloatList = new MutableFloatList(0);

    @NotNull
    public static final FloatList emptyFloatList() {
        return EmptyFloatList;
    }

    @NotNull
    public static final FloatList floatListOf() {
        return EmptyFloatList;
    }

    @NotNull
    public static final MutableFloatList mutableFloatListOf() {
        return new MutableFloatList(0, 1, null);
    }

    @NotNull
    public static final FloatList floatListOf(float f10) {
        return mutableFloatListOf(f10);
    }

    @NotNull
    public static final MutableFloatList mutableFloatListOf(float f10) {
        MutableFloatList mutableFloatList = new MutableFloatList(1);
        mutableFloatList.add(f10);
        return mutableFloatList;
    }

    @NotNull
    public static final FloatList floatListOf(float f10, float f11) {
        return mutableFloatListOf(f10, f11);
    }

    @NotNull
    public static final FloatList floatListOf(float f10, float f11, float f12) {
        return mutableFloatListOf(f10, f11, f12);
    }

    @NotNull
    public static final MutableFloatList mutableFloatListOf(float f10, float f11) {
        MutableFloatList mutableFloatList = new MutableFloatList(2);
        mutableFloatList.add(f10);
        mutableFloatList.add(f11);
        return mutableFloatList;
    }

    @NotNull
    public static final FloatList floatListOf(@NotNull float... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        MutableFloatList mutableFloatList = new MutableFloatList(elements.length);
        mutableFloatList.plusAssign(elements);
        return mutableFloatList;
    }

    @NotNull
    public static final MutableFloatList mutableFloatListOf(float f10, float f11, float f12) {
        MutableFloatList mutableFloatList = new MutableFloatList(3);
        mutableFloatList.add(f10);
        mutableFloatList.add(f11);
        mutableFloatList.add(f12);
        return mutableFloatList;
    }

    @NotNull
    public static final MutableFloatList mutableFloatListOf(@NotNull float... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        MutableFloatList mutableFloatList = new MutableFloatList(elements.length);
        mutableFloatList.plusAssign(elements);
        return mutableFloatList;
    }
}

package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.w4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public enum EnumC3768w4 {
    IADS("iads"),
    UADS("uads"),
    SHARED("shared"),
    NONE("none");


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f39723b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final String f39729a;

    /* JADX INFO: renamed from: com.ironsource.w4$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final EnumC3768w4 a(@Nullable String str) {
            EnumC3768w4 enumC3768w4;
            EnumC3768w4[] enumC3768w4ArrValues = EnumC3768w4.values();
            int length = enumC3768w4ArrValues.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    enumC3768w4 = null;
                    break;
                }
                enumC3768w4 = enumC3768w4ArrValues[i10];
                if (Intrinsics.areEqual(enumC3768w4.b(), str)) {
                    break;
                }
                i10++;
            }
            return enumC3768w4 == null ? EnumC3768w4.NONE : enumC3768w4;
        }

        private a() {
        }
    }

    EnumC3768w4(String str) {
        this.f39729a = str;
    }

    @NotNull
    public final String b() {
        return this.f39729a;
    }

    @NotNull
    public static final EnumC3768w4 a(@Nullable String str) {
        return f39723b.a(str);
    }
}

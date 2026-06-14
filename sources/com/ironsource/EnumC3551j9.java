package com.ironsource;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.j9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public enum EnumC3551j9 {
    APP_ACTIVITY(0),
    DIRECT_INTENT(1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f37444b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37448a;

    /* JADX INFO: renamed from: com.ironsource.j9$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final EnumC3551j9 a(int i10) {
            EnumC3551j9 enumC3551j9;
            EnumC3551j9[] enumC3551j9ArrValues = EnumC3551j9.values();
            int length = enumC3551j9ArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    enumC3551j9 = null;
                    break;
                }
                enumC3551j9 = enumC3551j9ArrValues[i11];
                if (enumC3551j9.b() == i10) {
                    break;
                }
                i11++;
            }
            return enumC3551j9 == null ? EnumC3551j9.APP_ACTIVITY : enumC3551j9;
        }

        private a() {
        }
    }

    EnumC3551j9(int i10) {
        this.f37448a = i10;
    }

    public final int b() {
        return this.f37448a;
    }
}

package com.ironsource;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public enum EnumC3396a7 {
    SendEvent(0),
    NativeController(1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f36334b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36338a;

    /* JADX INFO: renamed from: com.ironsource.a7$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final EnumC3396a7 a(int i10) {
            EnumC3396a7 enumC3396a7;
            EnumC3396a7[] enumC3396a7ArrValues = EnumC3396a7.values();
            int length = enumC3396a7ArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    enumC3396a7 = null;
                    break;
                }
                enumC3396a7 = enumC3396a7ArrValues[i11];
                if (enumC3396a7.b() == i10) {
                    break;
                }
                i11++;
            }
            return enumC3396a7 == null ? EnumC3396a7.SendEvent : enumC3396a7;
        }

        private a() {
        }
    }

    EnumC3396a7(int i10) {
        this.f36338a = i10;
    }

    public final int b() {
        return this.f36338a;
    }
}

package com.ironsource;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.m9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public enum EnumC3602m9 {
    NonBidder(1),
    Bidder(2),
    NotSupported(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final a f37756b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37761a;

    /* JADX INFO: renamed from: com.ironsource.m9$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }

        @NotNull
        public final EnumC3602m9 a(int i10) {
            EnumC3602m9 enumC3602m9;
            EnumC3602m9[] enumC3602m9ArrValues = EnumC3602m9.values();
            int length = enumC3602m9ArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    enumC3602m9 = null;
                    break;
                }
                enumC3602m9 = enumC3602m9ArrValues[i11];
                if (enumC3602m9.f37761a == i10) {
                    break;
                }
                i11++;
            }
            return enumC3602m9 == null ? EnumC3602m9.NotSupported : enumC3602m9;
        }

        private a() {
        }
    }

    EnumC3602m9(int i10) {
        this.f37761a = i10;
    }

    public final int b() {
        return this.f37761a;
    }

    public final boolean b(@NotNull EnumC3602m9 instanceType) {
        Intrinsics.checkNotNullParameter(instanceType, "instanceType");
        return instanceType.b() == this.f37761a;
    }
}

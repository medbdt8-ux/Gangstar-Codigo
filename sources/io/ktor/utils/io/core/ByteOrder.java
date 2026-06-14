package io.ktor.utils.io.core;

import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class ByteOrder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f70060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ByteOrder f70061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ByteOrder f70062c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteOrder f70063e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ ByteOrder[] f70064f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ kc.a f70065g;

    @NotNull
    private final java.nio.ByteOrder nioOrder;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final ByteOrder nativeOrder() {
            return ByteOrder.f70061b;
        }

        @NotNull
        public final ByteOrder of(@NotNull java.nio.ByteOrder nioOrder) {
            Intrinsics.checkNotNullParameter(nioOrder, "nioOrder");
            return ByteOrderJVMKt.a(nioOrder);
        }

        private a() {
        }
    }

    static {
        java.nio.ByteOrder BIG_ENDIAN = java.nio.ByteOrder.BIG_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(BIG_ENDIAN, "BIG_ENDIAN");
        f70062c = new ByteOrder("BIG_ENDIAN", 0, BIG_ENDIAN);
        java.nio.ByteOrder LITTLE_ENDIAN = java.nio.ByteOrder.LITTLE_ENDIAN;
        Intrinsics.checkNotNullExpressionValue(LITTLE_ENDIAN, "LITTLE_ENDIAN");
        f70063e = new ByteOrder("LITTLE_ENDIAN", 1, LITTLE_ENDIAN);
        ByteOrder[] byteOrderArrD = d();
        f70064f = byteOrderArrD;
        f70065g = EnumEntriesKt.enumEntries(byteOrderArrD);
        f70060a = new a(null);
        java.nio.ByteOrder byteOrderNativeOrder = java.nio.ByteOrder.nativeOrder();
        Intrinsics.checkNotNullExpressionValue(byteOrderNativeOrder, "nativeOrder(...)");
        f70061b = ByteOrderJVMKt.a(byteOrderNativeOrder);
    }

    private ByteOrder(String str, int i10, java.nio.ByteOrder byteOrder) {
        this.nioOrder = byteOrder;
    }

    private static final /* synthetic */ ByteOrder[] d() {
        return new ByteOrder[]{f70062c, f70063e};
    }

    @NotNull
    public static kc.a getEntries() {
        return f70065g;
    }

    public static ByteOrder valueOf(String str) {
        return (ByteOrder) Enum.valueOf(ByteOrder.class, str);
    }

    public static ByteOrder[] values() {
        return (ByteOrder[]) f70064f.clone();
    }

    @NotNull
    public final java.nio.ByteOrder getNioOrder() {
        return this.nioOrder;
    }
}

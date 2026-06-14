package io.ktor.util.collections;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.j;
import oc.l;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sa.e;
import sa.f;

/* JADX INFO: loaded from: classes10.dex */
public final class MapDelegatesKt {

    /* JADX INFO: renamed from: io.ktor.util.collections.MapDelegatesKt$asBoolean$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements l {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AnonymousClass1 f69852e = new AnonymousClass1();

        AnonymousClass1() {
            super(1, Boolean.TYPE, "toString", "toString()Ljava/lang/String;", 0);
        }

        @Override // oc.l
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Boolean) obj).booleanValue());
        }

        public final String invoke(boolean z10) {
            return String.valueOf(z10);
        }
    }

    /* JADX INFO: renamed from: io.ktor.util.collections.MapDelegatesKt$asBoolean$2, reason: invalid class name */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements l {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AnonymousClass2 f69853e = new AnonymousClass2();

        AnonymousClass2() {
            super(1, j.class, "toBoolean", "toBoolean(Ljava/lang/String;)Z", 1);
        }

        @Override // oc.l
        public final Boolean invoke(String p02) {
            Intrinsics.checkNotNullParameter(p02, "p0");
            return Boolean.valueOf(Boolean.parseBoolean(p02));
        }
    }

    @NotNull
    public static final e asBoolean(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return new e(str, AnonymousClass1.f69852e, AnonymousClass2.f69853e);
    }

    @Nullable
    public static final String getValue(@NotNull String str, @NotNull f thisRef, @NotNull KProperty<?> property) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        return thisRef.get(str);
    }

    public static final void setValue(@NotNull String str, @NotNull f thisRef, @NotNull KProperty<?> property, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (str2 == null) {
            thisRef.remove(str);
        } else {
            thisRef.set(str, str2);
        }
    }

    @Nullable
    public static final <T> T getValue(@NotNull e eVar, @NotNull f thisRef, @NotNull KProperty<?> property) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        String str = thisRef.get(eVar.getKey$ktor_utils());
        if (str != null) {
            return (T) eVar.getDeserialize$ktor_utils().invoke(str);
        }
        return null;
    }

    public static final <T> void setValue(@NotNull e eVar, @NotNull f thisRef, @NotNull KProperty<?> property, @Nullable T t10) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (t10 == null) {
            thisRef.remove(eVar.getKey$ktor_utils());
        } else {
            thisRef.set(eVar.getKey$ktor_utils(), (String) eVar.getSerialize$ktor_utils().invoke(t10));
        }
    }
}

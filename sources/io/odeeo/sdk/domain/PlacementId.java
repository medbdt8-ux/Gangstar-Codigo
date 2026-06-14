package io.odeeo.sdk.domain;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class PlacementId {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f76716a;

    public /* synthetic */ PlacementId(String str) {
        this.f76716a = str;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ PlacementId m8221boximpl(String str) {
        return new PlacementId(str);
    }

    @NotNull
    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static String m8222constructorimpl(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return id2;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m8223equalsimpl(String str, Object obj) {
        return (obj instanceof PlacementId) && Intrinsics.areEqual(str, ((PlacementId) obj).m8227unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m8224equalsimpl0(String str, String str2) {
        return Intrinsics.areEqual(str, str2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m8225hashCodeimpl(String str) {
        return str.hashCode();
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m8226toStringimpl(String str) {
        return "PlacementId(id=" + str + ')';
    }

    public boolean equals(Object obj) {
        return m8223equalsimpl(this.f76716a, obj);
    }

    @NotNull
    public final String getId() {
        return this.f76716a;
    }

    public int hashCode() {
        return m8225hashCodeimpl(this.f76716a);
    }

    public String toString() {
        return m8226toStringimpl(this.f76716a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ String m8227unboximpl() {
        return this.f76716a;
    }
}

package com.moloco.sdk.internal.ortb.model;

import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.lang.annotation.Annotation;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.EnumsKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.n
public final class B {

    @NotNull
    public static final a Companion;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.f f48222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final B f48223b = new B("Top", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final B f48224c = new B("Center", 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final B f48225e = new B("Bottom", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ B[] f48226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ kc.a f48227g;

    public static final class a {
        public a() {
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) B.f48222a.getValue();
        }

        @NotNull
        public final KSerializer serializer() {
            return a();
        }

        public /* synthetic */ a(kotlin.jvm.internal.l lVar) {
            this();
        }
    }

    static {
        B[] bArrA = a();
        f48226f = bArrA;
        f48227g = EnumEntriesKt.enumEntries(bArrA);
        Companion = new a(null);
        f48222a = kotlin.g.lazy(LazyThreadSafetyMode.f77505b, new oc.a() { // from class: com.moloco.sdk.internal.ortb.model.h
            @Override // oc.a
            public final Object invoke() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moloco.sdk.internal.ortb.model.VerticalAlignment", B.values(), new String[]{ViewHierarchyConstants.DIMENSION_TOP_KEY, "center", "bottom"}, new Annotation[][]{null, null, null}, null);
            }
        });
    }

    public B(String str, int i10) {
    }

    public static final /* synthetic */ B[] a() {
        return new B[]{f48223b, f48224c, f48225e};
    }

    @NotNull
    public static kc.a d() {
        return f48227g;
    }

    public static B valueOf(String str) {
        return (B) Enum.valueOf(B.class, str);
    }

    public static B[] values() {
        return (B[]) f48226f.clone();
    }
}

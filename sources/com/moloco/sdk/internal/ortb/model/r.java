package com.moloco.sdk.internal.ortb.model;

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
public final class r {

    @NotNull
    public static final a Companion;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlin.f f48347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f48348b = new r("Start", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f48349c = new r("Center", 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f48350e = new r("End", 2);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f48351f = new r("Left", 3);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f48352g = new r("Right", 4);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ r[] f48353h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ kc.a f48354i;

    public static final class a {
        public a() {
        }

        public final /* synthetic */ KSerializer a() {
            return (KSerializer) r.f48347a.getValue();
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
        r[] rVarArrA = a();
        f48353h = rVarArrA;
        f48354i = EnumEntriesKt.enumEntries(rVarArrA);
        Companion = new a(null);
        f48347a = kotlin.g.lazy(LazyThreadSafetyMode.f77505b, new oc.a() { // from class: com.moloco.sdk.internal.ortb.model.b0
            @Override // oc.a
            public final Object invoke() {
                return EnumsKt.createAnnotatedEnumSerializer("com.moloco.sdk.internal.ortb.model.HorizontalAlignment", r.values(), new String[]{"start", "center", "end", "left", "right"}, new Annotation[][]{null, null, null, null, null}, null);
            }
        });
    }

    public r(String str, int i10) {
    }

    public static final /* synthetic */ r[] a() {
        return new r[]{f48348b, f48349c, f48350e, f48351f, f48352g};
    }

    @NotNull
    public static kc.a d() {
        return f48354i;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f48353h.clone();
    }
}

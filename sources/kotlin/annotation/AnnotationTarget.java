package kotlin.annotation;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class AnnotationTarget {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AnnotationTarget f77543a = new AnnotationTarget("CLASS", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AnnotationTarget f77544b = new AnnotationTarget("ANNOTATION_CLASS", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AnnotationTarget f77545c = new AnnotationTarget("TYPE_PARAMETER", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AnnotationTarget f77546e = new AnnotationTarget("PROPERTY", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AnnotationTarget f77547f = new AnnotationTarget("FIELD", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AnnotationTarget f77548g = new AnnotationTarget("LOCAL_VARIABLE", 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AnnotationTarget f77549h = new AnnotationTarget("VALUE_PARAMETER", 6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AnnotationTarget f77550i = new AnnotationTarget("CONSTRUCTOR", 7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AnnotationTarget f77551j = new AnnotationTarget("FUNCTION", 8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AnnotationTarget f77552k = new AnnotationTarget("PROPERTY_GETTER", 9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AnnotationTarget f77553l = new AnnotationTarget("PROPERTY_SETTER", 10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AnnotationTarget f77554m = new AnnotationTarget("TYPE", 11);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AnnotationTarget f77555n = new AnnotationTarget("EXPRESSION", 12);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final AnnotationTarget f77556o = new AnnotationTarget("FILE", 13);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final AnnotationTarget f77557p = new AnnotationTarget("TYPEALIAS", 14);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ AnnotationTarget[] f77558q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ a f77559r;

    static {
        AnnotationTarget[] annotationTargetArrD = d();
        f77558q = annotationTargetArrD;
        f77559r = EnumEntriesKt.enumEntries(annotationTargetArrD);
    }

    private AnnotationTarget(String str, int i10) {
    }

    private static final /* synthetic */ AnnotationTarget[] d() {
        return new AnnotationTarget[]{f77543a, f77544b, f77545c, f77546e, f77547f, f77548g, f77549h, f77550i, f77551j, f77552k, f77553l, f77554m, f77555n, f77556o, f77557p};
    }

    @NotNull
    public static a getEntries() {
        return f77559r;
    }

    public static AnnotationTarget valueOf(String str) {
        return (AnnotationTarget) Enum.valueOf(AnnotationTarget.class, str);
    }

    public static AnnotationTarget[] values() {
        return (AnnotationTarget[]) f77558q.clone();
    }
}

package kotlin.annotation;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class AnnotationRetention {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AnnotationRetention f77538a = new AnnotationRetention("SOURCE", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AnnotationRetention f77539b = new AnnotationRetention("BINARY", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AnnotationRetention f77540c = new AnnotationRetention("RUNTIME", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ AnnotationRetention[] f77541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ a f77542f;

    static {
        AnnotationRetention[] annotationRetentionArrD = d();
        f77541e = annotationRetentionArrD;
        f77542f = EnumEntriesKt.enumEntries(annotationRetentionArrD);
    }

    private AnnotationRetention(String str, int i10) {
    }

    private static final /* synthetic */ AnnotationRetention[] d() {
        return new AnnotationRetention[]{f77538a, f77539b, f77540c};
    }

    @NotNull
    public static a getEntries() {
        return f77542f;
    }

    public static AnnotationRetention valueOf(String str) {
        return (AnnotationRetention) Enum.valueOf(AnnotationRetention.class, str);
    }

    public static AnnotationRetention[] values() {
        return (AnnotationRetention[]) f77541e.clone();
    }
}

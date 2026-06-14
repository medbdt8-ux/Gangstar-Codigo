package io.ktor.http.content;

import io.ktor.http.HttpStatusCode;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class VersionCheckResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final VersionCheckResult f69611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final VersionCheckResult f69612b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final VersionCheckResult f69613c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ VersionCheckResult[] f69614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f69615f;

    @NotNull
    private final HttpStatusCode statusCode;

    static {
        HttpStatusCode.a aVar = HttpStatusCode.f69446c;
        f69611a = new VersionCheckResult("OK", 0, aVar.getOK());
        f69612b = new VersionCheckResult("NOT_MODIFIED", 1, aVar.getNotModified());
        f69613c = new VersionCheckResult("PRECONDITION_FAILED", 2, aVar.getPreconditionFailed());
        VersionCheckResult[] versionCheckResultArrD = d();
        f69614e = versionCheckResultArrD;
        f69615f = EnumEntriesKt.enumEntries(versionCheckResultArrD);
    }

    private VersionCheckResult(String str, int i10, HttpStatusCode httpStatusCode) {
        this.statusCode = httpStatusCode;
    }

    private static final /* synthetic */ VersionCheckResult[] d() {
        return new VersionCheckResult[]{f69611a, f69612b, f69613c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f69615f;
    }

    public static VersionCheckResult valueOf(String str) {
        return (VersionCheckResult) Enum.valueOf(VersionCheckResult.class, str);
    }

    public static VersionCheckResult[] values() {
        return (VersionCheckResult[]) f69614e.clone();
    }

    @NotNull
    public final HttpStatusCode getStatusCode() {
        return this.statusCode;
    }
}

package io.ktor.http.auth;

import kc.a;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class HeaderValueEncoding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HeaderValueEncoding f69499a = new HeaderValueEncoding("QUOTED_WHEN_REQUIRED", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HeaderValueEncoding f69500b = new HeaderValueEncoding("QUOTED_ALWAYS", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HeaderValueEncoding f69501c = new HeaderValueEncoding("URI_ENCODE", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ HeaderValueEncoding[] f69502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ a f69503f;

    static {
        HeaderValueEncoding[] headerValueEncodingArrD = d();
        f69502e = headerValueEncodingArrD;
        f69503f = EnumEntriesKt.enumEntries(headerValueEncodingArrD);
    }

    private HeaderValueEncoding(String str, int i10) {
    }

    private static final /* synthetic */ HeaderValueEncoding[] d() {
        return new HeaderValueEncoding[]{f69499a, f69500b, f69501c};
    }

    @NotNull
    public static a getEntries() {
        return f69503f;
    }

    public static HeaderValueEncoding valueOf(String str) {
        return (HeaderValueEncoding) Enum.valueOf(HeaderValueEncoding.class, str);
    }

    public static HeaderValueEncoding[] values() {
        return (HeaderValueEncoding[]) f69502e.clone();
    }
}

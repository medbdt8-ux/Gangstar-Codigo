package io.ktor.client.engine;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class ProxyType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ProxyType f68697a = new ProxyType("SOCKS", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ProxyType f68698b = new ProxyType("HTTP", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ProxyType f68699c = new ProxyType("UNKNOWN", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ ProxyType[] f68700e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ kc.a f68701f;

    static {
        ProxyType[] proxyTypeArrD = d();
        f68700e = proxyTypeArrD;
        f68701f = EnumEntriesKt.enumEntries(proxyTypeArrD);
    }

    private ProxyType(String str, int i10) {
    }

    private static final /* synthetic */ ProxyType[] d() {
        return new ProxyType[]{f68697a, f68698b, f68699c};
    }

    @NotNull
    public static kc.a getEntries() {
        return f68701f;
    }

    public static ProxyType valueOf(String str) {
        return (ProxyType) Enum.valueOf(ProxyType.class, str);
    }

    public static ProxyType[] values() {
        return (ProxyType[]) f68700e.clone();
    }
}

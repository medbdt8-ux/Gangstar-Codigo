package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors;

import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes8.dex */
public final class k implements c {
    public static final /* synthetic */ k[] H;
    public static final /* synthetic */ kc.a I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f50020a = new k("VAST_AD_LOAD_INCOMPLETE_ERROR", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k f50021b = new k("VAST_AD_LOAD_XML_PARSE_ERROR", 1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final k f50022c = new k("VAST_AD_LOAD_NO_XML_TAG_ERROR", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f50023e = new k("VAST_AD_LOAD_NO_ADS_ERROR", 3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final k f50024f = new k("VAST_AD_LOAD_WRAPPER_LIMIT_ERROR", 4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final k f50025g = new k("VAST_AD_LOAD_WRAPPER_TIMEOUT_ERROR", 5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k f50026h = new k("VAST_AD_LOAD_WRAPPER_FETCH_ERROR", 6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final k f50027i = new k("VAST_AD_LOAD_INLINE_CREATIVES_EMPTY_ERROR", 7);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k f50028j = new k("VAST_AD_LOAD_INLINE_CREATIVES_NO_LINEAR_ERROR", 8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k f50029k = new k("VAST_AD_LOAD_LINEAR_NOT_SUPPORTED_MEDIA_ERROR", 9);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k f50030l = new k("VAST_AD_LOAD_MEDIA_FILE_CLIENT_HTTP_ERROR", 10);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final k f50031m = new k("VAST_AD_LOAD_MEDIA_FILE_SERVER_HTTP_ERROR", 11);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k f50032n = new k("VAST_AD_LOAD_MEDIA_FILE_NO_NETWORK_HTTP_ERROR", 12);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final k f50033o = new k("VAST_AD_LOAD_MEDIA_FILE_UNKNOWN_HOST_HTTP_ERROR", 13);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final k f50034p = new k("VAST_AD_LOAD_MEDIA_FILE_SOCKET_HTTP_ERROR", 14);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final k f50035q = new k("VAST_AD_LOAD_MEDIA_FILE_HTTP_DISK_IO_ERROR", 15);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final k f50036r = new k("VAST_AD_LOAD_MEDIA_FILE_HTTP_DISK_SECURITY_ERROR", 16);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final k f50037s = new k("VAST_AD_LOAD_MEDIA_FILE_HTTP_SSL_ERROR", 17);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k f50038t = new k("VAST_AD_LOAD_MEDIA_TMP_FILE_NOT_RENAMED_DISK_ERROR", 18);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final k f50039u = new k("VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_DISK_ERROR", 19);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final k f50040v = new k("VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_SECURITY_DISK_ERROR", 20);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final k f50041w = new k("VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_IO_DISK_ERROR", 21);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final k f50042x = new k("VAST_AD_LOAD_MEDIA_FILE_NOT_CREATED_UNKNOWN_DISK_ERROR", 22);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final k f50043y = new k("VAST_AD_LOAD_MEDIA_FILE_TIMEOUT_ERROR", 23);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final k f50044z = new k("VAST_AD_LOAD_MEDIA_FILE_TIMEOUT_NOT_ENOUGH_PLAYABLE_ERROR", 24);
    public static final k A = new k("VAST_AD_LOAD_MEDIA_FILE_UNABLE_TO_DETERMINE_TIMEOUT_ERROR", 25);
    public static final k B = new k("VAST_AD_LOAD_MEDIA_NUMBER_PARSE_ERROR", 26);
    public static final k C = new k("VAST_AD_LOAD_MEDIA_FILE_INVALID_URL_ERROR", 27);
    public static final k D = new k("VAST_AD_LOAD_MEDIA_FILE_NOT_FOUND_ERROR", 28);
    public static final k E = new k("VAST_AD_LOAD_MEDIA_FILE_UNKNOWN_MEDIA_FETCH_ERROR", 29);
    public static final k F = new k("VAST_AD_LOAD_MEDIA_FILE_UNKNOWN_ERROR", 30);
    public static final k G = new k("VAST_AD_LOAD_RENDER_AD_LOAD_ERROR", 31);

    static {
        k[] kVarArrB = b();
        H = kVarArrB;
        I = EnumEntriesKt.enumEntries(kVarArrB);
    }

    public k(String str, int i10) {
    }

    public static final /* synthetic */ k[] b() {
        return new k[]{f50020a, f50021b, f50022c, f50023e, f50024f, f50025g, f50026h, f50027i, f50028j, f50029k, f50030l, f50031m, f50032n, f50033o, f50034p, f50035q, f50036r, f50037s, f50038t, f50039u, f50040v, f50041w, f50042x, f50043y, f50044z, A, B, C, D, E, F, G};
    }

    @NotNull
    public static kc.a c() {
        return I;
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) H.clone();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.c
    @NotNull
    public String a() {
        return name();
    }

    public final boolean d() {
        return this == f50043y || this == f50044z || this == A;
    }
}

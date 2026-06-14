package io.didomi.sdk;

import kotlin.text.Regex;
import kotlin.text.RegexOption;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class fd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final fd f65735a = new fd();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final Regex f65736b = new Regex("[_-]");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final Regex f65737c = new Regex("^[a-z]{2,3}[_-](?:[A-Z]{2}|[A-Z][a-z]{3})|[a-z]{2,3}$", RegexOption.f78253a);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final Regex f65738d = new Regex("^[A-Za-z]{2}$");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final Regex f65739e = new Regex("^[A-Za-z]{4}$");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final Regex f65740f = new Regex("(?i)<\\s*li[^>]*>");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final Regex f65741g = new Regex("(?i)<\\s*/\\s*li[^>]*>");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final Regex f65742h = new Regex("(?i)<\\s*ul[^>]*>");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final Regex f65743i = new Regex("(?i)<\\s*/\\s*ul[^>]*>");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final Regex f65744j = new Regex("(?i)<\\s*ol[^>]*>");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private static final Regex f65745k = new Regex("(?i)<\\s*/\\s*ol[^>]*>");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private static final Regex f65746l = new Regex("^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private static final Regex f65747m = new Regex("^.+\\..+~.+$");

    private fd() {
    }

    @NotNull
    public final Regex a() {
        return f65738d;
    }

    @NotNull
    public final Regex b() {
        return f65747m;
    }

    @NotNull
    public final Regex c() {
        return f65741g;
    }

    @NotNull
    public final Regex d() {
        return f65740f;
    }

    @NotNull
    public final Regex e() {
        return f65736b;
    }

    @NotNull
    public final Regex f() {
        return f65737c;
    }

    @NotNull
    public final Regex g() {
        return f65745k;
    }

    @NotNull
    public final Regex h() {
        return f65744j;
    }

    @NotNull
    public final Regex i() {
        return f65739e;
    }

    @NotNull
    public final Regex j() {
        return f65743i;
    }

    @NotNull
    public final Regex k() {
        return f65742h;
    }

    @NotNull
    public final Regex l() {
        return f65746l;
    }
}

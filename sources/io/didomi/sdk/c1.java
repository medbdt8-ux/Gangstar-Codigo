package io.didomi.sdk;

import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c1 f65413a = new c1();

    private c1() {
    }

    public final boolean a(@NotNull Date consentDate, boolean z10, @NotNull n appConfiguration) {
        Intrinsics.checkNotNullParameter(consentDate, "consentDate");
        Intrinsics.checkNotNullParameter(appConfiguration, "appConfiguration");
        Date dateA = o.a(appConfiguration.l());
        if (dateA != null && consentDate.before(dateA)) {
            return true;
        }
        long jB = (d2.f65521a.b() - consentDate.getTime()) / ((long) 1000);
        if (jB > o.a(appConfiguration.a())) {
            return true;
        }
        long jC = o.c(appConfiguration.a());
        return 1 <= jC && jC < jB && z10;
    }
}

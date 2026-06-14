package io.didomi.sdk;

import com.tapjoy.TJAdUnitConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public class wk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f68361a;

    public wk() {
        a("Didomi SDK", "2.36.1");
    }

    @NotNull
    public String a() {
        String str = this.f68361a;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException(TJAdUnitConstants.String.USER_AGENT);
        return null;
    }

    public void a(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f68361a = str;
    }

    public final void a(@NotNull String name, @NotNull String version) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        if (!kotlin.text.j.isBlank(name) && !kotlin.text.j.isBlank(version)) {
            a(name + "/" + version + " " + System.getProperty("http.agent"));
            return;
        }
        Log.e$default("Invalid arguments: name='" + name + "' version='" + version, null, 2, null);
    }
}

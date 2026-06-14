package com.moloco.sdk.xenoss.sdkdevkit.android.core;

import androidx.compose.runtime.internal.StabilityInferred;
import com.moloco.sdk.internal.MolocoLogger;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred(parameters = 0)
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52706a = "WebBrowserUserAgentService";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.f f52707b = kotlin.g.lazy(new oc.a() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.core.g
        @Override // oc.a
        public final Object invoke() {
            return c.a(this.f52709a);
        }
    });

    public final String a() {
        return (String) this.f52707b.getValue();
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.core.d
    @NotNull
    public String invoke() {
        return a();
    }

    public static final String a(c cVar) {
        try {
            String property = System.getProperty("http.agent");
            return property != null ? j.isBlank(property) ? "" : property : "";
        } catch (Exception e10) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, cVar.f52706a, e10.toString(), null, false, 12, null);
            return "";
        }
    }
}

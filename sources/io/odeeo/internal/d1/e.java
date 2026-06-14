package io.odeeo.internal.d1;

import io.odeeo.internal.k2.w;
import io.odeeo.sdk.R;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface e {

    public static final class a implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final g f71545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.w1.a f71546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final AtomicReference<String> f71547c;

        public a(@NotNull g resourceProvider, @NotNull io.odeeo.internal.w1.a logger) {
            Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.f71545a = resourceProvider;
            this.f71546b = logger;
            this.f71547c = new AtomicReference<>();
        }

        public final String a() {
            InputStream inputStreamOpenRawResource = this.f71545a.openRawResource(R.raw.omsdk);
            if (inputStreamOpenRawResource == null) {
                return "";
            }
            try {
                return w.f72924a.getResponse(inputStreamOpenRawResource);
            } catch (Exception e10) {
                this.f71546b.d(e10, "Unable to load OMID JS from resources");
                return "";
            }
        }

        @Override // io.odeeo.internal.d1.e
        @NotNull
        public String getOmidJs() {
            String existing = this.f71547c.get();
            if (existing != null && existing.length() != 0) {
                Intrinsics.checkNotNullExpressionValue(existing, "existing");
                return existing;
            }
            String strA = a();
            this.f71547c.set(strA);
            return strA;
        }
    }

    @NotNull
    String getOmidJs();
}

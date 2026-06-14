package io.odeeo.internal.d1;

import com.iab.omid.library.odeeoio.adsession.VerificationScriptResource;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface i {

    public static final class a implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final io.odeeo.internal.w1.a f71552a;

        public a(@NotNull io.odeeo.internal.w1.a logger) {
            Intrinsics.checkNotNullParameter(logger, "logger");
            this.f71552a = logger;
        }

        public final VerificationScriptResource a(io.odeeo.internal.z1.a aVar) {
            try {
                String vendor = aVar.getVendor();
                URL url = new URL(aVar.getJavascriptResource().getUri());
                String verificationParameters = aVar.getVerificationParameters();
                return (verificationParameters == null || verificationParameters.length() == 0) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithParameters(vendor, url, verificationParameters);
            } catch (Exception e10) {
                this.f71552a.d(e10, "Unable to create VerificationScriptResource");
                return null;
            }
        }

        @Override // io.odeeo.internal.d1.i
        @NotNull
        public List<VerificationScriptResource> prepareVerificationResources(@NotNull List<io.odeeo.internal.z1.a> verifications) {
            Intrinsics.checkNotNullParameter(verifications, "verifications");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = verifications.iterator();
            while (it.hasNext()) {
                VerificationScriptResource verificationScriptResourceA = a((io.odeeo.internal.z1.a) it.next());
                if (verificationScriptResourceA != null) {
                    arrayList.add(verificationScriptResourceA);
                }
            }
            return arrayList;
        }
    }

    @NotNull
    List<VerificationScriptResource> prepareVerificationResources(@NotNull List<io.odeeo.internal.z1.a> list);
}

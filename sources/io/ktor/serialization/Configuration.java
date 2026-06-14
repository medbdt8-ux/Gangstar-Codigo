package io.ktor.serialization;

import io.ktor.http.ContentType;
import io.ktor.serialization.Configuration;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import oc.l;

/* JADX INFO: loaded from: classes10.dex */
public interface Configuration {

    public static final class DefaultImpls {
        /* JADX INFO: Access modifiers changed from: private */
        public static m b(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            return m.f77947a;
        }

        public static /* synthetic */ void register$default(Configuration configuration, ContentType contentType, b bVar, l lVar, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
            }
            if ((i10 & 4) != 0) {
                lVar = new l() { // from class: io.ktor.serialization.a
                    @Override // oc.l
                    public final Object invoke(Object obj2) {
                        coil.intercept.a.a(obj2);
                        return Configuration.DefaultImpls.b(null);
                    }
                };
            }
            configuration.a(contentType, bVar, lVar);
        }
    }

    void a(ContentType contentType, b bVar, l lVar);
}

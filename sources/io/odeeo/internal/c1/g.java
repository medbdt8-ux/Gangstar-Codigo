package io.odeeo.internal.c1;

import android.util.Base64;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.j;
import okhttp3.Headers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface g {

    public static final class a implements g {
        @Override // io.odeeo.internal.c1.g
        @NotNull
        public io.odeeo.internal.c.c<io.odeeo.internal.i1.c, Exception> parse(@NotNull Headers headers) {
            String strReplace$default;
            Intrinsics.checkNotNullParameter(headers, "headers");
            try {
                String str = headers.get("X-ODEEO-PLACEMENT-CONFIG");
                String str2 = headers.get("X-ODEEO-TRANSACTION-ID");
                byte[] decodedBytes = Base64.decode((str == null || (strReplace$default = j.replace$default(str, '-', '+', false, 4, (Object) null)) == null) ? null : j.replace$default(strReplace$default, '_', '/', false, 4, (Object) null), 0);
                Intrinsics.checkNotNullExpressionValue(decodedBytes, "decodedBytes");
                Object objFromJson = new Gson().fromJson(new String(decodedBytes, kotlin.text.c.f78271b), (Class<Object>) io.odeeo.internal.i1.c.class);
                io.odeeo.internal.i1.c cVar = (io.odeeo.internal.i1.c) objFromJson;
                cVar.setPlacementAdFrequencyMillis(((long) cVar.getPlacementAdFrequency()) * 1000);
                if (str2 == null) {
                    str2 = "";
                }
                cVar.setTransactionId(str2);
                return new io.odeeo.internal.c.b((io.odeeo.internal.i1.c) objFromJson);
            } catch (Exception e10) {
                return new io.odeeo.internal.c.a(e10);
            }
        }
    }

    @NotNull
    io.odeeo.internal.c.c<io.odeeo.internal.i1.c, Exception> parse(@NotNull Headers headers);
}

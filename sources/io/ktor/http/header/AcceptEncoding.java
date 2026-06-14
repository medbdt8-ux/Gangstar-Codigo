package io.ktor.http.header;

import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.http.HeaderValueParam;
import io.ktor.http.c;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.b0;
import kotlin.collections.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import kotlin.text.j;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AcceptEncoding extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f69658e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AcceptEncoding f69659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final AcceptEncoding f69660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AcceptEncoding f69661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AcceptEncoding f69662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final AcceptEncoding f69663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AcceptEncoding f69664k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AcceptEncoding f69665l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f69666d;

    public static final class a {
        public /* synthetic */ a(l lVar) {
            this();
        }

        @NotNull
        public final AcceptEncoding getAll() {
            return AcceptEncoding.f69665l;
        }

        @NotNull
        public final AcceptEncoding getBr() {
            return AcceptEncoding.f69662i;
        }

        @NotNull
        public final AcceptEncoding getCompress() {
            return AcceptEncoding.f69660g;
        }

        @NotNull
        public final AcceptEncoding getDeflate() {
            return AcceptEncoding.f69661h;
        }

        @NotNull
        public final AcceptEncoding getGzip() {
            return AcceptEncoding.f69659f;
        }

        @NotNull
        public final AcceptEncoding getIdentity() {
            return AcceptEncoding.f69664k;
        }

        @NotNull
        public final AcceptEncoding getZstd() {
            return AcceptEncoding.f69663j;
        }

        @NotNull
        public final String mergeAcceptEncodings(@NotNull AcceptEncoding... encodings) {
            Intrinsics.checkNotNullParameter(encodings, "encodings");
            return n.joinToString$default(encodings, ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (oc.l) null, 62, (Object) null);
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        int i10 = 2;
        f69659f = new AcceptEncoding("gzip", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f69660g = new AcceptEncoding("compress", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f69661h = new AcceptEncoding("deflate", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f69662i = new AcceptEncoding("br", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f69663j = new AcceptEncoding("zstd", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f69664k = new AcceptEncoding("identity", 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
        f69665l = new AcceptEncoding(ProxyConfig.MATCH_ALL_SCHEMES, 0 == true ? 1 : 0, i10, 0 == true ? 1 : 0);
    }

    public /* synthetic */ AcceptEncoding(String str, List list, int i10, l lVar) {
        this(str, (List<HeaderValueParam>) ((i10 & 2) != 0 ? b0.emptyList() : list));
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof AcceptEncoding) {
            AcceptEncoding acceptEncoding = (AcceptEncoding) obj;
            if (j.equals(this.f69666d, acceptEncoding.f69666d, true) && Intrinsics.areEqual(getParameters(), acceptEncoding.getParameters())) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String getAcceptEncoding() {
        return this.f69666d;
    }

    public int hashCode() {
        String lowerCase = this.f69666d.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase.hashCode() + (getParameters().hashCode() * 31);
    }

    public final boolean match(@NotNull AcceptEncoding pattern) {
        boolean zEquals;
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (!Intrinsics.areEqual(pattern.f69666d, ProxyConfig.MATCH_ALL_SCHEMES) && !j.equals(pattern.f69666d, this.f69666d, true)) {
            return false;
        }
        for (HeaderValueParam headerValueParam : pattern.getParameters()) {
            String strComponent1 = headerValueParam.component1();
            String strComponent2 = headerValueParam.component2();
            if (Intrinsics.areEqual(strComponent1, ProxyConfig.MATCH_ALL_SCHEMES)) {
                if (!Intrinsics.areEqual(strComponent2, ProxyConfig.MATCH_ALL_SCHEMES)) {
                    List<HeaderValueParam> parameters = getParameters();
                    if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                        Iterator<T> it = parameters.iterator();
                        while (it.hasNext()) {
                            if (j.equals(((HeaderValueParam) it.next()).getValue(), strComponent2, true)) {
                            }
                        }
                    }
                    zEquals = false;
                }
                zEquals = true;
                break;
            }
            String strParameter = parameter(strComponent1);
            if (!Intrinsics.areEqual(strComponent2, ProxyConfig.MATCH_ALL_SCHEMES)) {
                zEquals = j.equals(strParameter, strComponent2, true);
            } else {
                if (strParameter != null) {
                    zEquals = true;
                    break;
                    break;
                }
                zEquals = false;
            }
            if (!zEquals) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final AcceptEncoding withQValue(double d10) {
        return Intrinsics.areEqual(String.valueOf(d10), parameter(CampaignEx.JSON_KEY_AD_Q)) ? this : new AcceptEncoding(this.f69666d, d10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcceptEncoding(@NotNull String acceptEncoding, @NotNull List<HeaderValueParam> parameters) {
        super(acceptEncoding, parameters);
        Intrinsics.checkNotNullParameter(acceptEncoding, "acceptEncoding");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.f69666d = acceptEncoding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AcceptEncoding(@NotNull String acceptEncoding, double d10) {
        this(acceptEncoding, (List<HeaderValueParam>) b0.listOf(new HeaderValueParam(CampaignEx.JSON_KEY_AD_Q, String.valueOf(d10))));
        Intrinsics.checkNotNullParameter(acceptEncoding, "acceptEncoding");
    }
}

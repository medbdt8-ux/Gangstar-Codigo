package gd;

import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import okhttp3.Credentials;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.b;
import okhttp3.e;
import okhttp3.j;
import okhttp3.n;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f54976d;

    /* JADX INFO: renamed from: gd.a$a, reason: collision with other inner class name */
    public /* synthetic */ class C0781a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final InetAddress a(Proxy proxy, HttpUrl httpUrl, j jVar) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : C0781a.$EnumSwitchMapping$0[type.ordinal()]) == 1) {
            return (InetAddress) b0.first((List) jVar.lookup(httpUrl.host()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        if (socketAddressAddress == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
        }
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "address() as InetSocketAddress).address");
        return address;
    }

    @Override // okhttp3.b
    @Nullable
    public Request authenticate(@Nullable n nVar, @NotNull Response response) throws IOException {
        okhttp3.a aVarAddress;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        Intrinsics.checkNotNullParameter(response, "response");
        List<e> listChallenges = response.challenges();
        Request request = response.request();
        HttpUrl httpUrlUrl = request.url();
        boolean z10 = response.code() == 407;
        Proxy proxy = nVar == null ? null : nVar.proxy();
        if (proxy == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (e eVar : listChallenges) {
            if (kotlin.text.j.equals("Basic", eVar.scheme(), true)) {
                j jVarDns = (nVar == null || (aVarAddress = nVar.address()) == null) ? null : aVarAddress.dns();
                if (jVarDns == null) {
                    jVarDns = this.f54976d;
                }
                if (z10) {
                    SocketAddress socketAddressAddress = proxy.address();
                    if (socketAddressAddress == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                    }
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    Intrinsics.checkNotNullExpressionValue(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, a(proxy, httpUrlUrl, jVarDns), inetSocketAddress.getPort(), httpUrlUrl.scheme(), eVar.realm(), eVar.scheme(), httpUrlUrl.url(), Authenticator.RequestorType.PROXY);
                } else {
                    String strHost = httpUrlUrl.host();
                    Intrinsics.checkNotNullExpressionValue(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strHost, a(proxy, httpUrlUrl, jVarDns), httpUrlUrl.port(), httpUrlUrl.scheme(), eVar.realm(), eVar.scheme(), httpUrlUrl.url(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z10 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    Intrinsics.checkNotNullExpressionValue(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    Intrinsics.checkNotNullExpressionValue(password, "auth.password");
                    return request.newBuilder().header(str, Credentials.basic(userName, new String(password), eVar.charset())).build();
                }
            }
        }
        return null;
    }

    public a(@NotNull j defaultDns) {
        Intrinsics.checkNotNullParameter(defaultDns, "defaultDns");
        this.f54976d = defaultDns;
    }

    public /* synthetic */ a(j jVar, int i10, l lVar) {
        this((i10 & 1) != 0 ? j.f81022b : jVar);
    }
}

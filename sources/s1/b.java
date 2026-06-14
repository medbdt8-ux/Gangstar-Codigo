package s1;

import com.fyber.inneractive.sdk.network.o;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f82379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f82380b;

    public b(Map map, String str) {
        this.f82379a = map;
        this.f82380b = str;
    }

    @Override // com.fyber.inneractive.sdk.network.o
    public final StringBuffer a() {
        return new StringBuffer(this.f82380b);
    }

    @Override // com.fyber.inneractive.sdk.network.o
    public final Map b() {
        return this.f82379a;
    }
}

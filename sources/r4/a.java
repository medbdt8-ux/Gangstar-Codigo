package r4;

import com.helpshift.util.Utils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o4.a f82134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f82135b = new HashMap();

    public a(o4.a aVar) {
        this.f82134a = aVar;
    }

    public String getAssetContent(String str) {
        boolean zContainsKey = this.f82135b.containsKey(str);
        String assetContent = zContainsKey ? (String) this.f82135b.get(str) : this.f82134a.readAssetContent(str);
        if (!zContainsKey && Utils.isNotEmpty(assetContent)) {
            this.f82135b.put(str, assetContent);
        }
        return assetContent;
    }
}

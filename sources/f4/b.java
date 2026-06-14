package f4;

import com.helpshift.util.Utils;

/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f54735a;

    public b(a aVar) {
        this.f54735a = aVar;
    }

    public String getHelpcenterEmbeddedCodeString(String str, String str2, String str3, String str4, boolean z10, String str5) {
        return Utils.isEmpty(str2) ? "" : str2.replace("%cdn", str).replace("%config", this.f54735a.getHelpcenterConfigJs(str3, str4, z10, str5));
    }

    public String getWebchatEmbeddedCodeString(String str, String str2, String str3, boolean z10) {
        return Utils.isEmpty(str2) ? "" : str2.replace("%cdn", str).replace("%config", this.f54735a.getWebchatConfigJs(z10, str3));
    }
}

package e8;

import io.bidmachine.media3.common.r;
import io.bidmachine.media3.common.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f54613c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f54614a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f54615b = -1;

    private boolean a(String str) {
        Matcher matcher = f54613c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i10 = Integer.parseInt((String) Util.castNonNull(matcher.group(1)), 16);
            int i11 = Integer.parseInt((String) Util.castNonNull(matcher.group(2)), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f54614a = i10;
            this.f54615b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean hasGaplessInfo() {
        return (this.f54614a == -1 || this.f54615b == -1) ? false : true;
    }

    public boolean setFromMetadata(r rVar) {
        for (int i10 = 0; i10 < rVar.length(); i10++) {
            r.a aVar = rVar.get(i10);
            if (aVar instanceof q8.e) {
                q8.e eVar = (q8.e) aVar;
                if ("iTunSMPB".equals(eVar.f81973c) && a(eVar.f81974d)) {
                    return true;
                }
            } else if (aVar instanceof q8.j) {
                q8.j jVar = (q8.j) aVar;
                if ("com.apple.iTunes".equals(jVar.f81985b) && "iTunSMPB".equals(jVar.f81986c) && a(jVar.f81987d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }
}

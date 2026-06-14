package io.odeeo.internal.i;

import io.odeeo.internal.s0.g0;
import io.odeeo.internal.u.a;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f72557c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f72558a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f72559b = -1;

    public final boolean a(String str) {
        Matcher matcher = f72557c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            int i10 = Integer.parseInt((String) g0.castNonNull(matcher.group(1)), 16);
            int i11 = Integer.parseInt((String) g0.castNonNull(matcher.group(2)), 16);
            if (i10 <= 0 && i11 <= 0) {
                return false;
            }
            this.f72558a = i10;
            this.f72559b = i11;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public boolean hasGaplessInfo() {
        return (this.f72558a == -1 || this.f72559b == -1) ? false : true;
    }

    public boolean setFromMetadata(io.odeeo.internal.u.a aVar) {
        for (int i10 = 0; i10 < aVar.length(); i10++) {
            a.b bVar = aVar.get(i10);
            if (bVar instanceof io.odeeo.internal.z.e) {
                io.odeeo.internal.z.e eVar = (io.odeeo.internal.z.e) bVar;
                if ("iTunSMPB".equals(eVar.f76408c) && a(eVar.f76409d)) {
                    return true;
                }
            } else if (bVar instanceof io.odeeo.internal.z.i) {
                io.odeeo.internal.z.i iVar = (io.odeeo.internal.z.i) bVar;
                if ("com.apple.iTunes".equals(iVar.f76420b) && "iTunSMPB".equals(iVar.f76421c) && a(iVar.f76422d)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public boolean setFromXingHeaderValue(int i10) {
        int i11 = i10 >> 12;
        int i12 = i10 & 4095;
        if (i11 <= 0 && i12 <= 0) {
            return false;
        }
        this.f72558a = i11;
        this.f72559b = i12;
        return true;
    }
}

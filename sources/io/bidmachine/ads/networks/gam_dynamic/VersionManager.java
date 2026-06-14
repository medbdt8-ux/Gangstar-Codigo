package io.bidmachine.ads.networks.gam_dynamic;

import android.os.Build;
import android.util.Pair;
import io.bidmachine.utils.version.Version;
import io.bidmachine.utils.version.VersionRange;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
abstract class VersionManager {
    static Version b(List list) {
        Version versionF;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            v6.b bVar = (v6.b) ((Pair) it.next()).second;
            if (Build.VERSION.SDK_INT >= bVar.getMinDeviceApiVersion() && (versionF = f(bVar)) != null) {
                return versionF;
            }
        }
        return null;
    }

    static v6.b c(String str) {
        List<Pair> listD;
        Version versionB;
        VersionRange versionRange = VersionRange.parseVersionRange(str);
        if (versionRange == null || (versionB = b((listD = d()))) == null || !versionRange.contains(versionB)) {
            return null;
        }
        for (Pair pair : listD) {
            if (((VersionRange) pair.first).contains(versionB)) {
                return (v6.b) pair.second;
            }
        }
        return null;
    }

    static List d() {
        ArrayList arrayList = new ArrayList();
        ArrayList<v6.b> arrayList2 = new ArrayList<v6.b>() { // from class: io.bidmachine.ads.networks.gam_dynamic.VersionManager.1
            {
                add(new w6.a());
                add(new x6.a());
                add(new y6.a());
            }
        };
        Collections.sort(arrayList2, new Comparator() { // from class: io.bidmachine.ads.networks.gam_dynamic.v0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return VersionManager.e((v6.b) obj, (v6.b) obj2);
            }
        });
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            v6.b bVar = arrayList2.get(i10);
            Version versionForWhichCompiled = null;
            v6.b bVar2 = i10 < size + (-1) ? arrayList2.get(i10 + 1) : null;
            Version versionForWhichCompiled2 = bVar.getVersionForWhichCompiled();
            if (bVar2 != null) {
                versionForWhichCompiled = bVar2.getVersionForWhichCompiled();
            }
            arrayList.add(new Pair(new VersionRange(versionForWhichCompiled2, versionForWhichCompiled, true, false), bVar));
            i10++;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int e(v6.b bVar, v6.b bVar2) {
        return bVar.getVersionForWhichCompiled().compareTo(bVar2.getVersionForWhichCompiled());
    }

    static Version f(v6.b bVar) {
        try {
            return bVar.getVersion();
        } catch (Throwable unused) {
            return null;
        }
    }
}

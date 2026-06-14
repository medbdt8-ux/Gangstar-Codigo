package io.bidmachine.ads.networks.gam;

import android.os.Build;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.utils.version.Version;
import io.bidmachine.utils.version.VersionRange;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class VersionManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final List f55539a = new ArrayList();

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new s6.a());
        arrayList.add(new t6.a());
        arrayList.add(new u6.a());
        Collections.sort(arrayList, new Comparator() { // from class: io.bidmachine.ads.networks.gam.n0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return VersionManager.c((r6.b) obj, (r6.b) obj2);
            }
        });
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            r6.b bVar = (r6.b) arrayList.get(i10);
            Version versionForWhichCompiled = null;
            r6.b bVar2 = i10 < size + (-1) ? (r6.b) arrayList.get(i10 + 1) : null;
            Version versionForWhichCompiled2 = bVar.getVersionForWhichCompiled();
            if (bVar2 != null) {
                versionForWhichCompiled = bVar2.getVersionForWhichCompiled();
            }
            f55539a.add(new Pair(new VersionRange(versionForWhichCompiled2, versionForWhichCompiled, true, false), bVar));
            i10++;
        }
    }

    static Version b() {
        Version versionD;
        Iterator it = f55539a.iterator();
        while (it.hasNext()) {
            r6.b bVar = (r6.b) ((Pair) it.next()).second;
            if (Build.VERSION.SDK_INT >= bVar.getMinDeviceApiVersion() && (versionD = d(bVar)) != null) {
                return versionD;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int c(r6.b bVar, r6.b bVar2) {
        return bVar.getVersionForWhichCompiled().compareTo(bVar2.getVersionForWhichCompiled());
    }

    static Version d(r6.b bVar) {
        try {
            return bVar.getVersion();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    public static r6.b findVersionWrapper(@NonNull String str) {
        Version versionB;
        VersionRange versionRange = VersionRange.parseVersionRange(str);
        if (versionRange == null || (versionB = b()) == null || !versionRange.contains(versionB)) {
            return null;
        }
        for (Pair pair : f55539a) {
            if (((VersionRange) pair.first).contains(versionB)) {
                return (r6.b) pair.second;
            }
        }
        return null;
    }
}

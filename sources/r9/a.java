package r9;

import com.ironsource.C3411b4;
import com.unity3d.ads.BuildConfig;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.m;
import kotlin.text.j;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f82347a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet f82348b;

    public a(List initial) {
        Intrinsics.checkNotNullParameter(initial, "initial");
        this.f82347a = initial;
        this.f82348b = new HashSet(initial);
    }

    private final void b(String str) {
        if (this.f82348b.contains(str)) {
            return;
        }
        this.f82348b.add(str);
    }

    private final void c(String str) {
        if (j.startsWith$default(str, C3411b4.j.f36698c, false, 2, (Object) null)) {
            String strSubstring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            b(strSubstring);
        } else if (j.startsWith$default(str, "!", false, 2, (Object) null)) {
            String strSubstring2 = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            e(strSubstring2);
        }
    }

    private final void e(String str) {
        if (Intrinsics.areEqual(str, BuildConfig.FLAVOR)) {
            return;
        }
        this.f82348b.remove(str);
    }

    @Override // r9.b
    public boolean a(List stateGroups) {
        boolean z10;
        Intrinsics.checkNotNullParameter(stateGroups, "stateGroups");
        synchronized (this.f82348b) {
            if (stateGroups.isEmpty()) {
                z10 = true;
                break;
            }
            if (!stateGroups.isEmpty()) {
                Iterator it = stateGroups.iterator();
                while (it.hasNext()) {
                    if (d((String) it.next())) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean d(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "stateGroup"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.util.HashSet r0 = r2.f82348b
            monitor-enter(r0)
            java.lang.String r1 = "default"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r1)     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L1d
            java.util.HashSet r1 = r2.f82348b     // Catch: java.lang.Throwable -> L1b
            boolean r3 = r1.contains(r3)     // Catch: java.lang.Throwable -> L1b
            if (r3 == 0) goto L19
            goto L1d
        L19:
            r3 = 0
            goto L1e
        L1b:
            r3 = move-exception
            goto L20
        L1d:
            r3 = 1
        L1e:
            monitor-exit(r0)
            return r3
        L20:
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: r9.a.d(java.lang.String):boolean");
    }

    @Override // r9.b
    public void a(String stateGroups) {
        Intrinsics.checkNotNullParameter(stateGroups, "stateGroups");
        synchronized (this.f82348b) {
            try {
                List listSplit$default = j.split$default((CharSequence) stateGroups, new String[]{" "}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(b0.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(j.trim((String) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (!j.isBlank((String) obj)) {
                        arrayList2.add(obj);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    c((String) it2.next());
                }
                m mVar = m.f77947a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

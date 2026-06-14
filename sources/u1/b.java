package u1;

import android.app.Activity;
import android.content.Intent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList f82710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList f82711b;

    public b() {
        this.f82710a = null;
        this.f82711b = null;
        this.f82710a = new ArrayList();
        this.f82711b = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0026 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(android.app.Activity r4, android.view.ViewGroup r5, java.lang.String[] r6) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            r3 = this;
            r0 = 0
        L1:
            int r1 = r6.length
            if (r0 >= r1) goto L29
            r1 = r6[r0]
            java.lang.Class r2 = java.lang.Class.forName(r1)     // Catch: java.lang.ClassNotFoundException -> Lb
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 != 0) goto L16
            java.lang.ClassLoader r2 = java.lang.ClassLoader.getSystemClassLoader()     // Catch: java.lang.Throwable -> L26
            java.lang.Class r2 = r2.loadClass(r1)     // Catch: java.lang.Throwable -> L26
        L16:
            java.lang.Object r1 = r2.newInstance()
            boolean r2 = r1 instanceof u1.a
            if (r2 == 0) goto L26
            u1.a r1 = (u1.a) r1
            r3.RegisterSignalReceiver(r1)
            r1.onPluginStart(r4, r5)
        L26:
            int r0 = r0 + 1
            goto L1
        L29:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u1.b.a(android.app.Activity, android.view.ViewGroup, java.lang.String[]):void");
    }

    private void b() {
        for (int i10 = 0; i10 < this.f82711b.size(); i10++) {
        }
    }

    public void LoadPlugins(Activity activity, ViewGroup viewGroup) throws IllegalAccessException, InstantiationException {
        a(activity, viewGroup, d.f82713a);
        a(activity, viewGroup, c.f82712a);
        b();
    }

    public void RegisterSignalReceiver(a aVar) {
        String name = aVar.getClass().getName();
        if (this.f82711b.contains(name)) {
            return;
        }
        this.f82710a.add(aVar);
        this.f82711b.add(name);
    }

    public boolean onActivityResult(int i10, int i11, Intent intent) {
        for (int i12 = 0; i12 < this.f82710a.size(); i12++) {
            if (((a) this.f82710a.get(i12)).onActivityResult(i10, i11, intent)) {
                return true;
            }
        }
        return false;
    }

    public void onPostNativePause() {
        for (int i10 = 0; i10 < this.f82710a.size(); i10++) {
            ((a) this.f82710a.get(i10)).onPostNativePause();
        }
    }

    public void onPostNativeResume() {
        for (int i10 = 0; i10 < this.f82710a.size(); i10++) {
            ((a) this.f82710a.get(i10)).onPostNativeResume();
        }
    }

    public void onPreNativePause() {
        for (int i10 = 0; i10 < this.f82710a.size(); i10++) {
            ((a) this.f82710a.get(i10)).onPreNativePause();
        }
    }

    public void onPreNativeResume() {
        for (int i10 = 0; i10 < this.f82710a.size(); i10++) {
            ((a) this.f82710a.get(i10)).onPreNativeResume();
        }
    }
}

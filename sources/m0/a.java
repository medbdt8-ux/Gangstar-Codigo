package m0;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import m0.f;

/* JADX INFO: loaded from: classes4.dex */
public class a extends d implements SurfaceHolder.Callback, f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ArrayList f79871c = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference f79872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f79873b;

    public a(Context context) {
        super(context);
        a();
    }

    private void a() {
        c cVar = new c(this);
        this.f79873b = cVar;
        f79871c.add(cVar);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
    }

    @Override // m0.f
    public void qdl(e eVar) {
        this.f79872a = new WeakReference(eVar);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator it = f79871c.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null && cVar.qdl() == null) {
                holder.removeCallback(cVar);
                it.remove();
            }
        }
        holder.addCallback(this.f79873b);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        WeakReference weakReference = this.f79872a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((e) this.f79872a.get()).qdl(surfaceHolder, i10, i11, i12);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference weakReference = this.f79872a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((e) this.f79872a.get()).qdl(surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        WeakReference weakReference = this.f79872a;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        ((e) this.f79872a.get()).ud(surfaceHolder);
    }

    @Override // m0.f
    public void qdl(int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i11;
        layoutParams.width = i10;
        setLayoutParams(layoutParams);
    }

    @Override // m0.f
    public View getView() {
        return this;
    }

    public void setWindowVisibilityChangedListener(f.a aVar) {
    }
}

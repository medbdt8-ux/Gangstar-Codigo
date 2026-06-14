package com.gameloft.android.ANMP.GloftGGHM.GLUtils;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.gameloft.android.ANMP.GloftGGHM.DataStorageWrapper;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes5.dex */
public class GPUInfo implements GLSurfaceView.Renderer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f19204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private GLSurfaceView f19205b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Thread f19210h = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f19206c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f19207e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19208f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f19209g = "";

    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (GPUInfo.this.f19206c.equals("") && System.currentTimeMillis() - jCurrentTimeMillis < 500) {
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
            }
        }
    }

    class b extends Thread {
        b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (GPUInfo.this.f19206c.equals("") && System.currentTimeMillis() - jCurrentTimeMillis < 5000) {
                try {
                    Thread.sleep(10L);
                } catch (Exception unused) {
                }
            }
        }
    }

    public GPUInfo(Context context) {
        this.f19204a = context;
    }

    public boolean containsExtension(String str) {
        if (this.f19209g.equals("")) {
            try {
                this.f19210h.start();
                this.f19210h.join();
            } catch (Exception unused) {
            }
        }
        return this.f19209g.contains(str);
    }

    public boolean containsExtensionASTC() {
        return containsExtension("GL_KHR_texture_compression_astc_ldr");
    }

    public String getExtensions() {
        if (this.f19209g.equals("")) {
            try {
                this.f19210h.start();
                this.f19210h.join();
            } catch (Exception unused) {
            }
        }
        return this.f19209g;
    }

    public String getRender() {
        String sharedValue = DataStorageWrapper.getSharedValue("gpuRenderShared");
        if (!TextUtils.isEmpty(sharedValue)) {
            return sharedValue;
        }
        if (this.f19206c.equals("")) {
            try {
                this.f19210h.start();
                this.f19210h.join();
            } catch (Exception unused) {
            }
        }
        DataStorageWrapper.setSharedValue("gpuRenderShared", this.f19206c);
        return this.f19206c;
    }

    public String getRenderNoSpace() {
        if (this.f19206c.equals("")) {
            try {
                this.f19210h.start();
                this.f19210h.join();
            } catch (Exception unused) {
            }
        }
        return this.f19206c.replace(" ", "_");
    }

    public String getVendor() {
        if (this.f19207e.equals("")) {
            try {
                this.f19210h.start();
                this.f19210h.join();
            } catch (Exception unused) {
            }
        }
        return this.f19207e;
    }

    public String getVersion() {
        if (this.f19208f.equals("")) {
            try {
                this.f19210h.start();
                this.f19210h.join();
            } catch (Exception unused) {
            }
        }
        return this.f19208f;
    }

    public void getViewParameter(ViewGroup viewGroup) {
        GLSurfaceView gLSurfaceView = new GLSurfaceView(this.f19204a);
        this.f19205b = gLSurfaceView;
        gLSurfaceView.setEGLContextClientVersion(2);
        this.f19205b.setRenderer(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(15);
        layoutParams.addRule(14);
        viewGroup.addView(this.f19205b, layoutParams);
        new b().start();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i10, int i11) {
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        this.f19206c = gl10.glGetString(7937);
        this.f19207e = gl10.glGetString(7936);
        this.f19208f = gl10.glGetString(7938);
        this.f19209g = gl10.glGetString(7939);
    }
}

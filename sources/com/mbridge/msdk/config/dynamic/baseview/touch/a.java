package com.mbridge.msdk.config.dynamic.baseview.touch;

import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f41364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f41365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f41366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f41367d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f41368e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f41369f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f41370g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f41371h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f41372i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f41373j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f41374k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f41375l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f41376m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f41377n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f41378o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List<C0484a> f41379p = new ArrayList();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f41380q = 0;

    /* JADX INFO: renamed from: com.mbridge.msdk.config.dynamic.baseview.touch.a$a, reason: collision with other inner class name */
    public static class C0484a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f41381a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f41382b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final float f41383c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final float f41384d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f41385e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final float f41386f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f41387g;

        public C0484a(int i10, float f10, float f11, float f12, float f13, float f14, int i11) {
            this.f41381a = i10;
            this.f41382b = f10;
            this.f41383c = f11;
            this.f41384d = f12;
            this.f41385e = f13;
            this.f41386f = f14;
            this.f41387g = i11;
        }
    }

    private float a(MotionEvent motionEvent) {
        return Build.VERSION.SDK_INT >= 29 ? motionEvent.getRawX(motionEvent.getActionIndex()) : motionEvent.getRawX();
    }

    private float b(MotionEvent motionEvent) {
        return Build.VERSION.SDK_INT >= 29 ? motionEvent.getRawY(motionEvent.getActionIndex()) : motionEvent.getRawY();
    }

    private void g(MotionEvent motionEvent) {
        this.f41379p.clear();
        if (Build.VERSION.SDK_INT < 29) {
            this.f41380q = 1;
            this.f41379p.add(new C0484a(motionEvent.getPointerId(0), motionEvent.getRawX(), motionEvent.getRawY(), motionEvent.getPressure(), motionEvent.getSize(), motionEvent.getOrientation(), motionEvent.getToolType(motionEvent.getActionIndex())));
        } else {
            this.f41380q = motionEvent.getPointerCount();
            for (int i10 = 0; i10 < this.f41380q; i10++) {
                this.f41379p.add(new C0484a(motionEvent.getPointerId(i10), motionEvent.getRawX(i10), motionEvent.getRawY(i10), motionEvent.getPressure(i10), motionEvent.getSize(i10), motionEvent.getOrientation(i10), motionEvent.getToolType(i10)));
            }
        }
    }

    private void h(MotionEvent motionEvent) {
        this.f41372i = motionEvent.getPressure();
        this.f41373j = motionEvent.getSize();
        this.f41374k = motionEvent.getOrientation();
        this.f41375l = motionEvent.getToolType(motionEvent.getActionIndex());
    }

    public void c(MotionEvent motionEvent) {
        g(motionEvent);
    }

    public void d(MotionEvent motionEvent) {
        this.f41364a = a(motionEvent);
        this.f41365b = b(motionEvent);
        this.f41370g = System.currentTimeMillis();
        h(motionEvent);
        g(motionEvent);
    }

    public void e(MotionEvent motionEvent) {
        this.f41366c = a(motionEvent);
        this.f41367d = b(motionEvent);
        h(motionEvent);
        g(motionEvent);
    }

    public void f(MotionEvent motionEvent) {
        this.f41368e = a(motionEvent);
        this.f41369f = b(motionEvent);
        this.f41371h = System.currentTimeMillis();
        h(motionEvent);
        g(motionEvent);
    }

    public void c(View view) {
        this.f41378o = view;
        this.f41376m = view.getWidth();
        this.f41377n = view.getHeight();
    }

    private void b(HashMap<String, Object> map) {
        ArrayList arrayList = new ArrayList();
        for (C0484a c0484a : this.f41379p) {
            HashMap map2 = new HashMap();
            map2.put("x", String.valueOf(c0484a.f41382b));
            map2.put("y", String.valueOf(c0484a.f41383c));
            map2.put("pressure", String.valueOf(c0484a.f41384d));
            map2.put(TJAdUnitConstants.String.SIZE, String.valueOf(c0484a.f41385e));
            map2.put("id", Integer.valueOf(c0484a.f41381a));
            arrayList.add(map2);
        }
        map.put("points", arrayList);
    }

    public HashMap<String, Object> a() {
        HashMap<String, Object> map = new HashMap<>();
        a(map);
        b(map);
        d(map);
        c(map);
        return map;
    }

    private void c(HashMap<String, Object> map) {
        map.put("down_x", Float.valueOf(this.f41364a));
        map.put("down_y", Float.valueOf(this.f41365b));
        map.put("down_time", Long.valueOf(this.f41370g));
        map.put("up_x", Float.valueOf(this.f41368e));
        map.put("up_y", Float.valueOf(this.f41369f));
        map.put("up_time", Long.valueOf(this.f41371h));
    }

    private void d(HashMap<String, Object> map) {
        View view = this.f41378o;
        if (view != null) {
            map.put("class_name", view.getClass().getSimpleName());
            String strB = b(this.f41378o);
            map.put("resource_id", strB);
            String strA = a(this.f41378o);
            map.put("content_desc", strA);
            map.put("view_format", String.format("%s#%s(%s)", this.f41378o.getClass().getSimpleName(), strB, strA));
        }
    }

    private void a(HashMap<String, Object> map) {
        map.put("event_name", "touch");
        map.put("event_time", String.valueOf(System.currentTimeMillis()));
        map.put("down_time", String.valueOf(this.f41370g));
    }

    public void c() {
        this.f41369f = 0.0f;
        this.f41368e = 0.0f;
        this.f41367d = 0.0f;
        this.f41366c = 0.0f;
        this.f41365b = 0.0f;
        this.f41364a = 0.0f;
        this.f41371h = 0L;
        this.f41370g = 0L;
        this.f41374k = 0.0f;
        this.f41373j = 0.0f;
        this.f41372i = 0.0f;
        this.f41375l = 0;
        this.f41377n = 0;
        this.f41376m = 0;
        this.f41378o = null;
        this.f41380q = 0;
        this.f41379p.clear();
    }

    private String a(View view) {
        CharSequence contentDescription = view.getContentDescription();
        return contentDescription != null ? contentDescription.toString() : "";
    }

    private String b(View view) {
        if (view.getId() != -1) {
            try {
                return view.getResources().getResourceEntryName(view.getId());
            } catch (Exception unused) {
                return String.valueOf(view.getId());
            }
        }
        return "";
    }

    public C0484a b() {
        if (this.f41379p.isEmpty()) {
            return null;
        }
        return this.f41379p.get(0);
    }
}

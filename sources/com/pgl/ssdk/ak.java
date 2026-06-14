package com.pgl.ssdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes8.dex */
public class ak implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float[] f52814a = {999999.0f, 999999.0f, 999999.0f};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f52815b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile ak f52816c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f52822i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Sensor f52817d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Sensor f52818e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Sensor f52819f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private volatile boolean f52820g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f52821h = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private AtomicReference<a> f52823j = new AtomicReference<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f52824k = 999999;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f52825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float[] f52826b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float[] f52827c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float[] f52828d = null;

        public a(long j10) {
            this.f52825a = j10;
        }
    }

    private ak(Context context) {
        this.f52822i = context;
    }

    public static ak a(Context context) {
        if (f52816c == null) {
            synchronized (ak.class) {
                try {
                    if (f52816c == null) {
                        f52816c = new ak(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (f52815b) {
            f52816c.c();
        }
        return f52816c;
    }

    private void c() {
        if (this.f52821h) {
            return;
        }
        try {
            SensorManager sensorManager = (SensorManager) this.f52822i.getApplicationContext().getSystemService("sensor");
            if (sensorManager != null) {
                this.f52817d = sensorManager.getDefaultSensor(1);
                this.f52818e = sensorManager.getDefaultSensor(2);
                this.f52819f = sensorManager.getDefaultSensor(4);
            }
        } catch (Exception unused) {
        }
        this.f52821h = true;
    }

    private void e() {
        this.f52824k = -1L;
        this.f52820g = false;
        try {
            SensorManager sensorManager = (SensorManager) this.f52822i.getApplicationContext().getSystemService("sensor");
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
        } catch (Exception unused) {
        }
    }

    public Object[] b() {
        Object[] objArr = new Object[6];
        a aVar = this.f52823j.get();
        if (!f52815b || aVar == null) {
            a(objArr);
            return objArr;
        }
        int i10 = 0;
        do {
            if ((this.f52817d == null || aVar.f52826b != null) && ((this.f52818e == null || aVar.f52827c != null) && (this.f52819f == null || aVar.f52828d != null))) {
                break;
            }
            az.a(50L);
            i10++;
        } while (i10 <= 20);
        e();
        this.f52820g = false;
        a(objArr, aVar);
        this.f52823j.set(null);
        return objArr;
    }

    public boolean d() {
        if (this.f52817d != null) {
            try {
                SensorManager sensorManager = (SensorManager) this.f52822i.getApplicationContext().getSystemService("sensor");
                if (sensorManager != null) {
                    boolean zRegisterListener = sensorManager.registerListener(this, this.f52817d, 2);
                    Sensor sensor = this.f52818e;
                    if (sensor != null) {
                        sensorManager.registerListener(this, sensor, 2);
                    }
                    Sensor sensor2 = this.f52819f;
                    if (sensor2 != null) {
                        sensorManager.registerListener(this, sensor2, 2);
                    }
                    if (zRegisterListener) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        this.f52824k = jCurrentTimeMillis;
                        this.f52823j.set(new a(jCurrentTimeMillis));
                        this.f52820g = true;
                    } else {
                        e();
                    }
                }
            } catch (Throwable unused) {
                e();
            }
        }
        return this.f52820g;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        a aVar = this.f52823j.get();
        if (aVar == null) {
            return;
        }
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            if (aVar.f52826b == null) {
                aVar.f52826b = sensorEvent.values;
            }
        } else if (type == 2) {
            if (aVar.f52827c == null) {
                aVar.f52827c = sensorEvent.values;
            }
        } else if (type == 4 && aVar.f52828d == null) {
            aVar.f52828d = sensorEvent.values;
        }
    }

    private static void a(Object[] objArr) {
        Float fValueOf = Float.valueOf(999999.0f);
        objArr[0] = fValueOf;
        objArr[1] = fValueOf;
        objArr[2] = fValueOf;
        objArr[3] = 999999L;
        float[] fArr = f52814a;
        objArr[4] = fArr;
        objArr[5] = fArr;
    }

    private static void a(Object[] objArr, a aVar) {
        float[] fArrA;
        float[] fArr = aVar.f52826b;
        if (fArr != null) {
            float[] fArr2 = aVar.f52827c;
            if (fArr2 != null) {
                fArrA = a(objArr, fArr, fArr2);
            } else {
                fArrA = a(objArr, fArr);
            }
            objArr[0] = Float.valueOf(fArrA[0]);
            objArr[1] = Float.valueOf(fArrA[1]);
            objArr[2] = Float.valueOf(fArrA[2]);
            objArr[4] = aVar.f52826b;
        } else {
            objArr[0] = Float.valueOf(999999.0f);
            objArr[1] = Float.valueOf(999999.0f);
            objArr[2] = Float.valueOf(999999.0f);
            objArr[4] = f52814a;
        }
        objArr[3] = Long.valueOf(aVar.f52825a);
        float[] fArr3 = aVar.f52828d;
        if (fArr3 != null) {
            objArr[5] = fArr3;
        } else {
            objArr[5] = f52814a;
        }
    }

    private static float[] a(Object[] objArr, float[] fArr, float[] fArr2) {
        float[] fArr3 = new float[9];
        SensorManager.getRotationMatrix(fArr3, new float[9], fArr, fArr2);
        SensorManager.getOrientation(fArr3, new float[3]);
        return new float[]{(((float) Math.toDegrees(r2[0])) + 360.0f) % 360.0f, (((float) Math.toDegrees(r2[1])) + 360.0f) % 360.0f, (((float) Math.toDegrees(r2[2])) + 360.0f) % 360.0f};
    }

    private static float[] a(Object[] objArr, float[] fArr) {
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float fSqrt = 1.0f / ((float) Math.sqrt(((f10 * f10) + (f11 * f11)) + (f12 * f12)));
        return new float[]{999999.0f, (((float) Math.toDegrees((float) Math.asin(-(f11 * fSqrt)))) + 360.0f) % 360.0f, (((float) Math.toDegrees((float) Math.atan2(-(f10 * fSqrt), f12 * fSqrt))) + 360.0f) % 360.0f};
    }

    public void a() {
        if (!f52815b || this.f52820g) {
            return;
        }
        d();
    }
}

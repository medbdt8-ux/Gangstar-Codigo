package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.app.Activity;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import android.view.ViewGroup;
import java.util.Arrays;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes5.dex */
public class SensorPlugin implements u1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Activity f19494a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static SensorEventListener f19495b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static SensorManager f19496c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Sensor f19497d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static float[] f19498e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f19499f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f19500g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f19501h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Sensor f19502i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f19503j = false;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (SensorPlugin.f19500g) {
                boolean unused = SensorPlugin.f19500g = false;
                SensorPlugin.TurnOffAccelerometer();
            }
        }
    }

    public static void DetectEmulator(float[] fArr) {
        float[] fArr2 = f19498e;
        if (fArr2 == null || fArr == null) {
            return;
        }
        if (Arrays.equals(fArr2, fArr)) {
            f19501h = true;
        }
        f19500g = false;
        TurnOffAccelerometer();
    }

    public static void InitSensor() {
        SensorManager sensorManager = (SensorManager) f19494a.getSystemService("sensor");
        f19496c = sensorManager;
        if (sensorManager != null) {
            f19495b = new y();
            if (f19496c.getDefaultSensor(1) != null) {
                f19497d = f19496c.getDefaultSensor(1);
            }
            if (Build.VERSION.SDK_INT >= 30 && f19496c.getDefaultSensor(36) != null) {
                f19502i = f19496c.getDefaultSensor(36);
            }
        }
        StartDetectEmulator();
    }

    public static boolean IsEmulator() {
        while (f19500g) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused) {
            }
        }
        return f19501h;
    }

    public static void OnAccelerometerValueChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float[] fArr2 = {(fArr[0] / (-9.80665f)) + 0.0f, (fArr[1] / (-9.80665f)) + 0.0f, (fArr[2] / (-9.80665f)) + 0.0f};
        if (f19500g) {
            DetectEmulator(fArr2);
        }
        f19498e = fArr2;
    }

    public static void OnHingeAngleValueChanged(SensorEvent sensorEvent) {
        JNIBridge.NativeOnHingeAngleValueChanged(sensorEvent.values[0]);
    }

    public static void RegisterAccelerometerListener() {
        f19496c.registerListener(f19495b, f19497d, 3);
    }

    public static void RegisterHingeAngleListener() {
        Sensor sensor = f19502i;
        if (sensor != null) {
            f19496c.registerListener(f19495b, sensor, 3);
        }
    }

    public static void StartDetectEmulator() {
        f19500g = true;
        f19501h = false;
        TurnOnAccelerometer();
        TurnOnHingeAngle();
        new Timer().schedule(new a(), 1000L);
    }

    public static void TurnOffAccelerometer() {
        f19499f = false;
        UnregisterAccelerometerListener();
    }

    public static void TurnOffHingeAngle() {
        f19503j = false;
        UnregisterHingeAngleListener();
    }

    public static void TurnOnAccelerometer() {
        f19499f = true;
        RegisterAccelerometerListener();
    }

    public static void TurnOnHingeAngle() {
        f19503j = true;
        RegisterHingeAngleListener();
    }

    public static void UnregisterAccelerometerListener() {
        f19496c.unregisterListener(f19495b, f19497d);
    }

    public static void UnregisterHingeAngleListener() {
        Sensor sensor = f19502i;
        if (sensor != null) {
            f19496c.unregisterListener(f19495b, sensor);
        }
    }

    @Override // u1.a
    public boolean onActivityResult(int i10, int i11, Intent intent) {
        return false;
    }

    @Override // u1.a
    public void onPluginStart(Activity activity, ViewGroup viewGroup) {
        f19494a = activity;
        InitSensor();
    }

    @Override // u1.a
    public void onPostNativePause() {
    }

    @Override // u1.a
    public void onPostNativeResume() {
        if (f19499f) {
            RegisterAccelerometerListener();
        }
        if (f19503j) {
            RegisterHingeAngleListener();
        }
    }

    @Override // u1.a
    public void onPreNativePause() {
        if (f19499f) {
            UnregisterAccelerometerListener();
        }
        if (f19503j) {
            UnregisterHingeAngleListener();
        }
    }

    @Override // u1.a
    public void onPreNativeResume() {
    }
}

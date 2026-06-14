package com.applovin.impl;

import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.SessionTracker;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class w4 implements SensorEventListener, AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f9743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0 f9744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Sensor f9745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Sensor f9746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f9747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float[] f9748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f9749h;

    public w4(com.applovin.impl.sdk.k kVar) {
        this.f9747f = kVar;
        f0 f0Var = new f0();
        this.f9744c = f0Var;
        this.f9745d = f0Var.a(9);
        this.f9746e = f0Var.a(4);
        this.f9742a = ((Integer) kVar.a(x4.f9862h4)).intValue();
        this.f9743b = ((Float) kVar.a(x4.f9853g4)).floatValue();
    }

    public float a() {
        if (this.f9748g == null) {
            return 0.0f;
        }
        return (float) Math.toDegrees(Math.acos(r0[2] / 9.81f));
    }

    public float b() {
        return this.f9749h;
    }

    public void c() {
        if (Boolean.parseBoolean(this.f9747f.n0().getExtraParameters().get("disable_sensor_data_collection"))) {
            return;
        }
        this.f9744c.b(this);
        if (((Boolean) this.f9747f.o0().a(x4.f9835e4)).booleanValue()) {
            this.f9744c.b(this, this.f9745d, (int) TimeUnit.MILLISECONDS.toMicros(this.f9742a), this.f9747f.O());
        }
        if (((Boolean) this.f9747f.o0().a(x4.f9844f4)).booleanValue()) {
            this.f9744c.b(this, this.f9746e, (int) TimeUnit.MILLISECONDS.toMicros(this.f9742a), this.f9747f.O());
        }
        AppLovinBroadcastManager.unregisterReceiver(this);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f9744c.b(this);
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            c();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 9) {
            this.f9748g = sensorEvent.values;
        } else if (sensorEvent.sensor.getType() == 4) {
            float f10 = this.f9749h * this.f9743b;
            this.f9749h = f10;
            this.f9749h = f10 + Math.abs(sensorEvent.values[0]) + Math.abs(sensorEvent.values[1]) + Math.abs(sensorEvent.values[2]);
        }
    }
}

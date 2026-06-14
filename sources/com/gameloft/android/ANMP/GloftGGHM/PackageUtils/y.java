package com.gameloft.android.ANMP.GloftGGHM.PackageUtils;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
class y implements SensorEventListener {
    y() {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i10) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() == 1) {
            SensorPlugin.OnAccelerometerValueChanged(sensorEvent);
        }
        if (Build.VERSION.SDK_INT < 30 || sensorEvent.sensor.getType() != 36) {
            return;
        }
        SensorPlugin.OnHingeAngleValueChanged(sensorEvent);
    }
}

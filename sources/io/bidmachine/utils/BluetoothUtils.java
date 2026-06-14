package io.bidmachine.utils;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.bidmachine.core.Utils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"MissingPermission"})
public class BluetoothUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f65030a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f65031b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BluetoothProfile.ServiceListener f65032c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f65033d = false;

    class a implements BluetoothProfile.ServiceListener {
        a() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i10, BluetoothProfile bluetoothProfile) {
            BluetoothUtils.f65031b.put(Integer.valueOf(i10), bluetoothProfile);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i10) {
        }
    }

    static {
        int[] iArr = {1};
        f65030a = iArr;
        f65031b = new HashMap(iArr.length);
    }

    private static Set b(Context context, Integer num) {
        HashSet hashSet = null;
        if (!Utils.isPermissionGranted(context, "android.permission.BLUETOOTH")) {
            return null;
        }
        try {
            if (BluetoothAdapter.getDefaultAdapter() == null) {
                return null;
            }
            HashSet hashSet2 = new HashSet();
            try {
                for (Map.Entry entry : f65031b.entrySet()) {
                    if (num == null || ((Integer) entry.getKey()).equals(num)) {
                        BluetoothProfile bluetoothProfile = (BluetoothProfile) entry.getValue();
                        if (bluetoothProfile != null) {
                            Iterator<BluetoothDevice> it = bluetoothProfile.getConnectedDevices().iterator();
                            while (it.hasNext()) {
                                String name = it.next().getName();
                                if (!TextUtils.isEmpty(name)) {
                                    hashSet2.add(name);
                                }
                            }
                        }
                    }
                }
                return hashSet2;
            } catch (Exception unused) {
                hashSet = hashSet2;
            }
        } catch (Exception unused2) {
        }
        return hashSet;
    }

    @Nullable
    public static Set<String> getConnectedHeadsets(@NonNull Context context) {
        return b(context, 1);
    }

    @Nullable
    public static Boolean isHeadsetConnected(@NonNull Context context) {
        if (!Utils.isPermissionGranted(context, "android.permission.BLUETOOTH")) {
            return null;
        }
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            boolean z10 = true;
            if ((defaultAdapter != null ? defaultAdapter.getProfileConnectionState(1) : -1) != 2) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void register(@Nullable Context context) {
        if (context == null || context.getApplicationContext() == null || f65033d || !Utils.isPermissionGranted(context, "android.permission.BLUETOOTH")) {
            return;
        }
        try {
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (defaultAdapter == null) {
                return;
            }
            for (int i10 : f65030a) {
                defaultAdapter.getProfileProxy(context.getApplicationContext(), f65032c, i10);
            }
        } catch (Exception unused) {
        }
        f65033d = true;
    }
}

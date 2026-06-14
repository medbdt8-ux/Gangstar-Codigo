package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;

/* JADX INFO: loaded from: classes7.dex */
public class a extends Fragment {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f37617b = "com.ironsource.lifecycle.IronsourceLifecycleFragment";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InterfaceC0450a f37618a;

    /* JADX INFO: renamed from: com.ironsource.lifecycle.a$a, reason: collision with other inner class name */
    interface InterfaceC0450a {
        void a(Activity activity);

        void b(Activity activity);

        void onResume(Activity activity);
    }

    static a a(Activity activity) {
        return (a) activity.getFragmentManager().findFragmentByTag(f37617b);
    }

    static void b(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager == null || fragmentManager.findFragmentByTag(f37617b) != null) {
            return;
        }
        fragmentManager.beginTransaction().add(new a(), f37617b).commit();
        fragmentManager.executePendingTransactions();
    }

    private void c(InterfaceC0450a interfaceC0450a) {
        if (interfaceC0450a != null) {
            interfaceC0450a.a(getActivity());
        }
    }

    void d(InterfaceC0450a interfaceC0450a) {
        this.f37618a = interfaceC0450a;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(this.f37618a);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f37618a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        b(this.f37618a);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        c(this.f37618a);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
    }

    private void a(InterfaceC0450a interfaceC0450a) {
        if (interfaceC0450a != null) {
            interfaceC0450a.b(getActivity());
        }
    }

    private void b(InterfaceC0450a interfaceC0450a) {
        if (interfaceC0450a != null) {
            interfaceC0450a.onResume(getActivity());
        }
    }
}

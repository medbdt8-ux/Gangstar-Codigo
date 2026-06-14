package com.bumptech.glide.manager;

import android.R;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.a;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.Util;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class r implements Handler.Callback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final b f11088l = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile com.bumptech.glide.g f11089a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Handler f11092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f11093f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final k f11097j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final n f11098k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f11090b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f11091c = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayMap f11094g = new ArrayMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ArrayMap f11095h = new ArrayMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Bundle f11096i = new Bundle();

    class a implements b {
        a() {
        }

        @Override // com.bumptech.glide.manager.r.b
        @NonNull
        public com.bumptech.glide.g build(@NonNull Glide glide, @NonNull l lVar, @NonNull s sVar, @NonNull Context context) {
            return new com.bumptech.glide.g(glide, lVar, sVar, context);
        }
    }

    public interface b {
        @NonNull
        com.bumptech.glide.g build(@NonNull Glide glide, @NonNull l lVar, @NonNull s sVar, @NonNull Context context);
    }

    public r(@Nullable b bVar, com.bumptech.glide.c cVar) {
        bVar = bVar == null ? f11088l : bVar;
        this.f11093f = bVar;
        this.f11092e = new Handler(Looper.getMainLooper(), this);
        this.f11098k = new n(bVar);
        this.f11097j = b(cVar);
    }

    private static void a(Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static k b(com.bumptech.glide.c cVar) {
        return (HardwareConfigState.f10968h && HardwareConfigState.f10967g) ? cVar.isEnabled(a.e.class) ? new i() : new j() : new g();
    }

    private static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    private void d(FragmentManager fragmentManager, ArrayMap arrayMap) {
        if (Build.VERSION.SDK_INT < 26) {
            e(fragmentManager, arrayMap);
            return;
        }
        for (Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                arrayMap.put(fragment.getView(), fragment);
                d(fragment.getChildFragmentManager(), arrayMap);
            }
        }
    }

    private void e(FragmentManager fragmentManager, ArrayMap arrayMap) {
        Fragment fragment;
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            this.f11096i.putInt("key", i10);
            try {
                fragment = fragmentManager.getFragment(this.f11096i, "key");
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                arrayMap.put(fragment.getView(), fragment);
                d(fragment.getChildFragmentManager(), arrayMap);
            }
            i10 = i11;
        }
    }

    private static void f(Collection collection, Map map) {
        if (collection == null) {
            return;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            androidx.fragment.app.Fragment fragment = (androidx.fragment.app.Fragment) it.next();
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                f(fragment.getChildFragmentManager().getFragments(), map);
            }
        }
    }

    private Fragment g(View view, Activity activity) {
        this.f11095h.clear();
        d(activity.getFragmentManager(), this.f11095h);
        View viewFindViewById = activity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (Fragment) this.f11095h.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f11095h.clear();
        return fragment;
    }

    private androidx.fragment.app.Fragment h(View view, FragmentActivity fragmentActivity) {
        this.f11094g.clear();
        f(fragmentActivity.getSupportFragmentManager().getFragments(), this.f11094g);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        androidx.fragment.app.Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = (androidx.fragment.app.Fragment) this.f11094g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f11094g.clear();
        return fragment;
    }

    private com.bumptech.glide.g i(Context context, FragmentManager fragmentManager, Fragment fragment, boolean z10) {
        p pVarL = l(fragmentManager, fragment);
        com.bumptech.glide.g requestManager = pVarL.getRequestManager();
        if (requestManager == null) {
            requestManager = this.f11093f.build(Glide.get(context), pVarL.c(), pVarL.getRequestManagerTreeNode(), context);
            if (z10) {
                requestManager.onStart();
            }
            pVarL.setRequestManager(requestManager);
        }
        return requestManager;
    }

    private com.bumptech.glide.g j(Context context) {
        if (this.f11089a == null) {
            synchronized (this) {
                try {
                    if (this.f11089a == null) {
                        this.f11089a = this.f11093f.build(Glide.get(context.getApplicationContext()), new com.bumptech.glide.manager.b(), new h(), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f11089a;
    }

    private p l(FragmentManager fragmentManager, Fragment fragment) {
        p pVar = (p) this.f11090b.get(fragmentManager);
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = (p) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (pVar2 == null) {
            pVar2 = new p();
            pVar2.h(fragment);
            this.f11090b.put(fragmentManager, pVar2);
            fragmentManager.beginTransaction().add(pVar2, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f11092e.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return pVar2;
    }

    private v n(androidx.fragment.app.FragmentManager fragmentManager, androidx.fragment.app.Fragment fragment) {
        v vVar = (v) this.f11091c.get(fragmentManager);
        if (vVar != null) {
            return vVar;
        }
        v vVar2 = (v) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (vVar2 == null) {
            vVar2 = new v();
            vVar2.u(fragment);
            this.f11091c.put(fragmentManager, vVar2);
            fragmentManager.beginTransaction().add(vVar2, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.f11092e.obtainMessage(2, fragmentManager).sendToTarget();
        }
        return vVar2;
    }

    private static boolean o(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    private boolean p(FragmentManager fragmentManager, boolean z10) {
        p pVar = (p) this.f11090b.get(fragmentManager);
        p pVar2 = (p) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (pVar2 == pVar) {
            return true;
        }
        if (pVar2 != null && pVar2.getRequestManager() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + pVar2 + " New: " + pVar);
        }
        if (z10 || fragmentManager.isDestroyed()) {
            if (Log.isLoggable("RMRetriever", 5)) {
                if (fragmentManager.isDestroyed()) {
                    Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added");
                } else {
                    Log.w("RMRetriever", "Tried adding Fragment twice and failed twice, giving up!");
                }
            }
            pVar.c().a();
            return true;
        }
        FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(pVar, "com.bumptech.glide.manager");
        if (pVar2 != null) {
            fragmentTransactionAdd.remove(pVar2);
        }
        fragmentTransactionAdd.commitAllowingStateLoss();
        this.f11092e.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
        if (Log.isLoggable("RMRetriever", 3)) {
            Log.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
        }
        return false;
    }

    private boolean q(androidx.fragment.app.FragmentManager fragmentManager, boolean z10) {
        v vVar = (v) this.f11091c.get(fragmentManager);
        v vVar2 = (v) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (vVar2 == vVar) {
            return true;
        }
        if (vVar2 != null && vVar2.getRequestManager() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + vVar2 + " New: " + vVar);
        }
        if (z10 || fragmentManager.isDestroyed()) {
            if (fragmentManager.isDestroyed()) {
                if (Log.isLoggable("RMRetriever", 5)) {
                    Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                }
            } else if (Log.isLoggable("RMRetriever", 6)) {
                Log.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
            }
            vVar.o().a();
            return true;
        }
        androidx.fragment.app.FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(vVar, "com.bumptech.glide.manager");
        if (vVar2 != null) {
            fragmentTransactionAdd.remove(vVar2);
        }
        fragmentTransactionAdd.commitNowAllowingStateLoss();
        this.f11092e.obtainMessage(2, 1, 0, fragmentManager).sendToTarget();
        if (Log.isLoggable("RMRetriever", 3)) {
            Log.d("RMRetriever", "We failed to add our Fragment the first time around, trying again...");
        }
        return false;
    }

    @NonNull
    public com.bumptech.glide.g get(@NonNull Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (Util.isOnMainThread() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return get((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return get((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return get(contextWrapper.getBaseContext());
                }
            }
        }
        return j(context);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        androidx.fragment.app.FragmentManager fragmentManager;
        androidx.fragment.app.FragmentManager fragmentManager2;
        boolean z10 = true;
        boolean z11 = false;
        boolean z12 = message.arg1 == 1;
        int i10 = message.what;
        Object objRemove = null;
        if (i10 == 1) {
            FragmentManager fragmentManager3 = (FragmentManager) message.obj;
            if (p(fragmentManager3, z12)) {
                objRemove = this.f11090b.remove(fragmentManager3);
                fragmentManager2 = fragmentManager3;
                z11 = true;
                fragmentManager = fragmentManager2;
            }
            fragmentManager = null;
            z11 = true;
            z10 = false;
        } else if (i10 != 2) {
            z10 = false;
            fragmentManager = null;
        } else {
            androidx.fragment.app.FragmentManager fragmentManager4 = (androidx.fragment.app.FragmentManager) message.obj;
            if (q(fragmentManager4, z12)) {
                objRemove = this.f11091c.remove(fragmentManager4);
                fragmentManager2 = fragmentManager4;
                z11 = true;
                fragmentManager = fragmentManager2;
            }
            fragmentManager = null;
            z11 = true;
            z10 = false;
        }
        if (Log.isLoggable("RMRetriever", 5) && z10 && objRemove == null) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + fragmentManager);
        }
        return z11;
    }

    p k(Activity activity) {
        return l(activity.getFragmentManager(), null);
    }

    v m(androidx.fragment.app.FragmentManager fragmentManager) {
        return n(fragmentManager, null);
    }

    @NonNull
    public com.bumptech.glide.g get(@NonNull FragmentActivity fragmentActivity) {
        if (Util.isOnBackgroundThread()) {
            return get(fragmentActivity.getApplicationContext());
        }
        a(fragmentActivity);
        this.f11097j.registerSelf(fragmentActivity);
        boolean zO = o(fragmentActivity);
        return this.f11098k.b(fragmentActivity, Glide.get(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), zO);
    }

    @NonNull
    public com.bumptech.glide.g get(@NonNull androidx.fragment.app.Fragment fragment) {
        Preconditions.checkNotNull(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (Util.isOnBackgroundThread()) {
            return get(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f11097j.registerSelf(fragment.getActivity());
        }
        androidx.fragment.app.FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        return this.f11098k.b(context, Glide.get(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    @NonNull
    @Deprecated
    public com.bumptech.glide.g get(@NonNull Activity activity) {
        if (Util.isOnBackgroundThread()) {
            return get(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return get((FragmentActivity) activity);
        }
        a(activity);
        this.f11097j.registerSelf(activity);
        return i(activity, activity.getFragmentManager(), null, o(activity));
    }

    @NonNull
    public com.bumptech.glide.g get(@NonNull View view) {
        if (Util.isOnBackgroundThread()) {
            return get(view.getContext().getApplicationContext());
        }
        Preconditions.checkNotNull(view);
        Preconditions.checkNotNull(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityC = c(view.getContext());
        if (activityC == null) {
            return get(view.getContext().getApplicationContext());
        }
        if (activityC instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityC;
            androidx.fragment.app.Fragment fragmentH = h(view, fragmentActivity);
            return fragmentH != null ? get(fragmentH) : get(fragmentActivity);
        }
        Fragment fragmentG = g(view, activityC);
        if (fragmentG == null) {
            return get(activityC);
        }
        return get(fragmentG);
    }

    @NonNull
    @TargetApi(17)
    @Deprecated
    public com.bumptech.glide.g get(@NonNull Fragment fragment) {
        if (fragment.getActivity() != null) {
            if (!Util.isOnBackgroundThread()) {
                if (fragment.getActivity() != null) {
                    this.f11097j.registerSelf(fragment.getActivity());
                }
                return i(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
            }
            return get(fragment.getActivity().getApplicationContext());
        }
        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
    }
}

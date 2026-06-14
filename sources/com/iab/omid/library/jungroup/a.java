package com.iab.omid.library.jungroup;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.WindowManager;
import com.iab.omid.library.jungroup.devicevolume.d;
import com.iab.omid.library.jungroup.internal.e;
import com.iab.omid.library.jungroup.internal.g;
import com.iab.omid.library.jungroup.internal.j;
import com.iab.omid.library.jungroup.utils.f;
import com.iab.omid.library.jungroup.utils.i;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f33306a = new c();

    public static void a(Context context) {
        c cVar = f33306a;
        Context applicationContext = context.getApplicationContext();
        i.a("Application Context cannot be null", applicationContext);
        if (cVar.f33354a) {
            return;
        }
        cVar.f33354a = true;
        if (j.f33383f == null) {
            j.f33383f = new j(new d(), new com.iab.omid.library.jungroup.devicevolume.b());
        }
        j jVar = j.f33383f;
        jVar.f33386c.getClass();
        com.iab.omid.library.jungroup.devicevolume.a aVar = new com.iab.omid.library.jungroup.devicevolume.a();
        d dVar = jVar.f33385b;
        Handler handler = new Handler();
        dVar.getClass();
        jVar.f33387d = new com.iab.omid.library.jungroup.devicevolume.c(handler, applicationContext, aVar, jVar);
        com.iab.omid.library.jungroup.internal.b.f33366d.a(applicationContext);
        com.iab.omid.library.jungroup.utils.a.a(applicationContext);
        WindowManager windowManager = com.iab.omid.library.jungroup.utils.d.f33406a;
        com.iab.omid.library.jungroup.utils.d.f33408c = applicationContext.getResources().getDisplayMetrics().density;
        com.iab.omid.library.jungroup.utils.d.f33406a = (WindowManager) applicationContext.getSystemService("window");
        applicationContext.registerReceiver(new f(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
        g.f33377b.f33378a = applicationContext.getApplicationContext();
        com.iab.omid.library.jungroup.internal.a aVar2 = com.iab.omid.library.jungroup.internal.a.f33360f;
        if (aVar2.f33363c) {
            return;
        }
        aVar2.f33364d.a(applicationContext);
        e eVar = aVar2.f33364d;
        eVar.f33372c = aVar2;
        eVar.b();
        aVar2.f33365e = aVar2.f33364d.f33371b;
        aVar2.f33363c = true;
    }
}

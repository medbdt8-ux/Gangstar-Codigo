package com.bykv.vk.openvk.qdl.qdl.ud.qdl.ud;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;
import n0.a;
import r0.b;

/* JADX INFO: loaded from: classes4.dex */
public class lnr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f11594a = new ConcurrentHashMap();

    public static synchronized void qdl(Context context, com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr lnrVar, a.InterfaceC1090a interfaceC1090a) {
        if (lnrVar == null) {
            return;
        }
        try {
            ConcurrentHashMap concurrentHashMap = f11594a;
            b bVar = (b) concurrentHashMap.get(lnrVar.yt());
            if (bVar == null) {
                bVar = new b(context, lnrVar);
                concurrentHashMap.put(lnrVar.yt(), bVar);
                lnrVar.mo();
                lnrVar.yt();
            }
            bVar.qdl(interfaceC1090a);
            lnrVar.mo();
            lnrVar.yt();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void qdl(com.bykv.vk.openvk.qdl.qdl.qdl.lnr.lnr lnrVar) {
        try {
            b bVar = (b) f11594a.remove(lnrVar.yt());
            if (bVar != null) {
                bVar.qdl(true);
            }
            lnrVar.mo();
            lnrVar.yt();
        } catch (Throwable th) {
            throw th;
        }
    }
}

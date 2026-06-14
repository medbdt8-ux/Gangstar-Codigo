package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.i;
import com.bykv.vk.openvk.preload.a.l;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class j<IN, OUT> extends l<IN, OUT> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f11297d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.a.d
    public final Object a(b<OUT> bVar, IN in) throws Throwable {
        new m(bVar);
        this.f11297d = a(in);
        l.a aVar = a().get(this.f11297d);
        while (aVar != null) {
            List<h> list = aVar.f11300a;
            try {
                Object objA = c.a(list, bVar.f11293a, this).a(in);
                return !l.a(list) ? objA : bVar.a(objA);
            } catch (i.a e10) {
                Throwable cause = e10.getCause();
                new m(bVar);
                this.f11297d = a(in, cause, this.f11297d);
                aVar = a().get(this.f11297d);
            } catch (Throwable th) {
                new m(bVar);
                this.f11297d = a(in, th, this.f11297d);
                aVar = a().get(this.f11297d);
            }
        }
        throw new IllegalArgumentException("can not found branch，branch name is：" + this.f11297d);
    }

    protected abstract String a(IN in);

    protected abstract String a(IN in, Throwable th, String str);
}

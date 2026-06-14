package io.bidmachine.iab.vast;

import android.os.Bundle;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class VastUrlProcessorRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static List f56859a = new a();

    class a extends ArrayList {
        a() {
            add(new g7.a());
        }
    }

    public interface b {
        void onUrlReady(@Nullable String str);
    }

    @Nullable
    public static String processUrl(@Nullable String str, @Nullable Bundle bundle) {
        if (str == null) {
            return null;
        }
        Iterator it = f56859a.iterator();
        while (it.hasNext()) {
            str = ((g7.b) it.next()).prepare(str, bundle);
        }
        return str;
    }

    public static void processUrls(@Nullable List<String> list, @Nullable Bundle bundle, @Nullable b bVar) {
        if (list == null || list.isEmpty() || bVar == null) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            bVar.onUrlReady(processUrl(it.next(), bundle));
        }
    }

    public static void register(g7.b bVar) {
        f56859a.add(bVar);
    }

    public static void unregister(g7.b bVar) {
        f56859a.remove(bVar);
    }
}

package u4;

import android.content.Context;
import androidx.annotation.NonNull;
import com.helpshift.util.network.connectivity.HSConnectivityStatus;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class c implements d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u4.a f82727c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f82726b = Collections.synchronizedSet(new LinkedHashSet());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f82725a = new b();

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f82728a;

        static {
            int[] iArr = new int[HSConnectivityStatus.values().length];
            f82728a = iArr;
            try {
                iArr[HSConnectivityStatus.CONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f82728a[HSConnectivityStatus.NOT_CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void a(Context context) {
        if (this.f82727c == null) {
            this.f82727c = this.f82725a.getOSConnectivityManager(context);
        }
    }

    private void b() {
        this.f82727c.startListeningConnectivityChange(this);
    }

    private void c() {
        u4.a aVar = this.f82727c;
        if (aVar == null) {
            return;
        }
        aVar.stopListeningConnectivityChange();
        this.f82727c = null;
    }

    @Override // u4.d
    public void onNetworkAvailable() {
        if (this.f82726b.isEmpty()) {
            return;
        }
        Iterator it = this.f82726b.iterator();
        while (it.hasNext()) {
            ((d) it.next()).onNetworkAvailable();
        }
    }

    @Override // u4.d
    public void onNetworkUnavailable() {
        if (this.f82726b.isEmpty()) {
            return;
        }
        Iterator it = this.f82726b.iterator();
        while (it.hasNext()) {
            ((d) it.next()).onNetworkUnavailable();
        }
    }

    public synchronized void registerNetworkConnectivityListener(Context context, @NonNull d dVar) {
        try {
            boolean zIsEmpty = this.f82726b.isEmpty();
            this.f82726b.add(dVar);
            a(context);
            if (zIsEmpty) {
                b();
            } else {
                int i10 = a.f82728a[this.f82727c.getConnectivityStatus().ordinal()];
                if (i10 == 1) {
                    dVar.onNetworkAvailable();
                } else if (i10 == 2) {
                    dVar.onNetworkUnavailable();
                }
            }
        } finally {
        }
    }

    public synchronized void unregisterNetworkConnectivityListener(@NonNull d dVar) {
        this.f82726b.remove(dVar);
        if (this.f82726b.isEmpty()) {
            c();
        }
    }
}

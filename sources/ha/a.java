package ha;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import com.ironsource.C3411b4;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: loaded from: classes9.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f55052a;

    public a(@NonNull String str) {
        this.f55052a = str;
    }

    private static String b(Throwable th) {
        StringWriter stringWriter = new StringWriter(256);
        PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
        th.printStackTrace(printWriter);
        printWriter.flush();
        return stringWriter.toString();
    }

    protected String a(Object obj, String str, ga.b bVar, Throwable th) {
        StringBuilder sb2 = new StringBuilder();
        if (obj != null) {
            sb2.append(C3411b4.j.f36700d);
            sb2.append(obj);
            sb2.append("] ");
        }
        if (str != null) {
            sb2.append(str);
        } else if (bVar != null) {
            sb2.append((String) bVar.get());
        }
        if (th != null) {
            if (sb2.length() != 0) {
                sb2.append("\n");
            }
            sb2.append(b(th));
        }
        return sb2.toString();
    }

    protected boolean c(int i10) {
        return true;
    }

    @Override // ha.c
    public void d(@NonNull Object obj, @NonNull String str) {
        g(3, obj, str, null, null);
    }

    @Override // ha.c
    public void e(@NonNull Object obj, @NonNull String str) {
        g(6, obj, str, null, null);
    }

    protected void f(int i10, String str) {
        if (str.length() <= 1000) {
            h(i10, this.f55052a, str);
            return;
        }
        int length = (str.length() + RoomDatabase.MAX_BIND_PARAMETER_CNT) / 1000;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = i12 + 1000;
            h(i10, this.f55052a, str.substring(i12, Math.min(str.length(), i13)));
            i11++;
            i12 = i13;
        }
    }

    protected void g(int i10, Object obj, String str, ga.b bVar, Throwable th) {
        if (c(i10)) {
            f(i10, a(obj, str, bVar, th));
        }
    }

    protected void h(int i10, String str, String str2) {
        Log.println(i10, str, str2);
    }

    @Override // ha.c
    public void w(@NonNull Object obj, @NonNull String str) {
        g(5, obj, str, null, null);
    }

    @Override // ha.c
    public void d(@NonNull String str) {
        g(3, null, str, null, null);
    }

    @Override // ha.c
    public void e(@NonNull String str) {
        g(6, null, str, null, null);
    }

    @Override // ha.c
    public void w(@NonNull String str) {
        g(5, null, str, null, null);
    }

    @Override // ha.c
    public void d(@NonNull Object obj, @NonNull ga.b bVar) {
        g(3, obj, null, bVar, null);
    }

    @Override // ha.c
    public void e(@NonNull Throwable th) {
        g(6, null, null, null, th);
    }

    @Override // ha.c
    public void w(@NonNull Object obj, @NonNull ga.b bVar) {
        g(5, obj, null, bVar, null);
    }

    @Override // ha.c
    public void d(@NonNull ga.b bVar) {
        g(3, null, null, bVar, null);
    }

    @Override // ha.c
    public void e(@NonNull Object obj, @NonNull ga.b bVar) {
        g(6, obj, null, bVar, null);
    }

    @Override // ha.c
    public void w(@NonNull Object obj, @NonNull Throwable th) {
        g(5, obj, null, null, th);
    }

    @Override // ha.c
    public void e(@NonNull Object obj, @NonNull Throwable th) {
        g(6, obj, null, null, th);
    }

    @Override // ha.c
    public void w(@NonNull ga.b bVar) {
        g(5, null, null, bVar, null);
    }

    @Override // ha.c
    public void e(@NonNull ga.b bVar) {
        g(6, null, null, bVar, null);
    }

    @Override // ha.c
    public void w(@NonNull Throwable th) {
        g(5, null, null, null, th);
    }
}

package u;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.s;
import u.b;

/* JADX INFO: loaded from: classes.dex */
public class a extends j0.b implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b.a f82688e;

    public a(long j10) {
        super(j10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j0.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int b(s sVar) {
        return sVar == null ? super.b(null) : sVar.getSize();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // j0.b
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void c(s.b bVar, s sVar) {
        b.a aVar = this.f82688e;
        if (aVar == null || sVar == null) {
            return;
        }
        aVar.onResourceRemoved(sVar);
    }

    @Override // u.b
    @Nullable
    public /* bridge */ /* synthetic */ s put(@NonNull s.b bVar, @Nullable s sVar) {
        return (s) super.put((Object) bVar, (Object) sVar);
    }

    @Override // u.b
    @Nullable
    public /* bridge */ /* synthetic */ s remove(@NonNull s.b bVar) {
        return (s) super.remove((Object) bVar);
    }

    @Override // u.b
    public void setResourceRemovedListener(@NonNull b.a aVar) {
        this.f82688e = aVar;
    }

    @Override // u.b
    @SuppressLint({"InlinedApi"})
    public void trimMemory(int i10) {
        if (i10 >= 40) {
            clearMemory();
        } else if (i10 >= 20 || i10 == 15) {
            d(getMaxSize() / 2);
        }
    }
}

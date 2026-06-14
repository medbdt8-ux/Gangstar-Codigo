package coil.fetch;

import coil.decode.DataSource;
import coil.decode.ImageSource;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class SourceResult extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImageSource f5556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final DataSource f5558c;

    public SourceResult(@NotNull ImageSource imageSource, @Nullable String str, @NotNull DataSource dataSource) {
        super(null);
        this.f5556a = imageSource;
        this.f5557b = str;
        this.f5558c = dataSource;
    }

    public static /* synthetic */ SourceResult copy$default(SourceResult sourceResult, ImageSource imageSource, String str, DataSource dataSource, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            imageSource = sourceResult.f5556a;
        }
        if ((i10 & 2) != 0) {
            str = sourceResult.f5557b;
        }
        if ((i10 & 4) != 0) {
            dataSource = sourceResult.f5558c;
        }
        return sourceResult.copy(imageSource, str, dataSource);
    }

    @NotNull
    public final SourceResult copy(@NotNull ImageSource imageSource, @Nullable String str, @NotNull DataSource dataSource) {
        return new SourceResult(imageSource, str, dataSource);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SourceResult) {
            SourceResult sourceResult = (SourceResult) obj;
            if (Intrinsics.areEqual(this.f5556a, sourceResult.f5556a) && Intrinsics.areEqual(this.f5557b, sourceResult.f5557b) && this.f5558c == sourceResult.f5558c) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final DataSource getDataSource() {
        return this.f5558c;
    }

    @Nullable
    public final String getMimeType() {
        return this.f5557b;
    }

    @NotNull
    public final ImageSource getSource() {
        return this.f5556a;
    }

    public int hashCode() {
        int iHashCode = this.f5556a.hashCode() * 31;
        String str = this.f5557b;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f5558c.hashCode();
    }
}

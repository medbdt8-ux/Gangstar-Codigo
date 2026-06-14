package com.unity3d.ads.core.configuration;

import com.unity3d.services.core.misc.JsonStorage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class MediationInitBlobMetadataReader extends MetadataReader<String> {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final String MEDIATION_UADS_INIT_BLOB = "mediation.uads_init_blob.value";

    public static final class Companion {
        public /* synthetic */ Companion(l lVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediationInitBlobMetadataReader(@NotNull JsonStorage jsonStorage) {
        super(jsonStorage, MEDIATION_UADS_INIT_BLOB);
        Intrinsics.checkNotNullParameter(jsonStorage, "jsonStorage");
    }
}

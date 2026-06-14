package kotlinx.serialization;

import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public interface x extends m {
    <T> T decodeFromString(@NotNull d dVar, @NotNull String str);

    @NotNull
    <T> String encodeToString(@NotNull o oVar, T t10);

    @Override // kotlinx.serialization.m
    @NotNull
    /* synthetic */ SerializersModule getSerializersModule();
}

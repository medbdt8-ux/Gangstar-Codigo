package com.google.firebase.components;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ComponentRegistrarProcessor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ComponentRegistrarProcessor f28548a = new ComponentRegistrarProcessor() { // from class: com.google.firebase.components.g
        @Override // com.google.firebase.components.ComponentRegistrarProcessor
        public final List processRegistrar(ComponentRegistrar componentRegistrar) {
            return componentRegistrar.getComponents();
        }
    };

    List<Component<?>> processRegistrar(ComponentRegistrar componentRegistrar);
}

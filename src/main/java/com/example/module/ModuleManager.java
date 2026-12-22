package com.example.module;

import com.example.module.impl.*;
import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    public static final List<Module> MODULES = new ArrayList<>();

    public static void init() {
        MODULES.add(new KillAura());
        MODULES.add(new Criticals());
        MODULES.add(new Speed());
        MODULES.add(new Fly());
        MODULES.add(new AutoSprint());
        MODULES.add(new FullBright());
    }

    public static void onTick() {
        for (Module m : MODULES) {
            if (m.isEnabled()) m.onTick();
        }
    }
}

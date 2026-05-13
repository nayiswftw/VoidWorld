package com.neztec;


import cn.nukkit.plugin.PluginBase;
import cn.nukkit.registry.Registries;
import com.neztec.generator.VoidGenerateStage;
import com.neztec.generator.VoidGenerator;


public class VoidWorld extends PluginBase {
    @Override
    public void onLoad() {
        try {
            Registries.GENERATE_STAGE.register(VoidGenerateStage.NAME, VoidGenerateStage.class);
            Registries.GENERATOR.register(VoidGenerator.NAME, VoidGenerator.class);
        } catch (Exception e) {
            getLogger().error("[VoidGenerator] Failed to register void generator!", e);
        }
    }
}
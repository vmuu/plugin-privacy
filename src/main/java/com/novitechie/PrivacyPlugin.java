package com.novitechie;

import com.janetfilter.core.Environment;
import com.janetfilter.core.plugin.MyTransformer;
import com.janetfilter.core.plugin.PluginConfig;
import com.janetfilter.core.plugin.PluginEntry;
import com.novitechie.rules.IdeaPluginRule;
import com.novitechie.rules.LoadClassRule;
import com.novitechie.rules.ResourceRule;
import com.novitechie.rules.SystemRule;

import java.util.Arrays;
import java.util.List;

public class PrivacyPlugin implements PluginEntry {

    @Override
    public void init(Environment environment, PluginConfig config) {
        IdeaPluginRule.initRules(config.getBySection("Hide_Plugin"));
        LoadClassRule.initRules(config.getBySection("Hide_Package"), config.getBySection("Ignore_Class"));
        ResourceRule.initRules(config.getBySection("Hide_Resource"), config.getBySection("Ignore_Resource"));
        SystemRule.initRules(config.getBySection("Hide_Env"), config.getBySection("Hide_Property"));
    }

    @Override
    public String getName() {
        return "PRIVACY";
    }

    @Override
    public String getAuthor() {
        return "novice.li";
    }

    @Override
    public List<MyTransformer> getTransformers() {
        return Arrays.asList(
                // new CollectionsTransformer(),
                new VMOptionsTransformer(),
                new PluginClassLoaderTransformer(),
                new LicensingFacadeTransformer(),
                new PluginManagerCoreTransformer(),
                new RuntimeMXBeanTransformer(),
                new SystemTransformer(),
                new ClassTransformer(),
                new ClassLoaderTransformer(),
                new MethodTransformer());
    }
}

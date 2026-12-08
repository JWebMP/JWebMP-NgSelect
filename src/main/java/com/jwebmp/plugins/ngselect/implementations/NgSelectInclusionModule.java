package com.jwebmp.plugins.ngselect.implementations;

import com.guicedee.client.services.config.IGuiceScanModuleInclusions;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

/**
 * Includes the Ng Select module in the Guice classpath scan so its page configurator and component are discovered.
 */
public class NgSelectInclusionModule implements IGuiceScanModuleInclusions<NgSelectInclusionModule> {
    @Override
    public @NotNull Set<String> includeModules() {
        return Set.of("com.jwebmp.plugins.ngselect");
    }
}

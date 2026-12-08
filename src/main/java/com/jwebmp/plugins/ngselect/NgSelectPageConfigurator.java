package com.jwebmp.plugins.ngselect;

import com.jwebmp.core.base.angular.client.annotations.angularconfig.NgStyleSheet;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.plugins.PluginInformation;
import com.jwebmp.core.plugins.PluginStatus;
import com.jwebmp.core.services.IPage;
import com.jwebmp.core.services.IPageConfigurator;
import jakarta.validation.constraints.NotNull;

/**
 * Registers the {@code @ng-select/ng-select} npm dependency (and the {@code @angular/cdk} peer it needs for overlay
 * positioning) with the generated Angular application, together with the default ng-select theme.
 * <p>
 * ng-select 24.x is built for Angular 22 and ships a standalone {@code NgSelectComponent}; the component import is
 * contributed by {@link NgSelect} so that only the components that actually render an {@code <ng-select>} import it.
 */
@PluginInformation(pluginName = "Ng Select",
        pluginDescription = "Angular ng-select - Lightweight all in one UI Select, Multiselect and Autocomplete",
        pluginUniqueName = "jwebmp-angular-ng-select",
        pluginVersion = "24.2.3",
        pluginCategories = "select,angular,ngselect,ui,web ui, framework",
        pluginSubtitle = "Lightweight all in one UI Select, Multiselect and Autocomplete.",
        pluginSourceUrl = "https://github.com/ng-select/ng-select",
        pluginWikiUrl = "https://github.com/ng-select/ng-select/wiki",
        pluginGitUrl = "https://github.com/JWebMP/JWebMP-NgSelect",
        pluginIconUrl = "",
        pluginIconImageUrl = "",
        pluginOriginalHomepage = "https://github.com/ng-select/ng-select",
        pluginDownloadUrl = "https://www.npmjs.com/package/@ng-select/ng-select",
        pluginGroupId = "com.jwebmp.plugins",
        pluginArtifactId = "ng-select",
        pluginModuleName = "com.jwebmp.plugins.ngselect",
        pluginLastUpdatedDate = "2026/12/09",
        pluginStatus = PluginStatus.DevelopmentStarted)
@TsDependency(value = "@ng-select/ng-select", version = "^24.2.3")
@TsDependency(value = "@angular/cdk", version = "^22.0.0")
@NgStyleSheet(value = "node_modules/@ng-select/ng-select/themes/default.theme.css", name = "ngselecttheme")
public class NgSelectPageConfigurator implements IPageConfigurator<NgSelectPageConfigurator> {
    /**
     * If this configurator is enabled
     */
    private static boolean enabled = true;

    public NgSelectPageConfigurator() {
        // Nothing needed
    }

    /**
     * Returns whether this configurator is enabled.
     *
     * @return true when enabled
     */
    public static boolean isEnabled() {
        return NgSelectPageConfigurator.enabled;
    }

    /**
     * Enables or disables this configurator.
     *
     * @param mustEnable the enabled state
     */
    public static void setEnabled(boolean mustEnable) {
        NgSelectPageConfigurator.enabled = mustEnable;
    }

    @NotNull
    @Override
    public IPage<?> configure(IPage<?> page) {
        return page;
    }

    @Override
    public boolean enabled() {
        return NgSelectPageConfigurator.enabled;
    }
}

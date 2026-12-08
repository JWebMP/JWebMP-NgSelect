import com.guicedee.client.services.config.IGuiceScanModuleInclusions;
import com.jwebmp.core.services.IPageConfigurator;
import com.jwebmp.plugins.ngselect.NgSelectPageConfigurator;
import com.jwebmp.plugins.ngselect.implementations.NgSelectInclusionModule;

module com.jwebmp.plugins.ngselect {
    exports com.jwebmp.plugins.ngselect;

    requires transitive com.jwebmp.core;
    requires transitive com.jwebmp.core.base.angular.client;
    requires com.jwebmp.client;
    requires com.guicedee.client;
    requires static com.jwebmp.core.angular;
    requires jakarta.validation;

    provides IPageConfigurator with
            NgSelectPageConfigurator;
    provides IGuiceScanModuleInclusions with
            NgSelectInclusionModule;

    opens com.jwebmp.plugins.ngselect to
            com.google.guice,
            com.jwebmp.core,
            com.jwebmp.core.angular,
            tools.jackson.databind;
    opens com.jwebmp.plugins.ngselect.implementations to
            com.google.guice,
            com.jwebmp.core,
            com.jwebmp.core.angular,
            tools.jackson.databind;
}

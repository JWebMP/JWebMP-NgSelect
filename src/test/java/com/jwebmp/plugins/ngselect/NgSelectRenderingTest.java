package com.jwebmp.plugins.ngselect;

import com.jwebmp.core.base.angular.client.annotations.angular.NgComponent;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.core.base.angular.client.services.ComponentConfiguration;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.angular.implementations.configurations.ConfigureImportReferences;
import com.jwebmp.core.base.html.DivSimple;
import com.jwebmp.core.services.IPageConfigurator;
import com.jwebmp.plugins.ngselect.implementations.NgSelectInclusionModule;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class NgSelectRenderingTest {
    @NgComponent("ng-select-host")
    static class Host extends DivSimple<Host> implements INgComponent<Host> {
    }

    static class CustomSelect extends NgSelect<CustomSelect> {
    }

    @Test
    void fluentSettersReturnTheGenericSelfTypeWithoutCasts() {
        CustomSelect select = new CustomSelect();
        CustomSelect chained = select.setItems("rows").setStaticItems(List.of("a")).setOpen(true)
                .setBindLabel("name").setDisabled(false).bind("choice").setDropDownPosition(NgSelectDropDownPosition.Auto);
        assertSame(select, chained);
    }

    private static NgSelect<?> warehouseSelect() {
        return new NgSelect<>()
                .setItems("warehouses")
                .setBindLabel("name")
                .setBindValue("id")
                .setPlaceHolder("Choose warehouse")
                .setClearable(true)
                .setMultiple(false)
                .setDropDownPosition(NgSelectDropDownPosition.Top)
                .bind("selectedWarehouse");
    }

    @Test
    void rendersNgSelectElementWithBoundItemsLabelValueAndModel() {
        NgSelect<?> select = warehouseSelect();
        String markup = select.toString(true);

        assertTrue(markup.startsWith("<ng-select"), markup);
        assertTrue(markup.contains("[items]=\"warehouses\""), markup);
        assertTrue(markup.contains("bindLabel=\"name\""), markup);
        assertTrue(markup.contains("bindValue=\"id\""), markup);
        assertTrue(markup.contains("[(ngModel)]=\"selectedWarehouse\""), markup);
        assertTrue(markup.contains("placeholder=\"Choose warehouse\""), markup);
        assertTrue(markup.contains("[clearable]=\"true\""), markup);
        assertTrue(markup.contains("[multiple]=\"false\""), markup);
        assertTrue(markup.contains("dropdownPosition=\"top\""), markup);
        assertTrue(markup.contains("</ng-select>"), markup);
        assertFalse(markup.contains("placeHolder"), markup);
        assertEquals(markup, select.toString(true), "rendering must be repeatable");
    }

    @Test
    void generatedComponentImportsTheStandaloneNgSelectComponentAndForms() throws Exception {
        Host host = new Host();
        host.add(warehouseSelect());

        new ConfigureImportReferences().onComponentConfigured(null, host);
        ComponentConfiguration<?> config =
                (ComponentConfiguration<?>) host.getProperties().get("AngularConfiguration");

        assertTrue(config.getImportReferences().stream()
                        .anyMatch(r -> "NgSelectComponent".equals(r.value())
                                && "@ng-select/ng-select".equals(r.reference())),
                config.renderImportStatements().toString());
        assertTrue(config.getImportModules().stream().anyMatch(m -> "NgSelectComponent".equals(m.value())),
                config.renderImportModules().toString());
        assertTrue(config.getImportModules().stream().anyMatch(m -> "FormsModule".equals(m.value())),
                config.renderImportModules().toString());
        assertFalse(config.getImportModules().stream().anyMatch(m -> "NgSelectModule".equals(m.value())),
                "the legacy NgModule must not be imported");

        String ts = host.renderClassTs().toString();
        assertTrue(ts.contains("@ng-select/ng-select"), ts);
        assertTrue(ts.contains("import {NgSelectComponent} from '@ng-select/ng-select';"), ts);
        assertTrue(ts.contains("NgSelectComponent,"), ts);
        assertTrue(ts.contains("selector:'ng-select-host'"), ts);
        assertTrue(ts.contains("standalone:true"), ts);
        String html = host.toString(0);
        assertTrue(html.contains("<ng-select"), html);
        assertTrue(html.contains("[items]=\"warehouses\""), html);
    }

    @Test
    void declaresAngular22CompatibleNpmDependenciesAndIsDiscoverableAsPageConfigurator() {
        List<TsDependency> dependencies =
                Arrays.asList(NgSelectPageConfigurator.class.getAnnotationsByType(TsDependency.class));
        TsDependency ngSelect = dependencies.stream()
                .filter(d -> "@ng-select/ng-select".equals(d.value()))
                .findFirst()
                .orElseThrow();
        assertTrue(ngSelect.version().startsWith("^24."), ngSelect.version());
        assertTrue(dependencies.stream()
                .anyMatch(d -> "@angular/cdk".equals(d.value()) && d.version().startsWith("^22.")));

        var descriptor = NgSelectPageConfigurator.class.getModule().getDescriptor();
        assertNotNull(descriptor, "the plugin must be tested as a named JPMS module");
        assertEquals("com.jwebmp.plugins.ngselect", descriptor.name());
        assertTrue(descriptor.provides().stream()
                .anyMatch(p -> p.service().equals(IPageConfigurator.class.getName())
                        && p.providers().contains(NgSelectPageConfigurator.class.getName())));
        assertTrue(descriptor.provides().stream()
                .anyMatch(p -> p.providers().contains(NgSelectInclusionModule.class.getName())));

        assertTrue(Arrays.stream(NgSelect.class.getAnnotationsByType(NgImportReference.class))
                .anyMatch(r -> "NgSelectComponent".equals(r.value())));
        assertTrue(Arrays.stream(NgSelect.class.getAnnotationsByType(NgImportModule.class))
                .anyMatch(m -> "NgSelectComponent".equals(m.value())));
    }

    @Test
    void rendersEmptyLiteralItemsAndEscapesLiteralValues() {
        String empty = new NgSelect<>().setStaticItems(List.of()).toString(true);
        assertTrue(empty.contains("[items]=\"[]\""), empty);

        String literal = new NgSelect<>().setStaticItems(List.of("Cape Town", "O'Neil", "back\\slash")).toString(true);
        assertTrue(literal.contains("'Cape Town'") && literal.contains("'O\\'Neil'") && literal.contains("'back\\\\slash'"),
                literal);
    }

    @Test
    void unconfiguredSelectOmitsEveryOptionalInput() {
        String markup = new NgSelect<>().toString(true);
        assertTrue(markup.contains("<ng-select"), markup);
        for (String attribute : List.of("[items]", "bindLabel", "bindValue", "ngModel", "[disabled]", "[clearable]",
                "placeholder", "[multiple]", "dropdownposition", "tabIndex")) {
            assertFalse(markup.toLowerCase().contains(attribute.toLowerCase()), attribute + " in " + markup);
        }
    }

    @Test
    void rendersDisabledAndClearKeepsDisabledOptionsOnABoundSelect() {
        String markup = new NgSelect<>().bind("choice").setDisabled(true).setClearKeepsDisabledOptions(true)
                .setTabIndex(2).toString(true);
        assertTrue(markup.contains("[disabled]=\"true\""), markup);
        assertTrue(markup.contains("[clearKeepsDisabledOptions]=\"true\""), markup);
        assertTrue(markup.contains("[tabIndex]=\"2\""), markup);
    }

    @Test
    void rejectsBlankItemsExpressionsBindingsAndBindNames() {
        assertThrows(IllegalArgumentException.class, () -> new NgSelect<>().setItems("  "));
        assertThrows(IllegalArgumentException.class, () -> new NgSelect<>().setItems(""));
        assertThrows(IllegalArgumentException.class, () -> new NgSelect<>().setBindLabel(""));
        assertThrows(IllegalArgumentException.class, () -> new NgSelect<>().setBindValue(" "));
        assertThrows(IllegalArgumentException.class, () -> new NgSelect<>().bind(""));
        assertThrows(IllegalArgumentException.class, () -> new NgSelect<>().bind(null));
        assertThrows(IllegalArgumentException.class, () -> new NgSelect<>().setMaxSelectedItems(-1));
        assertThrows(IllegalArgumentException.class, () -> new NgSelect<>().setMinTermLength(-3));

        NgSelect<?> unset = new NgSelect<>().setItems("a").setItems(null);
        assertNull(unset.getItems());
        assertFalse(unset.toString(true).contains("[items]"));
    }

    @Test
    void refusesToRenderDisabledWithoutAModelBinding() {
        NgSelect<?> select = new NgSelect<>().setItems("warehouses").setDisabled(true);
        IllegalStateException failure = assertThrows(IllegalStateException.class, () -> select.toString(true));
        assertTrue(failure.getMessage().contains("model binding"), failure.getMessage());
    }
}

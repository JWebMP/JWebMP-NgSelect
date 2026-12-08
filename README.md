# JWebMP-NgSelect

JWebMP wrapper for [`@ng-select/ng-select`](https://github.com/ng-select/ng-select) 24.x (Angular 22).

- Renders `<ng-select>` from the typed `com.jwebmp.plugins.ngselect.NgSelect<J>` component (fluent setters return the generic self type `J`) and imports the standalone
  `NgSelectComponent` (and `FormsModule` for `[(ngModel)]`) into the generated Angular component.
- `NgSelectPageConfigurator` declares the `@ng-select/ng-select` (`^24.2.3`) and `@angular/cdk` (`^22.0.0`) npm
  dependencies and the default theme stylesheet.
- Java 25, JPMS module `com.jwebmp.plugins.ngselect`, parent `com.jwebmp:parent:2.0.3-SNAPSHOT`.

```java
var select = new NgSelect<>()
        .setItems("warehouses")
        .setBindLabel("name")
        .setBindValue("id")
        .setClearable(true)
        .bind("selectedWarehouse");   // [(ngModel)]="selectedWarehouse"
```

Disabled options are item data (`{id: 2, name: 'x', disabled: true}`); `setClearKeepsDisabledOptions(true)` keeps them
selected when the control is cleared. `setDisabled(...)` requires a model binding.

Build: `mvn -o install` (Maven 4, JDK 25).

Licence: see `LICENSE` (GPL-3.0 as declared by this repository; the licence decision for release is pending).

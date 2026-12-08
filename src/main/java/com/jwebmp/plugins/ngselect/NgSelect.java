package com.jwebmp.plugins.ngselect;

import com.jwebmp.core.base.angular.client.annotations.references.NgImportModule;
import com.jwebmp.core.base.angular.client.annotations.references.NgImportReference;
import com.jwebmp.core.base.angular.client.services.interfaces.INgComponent;
import com.jwebmp.core.base.html.DivSimple;

import java.util.Collection;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Renders an {@code <ng-select>} element from {@code @ng-select/ng-select} 24.x (Angular 22, standalone
 * {@code NgSelectComponent}).
 * <p>
 * Inputs that are never configured are omitted from the template so the ng-select defaults apply. Items come from
 * either an Angular expression ({@link #setItems(String)}) or a literal list of strings
 * ({@link #setStaticItems(Collection)}); the selection is bound two-way with {@link #bind(String)}, which renders
 * {@code [(ngModel)]} and pulls in {@code FormsModule}. Disabled options are expressed in the item data
 * ({@code {id: 2, label: 'x', disabled: true}}); ng-select skips them for selection and, with
 * {@link #setClearKeepsDisabledOptions(Boolean)}, keeps them selected when the control is cleared.
 *
 * @see <a href="https://ng-select.github.io/ng-select/reference/api/">ng-select API reference</a>
 */
@NgImportReference(value = "NgSelectComponent", reference = "@ng-select/ng-select")
@NgImportModule("NgSelectComponent")
@NgImportReference(value = "FormsModule", reference = "@angular/forms")
@NgImportModule("FormsModule")
public class NgSelect extends DivSimple<NgSelect> implements INgComponent<NgSelect> {

    private String addTagText;
    private String appearance;
    private String appendTo;
    private String bindValue;
    private String bindLabel;
    private Boolean closeOnSelect;
    private String clearAllText;
    private Boolean clearable;
    private Boolean clearOnBackspace;
    private Boolean clearKeepsDisabledOptions;
    private Boolean deselectOnClick;
    private String groupBy;
    private String groupValue;
    private Boolean selectableGroup;
    private Boolean selectableGroupAsModel;
    private Boolean loading;
    private String loadingText;
    private String labelForId;
    private String ariaLabel;
    private Boolean markFirst;
    private Boolean hideSelected;
    private Boolean multiple;
    private String notFoundText;
    private String placeHolder;
    private Boolean searchable;
    private Boolean readonly;
    private Boolean searchWhileComposing;
    private Boolean clearSearchOnAdd;
    private Boolean editableSearchTerm;
    private Boolean selectOnTab;
    private Boolean openOnEnter;
    private String typeAhead;
    private String typeToSearchText;
    private Boolean virtualScroll;
    private String compareWith;
    private String items;
    private Boolean open;
    private Boolean disabled;
    private String model;
    private NgSelectDropDownPosition dropDownPosition;
    private Number maxSelectedItems;
    private Number minTermLength;
    private Number tabIndex;

    public NgSelect() {
        setTag("ng-select");
    }

    /**
     * Binds the selection two-way to the given component field using {@code [(ngModel)]}.
     *
     * @param variableName the Angular model expression, never blank
     * @return this select
     * @throws IllegalArgumentException if the expression is blank
     */
    public NgSelect bind(String variableName) {
        this.model = requireText(variableName, "model binding");
        return this;
    }

    public String getModel() {
        return model;
    }

    @Override
    protected void init() {
        if (disabled != null && model == null) {
            throw new IllegalStateException("ng-select [disabled] is only valid together with a model binding;"
                    + " call bind(...) or leave disabled unset");
        }
        if (model != null) {
            addAttribute("[(ngModel)]", model);
            addAttribute("[ngModelOptions]", "{standalone: true}");
        }
        if (disabled != null) {
            addAttribute("[disabled]", disabled + "");
        }
        if (items != null) {
            addAttribute("[items]", items);
        }
        if (open != null) {
            addAttribute("[isOpen]", open + "");
        }
        if (dropDownPosition != null) {
            addAttribute("dropdownPosition", dropDownPosition + "");
        }
        if (addTagText != null) {
            addAttribute("addTagText", addTagText);
        }
        if (appearance != null) {
            addAttribute("appearance", appearance);
        }
        if (appendTo != null) {
            addAttribute("appendTo", appendTo);
        }
        if (bindValue != null) {
            addAttribute("bindValue", bindValue);
        }
        if (bindLabel != null) {
            addAttribute("bindLabel", bindLabel);
        }
        if (closeOnSelect != null) {
            addAttribute("[closeOnSelect]", closeOnSelect + "");
        }
        if (clearAllText != null) {
            addAttribute("clearAllText", clearAllText);
        }
        if (clearable != null) {
            addAttribute("[clearable]", clearable + "");
        }
        if (clearOnBackspace != null) {
            addAttribute("[clearOnBackspace]", clearOnBackspace + "");
        }
        if (clearKeepsDisabledOptions != null) {
            addAttribute("[clearKeepsDisabledOptions]", clearKeepsDisabledOptions + "");
        }
        if (deselectOnClick != null) {
            addAttribute("[deselectOnClick]", deselectOnClick + "");
        }
        if (groupBy != null) {
            addAttribute("[groupBy]", groupBy + "");
        }
        if (groupValue != null) {
            addAttribute("[groupValue]", groupValue + "");
        }
        if (selectableGroup != null) {
            addAttribute("[selectableGroup]", selectableGroup + "");
        }
        if (selectableGroupAsModel != null) {
            addAttribute("[selectableGroupAsModel]", selectableGroupAsModel + "");
        }
        if (loading != null) {
            addAttribute("[loading]", loading + "");
        }
        if (loadingText != null) {
            addAttribute("loadingText", loadingText);
        }
        if (labelForId != null) {
            addAttribute("labelForId", labelForId);
        }
        if (ariaLabel != null) {
            addAttribute("ariaLabel", ariaLabel);
        }
        if (markFirst != null) {
            addAttribute("[markFirst]", markFirst + "");
        }
        if (hideSelected != null) {
            addAttribute("[hideSelected]", hideSelected + "");
        }
        if (multiple != null) {
            addAttribute("[multiple]", multiple + "");
        }
        if (notFoundText != null) {
            addAttribute("notFoundText", notFoundText);
        }
        if (placeHolder != null) {
            addAttribute("placeholder", placeHolder);
        }
        if (searchable != null) {
            addAttribute("[searchable]", searchable + "");
        }
        if (readonly != null) {
            addAttribute("[readonly]", readonly + "");
        }
        if (searchWhileComposing != null) {
            addAttribute("[searchWhileComposing]", searchWhileComposing + "");
        }
        if (clearSearchOnAdd != null) {
            addAttribute("[clearSearchOnAdd]", clearSearchOnAdd + "");
        }
        if (editableSearchTerm != null) {
            addAttribute("[editableSearchTerm]", editableSearchTerm + "");
        }
        if (selectOnTab != null) {
            addAttribute("[selectOnTab]", selectOnTab + "");
        }
        if (openOnEnter != null) {
            addAttribute("[openOnEnter]", openOnEnter + "");
        }
        if (typeAhead != null) {
            addAttribute("[typeahead]", typeAhead + "");
        }
        if (typeToSearchText != null) {
            addAttribute("typeToSearchText", typeToSearchText);
        }
        if (virtualScroll != null) {
            addAttribute("[virtualScroll]", virtualScroll + "");
        }
        if (compareWith != null) {
            addAttribute("[compareWith]", compareWith + "");
        }
        if (maxSelectedItems != null) {
            addAttribute("[maxSelectedItems]", maxSelectedItems + "");
        }
        if (minTermLength != null) {
            addAttribute("[minTermLength]", minTermLength + "");
        }
        if (tabIndex != null) {
            addAttribute("[tabIndex]", tabIndex + "");
        }
        super.init();
    }

    private static String requireText(String value, String what) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("ng-select " + what + " must not be blank; pass null to leave it unset");
        }
        return value.strip();
    }

    private static String optionalText(String value, String what) {
        return value == null ? null : requireText(value, what);
    }

    private static Number nonNegative(Number value, String what) {
        if (value != null && value.doubleValue() < 0) {
            throw new IllegalArgumentException("ng-select " + what + " must not be negative: " + value);
        }
        return value;
    }

    /**
     * Sets the items from literal string values, rendered as a TypeScript array such as {@code ['a', 'b']}. An empty
     * collection renders an empty array, which ng-select shows as "No items found".
     *
     * @param values the option labels, or null to leave the items unset
     * @return this select
     */
    public NgSelect setStaticItems(Collection<String> values) {
        if (values == null) {
            this.items = null;
        } else {
            this.items = values.stream()
                    .map(v -> "'" + Objects.requireNonNull(v, "item").replace("\\", "\\\\").replace("'", "\\'") + "'")
                    .collect(Collectors.joining(", ", "[", "]"));
        }
        return this;
    }

    /**
     * Sets the items from an Angular expression (a component field or method returning the option array).
     *
     * @param items the expression, or null to leave the items unset
     * @return this select
     * @throws IllegalArgumentException if the expression is blank
     */
    public NgSelect setItems(String items) {
        this.items = optionalText(items, "items expression");
        return this;
    }

    public String getItems() {
        return items;
    }

    public Boolean getOpen() {
        return open;
    }

    public NgSelect setOpen(Boolean open) {
        this.open = open;
        return this;
    }

    /**
     * Disables the control. Requires a model binding ({@link #bind(String)}) because ng-select disables through the
     * Angular forms directive.
     *
     * @param disabled the disabled state, or null to leave it unset
     * @return this select
     */
    public NgSelect setDisabled(Boolean disabled) {
        this.disabled = disabled;
        return this;
    }

    public Boolean getDisabled() {
        return disabled;
    }

    public NgSelectDropDownPosition getDropDownPosition() {
        return dropDownPosition;
    }

    public NgSelect setDropDownPosition(NgSelectDropDownPosition dropDownPosition) {
        this.dropDownPosition = dropDownPosition;
        return this;
    }


    public String getAddTagText() {
        return addTagText;
    }

    public NgSelect setAddTagText(String addTagText) {
        this.addTagText = addTagText;
        return this;
    }

    public String getAppearance() {
        return appearance;
    }

    public NgSelect setAppearance(String appearance) {
        this.appearance = appearance;
        return this;
    }

    public String getAppendTo() {
        return appendTo;
    }

    public NgSelect setAppendTo(String appendTo) {
        this.appendTo = appendTo;
        return this;
    }

    public String getBindValue() {
        return bindValue;
    }

    public NgSelect setBindValue(String bindValue) {
        this.bindValue = optionalText(bindValue, "bindValue");
        return this;
    }

    public String getBindLabel() {
        return bindLabel;
    }

    public NgSelect setBindLabel(String bindLabel) {
        this.bindLabel = optionalText(bindLabel, "bindLabel");
        return this;
    }

    public Boolean getCloseOnSelect() {
        return closeOnSelect;
    }

    public NgSelect setCloseOnSelect(Boolean closeOnSelect) {
        this.closeOnSelect = closeOnSelect;
        return this;
    }

    public String getClearAllText() {
        return clearAllText;
    }

    public NgSelect setClearAllText(String clearAllText) {
        this.clearAllText = clearAllText;
        return this;
    }

    public Boolean getClearable() {
        return clearable;
    }

    public NgSelect setClearable(Boolean clearable) {
        this.clearable = clearable;
        return this;
    }

    public Boolean getClearOnBackspace() {
        return clearOnBackspace;
    }

    public NgSelect setClearOnBackspace(Boolean clearOnBackspace) {
        this.clearOnBackspace = clearOnBackspace;
        return this;
    }

    public Boolean getClearKeepsDisabledOptions() {
        return clearKeepsDisabledOptions;
    }

    public NgSelect setClearKeepsDisabledOptions(Boolean clearKeepsDisabledOptions) {
        this.clearKeepsDisabledOptions = clearKeepsDisabledOptions;
        return this;
    }

    public Boolean getDeselectOnClick() {
        return deselectOnClick;
    }

    public NgSelect setDeselectOnClick(Boolean deselectOnClick) {
        this.deselectOnClick = deselectOnClick;
        return this;
    }

    public String getGroupBy() {
        return groupBy;
    }

    public NgSelect setGroupBy(String groupBy) {
        this.groupBy = groupBy;
        return this;
    }

    public String getGroupValue() {
        return groupValue;
    }

    public NgSelect setGroupValue(String groupValue) {
        this.groupValue = groupValue;
        return this;
    }

    public Boolean getSelectableGroup() {
        return selectableGroup;
    }

    public NgSelect setSelectableGroup(Boolean selectableGroup) {
        this.selectableGroup = selectableGroup;
        return this;
    }

    public Boolean getSelectableGroupAsModel() {
        return selectableGroupAsModel;
    }

    public NgSelect setSelectableGroupAsModel(Boolean selectableGroupAsModel) {
        this.selectableGroupAsModel = selectableGroupAsModel;
        return this;
    }

    public Boolean getLoading() {
        return loading;
    }

    public NgSelect setLoading(Boolean loading) {
        this.loading = loading;
        return this;
    }

    public String getLoadingText() {
        return loadingText;
    }

    public NgSelect setLoadingText(String loadingText) {
        this.loadingText = loadingText;
        return this;
    }

    public String getLabelForId() {
        return labelForId;
    }

    public NgSelect setLabelForId(String labelForId) {
        this.labelForId = labelForId;
        return this;
    }

    public String getAriaLabel() {
        return ariaLabel;
    }

    public NgSelect setAriaLabel(String ariaLabel) {
        this.ariaLabel = ariaLabel;
        return this;
    }

    public Boolean getMarkFirst() {
        return markFirst;
    }

    public NgSelect setMarkFirst(Boolean markFirst) {
        this.markFirst = markFirst;
        return this;
    }

    public Boolean getHideSelected() {
        return hideSelected;
    }

    public NgSelect setHideSelected(Boolean hideSelected) {
        this.hideSelected = hideSelected;
        return this;
    }

    public Boolean getMultiple() {
        return multiple;
    }

    public NgSelect setMultiple(Boolean multiple) {
        this.multiple = multiple;
        return this;
    }

    public String getNotFoundText() {
        return notFoundText;
    }

    public NgSelect setNotFoundText(String notFoundText) {
        this.notFoundText = notFoundText;
        return this;
    }

    public String getPlaceHolder() {
        return placeHolder;
    }

    public NgSelect setPlaceHolder(String placeHolder) {
        this.placeHolder = placeHolder;
        return this;
    }

    public Boolean getSearchable() {
        return searchable;
    }

    public NgSelect setSearchable(Boolean searchable) {
        this.searchable = searchable;
        return this;
    }

    public Boolean getReadonly() {
        return readonly;
    }

    public NgSelect setReadonly(Boolean readonly) {
        this.readonly = readonly;
        return this;
    }

    public Boolean getSearchWhileComposing() {
        return searchWhileComposing;
    }

    public NgSelect setSearchWhileComposing(Boolean searchWhileComposing) {
        this.searchWhileComposing = searchWhileComposing;
        return this;
    }

    public Boolean getClearSearchOnAdd() {
        return clearSearchOnAdd;
    }

    public NgSelect setClearSearchOnAdd(Boolean clearSearchOnAdd) {
        this.clearSearchOnAdd = clearSearchOnAdd;
        return this;
    }

    public Boolean getEditableSearchTerm() {
        return editableSearchTerm;
    }

    public NgSelect setEditableSearchTerm(Boolean editableSearchTerm) {
        this.editableSearchTerm = editableSearchTerm;
        return this;
    }

    public Boolean getSelectOnTab() {
        return selectOnTab;
    }

    public NgSelect setSelectOnTab(Boolean selectOnTab) {
        this.selectOnTab = selectOnTab;
        return this;
    }

    public Boolean getOpenOnEnter() {
        return openOnEnter;
    }

    public NgSelect setOpenOnEnter(Boolean openOnEnter) {
        this.openOnEnter = openOnEnter;
        return this;
    }

    public String getTypeAhead() {
        return typeAhead;
    }

    public NgSelect setTypeAhead(String typeAhead) {
        this.typeAhead = typeAhead;
        return this;
    }

    public String getTypeToSearchText() {
        return typeToSearchText;
    }

    public NgSelect setTypeToSearchText(String typeToSearchText) {
        this.typeToSearchText = typeToSearchText;
        return this;
    }

    public Boolean getVirtualScroll() {
        return virtualScroll;
    }

    public NgSelect setVirtualScroll(Boolean virtualScroll) {
        this.virtualScroll = virtualScroll;
        return this;
    }

    public String getCompareWith() {
        return compareWith;
    }

    public NgSelect setCompareWith(String compareWith) {
        this.compareWith = compareWith;
        return this;
    }

    public Number getMaxSelectedItems() {
        return maxSelectedItems;
    }

    public NgSelect setMaxSelectedItems(Number maxSelectedItems) {
        this.maxSelectedItems = nonNegative(maxSelectedItems, "maxSelectedItems");
        return this;
    }

    public Number getMinTermLength() {
        return minTermLength;
    }

    public NgSelect setMinTermLength(Number minTermLength) {
        this.minTermLength = nonNegative(minTermLength, "minTermLength");
        return this;
    }

    public Number getTabIndex() {
        return tabIndex;
    }

    public NgSelect setTabIndex(Number tabIndex) {
        this.tabIndex = nonNegative(tabIndex, "tabIndex");
        return this;
    }
}

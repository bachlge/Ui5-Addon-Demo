package com.gork.demo.ui5.view;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.router.PreserveOnRefresh;
import com.vaadin.flow.router.RouteData;
import com.vaadin.flow.router.Router;
import com.vaadin.flow.router.RouterLayout;
import com.vaadin.flow.theme.Theme;
import com.vaadin.flow.theme.lumo.Lumo;

@SuppressWarnings("serial")
@CssImport("./styles/styles.css")
@PreserveOnRefresh
@Theme(value = Lumo.class)
@JsModule("@vaadin/vaadin-lumo-styles/presets/compact.js")
public class MainView extends Composite<Div> implements RouterLayout {

	private static final Logger LOGGER = LoggerFactory.getLogger(MainView.class);

	public MainView() {
		Router router = UI.getCurrent().getRouter();
		List<RouteData> routes = router.getRegistry().getRegisteredRoutes();

		ComboBox<RouteData> menu = new ComboBox<RouteData>("Navigate");
		menu.setWidth("40%");
		menu.setItemLabelGenerator(RouteData::getUrl);
		menu.setItems(routes);
		menu.addValueChangeListener(event -> {
			LOGGER.info("selected: " + menu.getValue().getUrl());
			getUI().ifPresent(ui -> ui.navigate(menu.getValue().getUrl()));
		});

		getContent().add(menu);
	}

}

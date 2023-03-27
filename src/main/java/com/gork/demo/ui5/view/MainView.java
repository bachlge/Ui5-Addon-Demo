package com.gork.demo.ui5.view;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.PreserveOnRefresh;
import com.vaadin.flow.router.RouteConfiguration;
import com.vaadin.flow.router.RouteData;
import com.vaadin.flow.router.RouterLink;

@SuppressWarnings("serial")
//@StyleSheet("context://styles/styles.css")
//@CssImport("context://styles/styles.css")
@PreserveOnRefresh
@JsModule("@vaadin/vaadin-lumo-styles/presets/compact.js")
public class MainView extends AppLayout {

	private static final Logger LOGGER = LoggerFactory.getLogger(MainView.class);

	public MainView() {

		H1 title = new H1(getTranslation("application.name"));

		// Navbar
		Image img = new Image("https://i.imgur.com/GPpnszs.png", "Vaadin Logo");
		img.setHeight("44px");
		Tabs tabsInNavbar = new Tabs(new Tab("Home"), new Tab("About"));
		addToNavbar(new DrawerToggle(), img, title, tabsInNavbar);

		// Drawer
		Tabs tabsInDrawer = new Tabs();
		tabsInDrawer.setOrientation(Tabs.Orientation.VERTICAL);

		List<RouteData> routes = RouteConfiguration.forSessionScope().getAvailableRoutes();
		routes.forEach(r -> {
			LOGGER.info(r.getTemplate());
			LOGGER.info(r.getNavigationTarget().getCanonicalName());
			LOGGER.info(r.getNavigationTarget().getSimpleName());
			LOGGER.info(RouteConfiguration.forSessionScope().getUrl(r.getNavigationTarget()));
			tabsInDrawer.add(new Tab(new RouterLink(r.getTemplate(), r.getNavigationTarget())));
		});

		Paragraph copyright = new Paragraph();
		copyright.setText(getTranslation("copyright"));
		copyright.addClassName("copyright");

		addToDrawer(tabsInDrawer);
		addToDrawer(copyright);

	}

}

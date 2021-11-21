/**
 * Demo of UI5 WebComponents implemented in the UI5-Addon
 * - Color Palette
 * - Color Palette Items
 * 
 */
package com.gork.demo.ui5.view;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gork.ui5.Ui5Button;
import com.gork.ui5.Ui5ColorPalette;
import com.gork.ui5.Ui5ColorPaletteItem;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

@SuppressWarnings("serial")
@Route(value="UI5-Color", layout=MainView.class)
public class Ui5ColorView extends Composite<Div> implements HasDynamicTitle {

	private static final Logger LOGGER = LoggerFactory.getLogger(Ui5ColorView.class);

	public Ui5ColorView() {
    	LOGGER.info("Constructor ...");

    	//---------- Title ----------
		H1 title = new H1(getPageTitle());
		getContent().add(title);

    	//---------- Test-Component ----------
		getContent().add(new H3("Colors"));

		Ui5ColorPalette palette = new Ui5ColorPalette();

		palette.add(new Ui5ColorPaletteItem("red"));
		palette.add(new Ui5ColorPaletteItem("green"));
		palette.add(new Ui5ColorPaletteItem("blue"));
		palette.add(new Ui5ColorPaletteItem("orange"));
		palette.add(new Ui5ColorPaletteItem("cyan"));
		palette.add(new Ui5ColorPaletteItem("pink"));

		palette.setValue("pink");

		Button get = new Button("Get color");
		get.addClickListener(e ->{
			Notification.show("Clicked 'get'");
			Notification.show("Selected color=" + palette.getValue());
		});

		Ui5Button ui5get = new Ui5Button("Get color");

		getContent().add(palette, get, ui5get);

		//---------- Copyright ----------
        Paragraph copyright = new Paragraph();
		copyright.setText(getTranslation("copyright"));
		copyright.addClassName("copyright");

		getContent().add(copyright);

		LOGGER.info("Constructor ... done");
	}


	@PostConstruct
    private void init() {
    	LOGGER.info("init ...");
    }


	@Override
	public String getPageTitle() {
		return getTranslation("ui5.title");
	}

}

/**
 * Demo of UI5 WebComponents implemented in the UI5-Addon
 * 
 */
package com.gork.demo.ui5.view;

import jakarta.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gork.ui5.Ui5Avatar;
import com.gork.ui5.Ui5FlexibleColumnLayout;
import com.gork.ui5.Ui5FlexibleColumnLayout.FCLLayout;
import com.gork.ui5.Ui5FlexibleColumnLayout.Slot;
import com.gork.ui5.Ui5List;
import com.gork.ui5.Ui5ListGroupHeader;
import com.gork.ui5.Ui5ListItem;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

@SuppressWarnings("serial")
@Route(value="Ui5-Flex-Layout", layout=MainView.class)
public class Ui5FlexLayoutView extends Composite<Div> implements HasDynamicTitle {

	private static final Logger LOGGER = LoggerFactory.getLogger(Ui5FlexLayoutView.class);

	public Ui5FlexLayoutView() {
    	LOGGER.info("Constructor ...");

    	//---------- Title ----------
		H1 title = new H1(getPageTitle());
		getContent().add(title);


		//---------- UI5 FlexibleColumnLayout ----------
		getContent().add(new H3("FlexibleColumnLayout"));

		Ui5FlexibleColumnLayout ui5FlexibleColumnLayout = new Ui5FlexibleColumnLayout();
		ui5FlexibleColumnLayout.setLayout(FCLLayout.ThreeColumnsStartExpandedEndHidden);


		// Content of startColumn
		Ui5List ui5List = new Ui5List();
		ui5List.setHeaderText("A List containing a few items");

		Ui5ListGroupHeader group1 = new Ui5ListGroupHeader();
		group1.add("Group of items");

		Ui5ListItem li1 = new Ui5ListItem();
		li1.add("Item #1");
		Ui5ListItem li2 = new Ui5ListItem();
		li2.add("Item #2");
		Ui5ListItem li3 = new Ui5ListItem();
		li3.add("Item #3");

		ui5List.add(group1, li1, li2, li3);

		ui5FlexibleColumnLayout.addToStart(ui5List);


		// Content of midColumn
		Ui5Avatar ui5Avatar = new Ui5Avatar();

		ui5FlexibleColumnLayout.addTo(ui5Avatar, Slot.midColumn);

		getContent().add(ui5FlexibleColumnLayout);


		//---------- Copyright ----------
        Paragraph copyright = new Paragraph();
		copyright.setText(getTranslation("copyright"));
		copyright.addClassName("copyright");

		getContent().add(copyright);

		//---------- Content ----------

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

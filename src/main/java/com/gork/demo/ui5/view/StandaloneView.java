/**
 * Demo of UI5 WebComponents implemented in the UI5-Addon
 * this vied does not use the Vaadin MainView, but UI5 ShellBar and SideNavigation
 * 
 */
package com.gork.demo.ui5.view;

import jakarta.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gork.ui5.Ui5Avatar;
import com.gork.ui5.Ui5Avatar.AvatarShape;
import com.gork.ui5.Ui5ListItem;
import com.gork.ui5.Ui5ShellBar;
import com.gork.ui5.Ui5SideNavigation;
import com.gork.ui5.Ui5SideNavigationItem;
import com.gork.ui5.Ui5SideNavigationSubItem;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

@SuppressWarnings("serial")
@Route(value="UI5-Standalone")
public class StandaloneView extends Composite<Div> implements HasDynamicTitle {

	private static final Logger LOGGER = LoggerFactory.getLogger(StandaloneView.class);

	public StandaloneView() {
    	LOGGER.info("Constructor ...");

    	//---------- Title ----------
		H1 title = new H1(getPageTitle());
		getContent().add(title);


		//---------- UI5 Shell Bar ----------
		Ui5ShellBar shellBar = new Ui5ShellBar();
		shellBar.setId("shellbar");
		shellBar.setPrimaryTitle("Shell Bar Title");
		shellBar.setSecondaryTitle("Subtitle");

		shellBar.showNotifications(true);
		shellBar.setNotificationsCount("9");

		// Avatar
		Ui5Avatar userAvatar = new Ui5Avatar();
		userAvatar.setIcon("employee");
		userAvatar.setSlot("profile");
		userAvatar.setShape(AvatarShape.Circle);
		shellBar.add(userAvatar);

		// Menu
		Ui5ListItem menu1 = new Ui5ListItem();
		menu1.add("Item 1");
		menu1.setIcon("factory");
		menu1.setSlot("menuItems");

		Ui5ListItem menu2 = new Ui5ListItem();
		menu2.add("Item 2");
		menu2.setIcon("loan");
		menu2.setInfo("info");
		menu2.setSlot("menuItems");

		shellBar.add(menu1, menu2);


		//---------- UI5 Side Navigation ----------
		Ui5SideNavigation sideNavigation = new Ui5SideNavigation(); 


		Ui5SideNavigationItem sideNavigationItem0 = new Ui5SideNavigationItem();
		sideNavigationItem0.setText("Nav Item 0");
		sideNavigationItem0.setIcon("home");

		Ui5SideNavigationItem sideNavigationItem1 = new Ui5SideNavigationItem();
		sideNavigationItem1.setText("Nav Item 1");
		sideNavigationItem1.setIcon("employee");
		sideNavigationItem1.setExpanded(true);

		Ui5SideNavigationSubItem sideNavigationItem1Sub1 = new Ui5SideNavigationSubItem();
		sideNavigationItem1Sub1.setText("Sub Item 1");

		Ui5SideNavigationSubItem sideNavigationItem1Sub2 = new Ui5SideNavigationSubItem();
		sideNavigationItem1Sub2.setText("Sub Item 2");
		sideNavigationItem1Sub2.setSelectded(true);
		
		sideNavigationItem1.add(sideNavigationItem1Sub1, sideNavigationItem1Sub2);

		Ui5SideNavigationItem sideNavigationItem2 = new Ui5SideNavigationItem();
		sideNavigationItem2.setText("Nav Item 2");
		sideNavigationItem2.setIcon("loan");

		Ui5SideNavigationSubItem sideNavigationItem2Sub1 = new Ui5SideNavigationSubItem();
		sideNavigationItem2Sub1.setText("Sub Item 1");

		Ui5SideNavigationSubItem sideNavigationItem2Sub2 = new Ui5SideNavigationSubItem();
		sideNavigationItem2Sub2.setText("Sub Item 2");
		
		sideNavigationItem2.add(sideNavigationItem2Sub1, sideNavigationItem2Sub2);

		Ui5SideNavigationItem sideNavigationItem3 = new Ui5SideNavigationItem();
		sideNavigationItem3.setText("Nav Item 3");
		sideNavigationItem3.setIcon("factory");


		sideNavigation.add(sideNavigationItem0, sideNavigationItem1, sideNavigationItem2, sideNavigationItem3);


		//---------- Copyright ----------
        Paragraph copyright = new Paragraph();
		copyright.setText(getTranslation("copyright"));
		copyright.addClassName("copyright");

		//---------- Content ----------
		getContent().add(shellBar, sideNavigation, copyright);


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

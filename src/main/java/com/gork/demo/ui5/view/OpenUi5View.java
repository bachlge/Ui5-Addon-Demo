package com.gork.demo.ui5.view;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gork.ui5.Ui5Badge;
import com.gork.ui5.Ui5BusyIndicator;
import com.gork.ui5.Ui5Button;
import com.gork.ui5.Ui5Card;
import com.gork.ui5.Ui5DatePicker;
import com.gork.ui5.Ui5Icon;
import com.gork.ui5.Ui5List;
import com.gork.ui5.Ui5ListGroupHeader;
import com.gork.ui5.Ui5ListItem;
import com.gork.ui5.Ui5Popover;
import com.gork.ui5.Ui5ProductSwitch;
import com.gork.ui5.Ui5ProductSwitchItem;
import com.gork.ui5.Ui5ShellBar;
import com.gork.ui5.Ui5Switch;
import com.gork.ui5.Ui5Table;
import com.gork.ui5.Ui5TableCell;
import com.gork.ui5.Ui5TableColumn;
import com.gork.ui5.Ui5TableRow;
import com.gork.ui5.Ui5Timeline;
import com.gork.ui5.Ui5TimelineItem;
import com.gork.ui5.Ui5ToggleButton;
import com.gork.ui5.Ui5BusyIndicator.BusyIndicatorSize;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

@SuppressWarnings("serial")
@Route(value="UI5", layout=MainView.class)
public class OpenUi5View extends Composite<Div> implements HasDynamicTitle {

	private static final Logger LOGGER = LoggerFactory.getLogger(OpenUi5View.class);

	public OpenUi5View() {
    	LOGGER.info("Constructor ...");

    	//---------- Title ----------
		H1 title = new H1(getPageTitle());

    	//---------- UI5 ----------
		Ui5Icon ui5Icon = new Ui5Icon();
		ui5Icon.setIcon("loan");

		Ui5Button ui5Button = new Ui5Button();
		ui5Button.add("Click me!");

		Ui5ToggleButton ui5ToggleButton = new Ui5ToggleButton();
		ui5ToggleButton.add("Toggle me!");

		Ui5Switch ui5Switch = new Ui5Switch();

		Ui5Switch ui5Switch2 = new Ui5Switch();
		ui5Switch2.setGraphical(true);
		ui5Switch2.setChecked(true);

		Ui5BusyIndicator ui5BusyIndicator = new Ui5BusyIndicator();
		ui5BusyIndicator.setAcive(true);
		ui5BusyIndicator.setSize(BusyIndicatorSize.SMALL);

		Ui5BusyIndicator ui5BusyIndicator2 = new Ui5BusyIndicator();
		ui5BusyIndicator2.setAcive(false);

		Ui5Badge ui5Badge = new Ui5Badge();
		ui5Badge.add("just some bla bla");

		Ui5Badge ui5Badge2 = new Ui5Badge();
		ui5Badge2.setColor(4);
		ui5Badge2.add("just more bla bla");

		Ui5Badge ui5Badge3 = new Ui5Badge();
		ui5Badge3.setColor(6);
		ui5Badge3.add("even more bla bla");

		Ui5DatePicker ui5DatePicker = new Ui5DatePicker();
		ui5DatePicker.setPlaceholder("select date");

		Ui5List ui5List = new Ui5List();
		ui5List.setHeader("A List containing a few items");

		Ui5ListGroupHeader group1 = new Ui5ListGroupHeader();
		group1.add("Group of items");

		Ui5ListItem li1 = new Ui5ListItem();
		li1.add("Item #1");
		Ui5ListItem li2 = new Ui5ListItem();
		li2.add("Item #2");
		Ui5ListItem li3 = new Ui5ListItem();
		li3.add("Item #3");

		ui5List.add(group1, li1, li2, li3);
		ui5List.setFooter("List contains " + ui5List.getNumItems() + " items");

		// Table
		Ui5Table ui5Table = new Ui5Table();

		// Table Columns
		Ui5TableColumn col1 = new Ui5TableColumn();
		col1.add("1st column");
		Ui5TableColumn col2 = new Ui5TableColumn();
		col2.add("2nd column");
		Ui5TableColumn col3 = new Ui5TableColumn();
		col3.add("last column");

		ui5Table.add(col1, col2, col3);

		// Table Row 1
		Ui5TableCell cell11 = new Ui5TableCell();
		cell11.add("Row#1 Cell#1");
		Ui5TableCell cell12 = new Ui5TableCell();
		cell12.add("<null>");
		Ui5TableCell cell13 = new Ui5TableCell();
		cell13.add("Cell#3");

		Ui5TableRow row1 = new Ui5TableRow();
		row1.add(cell11, cell12, cell13);

		ui5Table.add(row1);

		// Table Row 2
		Ui5TableCell cell21 = new Ui5TableCell();
		cell21.add("Row#2 Cell#1");
		Ui5TableCell cell22 = new Ui5TableCell();
		cell22.add("€UR 100");
		Ui5TableCell cell23 = new Ui5TableCell();
		cell23.add("US$ 200");

		Ui5TableRow row2 = new Ui5TableRow();
		row2.add(cell21, cell22, cell23);

		ui5Table.add(row2);


		Ui5ShellBar ui5ShellBar = new Ui5ShellBar();
		ui5ShellBar.setTitle("Shell Bar Title");
		ui5ShellBar.setSecondaryTitle("Subtitle");

		Ui5Popover ui5Popover = new Ui5Popover();
		ui5Popover.setTitle("Products");

		Ui5ProductSwitch ui5ProductSwitch = new Ui5ProductSwitch();
		Ui5ProductSwitchItem item1 = new Ui5ProductSwitchItem();
		item1.setHeading("Prod 1");
		item1.setIcon("employee");
		Ui5ProductSwitchItem item2 = new Ui5ProductSwitchItem();
		item2.setHeading("Prod 2");
		Ui5ProductSwitchItem item3 = new Ui5ProductSwitchItem();
		item3.setHeading("Prod 3");
		Ui5ProductSwitchItem item4 = new Ui5ProductSwitchItem();
		item4.setHeading("Prod 4");
		ui5ProductSwitch.add(item1, item2, item3, item4);

		ui5Popover.add(ui5ProductSwitch);
//		ui5ShellBar.add(ui5Popover);

		Ui5Card ui5Card = new Ui5Card();
		ui5Card.setTitle("Timeline Card");
		ui5Card.setSubTitle("Just a demo");
		ui5Card.setStatus("Status");

		Ui5Timeline ui5Timeline = new Ui5Timeline();
		Ui5TimelineItem timeItem1 = new Ui5TimelineItem();
		timeItem1.setItemName("Item 1 Name");
		timeItem1.setTitle("Item 1 Title");
		timeItem1.setSubTitle("Item 1 Subtitle");
		Ui5TimelineItem timeItem2 = new Ui5TimelineItem();
		Ui5TimelineItem timeItem3 = new Ui5TimelineItem();
		ui5Timeline.add(timeItem1, timeItem2, timeItem3);
		ui5Card.add(ui5Timeline);

		Ui5Card ui5Card1 = new Ui5Card();
		ui5Card1.setIcon("loan");
		ui5Card1.setTitle("Text Card");
		ui5Card1.setSubTitle("Simple demo");
		ui5Card1.setStatus("Status");
		ui5Card1.add("content");

		//---------- Copyright ----------
        Paragraph copyright = new Paragraph();
		copyright.setText("(c) Gork 2020ff");
		copyright.addClassName("copyright");

		//---------- Content ----------
		getContent().add(title,
				ui5ShellBar,
				ui5Icon,
				ui5Button, ui5ToggleButton,
				ui5Switch, ui5Switch2,
				ui5BusyIndicator, ui5BusyIndicator2,
				ui5Badge, ui5Badge2, ui5Badge3,
				ui5DatePicker,
				ui5List,
				ui5Table,
				ui5Card, ui5Card1,
				copyright);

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

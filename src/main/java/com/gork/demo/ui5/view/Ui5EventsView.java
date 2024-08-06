/**
 * Demo of Events raised in UI5 WebComponents implemented in the UI5-Addon handled by the server component
 * 
 * eg:
 *   - Ui5Button pressed => Notification
 *   - Ui5ToggleButton
 *   - Ui5RadioButton
 *   - Ui5Slider
 *   - Ui5Switch
 *
 */
package com.gork.demo.ui5.view;

import jakarta.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gork.ui5.Ui5Breadcrumbs;
import com.gork.ui5.Ui5BreadcrumbsItem;
import com.gork.ui5.Ui5Button;
import com.gork.ui5.Ui5Button.ButtonDesign;
import com.gork.ui5.Ui5CheckBox;
import com.gork.ui5.Ui5Menu;
import com.gork.ui5.Ui5MenuItem;
import com.gork.ui5.Ui5MultiComboBox;
import com.gork.ui5.Ui5MultiComboBoxItem;
import com.gork.ui5.Ui5RadioButton;
import com.gork.ui5.Ui5RadioButton.ValueState;
import com.gork.ui5.Ui5RangeSlider;
import com.gork.ui5.Ui5Slider;
import com.gork.ui5.Ui5Switch;
import com.gork.ui5.Ui5ToggleButton;
import com.gork.ui5.Ui5Breadcrumbs.BreadcrumbsSeparatorStyle;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

@SuppressWarnings("serial")
@Route(value="UI5-Events", layout=MainView.class)
public class Ui5EventsView extends Composite<Div> implements HasDynamicTitle {

	private static final Logger LOGGER = LoggerFactory.getLogger(Ui5EventsView.class);

	public Ui5EventsView() {
    	LOGGER.info("Constructor ...");

    	//---------- Title ----------
		H1 title = new H1(getPageTitle());
		getContent().add(title);


		//---------- UI5 Breadcrumbs ----------
		getContent().add(new H3("Breadcrumbs"));

		Ui5BreadcrumbsItem ui5BreadcrumbsItem1 = new Ui5BreadcrumbsItem();
		ui5BreadcrumbsItem1.add("Home");
		ui5BreadcrumbsItem1.setHref("/");

		Ui5BreadcrumbsItem ui5BreadcrumbsItem2 = new Ui5BreadcrumbsItem();
		ui5BreadcrumbsItem2.add("Components");
		ui5BreadcrumbsItem2.setHref("UI5-Components");
//		ui5BreadcrumbsItem2.setTarget(Target._blank);

		Ui5BreadcrumbsItem ui5BreadcrumbsItem3 = new Ui5BreadcrumbsItem();
		ui5BreadcrumbsItem3.add("Events");
		ui5BreadcrumbsItem3.setHref("UI5-Events");

		Ui5Breadcrumbs ui5Breadcrumbs = new Ui5Breadcrumbs();
		ui5Breadcrumbs.setSeparatorStyle(BreadcrumbsSeparatorStyle.DoubleGreaterThan);
		ui5Breadcrumbs.add(ui5BreadcrumbsItem1, ui5BreadcrumbsItem2, ui5BreadcrumbsItem3);
		ui5Breadcrumbs.setBla("demo-dummy-propery-value"); // string property to test `element.bla`-EventData
		ui5Breadcrumbs.addItemClickListener(e -> {
			Notification.show("View: Clicked - event-getSource=" + e.getSource().toString());
			e.getSource().getChildren().forEach(c -> {
				Notification.show("View: Event Sourche Child=" + c.toString());
			});
			Notification.show("View: Clicked - event-isFromClient=" + e.isFromClient());
			Notification.show("View: Clicked - bla=" + e.getBla());
			Notification.show("View: Clicked - on-Item=" + e.getS());
		});

		getContent().add(ui5Breadcrumbs);


		//---------- UI5 Button ----------
		getContent().add(new H3("Buttons"));

		Ui5Button ui5Button = new Ui5Button();
		ui5Button.add("Click me!");
		ui5Button.setIcon("employee");
		ui5Button.addClickListener(e -> {
			Notification.show("View: Button Clicked");
		});

		getContent().add(ui5Button);


		//---------- UI5 Multi Combo ----------
		getContent().add(new H3("Multi Combo"));

		Ui5MultiComboBox ui5MultiComboBox = new Ui5MultiComboBox();
		ui5MultiComboBox.setLabel("Multi Select");
		ui5MultiComboBox.setWidth("50%");
		ui5MultiComboBox.setPlaceholder("select or enter values");
		ui5MultiComboBox.setAllowCustomValues();
		ui5MultiComboBox.add(new Ui5MultiComboBoxItem("aa"));
		ui5MultiComboBox.add(new Ui5MultiComboBoxItem("bb"));
		ui5MultiComboBox.add(new Ui5MultiComboBoxItem("aaa"));
		ui5MultiComboBox.add(new Ui5MultiComboBoxItem("bbb"));
		ui5MultiComboBox.add(new Ui5MultiComboBoxItem("ccc"));
		ui5MultiComboBox.addChangeListener(e -> {
			Notification.show("View: Changed");
		});
		ui5MultiComboBox.addInputListener(e -> {
//			Notification.show("View: Input");
		});
		ui5MultiComboBox.addSelectionChangeListener(e -> {
			Notification.show("View: Selection Changed");
			Notification.show("View: Selection Changed - values=" + e);
		});

		getContent().add(ui5MultiComboBox);


		//---------- UI5 ToggleButton ----------
		getContent().add(new H3("ToggleButton"));

		Ui5ToggleButton ui5ToggleButton = new Ui5ToggleButton();
		ui5ToggleButton.add("Toggle me!");
		ui5ToggleButton.setDesign(ButtonDesign.Positive);
		ui5ToggleButton.addClickListener(e -> {
			Notification.show("View: ToggleButton changed, pressed=" + e.getPressed());
		});


		getContent().add(ui5ToggleButton);


		//---------- UI5 RadioButton ----------
		getContent().add(new H3("RadioButton"));

		Div radioGroup = new Div();
		radioGroup.setSizeUndefined(); // otherswise won't show!

		Ui5RadioButton ui5RadioButton1 = new Ui5RadioButton();
		ui5RadioButton1.setName("Options");
		ui5RadioButton1.setText("Option 1");
		ui5RadioButton1.setChecked(true);
		ui5RadioButton1.setValueState(ValueState.None);

		Ui5RadioButton ui5RadioButton2 = new Ui5RadioButton();
		ui5RadioButton2.setName("Options");
		ui5RadioButton2.setText("Option 2");
		ui5RadioButton2.setValueState(ValueState.Warning);

		Ui5RadioButton ui5RadioButton3 = new Ui5RadioButton();
		ui5RadioButton3.setName("Options");
		ui5RadioButton3.setText("Option 3");
		ui5RadioButton3.setValueState(ValueState.Error);

		ui5RadioButton1.addChangeListener(e -> {
			Notification.show("View: Radio Button 1 - change-listener");
		});
		ui5RadioButton2.addChangeListener(e -> {
			Notification.show("View: Radio Button 2 - change-listener");
		});
		ui5RadioButton3.addChangeListener(e -> {
			Notification.show("View: Radio Button 3 - change-listener");
		});

		radioGroup.add(ui5RadioButton1, ui5RadioButton2, ui5RadioButton3);

		getContent().add(radioGroup);


		//---------- UI5 Checkbox ----------
		getContent().add(new H3("Checkbox"));

		Ui5CheckBox ui5CheckBox1 = new Ui5CheckBox();
		ui5CheckBox1.setName("Checkbox 1");
		ui5CheckBox1.setText("Checkbox 1");
		ui5CheckBox1.setChecked();
		ui5CheckBox1.addChangeListener(e -> {
			Notification.show("View: CheckBox1 - change-listener - value=" + e.getChecked());
		});

		Ui5CheckBox ui5CheckBox2 = new Ui5CheckBox();
		ui5CheckBox2.setName("Checkbox 2");
		ui5CheckBox2.setText("Checkbox 2");
		ui5CheckBox2.addChangeListener(e -> {
			Notification.show("View: CheckBox2 - change-listener - value=" + e.getChecked());
		});

		getContent().add(ui5CheckBox1, ui5CheckBox2);


		//---------- UI5 Switch ----------
		getContent().add(new H3("Switches"));

		Ui5Switch ui5Switch = new Ui5Switch();
		ui5Switch.addChangeListener(e -> {
			Notification.show("View: Switch - change-listener - value=" + e.getChecked());
		});

		getContent().add(ui5Switch);


		//---------- UI5 Slider ----------
		getContent().add(new H3("Slider"));

		Ui5Slider ui5Slider = new Ui5Slider();
		ui5Slider.setShowTickmarks(true);
		ui5Slider.setLabelInterval(5);
		ui5Slider.setStep(5);
		ui5Slider.setValue(40);
		ui5Slider.addChangeListener(e -> {
			Notification.show("View:  Slider - change-listener - value=" + e.getValue());
		});

		getContent().add(ui5Slider);


		//---------- UI5 RangeSlider ----------
		getContent().add(new H3("Range Slider"));

		Ui5RangeSlider ui5RangeSlider = new Ui5RangeSlider();
		ui5RangeSlider.setMin(-5);
		ui5RangeSlider.setMax(5);
		ui5RangeSlider.setStartValue(-1);
		ui5RangeSlider.setEndValue(4);
		ui5RangeSlider.addChangeListener(e -> {
			Notification.show("View: RangeSlider - change-listener");
//			LOGGER.info("Ui5RangeSlider - ChangeEvent low=" + e.getStartValue() + ", high=" + e.getEndValue());
		});

		getContent().add(ui5RangeSlider);


		//---------- UI5 Menu ----------
		getContent().add(new H3("Menu"));
		Ui5Menu menu1 = new Ui5Menu();
		menu1.setHeaderText("Menu-Header-Text");
		menu1.add("Menu-Inner-Text");
		
		Ui5MenuItem menu1item1 = new Ui5MenuItem();
		menu1item1.setText("Item1");
		menu1item1.setIcon("employee");
		menu1item1.add(new Span("Item1-Span"));

		Ui5MenuItem menu1item2 = new Ui5MenuItem();
		menu1item2.setText("Item2");

		Ui5MenuItem menu1item3 = new Ui5MenuItem();
		menu1item3.setText("Item3");
		menu1item3.setStartsSection(true);

		Ui5MenuItem menu1item3item1 = new Ui5MenuItem();
		menu1item3item1.setText("Item3 - Sub1");

		menu1item3.add(menu1item3item1);

		menu1.add(menu1item1, menu1item2, menu1item3);

		getContent().add(menu1);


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
		return getTranslation("ui5.events");
	}

}

/**
 * Integrate UI5Components into Vaadin
 * 		- Usage in Forms (with Label)
 * 		- Data Binding
 * 		- Change Events
 * 
 */
package com.gork.demo.ui5.view;

import jakarta.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gork.ui5.Ui5Button;
import com.gork.ui5.Ui5Button.ButtonDesign;
import com.gork.ui5.Ui5CheckBox;
import com.gork.ui5.Ui5Input;
import com.gork.ui5.Ui5Label;
import com.gork.ui5.Ui5Slider;
import com.gork.ui5.Ui5Switch;
import com.gork.ui5.Ui5ToggleButton;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.formlayout.FormLayout;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

@SuppressWarnings("serial")
@Route(value="UI5-Binding", layout=MainView.class)
public class Ui5BindingView extends Composite<Div> implements HasDynamicTitle {

	private static final Logger LOGGER = LoggerFactory.getLogger(Ui5BindingView.class);

	private Testdata testdata = new Testdata();
	private Binder<Testdata> binder = new Binder<>(Testdata.class);

	public Ui5BindingView() {
		LOGGER.info("Constructor ...");
    }


	@PostConstruct
	private void init() {
		LOGGER.info("init ...");

		//---------- Title ----------
		H1 title = new H1(getPageTitle());


		//---------- Form Element - String - UI5 Input ----------
		Ui5Input inputText = new Ui5Input();
		inputText.setName("input-text");
		inputText.setLabel("Enter Value");
		inputText.setPlaceholder("enter text");
		inputText.addInputListener(e -> {
			Notification.show("View: Input Input Event occured");
			Notification.show("View: Input has now value " + e.getValue());

		});
		inputText.addChangeListener(e -> {
			Notification.show("View: Input Change Event occured");
			Notification.show("View: Input has now value " + e.getValue());

		});

		Ui5Label label4inputText = new Ui5Label();
		label4inputText.add("Input Text");
		label4inputText.setRequired();
		label4inputText.setShowColon();
		label4inputText.setFor("input-text");


		//---------- Form Element - Boolean - UI5 Switch ----------
		Ui5Switch switch1 = new Ui5Switch();
		switch1.setName("booleanTrue");
		switch1.setLabel("Make your Choice");
		switch1.addChangeListener(e -> {
			Notification.show("View: Switch Change Event occured");
			Notification.show("View: Switch has now value " + e.getChecked());
		});

		Ui5Switch switch2 = new Ui5Switch();
		switch2.setName("booleanFalse");
		switch2.setLabel("Make 2nd Choice");
		switch2.setGraphical(true);
		switch2.addChangeListener(e -> {
			Notification.show("View: Switch Change Event occured");
			Notification.show("View: Switch has now value " + e.getChecked());
		});


		//---------- Form Element - Boolean - UI5 Slider ----------
		Ui5Slider slider = new Ui5Slider(	);
		slider.setName("slider");
		slider.setLabel("Rate");
		slider.setMin(0f);
		slider.setMax(5f);
		slider.setStep(1);
		slider.setLabelInterval(1);
		slider.setShowTickmarks(true);
/** change event is enough!
		slider.addInputListener(e -> {
			Notification.show("View: Slider Input Event occured");
			Notification.show("View: Slider has now value " + e.getValue());
		});
*/
		slider.addChangeListener(e -> {
			Notification.show("View: Slider Change Event occured");
			Notification.show("View: Slider has now value " + e.getValue());
		});


		//---------- UI5 ToggleButton ----------
		Ui5ToggleButton toggle = new Ui5ToggleButton();
		toggle.add("Toggle me!");
		toggle.setDesign(ButtonDesign.Positive);
		toggle.addClickListener(e -> {
			Notification.show("View: Toggle Button Pressed Event occured");
			Notification.show("View: Toggle Button has now valueis now pressed " + e.getPressed());

		});


		//---------- UI5 CheckBox ----------
		Ui5CheckBox check = new Ui5CheckBox();
		check.setLabel("Vaadin Checkbox Label");
		check.addChangeListener(e -> {
			Notification.show("View: CheckBox click Event occured");
			Notification.show("View: CheckBox has now valueis now pressed " + e.getChecked());
		});


		//---------- UI5 Button ----------
		Ui5Button submitButton = new Ui5Button();
		submitButton.add("Submit");
		submitButton.setIcon("employee");
		submitButton.addClickListener(e -> {
			Notification.show("Submit was pressed");
		});


		//---------- Form ----------
		FormLayout formLayout = new FormLayout();
		formLayout.add(label4inputText, inputText);
		formLayout.add(slider);
		formLayout.add(switch1, switch2);
		formLayout.add(toggle);
		formLayout.add(check);
		formLayout.add(submitButton);


		//---------- Copyright ----------
		Paragraph copyright = new Paragraph();
		copyright.setText(getTranslation("copyright"));
		copyright.addClassName("copyright");

		getContent().add(title, formLayout, copyright);


		//---------- Bind Fields ----------
		binder.forField(inputText).bind(Testdata::getText, Testdata::setText);
		binder.forField(switch1).bind(Testdata::getBooleanTrue, Testdata::setBooleanTrue);
		binder.forField(switch2).bind(Testdata::getBooleanFalse, Testdata::setBooleanFalse);
//		binder.forField(slider).bind(Testdata::getInteger, Testdata::setInteger);
		binder.forField(toggle).bind(Testdata::getBooleanTrue, Testdata::setBooleanTrue);


		//---------- Data from Bean to Components ----------
		binder.readBean(testdata);
    }


	@Override
	public String getPageTitle() {
		return getTranslation("ui5.binding");
	}

	private class Testdata {
		private String text = "This is a sample text (Read from a Bean). Edit it & then push Submit to write it back to the Bean";
		public boolean booleanTrue = true;
		public boolean booleanFalse = false;
		public int integer = 2;
		Testdata() {}
		public String getText() {
			return text;
		}
		public void setText(String text) {
			this.text = text;
		}
		public Boolean getBooleanTrue() {
			return booleanTrue;
		}
		public void setBooleanTrue(boolean booleanTrue) {
			this.booleanTrue = booleanTrue;
		}
		public boolean getBooleanFalse() {
			return booleanFalse;
		}
		public void setBooleanFalse(boolean booleanFalse) {
			this.booleanFalse = booleanFalse;
		}
		public Integer getInteger() {
			return integer;
		}
		public void setInteger(int integer) {
			this.integer = integer;
		}
	}

}

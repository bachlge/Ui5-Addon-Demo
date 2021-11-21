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

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gork.ui5.Ui5Button;
import com.gork.ui5.Ui5RadioButton;
import com.gork.ui5.Ui5RadioButton.ValueState;
import com.gork.ui5.Ui5Slider;
import com.gork.ui5.Ui5Switch;
import com.gork.ui5.Ui5ToggleButton;
import com.gork.ui5.Ui5ToggleButton.ToggleButtonDesign;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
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


		//---------- UI5 Button ----------
		getContent().add(new H3("Buttons"));

		Ui5Button ui5Button = new Ui5Button();
		ui5Button.add("Click me!");
		ui5Button.setIcon("employee");

		getContent().add(ui5Button);


		//---------- UI5 ToggleButton ----------
		getContent().add(new H3("ToggleButton"));

		Ui5ToggleButton ui5ToggleButton = new Ui5ToggleButton();
		ui5ToggleButton.add("Toggle me!");
		ui5ToggleButton.setDesign(ToggleButtonDesign.Positive);


		getContent().add(ui5ToggleButton);


		//---------- UI5 RadioButton ----------
		getContent().add(new H3("RadioButton"));

		Div radioGroup = new Div();

		Ui5RadioButton ui5RadioButton = new Ui5RadioButton();
		ui5RadioButton.setName("Options");
		ui5RadioButton.setText("Option 1");
		ui5RadioButton.setSelected(true);
		ui5RadioButton.setValueState(ValueState.None);

		Ui5RadioButton ui5RadioButton2 = new Ui5RadioButton();
		ui5RadioButton2.setName("Options");
		ui5RadioButton2.setText("Option 2");
		ui5RadioButton2.setValueState(ValueState.Warning);

		Ui5RadioButton ui5RadioButton3 = new Ui5RadioButton();
		ui5RadioButton3.setName("Options");
		ui5RadioButton3.setText("Option 3");
		ui5RadioButton3.setValueState(ValueState.Error);

		radioGroup.add(ui5RadioButton, ui5RadioButton2, ui5RadioButton3);

		getContent().add(radioGroup);


		//---------- UI5 Switch ----------
		getContent().add(new H3("Switches"));

		Ui5Switch ui5Switch = new Ui5Switch();

		getContent().add(ui5Switch);


		//---------- UI5 Slider ----------
		getContent().add(new H3("Slider"));

		Ui5Slider ui5Slider = new Ui5Slider();
		ui5Slider.setValue(40);

		getContent().add(ui5Slider);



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

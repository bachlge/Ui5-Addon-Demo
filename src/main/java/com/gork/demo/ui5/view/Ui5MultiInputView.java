/**
 * Demo of Ui5 WebComponents implemented in the UI5-Addon
 * - Ui5MultiInput
 * 		- Token
 * 		- Text
 * - Ui5MultiComboBox
 * 		- MultiComboBoxItem
 * 
 */
package com.gork.demo.ui5.view;

import java.util.ArrayList;

import jakarta.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gork.ui5.Ui5Label;
import com.gork.ui5.Ui5MultiComboBox;
import com.gork.ui5.Ui5MultiComboBoxItem;
import com.gork.ui5.Ui5MultiInput;
import com.gork.ui5.Ui5Option;
import com.gork.ui5.Ui5Select;
import com.gork.ui5.Ui5Token;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

@SuppressWarnings("serial")
@Route(value="UI5-Multi-Input", layout=MainView.class)
public class Ui5MultiInputView extends Composite<Div> implements HasDynamicTitle {

	private static final Logger LOGGER = LoggerFactory.getLogger(Ui5MultiInputView.class);

	private Ui5MultiInput multiInput1 = new Ui5MultiInput();
	private Ui5MultiInput multiInput2 = new Ui5MultiInput();
	private Ui5Select select = new Ui5Select();
	private Ui5MultiComboBox multiCombo1 = new Ui5MultiComboBox();

	public Ui5MultiInputView() {
    	LOGGER.info("Constructor ...");

    	//---------- Title ----------
		H1 title = new H1(getPageTitle());
		getContent().add(title);


		//---------- Test-Multi-Input Component ----------
		getContent().add(new H3("Multi-Input"));

		
		multiInput1.setName("multiInput1");
		multiInput1.setShowSuggestions(true);
		multiInput1.setShowValueHelpIcon(true);
		multiInput1.setWidth("60%");
		multiInput1.addTokenDeleteListener(e -> {
			Notification.show("View: Clicked Token-Delete");
		});

		Ui5Label label1 = new Ui5Label();
		label1.add("With Tokens & Suggest");
		label1.setFor("multiInput1");

		Ui5Token token1 = new Ui5Token();
		Ui5Token token2 = new Ui5Token();
		token2.setText("Token B");
		Ui5Token token3 = new Ui5Token("Token C");
		multiInput1.addTokens(token1, token2, token3);

		getContent().add(label1, multiInput1);


		getContent().add(new Hr());


		multiInput2.setName("multiInput2");
//		multi2.setShowSuggestions(true);
//		multi2.setShowValueHelpIcon(true);
		multiInput2.setWidth("60%");
		multiInput2.addTokenDeleteListener(e -> {
			Notification.show("View: Clicked Token-Delete");
		});
		multiInput1.addChangeListener(e -> {
			Notification.show("View: Value Changed");
		});

		multiInput2.add("Text D");
		multiInput2.add("Text E");
		multiInput2.add("Text F");

		Ui5Label label2 = new Ui5Label();
		label2.add("With Text Content");
		label2.setFor("multiInput2");
		label2.setRequired();
		label2.setShowColon();

		getContent().add(label2, multiInput2);


		//---------- Test Select Component ----------
		getContent().add(new H3("Select"));

		Ui5Option option1 = new Ui5Option("1", "Alternative 1");
		Ui5Option option2 = new Ui5Option("2", "Alternative 2");
		Ui5Option option3 = new Ui5Option("3", "Alternative 3");
//		option2.setSelected(true);
		select.add(option1, option2, option3);
		select.addChangeListener(e -> {
			LOGGER.info("View: Ui5Select.ChangeEvent ...");
			LOGGER.info("View: Ui5Select.ChangeEvent - Selected=" + e.getSelectedOption());
		});

		getContent().add(select);


		//---------- Test-Multi-Input-Combo Component ----------
		getContent().add(new H3("Multi-Combo"));

		
		multiCombo1.setName("multiCombo1");
		multiCombo1.setLabel("Vaadin Label");
		multiCombo1.setPlaceholder("Enter or pick items");
		multiCombo1.setWidth("60%");
		multiCombo1.addSelectionChangeListener(e -> {
			LOGGER.info("View: Selection Changed Listener ...");
		});

		Ui5Label label3 = new Ui5Label();
		label3.add("With MCB-Items");
		label3.setFor("multiCombo1");
		label3.setRequired();
		label3.setShowColon();

		getContent().add(label3, multiCombo1);
		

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

		//---------- Generate Testdata ----------
		ArrayList<ItemData> data = new ArrayList<>();
		data.add(new ItemData("Item1", true));
		data.add(new ItemData("Item2", true));
		data.add(new ItemData("Item3"));
		data.add(new ItemData("Item4", true));
		data.add(new ItemData("Item5"));

    	//---------- Testdata into Fields ----------
    	for (ItemData d : data) {
    		Ui5MultiComboBoxItem multiComboItem;
			multiComboItem = new Ui5MultiComboBoxItem();
			multiComboItem.setText(d.text);
			multiComboItem.setSelected(d.selected);
			multiCombo1.addItem(multiComboItem);
		}

    }


	@Override
	public String getPageTitle() {
		return getTranslation("ui5.title");
	}

	class ItemData {
		private String text;
		private String additionalText;
		private boolean selected;
		ItemData(){}
		ItemData(String text){
			this.text=text;
		}
		ItemData(String text, String additionalText){
			this.text=text;
			this.additionalText=additionalText;
		}
		ItemData(String text, String additionalText, boolean selected){
			this.text=text;
			this.additionalText=additionalText;
			this.selected=selected;
		}
		ItemData(String text, boolean selected){
			this.text=text;
			this.selected=selected;
		}
		public String getText() {
			return text;
		}
		public void setText(String text) {
			this.text = text;
		}
		public String getAdditionslText() {
			return additionalText;
		}
		public void setAdditionalText(String text) {
			this.additionalText = text;
		}
		public boolean isSelected() {
			return selected;
		}
		public void setSelected(boolean selected) {
			this.selected = selected;
		}
	}

}

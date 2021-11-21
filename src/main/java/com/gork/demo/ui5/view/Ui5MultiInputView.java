/**
 * Demo of UI5 WebComponents implemented in the UI5-Addon
 * this vied does not use the Vaadin MainView, but UI5 ShellBar and SideNavigation
 * 
 */
package com.gork.demo.ui5.view;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gork.ui5.Ui5Label;
import com.gork.ui5.Ui5MultiInput;
import com.gork.ui5.Ui5Token;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

@SuppressWarnings("serial")
@Route(value="UI5-Multi-Input", layout=MainView.class)
public class Ui5MultiInputView extends Composite<Div> implements HasDynamicTitle {

	private static final Logger LOGGER = LoggerFactory.getLogger(Ui5MultiInputView.class);

	public Ui5MultiInputView() {
    	LOGGER.info("Constructor ...");

    	//---------- Title ----------
		H1 title = new H1(getPageTitle());
		getContent().add(title);

    	//---------- Test-Component ----------
		getContent().add(new H3("Multi-Input"));

		Ui5MultiInput multi = new Ui5MultiInput();
		multi.setShowSuggestions(true);
		multi.setShowValueHelpIcon(true);
		multi.getElement().getStyle().set("width", "60%");

		Ui5Token token1 = new Ui5Token();
		Ui5Token token2 = new Ui5Token();
		token2.setText("Token B");
		Ui5Token token3 = new Ui5Token("Token C");
		multi.add(token1, token2, token3);

		getContent().add(multi);


		Ui5MultiInput multi2 = new Ui5MultiInput();
		multi2.setId("multi2");
//		multi2.setShowSuggestions(true);
//		multi2.setShowValueHelpIcon(true);
		multi2.getElement().getStyle().set("width", "60%");

		multi2.add("Text D");
		multi2.add("Text E");
		multi2.add("Text F");

		Ui5Label label2 = new Ui5Label();
		label2.add("Label");
		label2.setFor("multi2");
		label2.setRequired(true);
		label2.setShowColon(true);

		getContent().add(label2, multi2);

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

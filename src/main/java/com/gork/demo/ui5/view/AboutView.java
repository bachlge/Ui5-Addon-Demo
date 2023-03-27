package com.gork.demo.ui5.view;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouteAlias;
import com.vaadin.flow.server.Version;

@SuppressWarnings("serial")
@Route(value="About", layout=MainView.class)
@RouteAlias(value = "", layout = MainView.class)
public class AboutView extends Composite<Div> implements HasDynamicTitle {

    public AboutView() {

        H1 title = new H1(getTranslation("about.title"));

        Paragraph app = new Paragraph();
        app.setText(getTranslation("application.name"));
    
        TextField version = new TextField(getTranslation("vaadin.flow.version"));
        version.setReadOnly(true);
        version.setValue(Version.getFullVersion());

        Paragraph copyright = new Paragraph();
		copyright.setText(getTranslation("copyright"));
		copyright.addClassName("copyright");

        getContent().add(title, app, version, copyright);

    }

	@Override
	public String getPageTitle() {
		return getTranslation("about.title");
	}

}

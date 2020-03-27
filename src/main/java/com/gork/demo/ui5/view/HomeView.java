package com.gork.demo.ui5.view;

import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.Route;

@SuppressWarnings("serial")
@Route(value="Home")
public class HomeView implements BeforeEnterObserver {

	@Override
	public void beforeEnter(BeforeEnterEvent event) {
		event.rerouteTo(AboutView.class);
	}

}

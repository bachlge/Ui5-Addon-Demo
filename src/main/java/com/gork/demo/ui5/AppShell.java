package com.gork.demo.ui5;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.component.page.Meta;
import com.vaadin.flow.server.PWA;

@SuppressWarnings("serial")
@PWA(name = "UI5-Demo", shortName = "UI5-Addon-Demo")
@Meta(name = "author", content = "Gork")
public class AppShell implements AppShellConfigurator {
}

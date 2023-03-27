package com.gork.demo.ui5.i18n;

import java.text.MessageFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

import org.springframework.stereotype.Component;

import com.vaadin.flow.i18n.I18NProvider;

@SuppressWarnings("serial")
@Component
public class TranslationProvider implements I18NProvider {

	public static final String BUNDLE_PREFIX = "com.gork.demo.ui5.i18n.messages";

	public final Locale LOCALE_EN = new Locale("en", "EN");
	public final Locale LOCALE_DE = new Locale("de", "DE");
	public final Locale LOCALE_AT = new Locale("de", "AT");

	private List<Locale> locales = Collections.unmodifiableList(Arrays.asList(LOCALE_EN, LOCALE_DE, LOCALE_AT));

	@Override
	public List<Locale> getProvidedLocales() {
		return locales;
	}

	@Override
	public String getTranslation(String key, Locale locale, Object... params) {

		final ResourceBundle bundle = ResourceBundle.getBundle(BUNDLE_PREFIX, locale);

		String value;
		try {
			value = bundle.getString(key);
		} catch (final MissingResourceException e) {
			return "⚡" + locale.getLanguage() + "_" + locale.getCountry() + ": " + key + "⚡";
		}
		if (params.length > 0) {
			value = MessageFormat.format(value, params);
		}
		return value;
	}

}

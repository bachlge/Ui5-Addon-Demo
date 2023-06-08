/**
 * Demo of UI5 WebComponents implemented in the UI5-Addon
 * 
 * 
 * TODO
 * - Click functionality for Toggle BusyIndicator
 * - Product-Switch functionality of ShellBar
 */
package com.gork.demo.ui5.view;

import jakarta.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.gork.ui5.Ui5Avatar;
import com.gork.ui5.Ui5Avatar.AvatarColorScheme;
import com.gork.ui5.Ui5Avatar.AvatarShape;
import com.gork.ui5.Ui5Avatar.AvatarSize;
import com.gork.ui5.Ui5AvatarGroup;
import com.gork.ui5.Ui5Badge;
import com.gork.ui5.Ui5Badge.ColorScheme;
import com.gork.ui5.Ui5Bar;
import com.gork.ui5.Ui5Bar.BarDesign;
import com.gork.ui5.Ui5Breadcrumbs;
import com.gork.ui5.Ui5Breadcrumbs.BreadcrumbsSeparatorStyle;
import com.gork.ui5.Ui5BreadcrumbsItem;
import com.gork.ui5.Ui5BusyIndicator;
import com.gork.ui5.Ui5BusyIndicator.BusyIndicatorSize;
import com.gork.ui5.Ui5Button;
import com.gork.ui5.Ui5Button.ButtonDesign;
import com.gork.ui5.Ui5Calendar;
import com.gork.ui5.Ui5Card;
import com.gork.ui5.Ui5Carousel;
import com.gork.ui5.Ui5CheckBox;
import com.gork.ui5.Ui5CheckBox.CheckboxValueState;
import com.gork.ui5.Ui5DatePicker;
import com.gork.ui5.Ui5Icon;
import com.gork.ui5.Ui5IllustratedMessage;
import com.gork.ui5.Ui5IllustratedMessage.IllustrationMessageSize;
import com.gork.ui5.Ui5IllustratedMessage.IllustrationMessageType;
import com.gork.ui5.Ui5Input;
import com.gork.ui5.Ui5Label;
import com.gork.ui5.Ui5List;
import com.gork.ui5.Ui5ListGroupHeader;
import com.gork.ui5.Ui5ListItem;
import com.gork.ui5.Ui5MessageStrip;
import com.gork.ui5.Ui5MessageStrip.MessageStripDesign;
import com.gork.ui5.Ui5MultiInput;
import com.gork.ui5.Ui5Popover;
import com.gork.ui5.Ui5ProductSwitch;
import com.gork.ui5.Ui5ProductSwitchItem;
import com.gork.ui5.Ui5ProgressIndicator;
import com.gork.ui5.Ui5RadioButton;
import com.gork.ui5.Ui5RadioButton.ValueState;
import com.gork.ui5.Ui5RangeSlider;
import com.gork.ui5.Ui5RatingIndicator;
import com.gork.ui5.Ui5SegmentedButton;
import com.gork.ui5.Ui5ShellBar;
import com.gork.ui5.Ui5Slider;
import com.gork.ui5.Ui5SplitButton;
import com.gork.ui5.Ui5Switch;
import com.gork.ui5.Ui5Tab;
import com.gork.ui5.Ui5Tab.SemanticColor;
import com.gork.ui5.Ui5TabContainer;
import com.gork.ui5.Ui5TabSeparator;
import com.gork.ui5.Ui5Table;
import com.gork.ui5.Ui5TableCell;
import com.gork.ui5.Ui5TableColumn;
import com.gork.ui5.Ui5TableRow;
import com.gork.ui5.Ui5TimePicker;
import com.gork.ui5.Ui5Timeline;
import com.gork.ui5.Ui5TimelineItem;
import com.gork.ui5.Ui5ToggleButton;
import com.gork.ui5.Ui5Token;
import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

@SuppressWarnings("serial")
@Route(value="UI5-Components", layout=MainView.class)
public class Ui5ComponentsView extends Composite<Div> implements HasDynamicTitle {

	private static final Logger LOGGER = LoggerFactory.getLogger(Ui5ComponentsView.class);

	public Ui5ComponentsView() {
    	LOGGER.info("Constructor ...");

    	//---------- Title ----------
		H1 title = new H1(getPageTitle());
		getContent().add(title);


		//---------- UI5 Avatar ----------
		getContent().add(new H3("Avatars"));

		Ui5Avatar ui5Avatar1 = new Ui5Avatar();
		ui5Avatar1.setInitials("GB");

		Ui5Avatar ui5Avatar2 = new Ui5Avatar("XY");
//		ui5Avatar2.setIcon("employee");
		ui5Avatar2.setSize(AvatarSize.L);
		ui5Avatar2.setColorScheme(AvatarColorScheme.Accent10);

		Ui5Avatar ui5Avatar3 = new Ui5Avatar("XZ");
		ui5Avatar3.setShape(AvatarShape.Square);
//		ui5Avatar3.setIcon("menu");
		ui5Avatar3.setSize(AvatarSize.XS);
		ui5Avatar3.setColorScheme(AvatarColorScheme.Accent3);

		getContent().add(ui5Avatar1, ui5Avatar2, ui5Avatar3);


		//---------- UI5 Avatar Group ----------
		getContent().add(new H3("Avatar Group"));

		Ui5Avatar groupedAvatar1 = new Ui5Avatar("1");
		Ui5Avatar groupedAvatar2 = new Ui5Avatar("2");
		Ui5Avatar groupedAvatar3 = new Ui5Avatar("3");

		Ui5AvatarGroup avatarGroup = new Ui5AvatarGroup();
		avatarGroup.add(groupedAvatar1, groupedAvatar2, groupedAvatar3);
		getContent().add(avatarGroup);


		//---------- UI5 Badge ----------
		getContent().add(new H3("Badges"));

		Ui5Badge ui5Badge1 = new Ui5Badge();
		ui5Badge1.add("just some bla bla");

		Ui5Badge ui5Badge2 = new Ui5Badge();
		ui5Badge2.setColorScheme(ColorScheme.C4);
		ui5Badge2.add("just more bla bla");

		Ui5Badge ui5Badge3 = new Ui5Badge();
		ui5Badge3.setColorScheme(ColorScheme.C6);
		ui5Badge3.addIcon(new Ui5Icon("add"));
		ui5Badge3.add("even more bla bla");

		getContent().add(ui5Badge1, ui5Badge2, ui5Badge3);


		//---------- UI5 Bar ----------
		getContent().add(new H3("Bar"));

		Ui5Icon ui5BarIcon = new Ui5Icon();
		ui5BarIcon.setIcon("employee");

		Ui5Button ui5BarButton1 = new Ui5Button();
		ui5BarButton1.setIcon("loan");

		Ui5Button ui5BarButton2 = new Ui5Button();
		ui5BarButton2.setIcon("employee");

		Ui5Bar ui5Bar = new Ui5Bar();
		ui5Bar.setDesign(BarDesign.FloatingFooter);
		ui5Bar.addToStart(new Span("UI5 Bar"));
		ui5Bar.addToMid(ui5BarButton1);
		ui5Bar.addToEnd(ui5BarButton2);

		getContent().add(ui5Bar);


		//---------- UI5 Breadcrumbs ----------
		getContent().add(new H3("Breadcrumbs"));

		Ui5BreadcrumbsItem ui5BreadcrumbsItem1 = new Ui5BreadcrumbsItem();
		ui5BreadcrumbsItem1.add("Home");
		ui5BreadcrumbsItem1.setHref("/");

		Ui5BreadcrumbsItem ui5BreadcrumbsItem2 = new Ui5BreadcrumbsItem();
		ui5BreadcrumbsItem2.add("Components");
		ui5BreadcrumbsItem2.setHref("UI5-Components");

		Ui5Breadcrumbs ui5Breadcrumbs = new Ui5Breadcrumbs();
		ui5Breadcrumbs.setSeparatorStyle(BreadcrumbsSeparatorStyle.DoubleGreaterThan);
		ui5Breadcrumbs.add(ui5BreadcrumbsItem1, ui5BreadcrumbsItem2);

		getContent().add(ui5Breadcrumbs);


		//---------- UI5 BusyIndicator ----------
		getContent().add(new H3("Busy Indicator"));

		Ui5BusyIndicator ui5BusyIndicator1 = new Ui5BusyIndicator();
		ui5BusyIndicator1.setActive(true);
		ui5BusyIndicator1.setSize(BusyIndicatorSize.Medium);

		Ui5BusyIndicator ui5BusyIndicator2 = new Ui5BusyIndicator();
		ui5BusyIndicator2.setActive(false);
		ui5BusyIndicator2.setSize(BusyIndicatorSize.Small);

		Ui5ToggleButton ui5ToggleButton3 = new Ui5ToggleButton();
		ui5ToggleButton3.add("Toggle busy!");


		getContent().add(ui5BusyIndicator1, ui5BusyIndicator2, ui5ToggleButton3);


		//---------- UI5 Button ----------
		getContent().add(new H3("Buttons"));

		Ui5Button ui5Button1 = new Ui5Button();
		ui5Button1.add("Click me!");
		ui5Button1.setIcon("employee");

		Ui5Button ui5Button2 = new Ui5Button();
		ui5Button2.setDesign(ButtonDesign.Emphasized);
		ui5Button2.add("Click me!");
		ui5Button2.setIcon("employee");
		ui5Button2.setIconEnd(true);

		Ui5Button ui5Button3 = new Ui5Button();
		ui5Button3.setIcon("loan");
		ui5Button3.setTooltip("this is the tooltip text for the icon-only button");

		getContent().add(ui5Button1, ui5Button2, ui5Button3);


		//---------- UI5 Calendar ----------
		getContent().add(new H3("Calendar"));

		Ui5Calendar ui5Calendar = new Ui5Calendar();

		getContent().add(ui5Calendar);


		//---------- UI5 Card ----------
		getContent().add(new H3("Card"));

		Ui5Card ui5Card = new Ui5Card();
		ui5Card.setWidth("30%");
		ui5Card.setIcon("loan");
		ui5Card.setTitle("Text Card");
		ui5Card.setSubTitle("Simple demo");
		ui5Card.setStatus("Status");
		ui5Card.add("content");

		getContent().add(ui5Card);


		//---------- UI5 Carousel ----------
		getContent().add(new H3("Carousel"));

		Ui5Carousel ui5Carousel = new Ui5Carousel();
		ui5Carousel.add("content1");
		ui5Carousel.add("content2");
		ui5Carousel.add("content3");
		ui5Carousel.add("content4");

		getContent().add(ui5Carousel);

		
		//---------- UI5 Checkbox ----------
		getContent().add(new H3("Checkbox"));

		Ui5CheckBox ui5Checkbox1 = new Ui5CheckBox();
		Ui5CheckBox ui5Checkbox2 = new Ui5CheckBox();
		ui5Checkbox2.setText("Check2");
		Ui5CheckBox ui5Checkbox3 = new Ui5CheckBox();
		ui5Checkbox3.setValueState(CheckboxValueState.Success);

		getContent().add(ui5Checkbox1, ui5Checkbox2, ui5Checkbox3);


		//---------- UI5 DatePicker & TimePicker ----------
		getContent().add(new H3("Date and Time Picker"));

		Ui5DatePicker ui5DatePicker = new Ui5DatePicker();
		ui5DatePicker.setPlaceholder("select date");

		Ui5TimePicker ui5TimePicker = new Ui5TimePicker();
		ui5TimePicker.setPlaceholder("select time");

		getContent().add(ui5DatePicker, ui5TimePicker);


		//---------- UI5 Icon ----------
		getContent().add(new H3("Icon"));

		Ui5Icon ui5Icon = new Ui5Icon();
		ui5Icon.setIcon("loan");

		Ui5Icon ui5Icon2 = new Ui5Icon();
		ui5Icon2.setIcon("activate");

		Ui5Icon ui5Icon3 = new Ui5Icon();
		ui5Icon3.setIcon("tnt/antenna");

		Ui5Icon ui5Icon4 = new Ui5Icon();
		ui5Icon4.setIcon("employee");

		getContent().add(ui5Icon, ui5Icon2, ui5Icon3, ui5Icon4);


		//---------- UI5 IllustratedMessage ----------
		getContent().add(new H3("Illustrated Message"));

		Ui5IllustratedMessage ui5IllustratedMessage1 = new Ui5IllustratedMessage();
		ui5IllustratedMessage1.setTitle("Illustrated Message Title");
		ui5IllustratedMessage1.setSubTitle("Illustrated Message Sub Title");
		ui5IllustratedMessage1.setName(IllustrationMessageType.UnableToUpload);

		Ui5IllustratedMessage ui5IllustratedMessage2 = new Ui5IllustratedMessage();
		ui5IllustratedMessage2.setTitle("Illustrated Message Title");
		ui5IllustratedMessage2.setSubTitle("Different Size");
		ui5IllustratedMessage2.setName(IllustrationMessageType.TntLock);
		ui5IllustratedMessage2.setSize(IllustrationMessageSize.Spot);

		getContent().add(ui5IllustratedMessage1, ui5IllustratedMessage2);


		//---------- UI5 Input ----------
		getContent().add(new H3("Input"));

		Ui5Input ui5Input = new Ui5Input();
		ui5Input.setId("ui5Input"); // to be used by label
		ui5Input.setPlaceholder("placeholder-text");
		ui5Input.setValue("Just some test value");

		getContent().add(ui5Input);


		//---------- UI5 Label ----------
		getContent().add(new H3("Label"));

		Ui5Label ui5Label = new Ui5Label();
		ui5Label.setRequired(true);
		ui5Label.setShowColon(true);
		ui5Label.add("Just a label");
		ui5Label.setFor("ui5Input");

		getContent().add(ui5Label);


		//---------- UI5 List ----------
		getContent().add(new H3("List"));

		Ui5List ui5List = new Ui5List();
		ui5List.setHeaderText("A List containing a few items");

		Ui5ListGroupHeader group1 = new Ui5ListGroupHeader();
		group1.add("Group of items");

		Ui5ListItem li1 = new Ui5ListItem();
		li1.add("Item #1");
		Ui5ListItem li2 = new Ui5ListItem();
		li2.add("Item #2");
		Ui5ListItem li3 = new Ui5ListItem();
		li3.add("Item #3");

		ui5List.add(group1, li1, li2, li3);
		ui5List.setFooterText("List contains " + ui5List.getNumItems() + " items");

		getContent().add(ui5List);


		Ui5List ui5List2 = new Ui5List();
		ui5List2.setHeaderText("A More Complex List");

		Ui5ListItem li2a = new Ui5ListItem();
		li2a.setIcon("folder-blank");
		li2a.setAdditionalText("item info 1");
		li2a.setDescription("item description 1");

		Ui5ListItem li2b = new Ui5ListItem();
		li2b.setIcon("employee");
		li2b.setAdditionalText("item info 2");
		li2b.setDescription("item description 2");

		Ui5ListItem li2c = new Ui5ListItem();

		ui5List2.add(li2a, li2b, li2c);
		ui5List2.setFooterText("List contains " + ui5List2.getNumItems() + " items");

		getContent().add(ui5List2);


		//---------- UI5 Message Strip ----------
		getContent().add(new H3("Message Strip"));

		Ui5MessageStrip ui5MessageStrip1 = new Ui5MessageStrip();
		ui5MessageStrip1.setDesign(MessageStripDesign.Positive);
		ui5MessageStrip1.setHideIcon(true);
		ui5MessageStrip1.setHideIcon(true);
		ui5MessageStrip1.add("Success Massage");

		Ui5MessageStrip ui5MessageStrip2 = new Ui5MessageStrip();
		ui5MessageStrip2.setDesign(MessageStripDesign.Negative);
//		ui5MessageStrip2.setIcon("employee");
		ui5MessageStrip2.setHideIcon(false);
		ui5MessageStrip2.setHideIcon(false);
		ui5MessageStrip2.add("Error Massage");

		getContent().add(ui5MessageStrip1, ui5MessageStrip2);


		//---------- UI5 MultiInput ----------
		getContent().add(new H3("Multi Input"));

		Ui5MultiInput ui5MultiInput = new Ui5MultiInput();
		ui5MultiInput.setPlaceholder("placeholder-text");
		ui5MultiInput.setShowSuggestions(true);
		ui5MultiInput.setShowValueHelpIcon(true);

		Ui5Token token1 = new Ui5Token("Token A");
//		token1.add("Token 1");
		Ui5Token token2 = new Ui5Token("Token B");
		Ui5Token token3 = new Ui5Token("Token C");

		ui5MultiInput.add(token1, token2, token3);
//		ui5MultiInput.add("xx");

		getContent().add(ui5MultiInput);


		//---------- UI5 Popover (Part of ShellBar) ----------
		Ui5Popover ui5Popover = new Ui5Popover();
		ui5Popover.setTitle("Products");


		//---------- UI5 ProductSwitch ----------
		getContent().add(new H3("Product Switch"));

		Ui5ProductSwitch ui5ProductSwitch = new Ui5ProductSwitch();

		Ui5ProductSwitchItem item1 = new Ui5ProductSwitchItem();
		item1.setTitleText("Prod 1");
		item1.setSubtitleText("Subtitle 1");
		item1.setIcon("employee");
		item1.setTargetSrc("http://hochrad.net/");
		Ui5ProductSwitchItem item2 = new Ui5ProductSwitchItem();
		item2.setTitleText("Prod 2");
		item2.setIcon("factory");
		Ui5ProductSwitchItem item3 = new Ui5ProductSwitchItem();
		item3.setTitleText("Prod 3");
		item3.setIcon("menu");
		Ui5ProductSwitchItem item4 = new Ui5ProductSwitchItem();
		item4.setTitleText("Prod 4");
		item4.setIcon("loan");

		ui5ProductSwitch.add(item1, item2, item3, item4);

//		ui5Popover.add(ui5ProductSwitch);
//		ui5ShellBar.add(ui5Popover);

		getContent().add(ui5ProductSwitch);


		//---------- UI5 ProgressIndicator ----------
		getContent().add(new H3("Progress Indicator"));

		Ui5ProgressIndicator ui5ProgressIndicator = new Ui5ProgressIndicator();

		Ui5ProgressIndicator ui5ProgressIndicator2 = new Ui5ProgressIndicator();
		ui5ProgressIndicator2.setValue(30);
		ui5ProgressIndicator2.setValueState(Ui5ProgressIndicator.ValueState.Warning);

		getContent().add(ui5ProgressIndicator, ui5ProgressIndicator2);


		//---------- UI5 RadioButton ----------
		getContent().add(new H3("RadioButton"));

		Div radioGroup = new Div();
		radioGroup.setWidthFull();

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

		radioGroup.add(ui5RadioButton1, ui5RadioButton2, ui5RadioButton3);

		getContent().add(radioGroup);


		//---------- UI5 Range Slider ----------
		getContent().add(new H3("Range Slider"));

		Ui5RangeSlider ui5RangeSlider = new Ui5RangeSlider();

		Ui5RangeSlider ui5RangeSlider2 = new Ui5RangeSlider();
		ui5RangeSlider2.setShowTooltip(true);
		ui5RangeSlider2.setShowTickmarks(true);
		ui5RangeSlider2.setStep(5);
		ui5RangeSlider2.setLabelInterval(2);
		ui5RangeSlider2.setMin((float) 20);
		ui5RangeSlider2.setMax((float) 50);
		ui5RangeSlider2.setStartValue((float) 30);
		ui5RangeSlider2.setEndValue((float) 33);

		getContent().add(ui5RangeSlider, ui5RangeSlider2);


		//---------- UI5 RatingIndicator ----------
		getContent().add(new H3("Rating Indicator"));

		Ui5RatingIndicator ui5RatingIndicator = new Ui5RatingIndicator();
		ui5RatingIndicator.setValue(4);
		getContent().add(ui5RatingIndicator);

		
		//---------- UI5 SegmentedButton ----------
		getContent().add(new H3("SegmentedButton"));

		Ui5SegmentedButton ui5SegmentedButton = new Ui5SegmentedButton();

		Ui5ToggleButton ui5ToggleButtonA = new Ui5ToggleButton();
		ui5ToggleButtonA.add("Option A");
		
		Ui5ToggleButton ui5ToggleButtonB = new Ui5ToggleButton();
		ui5ToggleButtonB.setIcon("employee");
		
		Ui5ToggleButton ui5ToggleButtonC = new Ui5ToggleButton();
		ui5ToggleButtonC.add("Option C");
		ui5ToggleButtonC.setPressed(true);

		ui5SegmentedButton.add(ui5ToggleButtonA, ui5ToggleButtonB, ui5ToggleButtonC);
		
		getContent().add(ui5SegmentedButton);


		//---------- UI5 SegmentedButton & ToggleButton Rating ----------
		Ui5SegmentedButton ui5SegmentedButtonRating = new Ui5SegmentedButton();

		Ui5ToggleButton ui5ToggleButton_0 = new Ui5ToggleButton();
		ui5ToggleButton_0.add("0");
		
		Ui5ToggleButton ui5ToggleButton_1 = new Ui5ToggleButton();
		ui5ToggleButton_1.add("1");
		
		Ui5ToggleButton ui5ToggleButton_2 = new Ui5ToggleButton();
		ui5ToggleButton_2.add("2");

		Ui5ToggleButton ui5ToggleButton_3 = new Ui5ToggleButton();
		ui5ToggleButton_3.add("3");
		ui5ToggleButton_3.setPressed(true);

		Ui5ToggleButton ui5ToggleButton_4= new Ui5ToggleButton();
		ui5ToggleButton_4.add("4");

		Ui5ToggleButton ui5ToggleButton_5 = new Ui5ToggleButton();
		ui5ToggleButton_5.add("5");

		ui5SegmentedButtonRating.add(ui5ToggleButton_0, ui5ToggleButton_1, ui5ToggleButton_2,
				ui5ToggleButton_3, ui5ToggleButton_4, ui5ToggleButton_5);
		
		getContent().add(ui5SegmentedButtonRating);


		//---------- UI5 ShellBar ----------
		getContent().add(new H3("ShellBar"));

		Ui5ShellBar ui5ShellBar = new Ui5ShellBar();
		ui5ShellBar.setId("shellbar");
		ui5ShellBar.setPrimaryTitle("Shell Bar Title");
		ui5ShellBar.setSecondaryTitle("Subtitle");

		ui5ShellBar.showNotifications(true);
		ui5ShellBar.setNotificationCount("9");

		// Avatar
		Ui5Avatar userAvatar = new Ui5Avatar();
		userAvatar.setIcon("employee");
		userAvatar.setSlot("profile");
		userAvatar.setShape(AvatarShape.Circle);
		ui5ShellBar.add(userAvatar);

		// Menu
		Ui5ListItem menu1 = new Ui5ListItem();
		menu1.add("Item 1");
		menu1.setSlot("menuItems");

		Ui5ListItem menu2 = new Ui5ListItem();
		menu2.add("Item 2");
		menu2.setSlot("menuItems");

		ui5ShellBar.add(menu1, menu2);

		getContent().add(ui5ShellBar);


		//---------- UI5 Slider ----------
		getContent().add(new H3("Slider"));

		Ui5Slider ui5Slider = new Ui5Slider();

		Ui5Slider ui5Slider2 = new Ui5Slider();
		ui5Slider2.setShowTooltip(true);
		ui5Slider2.setShowTickmarks(true);
		ui5Slider2.setStep(5);
		ui5Slider2.setLabelInterval(2);
		ui5Slider2.setMin((float) 20);
		ui5Slider2.setMax((float) 50);
		ui5Slider2.setValue((float) 30);

		getContent().add(ui5Slider, ui5Slider2);

		
		//---------- UI5 Split Button ----------
		getContent().add(new H3("Split Button"));

		Ui5SplitButton ui5SplitButton = new Ui5SplitButton();
		ui5SplitButton.add("Save");
		ui5SplitButton.add("Save A");
		ui5SplitButton.add("Save B");
		getContent().add(ui5SplitButton);


		//---------- UI5 Switch ----------
		getContent().add(new H3("Switches"));

		Ui5Switch ui5Switch = new Ui5Switch();

		Ui5Switch ui5Switch2 = new Ui5Switch();
		ui5Switch2.setGraphical(true);
		ui5Switch2.setChecked(true);

		getContent().add(ui5Switch, ui5Switch2);


		//---------- UI5 ToggleButton ----------
		getContent().add(new H3("ToggleButton"));

		Ui5ToggleButton ui5ToggleButton1 = new Ui5ToggleButton();
		ui5ToggleButton1.add("Toggle me!");
		ui5ToggleButton1.setDesign(ButtonDesign.Positive);
		ui5ToggleButton1.setTooltip("Tooltip to Toggle Buttion 1");

		Ui5ToggleButton ui5ToggleButton2 = new Ui5ToggleButton();
		ui5ToggleButton2.setDesign(ButtonDesign.Negative);
		ui5ToggleButton2.setIcon("employee");
		ui5ToggleButton2.add("Stop!");
		ui5ToggleButton2.setIconEnd(true);
		ui5ToggleButton2.setPressed(true);


		getContent().add(ui5ToggleButton1, ui5ToggleButton2);


		//---------- UI5 WheelSlider ----------
/*
		getContent().add(new H3("WheelSlider"));

		Ui5WheelSlider ui5WheelSlider = new Ui5WheelSlider();
		ui5WheelSlider.setLabel("WheelSlider");

		Ui5WheelSliderItem ui5WheelSliderItem1 = new Ui5WheelSliderItem();
		ui5WheelSliderItem1.add("one");
		Ui5WheelSliderItem ui5WheelSliderItem2 = new Ui5WheelSliderItem();
		ui5WheelSliderItem2.add("two");
		Ui5WheelSliderItem ui5WheelSliderItem3 = new Ui5WheelSliderItem();
		ui5WheelSliderItem3.add("three");

		ui5WheelSlider.add(ui5WheelSliderItem1, ui5WheelSliderItem2, ui5WheelSliderItem3);
		ui5WheelSlider.setValue("two");

		getContent().add(ui5WheelSlider);
*/

		//---------- UI5 Tabs ----------
		getContent().add(new H3("Tabs"));

		Ui5TabContainer ui5TabContainer = new Ui5TabContainer();

		Ui5Tab tab1 = new Ui5Tab();
		tab1.setText("Tab1");
		tab1.setAdditionalText("Additionl1");
		tab1.setIcon("employee");
		tab1.setDesign(SemanticColor.Positive);
		tab1.add("Content Placeholder in Icon+Text-Tab1");

		Ui5Tab tab2 = new Ui5Tab();
		tab2.setIcon("employee");
		tab2.add("Content Placeholder in Icon-Only-Tab2");

		Ui5Tab tab3 = new Ui5Tab();
		tab3.setText("Tab3");
		tab3.add("Content Placeholder in Separated Text-Only-Tab3");

		Ui5TabSeparator ui5TabSeparator = new Ui5TabSeparator(); 

		ui5TabContainer.add(tab1, tab2, ui5TabSeparator, tab3);

		getContent().add(ui5TabContainer);


		//---------- UI5 Table ----------
		getContent().add(new H3("Table"));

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

		getContent().add(ui5Table);


		//---------- UI5 Empty Table ----------
		getContent().add(new H3("Empty Table"));

		Ui5Table ui5EmptyTable = new Ui5Table();

		// Table Columns
		Ui5TableColumn col1e = new Ui5TableColumn();
		col1e.add("1st column");
		Ui5TableColumn col2e = new Ui5TableColumn();
		col2e.add("2nd column");
		Ui5TableColumn col3e = new Ui5TableColumn();
		col3e.add("last column");

		ui5EmptyTable.add(col1e, col2e, col3e);

		getContent().add(ui5EmptyTable);


		//---------- UI5 Timeline (within a UI5 Card) ----------

		getContent().add(new H3("Timeline"));

		Ui5Timeline ui5Timeline = new Ui5Timeline();

		Ui5TimelineItem timeItem1 = new Ui5TimelineItem();
		timeItem1.setName("Item 1 Name");
		timeItem1.setTitleText("Item 1 Title");
		timeItem1.setSubtitleText("Item 1 Subtitle");

		Ui5TimelineItem timeItem2 = new Ui5TimelineItem();
		timeItem2.setName("Item 2 Name");
		timeItem2.add("some content<br>line2<br>line3");

		Ui5TimelineItem timeItem3 = new Ui5TimelineItem();
		timeItem3.setIcon("employee");
		timeItem3.setName("Item 3 Name");
		Paragraph timeItem3Content = new Paragraph();
		timeItem3Content.setText("some content<br>line2\nline3");
		timeItem3.add(timeItem3Content);

		ui5Timeline.add(timeItem1, timeItem2, timeItem3);

		Ui5Card ui5Card1 = new Ui5Card();
		ui5Card1.setTitle("Timeline Card");
		ui5Card1.setSubTitle("Just a demo");
		ui5Card1.setStatus("Status");

		ui5Card1.add(ui5Timeline);
		getContent().add(ui5Card1);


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

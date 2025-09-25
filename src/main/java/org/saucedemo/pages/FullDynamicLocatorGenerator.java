package org.saucedemo.pages;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.HashMap;
import java.util.Map;

public class FullDynamicLocatorGenerator {



    private static final String[] DEFAULT_TAGS = {"input", "button", "a", "select", "textarea"};


    public static Map<String, String> generateAllXPaths(String pageSource) {
        return generateXPaths(pageSource, DEFAULT_TAGS);
    }

    public static Map<String, String> generateXPaths(String pageSource, String[] tags) {
        Document dom = Jsoup.parse(pageSource);
        Map<String, String> elementXPaths = new HashMap<>();

        for (String tag : tags) {
            Elements elements = dom.getElementsByTag(tag);
            for (Element element : elements) {
                String xpath = generateXPath(element);
                elementXPaths.put(tag + "_" , xpath);
            }
        }

        return elementXPaths;
    }


    private static String generateXPath(Element element) {
        StringBuilder xpath = new StringBuilder();
        xpath.append("//").append(element.tagName());

        if (element.hasAttr("id") && !element.attr("id").isEmpty()) {
            xpath.append("[@id='").append(element.attr("id")).append("']");
        } else if (element.hasAttr("name") && !element.attr("name").isEmpty()) {
            xpath.append("[@name='").append(element.attr("name")).append("']");
        } else if (element.hasAttr("type") && !element.attr("type").isEmpty()) {
            xpath.append("[@type='").append(element.attr("type")).append("']");
        } else if (element.hasAttr("placeholder") && !element.attr("placeholder").isEmpty()) {
            xpath.append("[@placeholder='").append(element.attr("placeholder")).append("']");
        } else if (element.hasAttr("value") && !element.attr("value").isEmpty()) {
            xpath.append("[@value='").append(element.attr("value")).append("']");
        } else if (element.hasAttr("aria-label") && !element.attr("aria-label").isEmpty()) {
            xpath.append("[@aria-label='").append(element.attr("aria-label")).append("']");
        } else if (element.hasAttr("class") && !element.attr("class").isEmpty()) {
            String[] classes = element.attr("class").split("\\s+");
            xpath.append("[contains(@class,'").append(classes[0]).append("')]");
        } else if ((element.tagName().equals("a") || element.tagName().equals("button") || element.tagName().equals("textarea"))
                && !element.text().isEmpty()) {
            xpath.append("[contains(text(),'").append(element.text()).append("')]");
        }

        return xpath.toString();
    }
}

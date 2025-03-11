package org.example.shared;


public class HTMLFormatting {
   // Legal tags
   public String trademarkTag = "&trade;";
   public String copyrightTag = "&copy;";

    public String degreeTag = "&deg;";

    // Math tags
   public String multiplicationTag = "&times;";
   public String divisionTag = "&divide;";
   public String sqauredTag = "&sup2;";
   public String piTag = "&pi;";
   public String approxTag = "&cong;";


   public String setParagraph(String text){
       return String.format("<p>%s</p>", text);
   }
    public String setHeading1(String text){
        return String.format("<h1>%s</h1>", text);
    }
    public String setHeading2(String text){
        return String.format("<h2>%s</h2>", text);
    }
    public String setHeading3(String text){
        return String.format("<h3>%s</h3>", text);
    }
    public String setHeading4(String text){
        return String.format("<h4>%s</h4>", text);
    }
    public String setHeading5(String text){
        return String.format("<h5>%s</h5>", text);
    }
    public String setHeading6(String text){
        return String.format("<h6>%s</h6>", text);
    }
    public String setBold(String text){
        return String.format("<b>%s</b>", text);
    }
    public String setListItem(String text) {
        return String.format("<li>%s</li>", text);
    }
    public String setUnorderedList(String text) {
        return String.format("<ul>%s</ul>", text);
    }
}

package com.csc584.profile;

public class HtmlUtil {

    public static final String[] PROGRAMS = {
        "CS110 - Diploma in Computer Science",
        "CS230 - Bachelor of Information Systems Engineering",
        "CS240 - Bachelor of Computer Science (Hons.)",
        "CS241 - Bachelor of Computer Science (Hons.) Netcentric Computing",
        "Other"
    };

    public static final String[] HOBBIES = {
        "Coding", "Gaming", "Reading", "Music",
        "Sports", "Travelling", "Photography", "Cooking"
    };

    private HtmlUtil() {
    }

    public static String esc(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    public static String escWithBreaks(String s) {
        return esc(s).replace("\r\n", "<br>").replace("\n", "<br>");
    }
}
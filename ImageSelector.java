package historyFinal;

public class ImageSelector {

    public static String getImageFilename(String group, String century) {
        group = group.toLowerCase().replace(" ", "_");
        century = century.toLowerCase().replace(" ", "_");
        return "src/images/" + group + "_" + century + ".jpg";

    }

    public static String getParagraph(String group, String century) {

        group = group.toLowerCase();
        century = century.toLowerCase();

        // ---------- African Americans ----------
        if (group.equals("african americans") && century.equals("18th"))
            return "During the 18th century, African Americans were largely enslaved, "
                 + "enduring forced labor and harsh conditions while forming the foundations of Black culture in America."
            + "This shows an auction block where African Americans were sold.";

        if (group.equals("african americans") && century.equals("19th"))
            return "In the 19th century, African Americans fought for freedom and rights, "
                 + "with the Civil War and Reconstruction marking major turning points."
            + "Black Americans fighting in the civil war for their freedom.";

        if (group.equals("african americans") && century.equals("20th"))
            return "The 20th century saw African Americans leading major civil rights movements, "
                 + "reshaping American society and expanding opportunities." 
            + "This shows a group of African Americans on strike during a civil rights movement.";

        // ---------- Native Americans ----------
        if (group.equals("native americans") && century.equals("18th"))
            return "Native American nations in the 18th century navigated shifting alliances, "
                 + "colonial pressures, and conflicts while preserving cultural traditions." 
            + "One of the first painted images of Native Americans derived from a description written by a first settler.";

        if (group.equals("native americans") && century.equals("19th"))
            return "The 19th century brought forced removal, territorial losses, and major conflicts, "
                 + "but Native communities continued resisting and adapting." 
            + "This is a group of Natives on a reservation outside of Seattle after being told they were not allowed in the city anymore.";

        if (group.equals("native americans") && century.equals("20th"))
            return "In the 20th century, Native Americans experienced cultural revival, "
                 + "political activism, and renewed efforts toward sovereignty and rights."
            + "This photo was taken as Natives elected the first ever offical on a reservation.";

        // ---------- Women ----------
        if (group.equals("women") && century.equals("18th"))
            return "Women in the 18th century had limited legal and social rights, "
                 + "yet many contributed significantly to family, community, and early reform movements." 
            + "This is a photo demonstrating the ideals that a womens only job was to stay at home with the children.";

        if (group.equals("women") && century.equals("19th"))
            return "The 19th century sparked major women's rights efforts, "
                 + "including the suffrage movement and growing roles in public life."
            + "The above picture is of the first all women housing committee.";

        if (group.equals("women") && century.equals("20th"))
            return "Women in the 20th century achieved voting rights, expanded professional roles, "
                 + "and drove major social and political changes." 
            + "This image shows the first college educated woman.";

        return "No description available.";
    }
}
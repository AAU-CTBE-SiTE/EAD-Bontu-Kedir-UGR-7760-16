package org.aau.lab12.ai;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Plain Java: turns database rows into facts. Counting is done here, not by the model. */
public final class OrderFacts {
    public record Row(String customerId, String customerName, String productName, int quantity) {}

    private static final Pattern ID = Pattern.compile("customer\\s*#?\\s*(\\d+)", Pattern.CASE_INSENSITIVE);

    private OrderFacts() {}

    public static Set<String> requestedIds(String question) {
        Set<String> ids = new LinkedHashSet<>();
        Matcher m = ID.matcher(question);
        while (m.find()) ids.add(m.group(1));
        return ids;
    }

    /** rows have productName == null for a customer without orders */
    public static String build(List<Row> rows, Set<String> ids) {
        Map<String, List<Row>> byCustomer = new LinkedHashMap<>();
        for (Row r : rows) byCustomer.computeIfAbsent(r.customerId(), k -> new ArrayList<>()).add(r);

        Collection<String> wanted = ids.isEmpty() ? byCustomer.keySet() : ids;
        StringBuilder out = new StringBuilder();
        for (String id : wanted) {
            List<Row> list = byCustomer.get(id);
            if (list == null) {
                out.append("Customer ").append(id).append(" does not exist.\n");
                continue;
            }
            int orders = 0, items = 0;
            List<String> products = new ArrayList<>();
            for (Row r : list) {
                if (r.productName() == null) continue;
                orders++;
                items += r.quantity();
                products.add(r.productName() + " x" + r.quantity());
            }
            out.append("Customer ").append(id).append(" (").append(list.get(0).customerName())
               .append("): number of orders = ").append(orders)
               .append(", total items = ").append(items)
               .append(", products = ").append(products.isEmpty() ? "none" : String.join(", ", products))
               .append("\n");
        }
        return out.toString();
    }
}

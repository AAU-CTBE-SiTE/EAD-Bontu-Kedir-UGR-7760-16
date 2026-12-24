package org.aau.lab12.ai;

import java.util.List;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/ai")
public class AiController {
    private static final String SQL = """
            SELECT c.id, c.name, o.product_name, o.quantity
            FROM customers c LEFT JOIN orders o ON o.customer_id = c.id
            ORDER BY c.id, o.id
            """;

    public record Question(String question) {}
    public record Answer(String question, String answer, String facts) {}

    private final JdbcTemplate jdbc;
    private final ChatClient chat;

    public AiController(JdbcTemplate jdbc, ChatClient.Builder builder) {
        this.jdbc = jdbc;
        this.chat = builder.build();
    }

    @PostMapping("/ask")
    public Answer ask(@RequestBody Question request) {
        String question = request.question();
        if (question == null || question.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "question is required");
        }
        List<OrderFacts.Row> rows = jdbc.query(SQL, (rs, n) -> new OrderFacts.Row(
                rs.getString("id"), rs.getString("name"),
                rs.getString("product_name"), rs.getInt("quantity")));
        String facts = OrderFacts.build(rows, OrderFacts.requestedIds(question));
        try {
            String answer = chat.prompt()
                    .system(s -> s.text("Answer only from these database facts. If they do not contain "
                            + "the answer, say you do not know. Be short.\nFACTS:\n{facts}")
                            .param("facts", facts))
                    .user(question)
                    .call()
                    .content();
            return new Answer(question, answer, facts);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "Ollama call failed. Is Ollama running and qwen2.5:3b pulled?", e);
        }
    }
}

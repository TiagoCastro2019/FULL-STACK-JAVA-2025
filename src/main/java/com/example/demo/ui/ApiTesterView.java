package com.example.demo.ui;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Pre;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Route(value = "api-tester", layout = MainLayout.class)
@PageTitle("API Tester | Cleva")
public class ApiTesterView extends VerticalLayout {

    private final ComboBox<String> methodSelect;
    private final TextField urlField;
    private final TextField bearerTokenField;
    private final TextArea requestBodyArea;
    private final TextArea headersArea;
    private final Pre responseArea;
    private final Div statusBadge;
    private final Span responseTimeSpan;

    public ApiTesterView() {
        setSizeFull();
        setPadding(true);
        setSpacing(true);

        // Título
        var title = new H2("🚀 API Tester");
        title.getStyle().set("margin", "0");

        // Linha do método + URL
        methodSelect = new ComboBox<>("Method");
        methodSelect.setItems("GET", "POST", "PUT", "PATCH", "DELETE");
        methodSelect.setValue("GET");
        methodSelect.setWidth("120px");

        urlField = new TextField("URL");
        urlField.setPlaceholder("https://api.example.com/endpoint");
        urlField.setWidthFull();

        var sendButton = new Button("Send Request", e -> sendRequest());
        sendButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        sendButton.getStyle().set("margin-top", "auto");

        var urlRow = new HorizontalLayout(methodSelect, urlField, sendButton);
        urlRow.setWidthFull();
        urlRow.setAlignItems(Alignment.END);
        urlRow.expand(urlField);

        // Bearer Token
        bearerTokenField = new TextField("Bearer Token (optional)");
        bearerTokenField.setPlaceholder("eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...");
        bearerTokenField.setWidthFull();
        bearerTokenField.setClearButtonVisible(true);

        // Headers customizados
        headersArea = new TextArea("Custom Headers (one per line: Header-Name: value)");
        headersArea.setPlaceholder("Content-Type: application/json\nX-Custom-Header: value");
        headersArea.setWidthFull();
        headersArea.setHeight("80px");

        // Request Body
        requestBodyArea = new TextArea("Request Body (JSON)");
        requestBodyArea.setPlaceholder("{\n  \"key\": \"value\"\n}");
        requestBodyArea.setWidthFull();
        requestBodyArea.setHeight("150px");
        requestBodyArea.getStyle()
                .set("font-family", "monospace")
                .set("font-size", "13px");

        // Painel de request
        var requestPanel = new Div();
        requestPanel.getStyle()
                .set("background", "#f8f9fa")
                .set("padding", "1rem")
                .set("border-radius", "8px")
                .set("border", "1px solid #dee2e6");
        requestPanel.add(urlRow, bearerTokenField, headersArea, requestBodyArea);

        // Status Badge e tempo de resposta
        statusBadge = new Div();
        statusBadge.getStyle()
                .set("padding", "4px 12px")
                .set("border-radius", "4px")
                .set("font-weight", "bold")
                .set("display", "inline-block");
        updateStatusBadge(0, "Ready");

        responseTimeSpan = new Span();
        responseTimeSpan.getStyle().set("color", "#666").set("margin-left", "1rem");

        var statusRow = new HorizontalLayout(statusBadge, responseTimeSpan);
        statusRow.setAlignItems(Alignment.CENTER);

        // Response Area
        responseArea = new Pre();
        responseArea.getStyle()
                .set("background", "#1e1e1e")
                .set("color", "#d4d4d4")
                .set("padding", "1rem")
                .set("border-radius", "8px")
                .set("overflow", "auto")
                .set("font-family", "Consolas, Monaco, monospace")
                .set("font-size", "13px")
                .set("white-space", "pre-wrap")
                .set("word-wrap", "break-word")
                .set("min-height", "200px")
                .set("max-height", "400px")
                .set("margin", "0");
        responseArea.setText("// Response will appear here...");

        var responsePanel = new Div();
        responsePanel.getStyle()
                .set("background", "#2d2d2d")
                .set("padding", "1rem")
                .set("border-radius", "8px");
        
        var responseTitle = new Span("Response");
        responseTitle.getStyle()
                .set("color", "#fff")
                .set("font-weight", "bold")
                .set("display", "block")
                .set("margin-bottom", "0.5rem");
        
        responsePanel.add(responseTitle, statusRow, responseArea);

        // Exemplos rápidos
        var examplesRow = createExamplesRow();

        add(title, examplesRow, requestPanel, responsePanel);
        expand(responsePanel);
    }

    private HorizontalLayout createExamplesRow() {
        var label = new Span("Quick Examples: ");
        label.getStyle().set("color", "#666");

        var jsonPlaceholder = new Button("JSONPlaceholder", e -> {
            methodSelect.setValue("GET");
            urlField.setValue("https://jsonplaceholder.typicode.com/posts/1");
            bearerTokenField.clear();
            requestBodyArea.clear();
        });
        jsonPlaceholder.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);

        var postExample = new Button("POST Example", e -> {
            methodSelect.setValue("POST");
            urlField.setValue("https://jsonplaceholder.typicode.com/posts");
            bearerTokenField.clear();
            requestBodyArea.setValue("{\n  \"title\": \"Test Post\",\n  \"body\": \"This is a test\",\n  \"userId\": 1\n}");
        });
        postExample.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);

        var httpbin = new Button("HTTPBin", e -> {
            methodSelect.setValue("GET");
            urlField.setValue("https://httpbin.org/get");
            bearerTokenField.clear();
            requestBodyArea.clear();
        });
        httpbin.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);

        var row = new HorizontalLayout(label, jsonPlaceholder, postExample, httpbin);
        row.setAlignItems(Alignment.CENTER);
        row.getStyle().set("margin-bottom", "0.5rem");
        return row;
    }

    private void sendRequest() {
        String url = urlField.getValue();
        String method = methodSelect.getValue();

        if (url == null || url.isBlank()) {
            Notification.show("Please enter a URL", 3000, Notification.Position.TOP_CENTER)
                    .addThemeVariants(NotificationVariant.LUMO_ERROR);
            return;
        }

        responseArea.setText("// Sending request...");
        updateStatusBadge(0, "Loading...");
        responseTimeSpan.setText("");

        // Executar request em background
        getUI().ifPresent(ui -> {
            Thread.startVirtualThread(() -> {
                long startTime = System.currentTimeMillis();
                try {
                    var client = HttpClient.newBuilder()
                            .connectTimeout(Duration.ofSeconds(30))
                            .build();

                    var requestBuilder = HttpRequest.newBuilder()
                            .uri(URI.create(url))
                            .timeout(Duration.ofSeconds(30));

                    // Adicionar Bearer Token se presente
                    String token = bearerTokenField.getValue();
                    if (token != null && !token.isBlank()) {
                        requestBuilder.header("Authorization", "Bearer " + token);
                    }

                    // Adicionar headers customizados
                    String customHeaders = headersArea.getValue();
                    if (customHeaders != null && !customHeaders.isBlank()) {
                        for (String line : customHeaders.split("\n")) {
                            String[] parts = line.split(":", 2);
                            if (parts.length == 2) {
                                requestBuilder.header(parts[0].trim(), parts[1].trim());
                            }
                        }
                    }

                    // Configurar método e body
                    String body = requestBodyArea.getValue();
                    switch (method) {
                        case "GET" -> requestBuilder.GET();
                        case "DELETE" -> requestBuilder.DELETE();
                        case "POST" -> {
                            requestBuilder.header("Content-Type", "application/json");
                            requestBuilder.POST(HttpRequest.BodyPublishers.ofString(body != null ? body : ""));
                        }
                        case "PUT" -> {
                            requestBuilder.header("Content-Type", "application/json");
                            requestBuilder.PUT(HttpRequest.BodyPublishers.ofString(body != null ? body : ""));
                        }
                        case "PATCH" -> {
                            requestBuilder.header("Content-Type", "application/json");
                            requestBuilder.method("PATCH", HttpRequest.BodyPublishers.ofString(body != null ? body : ""));
                        }
                    }

                    HttpResponse<String> response = client.send(requestBuilder.build(),
                            HttpResponse.BodyHandlers.ofString());

                    long duration = System.currentTimeMillis() - startTime;

                    // Formatar resposta
                    StringBuilder result = new StringBuilder();
                    result.append("// Status: ").append(response.statusCode()).append("\n");
                    result.append("// Headers:\n");
                    response.headers().map().forEach((key, values) -> 
                        result.append("//   ").append(key).append(": ").append(String.join(", ", values)).append("\n")
                    );
                    result.append("\n");
                    
                    // Tentar formatar JSON
                    String responseBody = response.body();
                    result.append(formatJson(responseBody));

                    int statusCode = response.statusCode();
                    ui.access(() -> {
                        responseArea.setText(result.toString());
                        updateStatusBadge(statusCode, String.valueOf(statusCode));
                        responseTimeSpan.setText("⏱️ " + duration + "ms");
                    });

                } catch (Exception ex) {
                    long duration = System.currentTimeMillis() - startTime;
                    ui.access(() -> {
                        responseArea.setText("// Error: " + ex.getClass().getSimpleName() + "\n// " + ex.getMessage());
                        updateStatusBadge(500, "Error");
                        responseTimeSpan.setText("⏱️ " + duration + "ms");
                    });
                }
            });
        });
    }

    private void updateStatusBadge(int statusCode, String text) {
        statusBadge.setText(text);
        
        String bgColor;
        String textColor = "white";
        
        if (statusCode == 0) {
            bgColor = "#6c757d"; // gray
        } else if (statusCode >= 200 && statusCode < 300) {
            bgColor = "#28a745"; // green
        } else if (statusCode >= 300 && statusCode < 400) {
            bgColor = "#17a2b8"; // blue
        } else if (statusCode >= 400 && statusCode < 500) {
            bgColor = "#ffc107"; // yellow
            textColor = "#333";
        } else {
            bgColor = "#dc3545"; // red
        }
        
        statusBadge.getStyle()
                .set("background", bgColor)
                .set("color", textColor);
    }

    private String formatJson(String json) {
        if (json == null || json.isBlank()) {
            return "// Empty response";
        }
        
        // Formatação simples de JSON (indentação básica)
        try {
            StringBuilder formatted = new StringBuilder();
            int indent = 0;
            boolean inString = false;
            
            for (int i = 0; i < json.length(); i++) {
                char c = json.charAt(i);
                
                if (c == '"' && (i == 0 || json.charAt(i - 1) != '\\')) {
                    inString = !inString;
                    formatted.append(c);
                } else if (!inString) {
                    switch (c) {
                        case '{', '[' -> {
                            formatted.append(c).append("\n").append("  ".repeat(++indent));
                        }
                        case '}', ']' -> {
                            formatted.append("\n").append("  ".repeat(--indent)).append(c);
                        }
                        case ',' -> {
                            formatted.append(c).append("\n").append("  ".repeat(indent));
                        }
                        case ':' -> {
                            formatted.append(": ");
                        }
                        case ' ', '\n', '\r', '\t' -> {
                            // Skip whitespace
                        }
                        default -> formatted.append(c);
                    }
                } else {
                    formatted.append(c);
                }
            }
            
            return formatted.toString();
        } catch (Exception e) {
            return json; // Return original if formatting fails
        }
    }
}

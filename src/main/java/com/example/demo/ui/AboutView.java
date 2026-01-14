package com.example.demo.ui;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "about", layout = MainLayout.class)
@PageTitle("About | Cleva")
public class AboutView extends VerticalLayout {

    public AboutView() {
        setSpacing(true);
        setPadding(true);

        // Secção: Sobre a Cleva
        add(createClevaSection());
        
        // Secção: Como foi criada esta aplicação
        add(createHowItWasBuiltSection());
        
        // Secção: Stack Tecnológica
        add(createTechStackSection());
    }

    private Div createClevaSection() {
        var section = new Div();
        section.getStyle()
                .set("background", "linear-gradient(135deg, #667eea 0%, #764ba2 100%)")
                .set("padding", "2rem")
                .set("border-radius", "12px")
                .set("color", "white")
                .set("margin-bottom", "1.5rem");

        var title = new H2("🏢 Cleva - Software para Seguros");
        title.getStyle().set("margin", "0 0 1rem 0").set("color", "white");

        var description = new Paragraph(
            "A Cleva é uma empresa inovadora especializada no desenvolvimento de soluções de software " +
            "para o setor de seguros. Com uma equipa altamente qualificada e apaixonada por tecnologia, " +
            "a Cleva transforma processos complexos de seguradoras em experiências digitais simples e eficientes."
        );
        description.getStyle().set("font-size", "1.1rem").set("line-height", "1.6");

        var mission = new Paragraph(
            "📌 Missão: Revolucionar a indústria de seguros através de tecnologia de ponta, " +
            "proporcionando aos nossos clientes ferramentas que aumentam a produtividade, " +
            "reduzem custos operacionais e melhoram a experiência do cliente final."
        );
        mission.getStyle().set("font-style", "italic").set("opacity", "0.9");

        section.add(title, description, mission);
        return section;
    }

    private Div createHowItWasBuiltSection() {
        var section = new Div();
        section.getStyle()
                .set("background", "#f8f9fa")
                .set("padding", "2rem")
                .set("border-radius", "12px")
                .set("border", "1px solid #e9ecef")
                .set("margin-bottom", "1.5rem");

        var title = new H2("🛠️ Como Esta Aplicação Foi Criada");
        title.getStyle().set("margin", "0 0 1rem 0").set("color", "#333");

        var intro = new Paragraph(
            "Esta aplicação de demonstração foi desenvolvida utilizando a abordagem " +
            "\"Full-Stack Web Apps, 100% Java\" - sem escrever uma única linha de JavaScript, " +
            "HTML ou CSS manual!"
        );
        intro.getStyle().set("font-weight", "bold").set("color", "#495057");

        var steps = new VerticalLayout();
        steps.setSpacing(false);
        steps.setPadding(false);
        steps.getStyle().set("margin-left", "1rem");

        steps.add(createStep("1️⃣", "Projeto Iniciado", 
            "Criado com Spring Initializr, adicionando Spring Boot 3.5, Spring Data JPA e Vaadin 24."));
        
        steps.add(createStep("2️⃣", "Modelo de Dados", 
            "Entidade JPA 'Contact' com validações Bean Validation e Repository Spring Data."));
        
        steps.add(createStep("3️⃣", "Interface Gráfica em Java", 
            "Toda a UI foi construída em Java puro usando componentes Vaadin (Grid, Form, Layout)."));
        
        steps.add(createStep("4️⃣", "CRUD Completo", 
            "Lista de contactos com edição inline, validação automática e persistência H2."));
        
        steps.add(createStep("5️⃣", "Integração com IA", 
            "Spring AI com Ollama (LLM local e gratuito) para chat com streaming em tempo real."));
        
        steps.add(createStep("6️⃣", "Zero Configuração Frontend", 
            "Sem webpack, npm, node_modules - apenas Maven e Java!"));

        section.add(title, intro, steps);
        return section;
    }

    private Div createStep(String emoji, String stepTitle, String stepDescription) {
        var step = new Div();
        step.getStyle()
                .set("display", "flex")
                .set("align-items", "flex-start")
                .set("margin-bottom", "0.75rem");

        var emojiSpan = new Span(emoji);
        emojiSpan.getStyle()
                .set("font-size", "1.5rem")
                .set("margin-right", "0.75rem");

        var content = new Div();
        var titleSpan = new Span(stepTitle);
        titleSpan.getStyle()
                .set("font-weight", "bold")
                .set("color", "#007bff");
        
        var descSpan = new Span(" - " + stepDescription);
        descSpan.getStyle().set("color", "#666");
        
        content.add(titleSpan, descSpan);
        step.add(emojiSpan, content);
        
        return step;
    }

    private Div createTechStackSection() {
        var section = new Div();
        section.getStyle()
                .set("background", "#1a1a2e")
                .set("padding", "2rem")
                .set("border-radius", "12px")
                .set("color", "white");

        var title = new H2("⚡ Stack Tecnológica");
        title.getStyle().set("margin", "0 0 1.5rem 0").set("color", "white");

        var techGrid = new Div();
        techGrid.getStyle()
                .set("display", "grid")
                .set("grid-template-columns", "repeat(auto-fit, minmax(200px, 1fr))")
                .set("gap", "1rem");

        techGrid.add(
            createTechCard("☕", "Java 21", "LTS com Virtual Threads"),
            createTechCard("🍃", "Spring Boot 3.5", "Framework Backend"),
            createTechCard("🎨", "Vaadin 24", "UI Framework Java"),
            createTechCard("🗄️", "Spring Data JPA", "Persistência"),
            createTechCard("🤖", "Spring AI + Ollama", "LLM Local Gratuito"),
            createTechCard("💾", "H2 Database", "Base de Dados In-Memory")
        );

        var footer = new Paragraph(
            "💡 Esta demo prova que é possível criar aplicações web modernas, " +
            "interativas e com IA usando apenas Java - a linguagem que a Cleva ❤️!"
        );
        footer.getStyle()
                .set("margin-top", "1.5rem")
                .set("text-align", "center")
                .set("opacity", "0.8");

        section.add(title, techGrid, footer);
        return section;
    }

    private Div createTechCard(String emoji, String name, String description) {
        var card = new Div();
        card.getStyle()
                .set("background", "rgba(255,255,255,0.1)")
                .set("padding", "1rem")
                .set("border-radius", "8px")
                .set("text-align", "center");

        var emojiDiv = new Div();
        emojiDiv.setText(emoji);
        emojiDiv.getStyle().set("font-size", "2rem").set("margin-bottom", "0.5rem");

        var nameDiv = new H3(name);
        nameDiv.getStyle()
                .set("margin", "0")
                .set("color", "#4fc3f7")
                .set("font-size", "1rem");

        var descDiv = new Span(description);
        descDiv.getStyle()
                .set("font-size", "0.85rem")
                .set("opacity", "0.7");

        card.add(emojiDiv, nameDiv, descDiv);
        return card;
    }
}

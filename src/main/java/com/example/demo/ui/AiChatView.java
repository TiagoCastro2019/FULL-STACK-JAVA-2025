package com.example.demo.ui;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.messages.MessageInput;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.dom.Style;
import com.vaadin.flow.router.Route;
import org.springframework.ai.chat.client.ChatClient;


@Route(value = "ai-chat", layout = MainLayout.class)
public class AiChatView extends VerticalLayout {

    private StringBuilder responseContent = new StringBuilder();

    public AiChatView(ChatClient.Builder builder) {
        var chatClient = builder.build();
        var ui = UI.getCurrent();

        var messageInput = new MessageInput();
        messageInput.getStyle().setPadding("0px");
        var answer = new Div();
        answer.getStyle().setOverflow(Style.Overflow.SCROLL);
        answer.getStyle().setPadding("10px");
        answer.getStyle().setBorder("1px solid #ccc");
        answer.getStyle().setBorderRadius("5px");
        answer.getStyle().setWhiteSpace(Style.WhiteSpace.PRE_WRAP);

        messageInput.addSubmitListener(e -> {
            responseContent.setLength(0); // Clear previous content
            answer.setText(""); // Clear display
            
            chatClient.prompt()
                .user(e.getValue())
                .stream()
                .content()
                .subscribe(token -> {
                    responseContent.append(token);
                    ui.access(() -> answer.setText(responseContent.toString()));
                });
        });

        messageInput.setWidthFull();
        add(messageInput);
        addAndExpand(answer);
    }
}

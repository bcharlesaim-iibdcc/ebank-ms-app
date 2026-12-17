package org.sid.ebankbot.agents;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class EbankAIAgent {

    private ChatClient chatClient;

    public EbankAIAgent(ChatClient.Builder chatClient, ChatMemory chatMemory, ToolCallbackProvider tools) {
        this.chatClient = chatClient
                .defaultSystem("""
            Tu es un assistant bancaire intelligent.
            Tu réponds aux questions des utilisateurs
            en français, de manière claire et précise.
            Pour obtenir des informations sur les clients,
            utilise les outils MCP disponibles.
            N'invente jamais les données des clients.
            """)
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .defaultToolCallbacks(tools)
                .build();
    }

    //public String chat(String query){
      //  return chatClient.prompt(query).call().content();
    //}

    public String chat(String query) {
        return chatClient
                .prompt(query)
                .advisors(a -> a.param(
                        ChatMemory.CONVERSATION_ID,
                        "conversation-001"
                ))
                .call()
                .content();
    }
}

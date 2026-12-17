package org.sid.ebankbot.diagnostic;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class McpDiagnostic implements CommandLineRunner {

    private final ToolCallbackProvider tools;

    public McpDiagnostic(ToolCallbackProvider tools) {
        this.tools = tools;
    }

    @Override
    public void run(String... args) {
        System.out.println("=== OUTILS DISPONIBLES ===");

        for (var tool : tools.getToolCallbacks()) {
            System.out.println(
                    tool.getToolDefinition().name()
            );
        }
    }
}

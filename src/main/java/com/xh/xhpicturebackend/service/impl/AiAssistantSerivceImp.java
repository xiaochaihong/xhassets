package com.xh.xhpicturebackend.service.impl;


import com.xh.xhpicturebackend.ai.tool.SpaceOrganizePlanTool;
import com.xh.xhpicturebackend.model.dto.ai.AssistantChatRequest;
import com.xh.xhpicturebackend.model.dto.ai.AssistantChatResponse;
import com.xh.xhpicturebackend.service.AiAssistantService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import static org.springframework.ai.chat.client.advisor.AbstractChatMemoryAdvisor.CHAT_MEMORY_CONVERSATION_ID_KEY;
import static org.springframework.ai.chat.client.advisor.AbstractChatMemoryAdvisor.CHAT_MEMORY_RETRIEVE_SIZE_KEY;


@Service
@Slf4j
public class AiAssistantSerivceImp implements AiAssistantService {

    private final ChatClient chatClient;

    private static final String SYSTEM_PROMPT = "作为一个ai助手，你需要理解用户的问题，并且给出合理的回答";

    @Resource
    private VectorStore vectorStore;

    @Autowired
    private SyncMcpToolCallbackProvider toolCallbackProvider;

    @Resource
    private SpaceOrganizePlanTool spaceOrganizePlanTool;

    //初始化ChatClient对象
    //ChatModel对象是那来的？springboot启动时，通过配置文件注入
    public AiAssistantSerivceImp(ChatModel dashscopeChatModel) {

        // 初始化基于内存的对话记忆
        ChatMemory chatMemory = new InMemoryChatMemory();
        //builder的思想
        //返回一个Builder对象，可以配置参数？
        //为什么接口要定义在类里面呢？语法上可以不这样写，但是这样写表示  这个接口只属于这个类的功能域，提高API的内聚性
        chatClient = ChatClient.builder(dashscopeChatModel)
                //系统提示词
                .defaultSystem(SYSTEM_PROMPT)
                .defaultAdvisors(
                        new MessageChatMemoryAdvisor(chatMemory)
                )
                .build();
    }

    //调用对话方法
    public AssistantChatResponse chat(AssistantChatRequest request) {

        ToolCallback[] toolCallbacks = toolCallbackProvider.getToolCallbacks();
        log.info("MCP tool callbacks size = {}", toolCallbacks.length);

        //ChatClientRequestSpec 单词请求构建器
        ChatResponse response = chatClient
                //一次请求还没发出去前的配置过程，返回 ChatClientRequestSpec 对象
                .prompt()
                .user(request.getMessage())
                //这个位置的语法是什么？匿名内部类是怎么实现的？重写了匿名内部类
                //框架里传入的是一个对象，对象里可以设置对应的方法
                .advisors(spec -> spec.param(CHAT_MEMORY_CONVERSATION_ID_KEY, request.getUserId())
                        .param(CHAT_MEMORY_RETRIEVE_SIZE_KEY, 10))
                //返回一个结果包装对象
                .advisors(new QuestionAnswerAdvisor(vectorStore))
                .tools(spaceOrganizePlanTool)
                .tools(toolCallbacks)
                .call()
                .chatResponse();

        String content = response.getResult().getOutput().getText();
        log.info("content: {}", content);

        AssistantChatResponse assistantChatResponse = new AssistantChatResponse();
        assistantChatResponse.setContent(content);
        return assistantChatResponse;
    }
}

package org.example.tp2.ex09;

import java.util.LinkedList;
import java.util.Queue;

public class FilaMensagens {
    private Queue<String> mensagens = new LinkedList<>();

    public String verProximaMensagem() {
        return mensagens.peek();
    }

    public String removerProximaMensagem() {
        return mensagens.poll();
    }
}
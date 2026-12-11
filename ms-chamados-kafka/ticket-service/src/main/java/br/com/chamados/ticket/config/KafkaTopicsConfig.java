package br.com.chamados.ticket.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicsConfig {

    public static final String TOPICO_TECNICO = "chamado-tecnico";
    public static final String TOPICO_FINANCEIRO = "chamado-financeiro";

    @Bean
    public NewTopic chamadoTecnico() {
        return TopicBuilder.name(TOPICO_TECNICO).partitions(1).replicas(1).build();
    }

    @Bean
    public NewTopic chamadoFinanceiro() {
        return TopicBuilder.name(TOPICO_FINANCEIRO).partitions(1).replicas(1).build();
    }
}

package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.core.JsonProcessingException;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
    public static void main(String[] args) {
        logger.info("Приложение запущено с логированием");

        Person original = new Person("Иван Иванов", 30);
        try {
            String json = JsonUtil.toJson(original);
            logger.info("Сериализованный объект: {}", json);

            Person restored = JsonUtil.fromJson(json, Person.class);
            logger.info("Восстановленный объект: {}", restored);
            
        } catch (JsonProcessingException e) {
            logger.error("Ошибка обработки JSON", e);
        }
    }
}
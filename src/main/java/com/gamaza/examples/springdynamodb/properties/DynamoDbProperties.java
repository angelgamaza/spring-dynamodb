package com.gamaza.examples.springdynamodb.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * DynamoDB Properties
 */
@ConfigurationProperties(prefix = "aws")
public record DynamoDbProperties(String region, String accessKey, String secretKey, DynamoDb dynamoDb) {

    /**
     * Inner configuration for DynamoDB
     */
    public record DynamoDb(String endpoint) {
    }

}
